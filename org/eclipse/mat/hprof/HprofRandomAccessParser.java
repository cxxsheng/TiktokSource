package org.eclipse.mat.hprof;

import androidx.core.view.MotionEventCompat;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.eclipse.mat.hprof.AbstractParser;
import org.eclipse.mat.hprof.ArrayDescription;
import org.eclipse.mat.parser.io.BufferedRandomAccessInputStream;
import org.eclipse.mat.parser.io.PositionInputStream;
import org.eclipse.mat.parser.model.ClassImpl;
import org.eclipse.mat.parser.model.ClassLoaderImpl;
import org.eclipse.mat.parser.model.InstanceImpl;
import org.eclipse.mat.parser.model.ObjectArrayImpl;
import org.eclipse.mat.parser.model.PrimitiveArrayImpl;
import org.eclipse.mat.snapshot.ISnapshot;
import org.eclipse.mat.snapshot.model.Field;
import org.eclipse.mat.snapshot.model.FieldDescriptor;
import org.eclipse.mat.snapshot.model.IArray;
import org.eclipse.mat.snapshot.model.IClass;
import org.eclipse.mat.snapshot.model.IObject;
import org.eclipse.mat.snapshot.model.IPrimitiveArray;
import org.eclipse.mat.util.MessageUtil;

/* loaded from: classes49.dex */
public class HprofRandomAccessParser extends AbstractParser {
    public synchronized void close() {
        this.in.close();
    }

    public List<IClass> resolveClassHierarchy(ISnapshot iSnapshot, IClass iClass) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(iClass);
        while (iClass.hasSuperClass()) {
            iClass = (IClass) iSnapshot.getObject(iClass.getSuperClassId());
            if (iClass == null) {
                return null;
            }
            arrayList.add(iClass);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [org.eclipse.mat.hprof.ArrayDescription$Offline] */
    /* JADX WARN: Type inference failed for: r3v2, types: [long[]] */
    private IArray readObjectArrayDump(int i, ISnapshot iSnapshot) throws IOException {
        Object offline;
        long id = readID();
        this.in.skipBytes(4);
        int i2 = this.in.readInt();
        IClass iClass = (IClass) iSnapshot.getObject(iSnapshot.mapAddressToId(readID()));
        if (iClass != null) {
            if (this.idSize * i2 < 256) {
                offline = new long[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    offline[i3] = readID();
                }
            } else {
                offline = new ArrayDescription.Offline(false, this.in.position(), 0, i2);
            }
            ObjectArrayImpl objectArrayImpl = new ObjectArrayImpl(i, id, (ClassImpl) iClass, i2);
            objectArrayImpl.setInfo(offline);
            return objectArrayImpl;
        }
        throw new RuntimeException(Messages.HprofRandomAccessParser_Error_MissingFakeClass);
    }

    private IObject readInstanceDump(int i, ISnapshot iSnapshot) throws IOException {
        long id = readID();
        if (this.in.skipBytes(this.idSize + 8) == this.idSize + 8) {
            List<IClass> listResolveClassHierarchy = resolveClassHierarchy(iSnapshot, iSnapshot.getClassOf(i));
            if (listResolveClassHierarchy != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<IClass> it = listResolveClassHierarchy.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    List<FieldDescriptor> fieldDescriptors = it.next().getFieldDescriptors();
                    for (int i2 = 0; i2 < fieldDescriptors.size(); i2++) {
                        FieldDescriptor fieldDescriptor = fieldDescriptors.get(i2);
                        arrayList.add(new Field(fieldDescriptor.getName(), fieldDescriptor.getType(), readValue(iSnapshot, fieldDescriptor.getType())));
                    }
                }
                ClassImpl classImpl = (ClassImpl) listResolveClassHierarchy.get(0);
                if (iSnapshot.isClassLoader(i)) {
                    return new ClassLoaderImpl(i, id, classImpl, arrayList);
                }
                return new InstanceImpl(i, id, classImpl, arrayList);
            }
            throw new IOException(Messages.HprofRandomAccessParser_Error_DumpIncomplete);
        }
        throw new IOException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private IArray readPrimitiveArrayDump(int i, ISnapshot iSnapshot) throws IOException {
        ArrayDescription raw;
        long id = readID();
        this.in.skipBytes(4);
        int i2 = this.in.readInt();
        long j = this.in.readByte();
        if (j >= 4 && j <= 11) {
            int i3 = (int) j;
            int i4 = IPrimitiveArray.ELEMENT_SIZE[i3];
            int i5 = i4 * i2;
            if (i5 < 256) {
                byte[] bArr = new byte[i5];
                this.in.readFully(bArr);
                raw = bArr;
                if (j != 8) {
                    raw = new ArrayDescription.Raw(bArr);
                }
            } else {
                raw = new ArrayDescription.Offline(true, this.in.position(), i4, i2);
            }
            String str = IPrimitiveArray.TYPE[i3];
            Collection<IClass> classesByName = iSnapshot.getClassesByName(str, false);
            if (classesByName != null && !classesByName.isEmpty()) {
                if (classesByName.size() <= 1) {
                    PrimitiveArrayImpl primitiveArrayImpl = new PrimitiveArrayImpl(i, id, (ClassImpl) classesByName.iterator().next(), i2, i3);
                    primitiveArrayImpl.setInfo(raw);
                    return primitiveArrayImpl;
                }
                throw new IOException(MessageUtil.format(Messages.HprofRandomAccessParser_Error_DuplicateClass, str));
            }
            throw new IOException(MessageUtil.format(Messages.HprofRandomAccessParser_Error_MissingClass, str));
        }
        throw new IOException(Messages.Pass1Parser_Error_IllegalType);
    }

    public HprofRandomAccessParser(File file, AbstractParser.Version version, int i) {
        this.in = new PositionInputStream(new BufferedRandomAccessInputStream(new RandomAccessFile(file, "r"), 512));
        this.version = version;
        this.idSize = i;
    }

    public synchronized byte[] readPrimitiveArray(ArrayDescription.Offline offline, int i, int i2) {
        byte[] bArr;
        int elementSize = offline.getElementSize();
        this.in.seek(offline.getPosition() + (i * elementSize));
        bArr = new byte[i2 * elementSize];
        this.in.readFully(bArr);
        return bArr;
    }

    public synchronized long[] readObjectArray(ArrayDescription.Offline offline, int i, int i2) {
        long[] jArr;
        this.in.seek(offline.getPosition() + (i * this.idSize));
        jArr = new long[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            jArr[i3] = readID();
        }
        return jArr;
    }

    public synchronized IObject read(int i, long j, ISnapshot iSnapshot) {
        this.in.seek(j);
        int unsignedByte = this.in.readUnsignedByte();
        switch (unsignedByte) {
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return readInstanceDump(i, iSnapshot);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return readObjectArrayDump(i, iSnapshot);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return readPrimitiveArrayDump(i, iSnapshot);
            default:
                throw new IOException(MessageUtil.format(Messages.HprofRandomAccessParser_Error_IllegalDumpSegment, Integer.valueOf(unsignedByte)));
        }
    }
}
