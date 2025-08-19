package org.eclipse.mat.hprof;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.eclipse.mat.hprof.AbstractParser;
import org.eclipse.mat.hprof.ArrayDescription;
import org.eclipse.mat.hprof.extension.IRuntimeEnhancer;
import org.eclipse.mat.parser.IObjectReader;
import org.eclipse.mat.parser.index.IIndexReader;
import org.eclipse.mat.parser.index.IndexReader;
import org.eclipse.mat.parser.model.AbstractArrayImpl;
import org.eclipse.mat.parser.model.ObjectArrayImpl;
import org.eclipse.mat.parser.model.PrimitiveArrayImpl;
import org.eclipse.mat.snapshot.ISnapshot;
import org.eclipse.mat.snapshot.model.IObject;
import org.eclipse.mat.snapshot.model.IPrimitiveArray;

/* loaded from: classes49.dex */
public class HprofHeapObjectReader implements IObjectReader {
    public List<IRuntimeEnhancer> enhancers;
    public HprofRandomAccessParser hprofDump;
    public IIndexReader.IOne2LongIndex o2hprof;
    public ISnapshot snapshot;

    @Override // org.eclipse.mat.parser.IObjectReader
    public void close() {
        try {
            this.hprofDump.close();
        } catch (IOException unused) {
        }
        try {
            this.o2hprof.close();
        } catch (IOException unused2) {
        }
    }

    @Override // org.eclipse.mat.parser.IObjectReader
    public <A> A getAddon(Class<A> cls) {
        Iterator<IRuntimeEnhancer> it = this.enhancers.iterator();
        while (it.hasNext()) {
            A a = (A) it.next().getAddon(this.snapshot, cls);
            if (a != null) {
                return a;
            }
        }
        return null;
    }

    @Override // org.eclipse.mat.parser.IObjectReader
    public void open(ISnapshot iSnapshot) {
        this.snapshot = iSnapshot;
        this.hprofDump = new HprofRandomAccessParser(new File(iSnapshot.getSnapshotInfo().getPath()), AbstractParser.Version.valueOf((String) iSnapshot.getSnapshotInfo().getProperty("hprof.version")), iSnapshot.getSnapshotInfo().getIdentifierSize());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iSnapshot.getSnapshotInfo().getPrefix());
        sb.append("o2hprof.index");
        this.o2hprof = new IndexReader.LongIndexReader(new File(StringBuilderCache.release(sb)));
        this.enhancers = new ArrayList();
    }

    private char readChar(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        return (char) ((i2 << 8) + (bArr[i + 1] & 255));
    }

    private double readDouble(byte[] bArr, int i) {
        return Double.longBitsToDouble(readLong(bArr, i));
    }

    private float readFloat(byte[] bArr, int i) {
        return Float.intBitsToFloat(readInt(bArr, i));
    }

    private short readShort(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        return (short) ((i2 << 8) + (bArr[i + 1] & 255));
    }

    @Override // org.eclipse.mat.parser.IObjectReader
    public IObject read(int i, ISnapshot iSnapshot) {
        return this.hprofDump.read(i, this.o2hprof.get(i), iSnapshot);
    }

    private int readInt(byte[] bArr, int i) {
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + ((bArr[i + 3] & 255) << 0);
    }

    private long readLong(byte[] bArr, int i) {
        return ((bArr[i] & 255) << 56) + ((bArr[i + 1] & 255) << 48) + ((bArr[i + 2] & 255) << 40) + ((bArr[i + 3] & 255) << 32) + ((bArr[i + 4] & 255) << 24) + ((bArr[i + 5] & 255) << 16) + ((bArr[i + 6] & 255) << 8) + ((bArr[i + 7] & 255) << 0);
    }

    private Object convert(PrimitiveArrayImpl primitiveArrayImpl, byte[] bArr) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        boolean z;
        if (primitiveArrayImpl.getType() == 8) {
            return bArr;
        }
        int i = IPrimitiveArray.ELEMENT_SIZE[primitiveArrayImpl.getType()];
        Object objNewInstance = Array.newInstance(IPrimitiveArray.COMPONENT_TYPE[primitiveArrayImpl.getType()], bArr.length / i);
        int i2 = 0;
        for (int i3 = 0; i3 < bArr.length; i3 += i) {
            switch (primitiveArrayImpl.getType()) {
                case 4:
                    if (bArr[i3] != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Array.set(objNewInstance, i2, Boolean.valueOf(z));
                    break;
                case 5:
                    Array.set(objNewInstance, i2, Character.valueOf(readChar(bArr, i3)));
                    break;
                case 6:
                    Array.set(objNewInstance, i2, Float.valueOf(readFloat(bArr, i3)));
                    break;
                case 7:
                    Array.set(objNewInstance, i2, Double.valueOf(readDouble(bArr, i3)));
                    break;
                case 9:
                    Array.set(objNewInstance, i2, Short.valueOf(readShort(bArr, i3)));
                    break;
                case 10:
                    Array.set(objNewInstance, i2, Integer.valueOf(readInt(bArr, i3)));
                    break;
                case 11:
                    Array.set(objNewInstance, i2, Long.valueOf(readLong(bArr, i3)));
                    break;
            }
            i2++;
        }
        return objNewInstance;
    }

    @Override // org.eclipse.mat.parser.IObjectReader
    public long[] readObjectArrayContent(ObjectArrayImpl objectArrayImpl, int i, int i2) {
        Object info = objectArrayImpl.getInfo();
        if (info instanceof ArrayDescription.Offline) {
            ArrayDescription.Offline offline = (ArrayDescription.Offline) info;
            Object lazyReadContent = offline.getLazyReadContent();
            if (lazyReadContent == null) {
                long[] objectArray = this.hprofDump.readObjectArray(offline, i, i2);
                if (i == 0 && i2 == objectArrayImpl.getLength()) {
                    offline.setLazyReadContent(objectArray);
                }
                return objectArray;
            }
            return (long[]) fragment(objectArrayImpl, lazyReadContent, i, i2);
        }
        if (info instanceof long[]) {
            return (long[]) fragment(objectArrayImpl, info, i, i2);
        }
        throw new IllegalArgumentException();
    }

    @Override // org.eclipse.mat.parser.IObjectReader
    public Object readPrimitiveArrayContent(PrimitiveArrayImpl primitiveArrayImpl, int i, int i2) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        Object info = primitiveArrayImpl.getInfo();
        if (info instanceof ArrayDescription.Offline) {
            ArrayDescription.Offline offline = (ArrayDescription.Offline) info;
            Object lazyReadContent = offline.getLazyReadContent();
            if (lazyReadContent == null) {
                Object objConvert = convert(primitiveArrayImpl, this.hprofDump.readPrimitiveArray(offline, i, i2));
                if (i == 0 && i2 == primitiveArrayImpl.getLength()) {
                    offline.setLazyReadContent(objConvert);
                }
                return objConvert;
            }
            return fragment(primitiveArrayImpl, lazyReadContent, i, i2);
        }
        if (info instanceof ArrayDescription.Raw) {
            Object objConvert2 = convert(primitiveArrayImpl, ((ArrayDescription.Raw) info).getContent());
            primitiveArrayImpl.setInfo(objConvert2);
            return fragment(primitiveArrayImpl, objConvert2, i, i2);
        }
        return fragment(primitiveArrayImpl, info, i, i2);
    }

    private Object fragment(AbstractArrayImpl abstractArrayImpl, Object obj, int i, int i2) throws NegativeArraySizeException {
        if (i == 0 && i2 == abstractArrayImpl.getLength()) {
            return obj;
        }
        Object objNewInstance = Array.newInstance(obj.getClass().getComponentType(), i2);
        System.arraycopy(obj, i, objNewInstance, 0, i2);
        return objNewInstance;
    }
}
