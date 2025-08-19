package com.ss.android.socialbase.appdownloader.util.parser.zip;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipException;

/* loaded from: classes49.dex */
public class ExtraFieldUtils {
    public static final Map<ZipShort, Class<?>> implementations = new ConcurrentHashMap();

    public static final class UnparseableExtraField {
        public final int key;
        public static final UnparseableExtraField THROW = new UnparseableExtraField(0);
        public static final UnparseableExtraField SKIP = new UnparseableExtraField(1);
        public static final UnparseableExtraField READ = new UnparseableExtraField(2);

        public int getKey() {
            return this.key;
        }

        public UnparseableExtraField(int i) {
            this.key = i;
        }
    }

    static {
        register(AsiExtraField.class);
        register(JarMarker.class);
        register(UnicodePathExtraField.class);
        register(UnicodeCommentExtraField.class);
        register(Zip64ExtendedInformationExtraField.class);
    }

    public static ZipExtraField[] parse(byte[] bArr) {
        return parse(bArr, true, UnparseableExtraField.THROW);
    }

    public static ZipExtraField createExtraField(ZipShort zipShort) throws Throwable {
        Class<?> cls = implementations.get(zipShort);
        if (cls != null) {
            try {
                return (ZipExtraField) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.z.ext9", "createExtraField", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                throw new InstantiationException().initCause(e);
            } catch (InvocationTargetException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.soc26.app16.uti.par.z.ext9", "createExtraField", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                throw new InstantiationException().initCause(e2.getTargetException());
            }
        }
        UnrecognizedExtraField unrecognizedExtraField = new UnrecognizedExtraField();
        unrecognizedExtraField.setHeaderId(zipShort);
        return unrecognizedExtraField;
    }

    public static byte[] mergeCentralDirectoryData(ZipExtraField[] zipExtraFieldArr) {
        boolean z;
        if (zipExtraFieldArr.length > 0 && (zipExtraFieldArr[zipExtraFieldArr.length - 1] instanceof UnparseableExtraFieldData)) {
            z = true;
        } else {
            z = false;
        }
        int length = zipExtraFieldArr.length;
        if (z) {
            length--;
        }
        int value = length * 4;
        for (ZipExtraField zipExtraField : zipExtraFieldArr) {
            value += zipExtraField.getCentralDirectoryLength().getValue();
        }
        byte[] bArr = new byte[value];
        int length2 = 0;
        for (int i = 0; i < length; i++) {
            System.arraycopy(zipExtraFieldArr[i].getHeaderId().getBytes(), 0, bArr, length2, 2);
            System.arraycopy(zipExtraFieldArr[i].getCentralDirectoryLength().getBytes(), 0, bArr, length2 + 2, 2);
            byte[] centralDirectoryData = zipExtraFieldArr[i].getCentralDirectoryData();
            System.arraycopy(centralDirectoryData, 0, bArr, length2 + 4, centralDirectoryData.length);
            length2 += centralDirectoryData.length + 4;
        }
        if (z) {
            byte[] centralDirectoryData2 = zipExtraFieldArr[zipExtraFieldArr.length - 1].getCentralDirectoryData();
            System.arraycopy(centralDirectoryData2, 0, bArr, length2, centralDirectoryData2.length);
        }
        return bArr;
    }

    public static byte[] mergeLocalFileDataData(ZipExtraField[] zipExtraFieldArr) {
        boolean z;
        if (zipExtraFieldArr.length > 0 && (zipExtraFieldArr[zipExtraFieldArr.length - 1] instanceof UnparseableExtraFieldData)) {
            z = true;
        } else {
            z = false;
        }
        int length = zipExtraFieldArr.length;
        if (z) {
            length--;
        }
        int value = length * 4;
        for (ZipExtraField zipExtraField : zipExtraFieldArr) {
            value += zipExtraField.getLocalFileDataLength().getValue();
        }
        byte[] bArr = new byte[value];
        int length2 = 0;
        for (int i = 0; i < length; i++) {
            System.arraycopy(zipExtraFieldArr[i].getHeaderId().getBytes(), 0, bArr, length2, 2);
            System.arraycopy(zipExtraFieldArr[i].getLocalFileDataLength().getBytes(), 0, bArr, length2 + 2, 2);
            byte[] localFileDataData = zipExtraFieldArr[i].getLocalFileDataData();
            System.arraycopy(localFileDataData, 0, bArr, length2 + 4, localFileDataData.length);
            length2 += localFileDataData.length + 4;
        }
        if (z) {
            byte[] localFileDataData2 = zipExtraFieldArr[zipExtraFieldArr.length - 1].getLocalFileDataData();
            System.arraycopy(localFileDataData2, 0, bArr, length2, localFileDataData2.length);
        }
        return bArr;
    }

    public static void register(Class<?> cls) {
        try {
            implementations.put(((ZipExtraField) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0])).getHeaderId(), cls);
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.z.ext9", "reg", "java/lang/ClassCastException", ProfileManager.VERSION);
            throw new RuntimeException(cls + " doesn't implement ZipExtraField");
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.soc26.app16.uti.par.z.ext9", "reg", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            throw new RuntimeException(cls + "'s no-arg constructor is not public");
        } catch (InstantiationException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.soc26.app16.uti.par.z.ext9", "reg", "java/lang/InstantiationException", ProfileManager.VERSION);
            throw new RuntimeException(cls + " is not a concrete class");
        } catch (NoSuchMethodException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.soc26.app16.uti.par.z.ext9", "reg", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            throw new RuntimeException(cls + "'s no-arg constructor not found");
        } catch (InvocationTargetException e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.soc26.app16.uti.par.z.ext9", "reg", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            throw new RuntimeException(cls + "'s no-arg constructor threw an exception:" + e5.getMessage());
        }
    }

    public static ZipExtraField[] parse(byte[] bArr, boolean z) {
        return parse(bArr, z, UnparseableExtraField.THROW);
    }

    public static ZipExtraField[] parse(byte[] bArr, boolean z, UnparseableExtraField unparseableExtraField) throws ZipException {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            if (i > bArr.length - 4) {
                break;
            }
            ZipShort zipShort = new ZipShort(bArr, i);
            int value = new ZipShort(bArr, i + 2).getValue();
            int i2 = i + 4;
            if (i2 + value > bArr.length) {
                int key = unparseableExtraField.getKey();
                if (key != 0) {
                    if (key != 1) {
                        if (key == 2) {
                            UnparseableExtraFieldData unparseableExtraFieldData = new UnparseableExtraFieldData();
                            if (z) {
                                unparseableExtraFieldData.parseFromLocalFileData(bArr, i, bArr.length - i);
                            } else {
                                unparseableExtraFieldData.parseFromCentralDirectoryData(bArr, i, bArr.length - i);
                            }
                            arrayList.add(unparseableExtraFieldData);
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("unknown UnparseableExtraField key: ");
                            sb.append(unparseableExtraField.getKey());
                            throw new ZipException(StringBuilderCache.release(sb));
                        }
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("bad extra field starting at ");
                    sb2.append(i);
                    sb2.append(".  Block length of ");
                    sb2.append(value);
                    sb2.append(" bytes exceeds remaining data of ");
                    sb2.append((bArr.length - i) - 4);
                    sb2.append(" bytes.");
                    throw new ZipException(StringBuilderCache.release(sb2));
                }
            } else {
                try {
                    ZipExtraField zipExtraFieldCreateExtraField = createExtraField(zipShort);
                    if (!z && (zipExtraFieldCreateExtraField instanceof CentralDirectoryParsingZipExtraField)) {
                        ((CentralDirectoryParsingZipExtraField) zipExtraFieldCreateExtraField).parseFromCentralDirectoryData(bArr, i2, value);
                    } else {
                        zipExtraFieldCreateExtraField.parseFromLocalFileData(bArr, i2, value);
                    }
                    arrayList.add(zipExtraFieldCreateExtraField);
                    i += value + 4;
                } catch (IllegalAccessException | InstantiationException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.z.ext9", "pa", "java/lang/InstantiationException", ProfileManager.VERSION);
                    throw new ZipException(e.getMessage());
                }
            }
        }
        return (ZipExtraField[]) arrayList.toArray(new ZipExtraField[arrayList.size()]);
    }
}
