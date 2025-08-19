package org.eclipse.mat.hprof;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.PhantomReference;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.eclipse.mat.SnapshotException;
import org.eclipse.mat.hprof.IHprofParserHandler;
import org.eclipse.mat.parser.io.PositionInputStream;
import org.eclipse.mat.parser.model.ClassImpl;
import org.eclipse.mat.parser.model.ObjectArrayImpl;
import org.eclipse.mat.parser.model.PrimitiveArrayImpl;
import org.eclipse.mat.snapshot.model.FieldDescriptor;
import org.eclipse.mat.snapshot.model.IClass;
import org.eclipse.mat.snapshot.model.IPrimitiveArray;
import org.eclipse.mat.util.IProgressListener;
import org.eclipse.mat.util.MessageUtil;
import org.eclipse.mat.util.SimpleMonitor;

/* loaded from: classes49.dex */
public class Pass2Parser extends AbstractParser {
    public static final Set<String> ignorableClasses;
    public IHprofParserHandler handler;
    public SimpleMonitor.Listener monitor;

    static {
        HashSet hashSet = new HashSet();
        ignorableClasses = hashSet;
        hashSet.add(WeakReference.class.getName());
        hashSet.add(SoftReference.class.getName());
        hashSet.add(PhantomReference.class.getName());
        hashSet.add("java.lang.ref.Finalizer");
        hashSet.add("java.lang.ref.FinalizerReference");
    }

    private void skipClassDump() throws IOException {
        this.in.skipBytes((this.idSize * 7) + 8);
        int unsignedShort = this.in.readUnsignedShort();
        for (int i = 0; i < unsignedShort; i++) {
            this.in.skipBytes(2);
            skipValue();
        }
        int unsignedShort2 = this.in.readUnsignedShort();
        for (int i2 = 0; i2 < unsignedShort2; i2++) {
            this.in.skipBytes(this.idSize);
            skipValue();
        }
        this.in.skipBytes((this.idSize + 1) * this.in.readUnsignedShort());
    }

    private void readObjectArrayDump(long j) throws IOException {
        long id = readID();
        this.in.skipBytes(4);
        int i = this.in.readInt();
        long id2 = readID();
        ClassImpl classImpl = (ClassImpl) this.handler.lookupClass(id2);
        if (classImpl != null) {
            IHprofParserHandler.HeapObject heapObject = new IHprofParserHandler.HeapObject(this.handler.mapAddressToId(id), id, classImpl, ObjectArrayImpl.doGetUsedHeapSize(classImpl, i));
            heapObject.references.add(classImpl.getObjectAddress());
            heapObject.isArray = true;
            for (int i2 = 0; i2 < i; i2++) {
                long id3 = readID();
                if (id3 != 0) {
                    heapObject.references.add(id3);
                }
            }
            this.handler.addObject(heapObject, j);
            return;
        }
        throw new RuntimeException(MessageUtil.format(Messages.Pass2Parser_Error_HandlerMustCreateFakeClassForAddress, Long.toHexString(id2)));
    }

    private void readPrimitiveArrayDump(long j) throws SnapshotException, IOException {
        long id = readID();
        this.in.skipBytes(4);
        int i = this.in.readInt();
        byte b = this.in.readByte();
        if (b >= 4 && b <= 11) {
            String str = IPrimitiveArray.TYPE[b];
            ClassImpl classImpl = (ClassImpl) this.handler.lookupClassByName(str, true);
            if (classImpl != null) {
                IHprofParserHandler.HeapObject heapObject = new IHprofParserHandler.HeapObject(this.handler.mapAddressToId(id), id, classImpl, PrimitiveArrayImpl.doGetUsedHeapSize(classImpl, i, b));
                heapObject.references.add(classImpl.getObjectAddress());
                heapObject.isArray = true;
                this.handler.addObject(heapObject, j);
                this.in.skipBytes(IPrimitiveArray.ELEMENT_SIZE[b] * i);
                return;
            }
            throw new RuntimeException(MessageUtil.format(Messages.Pass2Parser_Error_HandleMustCreateFakeClassForName, str));
        }
        throw new SnapshotException(Messages.Pass1Parser_Error_IllegalType);
    }

    private void readPrimitiveArrayNoDataDump(long j) throws SnapshotException, IOException {
        long id = readID();
        this.in.skipBytes(4);
        int i = this.in.readInt();
        byte b = this.in.readByte();
        if (b >= 4 && b <= 11) {
            String str = IPrimitiveArray.TYPE[b];
            ClassImpl classImpl = (ClassImpl) this.handler.lookupClassByName(str, true);
            if (classImpl != null) {
                IHprofParserHandler.HeapObject heapObject = new IHprofParserHandler.HeapObject(this.handler.mapAddressToId(id), id, classImpl, PrimitiveArrayImpl.doGetUsedHeapSize(classImpl, i, b));
                heapObject.references.add(classImpl.getObjectAddress());
                heapObject.isArray = true;
                this.handler.addObject(heapObject, j);
                return;
            }
            throw new RuntimeException(MessageUtil.format(Messages.Pass2Parser_Error_HandleMustCreateFakeClassForName, str));
        }
        throw new SnapshotException(Messages.Pass1Parser_Error_IllegalType);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:200)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:61)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:124)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    private void readDumpSegments(long r9) {
        /*
            r8 = this;
            org.eclipse.mat.parser.io.PositionInputStream r0 = r8.in
            long r2 = r0.position()
            long r9 = r9 + r2
        L7:
            int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r0 >= 0) goto Lc5
            r0 = 1000(0x3e8, double:4.94E-321)
            long r4 = r2 / r0
            org.eclipse.mat.util.SimpleMonitor$Listener r0 = r8.monitor
            long r6 = r0.getWorkDone()
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 >= 0) goto L26
            org.eclipse.mat.util.SimpleMonitor$Listener r0 = r8.monitor
            boolean r0 = r0.isProbablyCanceled()
            if (r0 != 0) goto Lbf
            org.eclipse.mat.util.SimpleMonitor$Listener r0 = r8.monitor
            r0.totalWorkDone(r4)
        L26:
            org.eclipse.mat.parser.io.PositionInputStream r0 = r8.in
            int r7 = r0.readUnsignedByte()
            r0 = 144(0x90, float:2.02E-43)
            if (r7 == r0) goto La6
            r0 = 195(0xc3, float:2.73E-43)
            if (r7 == r0) goto La2
            r0 = 254(0xfe, float:3.56E-43)
            if (r7 == r0) goto L98
            r0 = 255(0xff, float:3.57E-43)
            if (r7 == r0) goto L90
            r0 = 2
            switch(r7) {
                case 1: goto L72;
                case 2: goto L7c;
                case 3: goto L7c;
                case 4: goto L86;
                case 5: goto L90;
                case 6: goto L86;
                case 7: goto L90;
                case 8: goto L7c;
                default: goto L40;
            }
        L40:
            switch(r7) {
                case 32: goto L62;
                case 33: goto L66;
                case 34: goto L6a;
                case 35: goto L6e;
                default: goto L43;
            }
        L43:
            switch(r7) {
                case 137: goto La6;
                case 138: goto La6;
                case 139: goto La6;
                case 140: goto La6;
                case 141: goto La6;
                case 142: goto Lae;
                default: goto L46;
            }
        L46:
            org.eclipse.mat.SnapshotException r6 = new org.eclipse.mat.SnapshotException
            java.lang.String r5 = org.eclipse.mat.hprof.Messages.Pass1Parser_Error_InvalidHeapDumpFile
            java.lang.Object[] r4 = new java.lang.Object[r0]
            r1 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r4[r1] = r0
            r1 = 1
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r4[r1] = r0
            java.lang.String r0 = org.eclipse.mat.util.MessageUtil.format(r5, r4)
            r6.<init>(r0)
            throw r6
        L62:
            r8.skipClassDump()
            goto Lb7
        L66:
            r8.readInstanceDump(r2)
            goto Lb7
        L6a:
            r8.readObjectArrayDump(r2)
            goto Lb7
        L6e:
            r8.readPrimitiveArrayDump(r2)
            goto Lb7
        L72:
            org.eclipse.mat.parser.io.PositionInputStream r1 = r8.in
            int r0 = r8.idSize
            int r0 = r0 * 2
            r1.skipBytes(r0)
            goto Lb7
        L7c:
            org.eclipse.mat.parser.io.PositionInputStream r1 = r8.in
            int r0 = r8.idSize
            int r0 = r0 + 8
            r1.skipBytes(r0)
            goto Lb7
        L86:
            org.eclipse.mat.parser.io.PositionInputStream r1 = r8.in
            int r0 = r8.idSize
            int r0 = r0 + 4
            r1.skipBytes(r0)
            goto Lb7
        L90:
            org.eclipse.mat.parser.io.PositionInputStream r1 = r8.in
            int r0 = r8.idSize
            r1.skipBytes(r0)
            goto Lb7
        L98:
            org.eclipse.mat.parser.io.PositionInputStream r1 = r8.in
            int r0 = r8.idSize
            int r0 = r0 + 4
            r1.skipBytes(r0)
            goto Lb7
        La2:
            r8.readPrimitiveArrayNoDataDump(r2)
            goto Lb7
        La6:
            org.eclipse.mat.parser.io.PositionInputStream r1 = r8.in
            int r0 = r8.idSize
            r1.skipBytes(r0)
            goto Lb7
        Lae:
            org.eclipse.mat.parser.io.PositionInputStream r1 = r8.in
            int r0 = r8.idSize
            int r0 = r0 + 8
            r1.skipBytes(r0)
        Lb7:
            org.eclipse.mat.parser.io.PositionInputStream r0 = r8.in
            long r2 = r0.position()
            goto L7
        Lbf:
            org.eclipse.mat.util.IProgressListener$OperationCanceledException r0 = new org.eclipse.mat.util.IProgressListener$OperationCanceledException
            r0.<init>()
            throw r0
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.mat.hprof.Pass2Parser.readDumpSegments(long):void");
    }

    private void readInstanceDump(long j) throws IOException {
        boolean z;
        long id = readID();
        this.in.skipBytes(4);
        long id2 = readID();
        long jPosition = this.in.position() + this.in.readInt();
        List<IClass> listResolveClassHierarchy = this.handler.resolveClassHierarchy(id2);
        ClassImpl classImpl = (ClassImpl) listResolveClassHierarchy.get(0);
        IHprofParserHandler.HeapObject heapObject = new IHprofParserHandler.HeapObject(this.handler.mapAddressToId(id), id, classImpl, classImpl.getHeapSizePerInstance());
        heapObject.references.add(classImpl.getObjectAddress());
        Iterator<IClass> it = listResolveClassHierarchy.iterator();
        while (true) {
            if (it.hasNext()) {
                if (ignorableClasses.contains(it.next().getName())) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        Iterator<IClass> it2 = listResolveClassHierarchy.iterator();
        while (it2.hasNext()) {
            for (FieldDescriptor fieldDescriptor : it2.next().getFieldDescriptors()) {
                int type = fieldDescriptor.getType();
                if (type == 2) {
                    long id3 = readID();
                    if (id3 != 0 && (!z || !fieldDescriptor.getName().equals("referent"))) {
                        heapObject.references.add(id3);
                    }
                } else {
                    skipValue(type);
                }
            }
        }
        if (jPosition == this.in.position()) {
            this.handler.addObject(heapObject, j);
            return;
        }
        throw new IOException(MessageUtil.format(Messages.Pass2Parser_Error_InsufficientBytesRead, Long.valueOf(j)));
    }

    public void read(File file) {
        this.in = new PositionInputStream(new BufferedInputStream(new FileInputStream(file)));
        int iDetermineDumpNumber = determineDumpNumber();
        try {
            this.version = AbstractParser.readVersion(this.in);
            int i = this.in.readInt();
            this.idSize = i;
            if (i != 4 && i != 8) {
                throw new SnapshotException(Messages.Pass1Parser_Error_SupportedDumps);
            }
            this.in.skipBytes(8);
            long length = file.length();
            long jPosition = this.in.position();
            int i2 = 0;
            while (jPosition < length) {
                if (!this.monitor.isProbablyCanceled()) {
                    this.monitor.totalWorkDone(jPosition / 1000);
                    int unsignedByte = this.in.readUnsignedByte();
                    this.in.skipBytes(4);
                    long unsignedInt = readUnsignedInt();
                    if (unsignedInt >= 0) {
                        if (unsignedByte != 12 && unsignedByte != 28) {
                            if (unsignedByte == 44) {
                                i2++;
                            }
                            this.in.skipBytes(unsignedInt);
                        } else {
                            if (iDetermineDumpNumber == i2) {
                                readDumpSegments(unsignedInt);
                            } else {
                                this.in.skipBytes(unsignedInt);
                            }
                            if (unsignedByte == 12) {
                                i2++;
                            }
                        }
                        jPosition = this.in.position();
                    } else {
                        throw new SnapshotException(MessageUtil.format(Messages.Pass1Parser_Error_IllegalRecordLength, Long.valueOf(this.in.position())));
                    }
                } else {
                    throw new IProgressListener.OperationCanceledException();
                }
            }
        } finally {
            try {
                this.in.close();
            } catch (IOException unused) {
            }
        }
    }

    public Pass2Parser(IHprofParserHandler iHprofParserHandler, SimpleMonitor.Listener listener) {
        this.handler = iHprofParserHandler;
        this.monitor = listener;
    }
}
