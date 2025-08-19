package com.bytedance.common.jato.gc;

import X.C688802fj;
import android.app.Activity;
import android.os.Process;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes21.dex */
public class RefPath {
    public static OnDumpListener dumpListener;
    public static final Class[] ignoreClasses = {int[].class, boolean[].class, byte[].class, char[].class, short[].class, long[].class, float[].class, double[].class, String[].class, String.class, StringBuilder.class, StringBuffer.class, Object.class, Integer.class, Short.class, Long.class, Float.class, Double.class, Boolean.class, Byte.class, Character.class, Void.class};
    public static final Class[] initClasses = {Integer.TYPE, RefPath.class, String.class, RefPath[].class, Class.class, ClassLoader.class, WeakReference.class, PrivateStaticClass.class};
    public static final ConcurrentHashMap<Integer, ExtraInfo> extraMap = new ConcurrentHashMap<>();
    public static final AtomicInteger extraId = new AtomicInteger(0);
    public static boolean firstRun = true;

    public interface Callback {
        void onRefPath(RefPathData refPathData);
    }

    public interface OnDumpListener {
        void onDump(int i, int i2, long j, int i3);
    }

    public static class PrivateStaticClass {
    }

    public static String getReason(int i) {
        switch (i) {
            case -10:
                return "file_write";
            case -9:
                return "args_error";
            case -8:
                return "java_exception";
            case DownloadStatus.INTERCEPT /* -7 */:
                return "signal";
            case DownloadStatus.FIRST_SUCCESS /* -6 */:
                return "file_parse";
            case DownloadStatus.PAUSED_BY_DB_INIT /* -5 */:
                return "file_read";
            case DownloadStatus.CANCELED /* -4 */:
                return "fork";
            case -3:
                return "empty";
            case -2:
                return "timeout";
            case -1:
                return "init_failed";
            case 0:
                return "failed";
            case 1:
                return "success";
            default:
                return "unknown";
        }
    }

    public static native boolean nativeAddObject(int i, Object obj);

    public static native boolean nativeAddRootClass(Class cls);

    public static native boolean nativeClearObject();

    public static native int nativeDumpRefPath(int i, int i2, int i3, String str, int i4, int i5);

    public static native boolean nativeInit(Class[] clsArr, Class[] clsArr2, long[] jArr);

    public enum ObjectType {
        view(0),
        activity(1),
        fragment(2),
        other(3);

        public int value;

        public int getValue() {
            return this.value;
        }

        ObjectType(int i) {
            this.value = i;
        }
    }

    /* loaded from: classes20.dex */
    public enum RefPathType {
        object(0),
        clazz(1),
        array(2),
        other(3);

        public int value;

        public int getValue() {
            return this.value;
        }

        RefPathType(int i) {
            this.value = i;
        }
    }

    public static class PathNode {
        public ArrayList<PathNode> holders;
        public String name;
        public int objectPtr;
        public int type;

        public int getRootType() {
            return this.type >> 4;
        }

        public void print() {
            print(0);
        }

        public String toString() {
            return toAllString(0);
        }

        public void print(int i) {
            Iterator<PathNode> it = this.holders.iterator();
            while (it.hasNext()) {
                it.next().print(i + 1);
            }
        }

        public String toAllString(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append(str(i));
            sb.append("\n");
            Iterator<PathNode> it = this.holders.iterator();
            while (it.hasNext()) {
                sb.append(it.next().toAllString(i + 1));
            }
            return sb.toString();
        }

        public String str(int i) {
            StringBuilder sb = new StringBuilder();
            int size = 0;
            for (int i2 = 0; i2 < i; i2++) {
                sb.append("  ");
            }
            if (i >= 0) {
                sb.append(i);
                sb.append(Constants.COLON_SEPARATOR);
            }
            if (this.holders.isEmpty()) {
                sb.append(getRootType());
                sb.append(Constants.COLON_SEPARATOR);
            }
            sb.append(this.type & 15);
            sb.append(": 0x");
            sb.append(Integer.toHexString(this.objectPtr));
            sb.append("_");
            sb.append(this.name);
            sb.append(", holder:");
            ArrayList<PathNode> arrayList = this.holders;
            if (arrayList != null) {
                size = arrayList.size();
            }
            sb.append(size);
            return sb.toString();
        }
    }

    public static File getTmpFileDir() {
        return new File(JatoXL.getConfig().getCacheDir(), "ref_path_tmp");
    }

    public static class Builder {
        public final Callback callback;
        public int sizeDeep;
        public int tag;
        public int maxCount = 10;
        public int maxDeep = 100;
        public int timeout = 10000;
        public boolean isFork = true;
        public boolean catchAll = true;
        public boolean useSelfImpl = true;
        public final ArrayList<Item> items = new ArrayList<>();

        private boolean checkArgs() {
            if (this.callback == null || this.items.isEmpty() || this.timeout <= 0 || this.maxCount <= 0 || this.maxDeep <= 0 || !JatoNativeLoader.loadLibrary() || !Process.is64Bit()) {
                return false;
            }
            return true;
        }

        public int build() {
            int i;
            int i2;
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                int iBuildInner = buildInner();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                OnDumpListener onDumpListener = RefPath.dumpListener;
                if (onDumpListener != null) {
                    int i3 = this.tag;
                    if (iBuildInner == 1) {
                        i = 1;
                    } else {
                        i = 0;
                        if (iBuildInner != 1) {
                            i2 = iBuildInner;
                        }
                        onDumpListener.onDump(i3, i, jCurrentTimeMillis2, i2);
                    }
                    i2 = 0;
                    onDumpListener.onDump(i3, i, jCurrentTimeMillis2, i2);
                }
                return iBuildInner;
            } catch (Throwable th) {
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                OnDumpListener onDumpListener2 = RefPath.dumpListener;
                if (onDumpListener2 != null) {
                    onDumpListener2.onDump(this.tag, 0, jCurrentTimeMillis3, -1);
                }
                throw th;
            }
        }

        private int buildInner() {
            if (JatoXL.isInited() && RefPath.init()) {
                int i = 0;
                if (RefPath.firstRun) {
                    RefPath.firstRun = false;
                    RefPath.clearTmpFileDir();
                }
                if (!checkArgs()) {
                    return -9;
                }
                Iterator<Item> it = this.items.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    Item next = it.next();
                    if (RefPath.addObject(next.object, next.extra)) {
                        i2++;
                    }
                }
                this.items.clear();
                if (i2 == 0) {
                    return -3;
                }
                if (this.isFork) {
                    i = 2;
                }
                if (this.catchAll) {
                    i |= 1;
                }
                if (this.useSelfImpl) {
                    i |= 4;
                }
                return RefPath.dumpRefPath(this.callback, this.maxCount, this.maxDeep, this.timeout, null, this.sizeDeep, i);
            }
            return -1;
        }

        public Builder setCacheAll(boolean z) {
            this.catchAll = z;
            return this;
        }

        public Builder setCatchAll(boolean z) {
            this.catchAll = z;
            return this;
        }

        public Builder setFork(boolean z) {
            this.isFork = z;
            return this;
        }

        public Builder setSizeDeep(int i) {
            this.sizeDeep = i;
            return this;
        }

        public Builder setTag(int i) {
            this.tag = i;
            return this;
        }

        public Builder setTimeout(int i) {
            this.timeout = i;
            return this;
        }

        public Builder setUseSelfImpl(boolean z) {
            this.useSelfImpl = z;
            return this;
        }

        public Builder(Callback callback) {
            this.callback = callback;
        }

        public Builder setLimit(int i, int i2) {
            this.maxCount = i;
            this.maxDeep = i2;
            return this;
        }

        public Builder addObject(Object obj, Object obj2) {
            this.items.add(new Item(obj, obj2));
            return this;
        }

        public class Item {
            public Object extra;
            public Object object;

            public Item(Object obj, Object obj2) {
                this.object = obj;
                this.extra = obj2;
            }
        }
    }

    public static void clearTmpFileDir() {
        File tmpFileDir = getTmpFileDir();
        File[] fileArrListFiles = JatoXL.getConfig().getCacheDir().listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.getName().startsWith("ref_path_")) {
                    deleteFile(file);
                }
            }
        }
        if (tmpFileDir.exists()) {
            deleteFile(tmpFileDir);
        }
    }

    public static boolean init() {
        if (!JatoNativeLoader.loadLibrary() || !Process.is64Bit() || !JatoXL.isInited() || !nativeInit(ignoreClasses, initClasses, getClassField())) {
            return false;
        }
        return true;
    }

    public static class RefPathData {
        public String className;
        public Object extraInfo;
        public int objectPtr;
        public PathNode path;
        public int pathCount;
        public int size;
        public int type;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RefPathData{type=");
            sb.append(this.type);
            sb.append(", \nobjectPtr=");
            sb.append(this.objectPtr);
            sb.append(", \nsize=");
            sb.append(this.size);
            sb.append(", \npathCount=");
            sb.append(this.pathCount);
            sb.append(", \nclassName='");
            sb.append(this.className);
            sb.append('\'');
            sb.append(", \nextraInfo=");
            sb.append(this.extraInfo);
            sb.append(", \npath=");
            sb.append(this.path);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    static {
        init();
        addRootClass(Class.class);
    }

    public static long[] getClassField() {
        return new long[]{getFieldAddress(Class.class, "superClass"), getFieldAddress(Class.class, "vtable"), getFieldAddress(Class.class, "accessFlags"), getFieldAddress(Class.class, "classFlags"), getFieldAddress(Class.class, "classSize"), getFieldAddress(Class.class, "numReferenceInstanceFields"), getFieldAddress(Class.class, "numReferenceStaticFields"), getFieldAddress(Class.class, "objectSize"), getFieldAddress(Class.class, "primitiveType"), getFieldAddress(Class.class, "referenceInstanceOffsets"), getFieldAddress(ClassLoader.class, "classTable")};
    }

    public static void setOnDumpListener(OnDumpListener onDumpListener) {
        dumpListener = onDumpListener;
    }

    public static boolean addObject(Object obj) {
        return addObject(obj, null);
    }

    public static boolean addRootClass(Class cls) {
        if (JatoNativeLoader.loadLibrary() && Process.is64Bit() && nativeAddRootClass(cls)) {
            return true;
        }
        return false;
    }

    public static boolean deleteFile(File file) {
        if (file == null) {
            return false;
        }
        boolean zDeleteFile = true;
        if (!file.exists()) {
            return true;
        }
        if (!file.isDirectory()) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            } catch (SecurityException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.gc.RefPath", "delfi", "java/lang/SecurityException", ProfileManager.VERSION);
                return false;
            }
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        for (File file2 : fileArrListFiles) {
            try {
                if (file2.isDirectory()) {
                    zDeleteFile &= deleteFile(file2);
                }
            } catch (SecurityException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.com.jat5.gc.RefPath", "delfi", "java/lang/SecurityException", ProfileManager.VERSION);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.com.jat5.gc.RefPath", "delfi", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2)) {
                zDeleteFile = false;
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            return zDeleteFile;
        } catch (SecurityException e4) {
            CatcherTrace.reportThrowable(e4, "c.b.com.jat5.gc.RefPath", "delfi", "java/lang/SecurityException", ProfileManager.VERSION);
            return zDeleteFile;
        }
    }

    public static String getString(ByteBuffer byteBuffer, byte[] bArr) {
        return new String(bArr, 0, fillStringBytes(byteBuffer, bArr), StandardCharsets.US_ASCII);
    }

    public static int fillStringBytes(ByteBuffer byteBuffer, byte[] bArr) {
        int i = byteBuffer.getInt();
        if (i > bArr.length) {
            byteBuffer.position((byteBuffer.position() + i) - bArr.length);
            byteBuffer.get(bArr, 0, bArr.length);
            return bArr.length;
        }
        byteBuffer.get(bArr, 0, i);
        return i;
    }

    public static long getFieldAddress(Class cls, String str) throws NoSuchFieldException {
        try {
            Field declaredField = cls.getDeclaredField(str);
            if (declaredField != null) {
                return C688802fj.LIZIZ().LJ(declaredField);
            }
            return -1L;
        } catch (NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.gc.RefPath", "getFieldAddress", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            return -1L;
        }
    }

    public static boolean addObject(Object obj, Object obj2) {
        if (obj instanceof View) {
            return addObject(ObjectType.view.getValue(), obj, obj2);
        }
        if (obj instanceof Activity) {
            return addObject(ObjectType.activity.getValue(), obj, obj2);
        }
        if (obj instanceof Fragment) {
            return addObject(ObjectType.fragment.getValue(), obj, obj2);
        }
        return addObject(ObjectType.other.getValue(), obj, obj2);
    }

    public static File getTmpFile(File file, String str) {
        int i = 0;
        do {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_");
            sb.append(i);
            sb.append(".tmp");
            File file2 = new File(file, StringBuilderCache.release(sb));
            if (!file2.exists()) {
                return file2;
            }
            i++;
        } while (i < 10);
        return null;
    }

    public static class ExtraInfo {
        public String className;
        public Object object;
        public int type;

        public ExtraInfo(int i, Object obj, String str) {
            this.type = i;
            this.object = obj;
            this.className = str;
        }
    }

    public static boolean addObject(int i, Object obj, Object obj2) {
        if (init() && obj != null) {
            ExtraInfo extraInfo = new ExtraInfo(i, obj2, obj.getClass().getName());
            int andIncrement = extraId.getAndIncrement();
            boolean zNativeAddObject = nativeAddObject(andIncrement, obj);
            if (zNativeAddObject) {
                extraMap.put(Integer.valueOf(andIncrement), extraInfo);
            }
            return zNativeAddObject;
        }
        return false;
    }

    public static int onRefPathDumped(Callback callback, File file, ConcurrentHashMap<Integer, ExtraInfo> concurrentHashMap) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileChannel channel = fileInputStream.getChannel();
                try {
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    map.order(ByteOrder.LITTLE_ENDIAN);
                    map.position(0);
                    if (map.getInt() != 3078051) {
                        channel.close();
                        fileInputStream.close();
                        return -6;
                    }
                    if (map.getInt() != map.limit()) {
                        channel.close();
                        fileInputStream.close();
                        return -6;
                    }
                    byte[] bArr = new byte[4096];
                    map.getLong();
                    int i = map.getInt();
                    int i2 = 0;
                    for (int i3 = 0; i3 < i; i3++) {
                        RefPathData refPathData = new RefPathData();
                        ExtraInfo extraInfoRemove = concurrentHashMap.remove(Integer.valueOf(map.getInt()));
                        if (extraInfoRemove != null) {
                            refPathData.type = extraInfoRemove.type;
                            refPathData.extraInfo = extraInfoRemove.object;
                        } else {
                            refPathData.type = -1;
                        }
                        refPathData.objectPtr = map.getInt();
                        refPathData.size = map.getInt();
                        String string = getString(map, bArr);
                        refPathData.className = string;
                        if (extraInfoRemove != null && refPathData.size != 0 && string.isEmpty()) {
                            refPathData.className = extraInfoRemove.className;
                        }
                        int i4 = map.getInt();
                        refPathData.pathCount = i4;
                        if (i4 == 0) {
                            i2++;
                        } else {
                            Stack stack = new Stack();
                            PathNode pathNode = new PathNode();
                            refPathData.path = pathNode;
                            stack.push(pathNode);
                            while (!stack.isEmpty()) {
                                PathNode pathNode2 = (PathNode) stack.pop();
                                pathNode2.type = map.getInt();
                                pathNode2.objectPtr = map.getInt();
                                pathNode2.name = getString(map, bArr);
                                int i5 = map.getInt();
                                ArrayList<PathNode> arrayList = new ArrayList<>(i5);
                                for (int i6 = 0; i6 < i5; i6++) {
                                    PathNode pathNode3 = new PathNode();
                                    arrayList.add(pathNode3);
                                    stack.push(pathNode3);
                                }
                                pathNode2.holders = arrayList;
                            }
                            callback.onRefPath(refPathData);
                        }
                    }
                    if (i2 == i) {
                        channel.close();
                        fileInputStream.close();
                        return -3;
                    }
                    channel.close();
                    fileInputStream.close();
                    return 1;
                } finally {
                }
            } finally {
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.gc.RefPath", "onRefPathDumped", "java/io/IOException", ProfileManager.VERSION);
            return -6;
        }
    }

    public static synchronized int dumpRefPath(Callback callback, int i, int i2, int i3, File file, int i4, int i5) {
        int iDumpRefPathInner;
        ConcurrentHashMap<Integer, ExtraInfo> concurrentHashMap = extraMap;
        iDumpRefPathInner = dumpRefPathInner(callback, i, i2, i3, file, i4, i5, concurrentHashMap);
        concurrentHashMap.clear();
        nativeClearObject();
        return iDumpRefPathInner;
    }

    public static int dumpRefPathInner(Callback callback, int i, int i2, int i3, File file, int i4, int i5, ConcurrentHashMap<Integer, ExtraInfo> concurrentHashMap) {
        File tmpFileDir = file;
        if (callback == null) {
            return -9;
        }
        if (!init()) {
            return -1;
        }
        if (tmpFileDir == null) {
            try {
                tmpFileDir = getTmpFileDir();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.gc.RefPath", "dumpRefPathInner", "java/lang/Exception", ProfileManager.VERSION);
                return -8;
            }
        }
        if (tmpFileDir.exists() && !tmpFileDir.isDirectory()) {
            deleteFile(tmpFileDir);
        }
        if (!tmpFileDir.exists()) {
            tmpFileDir.mkdirs();
        }
        long jMyPid = Process.myPid();
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ref_path_");
        sb.append(jMyPid);
        sb.append("_");
        sb.append(jCurrentTimeMillis);
        File tmpFile = getTmpFile(tmpFileDir, StringBuilderCache.release(sb));
        if (tmpFile == null) {
            return -10;
        }
        int iNativeDumpRefPath = nativeDumpRefPath(i, i2, i3, tmpFile.getAbsolutePath(), i4, i5);
        if (iNativeDumpRefPath != 0 && iNativeDumpRefPath != -1 && iNativeDumpRefPath != -4) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(tmpFile.getAbsolutePath());
            sb2.append(".res");
            File file2 = new File(StringBuilderCache.release(sb2));
            if (tmpFile.exists()) {
                if (tmpFile.renameTo(file2)) {
                    int iOnRefPathDumped = onRefPathDumped(callback, file2, concurrentHashMap);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(tmpFile.getAbsolutePath());
                    sb3.append(".del");
                    File file3 = new File(StringBuilderCache.release(sb3));
                    if (file3.exists()) {
                        deleteFile(file3);
                    }
                    file2.renameTo(file3);
                    deleteFile(file3);
                    if (file2.exists()) {
                        deleteFile(file2);
                    }
                    if (iOnRefPathDumped > 0) {
                        return 1;
                    }
                    if (iNativeDumpRefPath <= 0) {
                        return iNativeDumpRefPath;
                    }
                    return iOnRefPathDumped;
                }
                deleteFile(tmpFile);
            }
        }
        return iNativeDumpRefPath;
    }
}
