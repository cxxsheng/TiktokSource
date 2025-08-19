package com.facebook.soloader;

import android.content.Context;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes41.dex */
public final class NativeDeps {
    public static final int LIB_PREFIX_LEN = 3;
    public static final int LIB_SUFFIX_LEN = 3;
    public static byte[] sEncodedDeps;
    public static volatile boolean sInitialized;
    public static Map<Integer, List<Integer>> sPrecomputedDeps;
    public static List<Integer> sPrecomputedLibs;
    public static volatile boolean sUseDepsFileAsync;
    public static final int LIB_PREFIX_SUFFIX_LEN = 6;
    public static final ReentrantReadWriteLock sWaitForDepsFileLock = new ReentrantReadWriteLock();

    public static void verifyUninitialized() {
        if (!sInitialized) {
            return;
        }
        synchronized (NativeDeps.class) {
            if (sInitialized) {
                throw new IllegalStateException("Trying to initialize NativeDeps but it was already initialized");
            }
        }
    }

    public static int hashLib(String str) {
        int iCodePointAt = 5381;
        for (int i = LIB_PREFIX_LEN; i < str.length() - LIB_SUFFIX_LEN; i++) {
            iCodePointAt = str.codePointAt(i) + (iCodePointAt << 5) + iCodePointAt;
        }
        return iCodePointAt;
    }

    public static String[] tryGetDepsFromPrecomputedDeps(String str) {
        int offsetForLib;
        if (!sInitialized || str.length() <= LIB_PREFIX_SUFFIX_LEN || (offsetForLib = getOffsetForLib(str)) == -1) {
            return null;
        }
        return getDepsForLibAtOffset(offsetForLib, str.length());
    }

    public static String[] awaitGetDepsFromPrecomputedDeps(String str) {
        if (sInitialized) {
            return tryGetDepsFromPrecomputedDeps(str);
        }
        if (sUseDepsFileAsync) {
            ReentrantReadWriteLock reentrantReadWriteLock = sWaitForDepsFileLock;
            reentrantReadWriteLock.readLock().lock();
            try {
                String[] strArrTryGetDepsFromPrecomputedDeps = tryGetDepsFromPrecomputedDeps(str);
                reentrantReadWriteLock.readLock().unlock();
                return strArrTryGetDepsFromPrecomputedDeps;
            } catch (Throwable th) {
                sWaitForDepsFileLock.readLock().unlock();
                throw th;
            }
        }
        return null;
    }

    public static int getOffsetForLib(String str) {
        List<Integer> list = sPrecomputedDeps.get(Integer.valueOf(hashLib(str)));
        if (list == null) {
            return -1;
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (libIsAtOffset(str, iIntValue)) {
                return iIntValue;
            }
        }
        return -1;
    }

    public static String getLibString(int i) {
        if (i >= sPrecomputedLibs.size()) {
            return null;
        }
        int iIntValue = sPrecomputedLibs.get(i).intValue();
        int i2 = iIntValue;
        while (true) {
            byte[] bArr = sEncodedDeps;
            if (i2 >= bArr.length || bArr[i2] <= 32) {
                break;
            }
            i2++;
        }
        int i3 = (i2 - iIntValue) + LIB_PREFIX_SUFFIX_LEN;
        char[] cArr = new char[i3];
        cArr[0] = 'l';
        cArr[1] = 'i';
        cArr[2] = 'b';
        for (int i4 = 0; i4 < i3 - LIB_PREFIX_SUFFIX_LEN; i4++) {
            cArr[LIB_PREFIX_LEN + i4] = (char) sEncodedDeps[iIntValue + i4];
        }
        cArr[i3 - 3] = '.';
        cArr[i3 - 2] = 's';
        cArr[i3 - 1] = 'o';
        return new String(cArr);
    }

    public static String[] getDependencies(String str, ElfByteChannel elfByteChannel) {
        String[] strArrAwaitGetDepsFromPrecomputedDeps = awaitGetDepsFromPrecomputedDeps(str);
        if (strArrAwaitGetDepsFromPrecomputedDeps != null) {
            return strArrAwaitGetDepsFromPrecomputedDeps;
        }
        return MinElf.extract_DT_NEEDED(elfByteChannel);
    }

    public static int findNextLine(byte[] bArr, int i) {
        while (i < bArr.length && bArr[i] != 10) {
            i++;
        }
        if (i < bArr.length) {
            return i + 1;
        }
        return i;
    }

    public static String[] getDependencies(String str, File file) {
        String[] strArrAwaitGetDepsFromPrecomputedDeps = awaitGetDepsFromPrecomputedDeps(str);
        if (strArrAwaitGetDepsFromPrecomputedDeps != null) {
            return strArrAwaitGetDepsFromPrecomputedDeps;
        }
        return MinElf.extract_DT_NEEDED(file);
    }

    public static boolean useDepsFileFromApkSync(Context context, boolean z) {
        boolean zInitDeps;
        try {
            zInitDeps = initDeps(context, z);
        } catch (IOException unused) {
            zInitDeps = false;
        }
        if (!zInitDeps) {
            if (z) {
                try {
                    NativeDepsUnpacker.ensureNativeDepsAvailable(context);
                    return initDeps(context, z);
                } catch (IOException unused2) {
                    return zInitDeps;
                }
            }
            return zInitDeps;
        }
        return zInitDeps;
    }

    public static void indexDepsBytes(byte[] bArr, int i) {
        byte b;
        boolean z = true;
        while (true) {
            int i2 = 5381;
            int i3 = i;
            while (true) {
                try {
                    b = bArr[i3];
                    if (b <= 32) {
                        break;
                    }
                    i2 = (i2 << 5) + i2 + b;
                    i3++;
                } catch (IndexOutOfBoundsException unused) {
                    if (z && i != bArr.length) {
                        indexLib(i2, i);
                        return;
                    }
                    return;
                }
            }
            indexLib(i2, i);
            if (b != 32) {
                z = true;
            } else {
                z = false;
            }
            while (true) {
                i = i3 + 1;
                if (z) {
                    break;
                }
                while (bArr[i] != 10) {
                    try {
                        i++;
                    } catch (IndexOutOfBoundsException unused2) {
                        return;
                    }
                }
                z = true;
                i3 = i;
            }
        }
    }

    public static void indexLib(int i, int i2) {
        sPrecomputedLibs.add(Integer.valueOf(i2));
        List<Integer> arrayList = sPrecomputedDeps.get(Integer.valueOf(i));
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            sPrecomputedDeps.put(Integer.valueOf(i), arrayList);
        }
        arrayList.add(Integer.valueOf(i2));
    }

    public static boolean initDeps(Context context, boolean z) throws IOException {
        byte[] nativeDepsFromApk;
        byte[] bArrMakeApkDepBlock;
        verifyUninitialized();
        if (z) {
            bArrMakeApkDepBlock = SysUtil.makeApkDepBlock(new File(context.getApplicationInfo().sourceDir), context);
            nativeDepsFromApk = NativeDepsUnpacker.readNativeDepsFromDisk(context);
        } else {
            nativeDepsFromApk = NativeDepsUnpacker.readNativeDepsFromApk(context);
            bArrMakeApkDepBlock = null;
        }
        return processDepsBytes(bArrMakeApkDepBlock, nativeDepsFromApk);
    }

    public static boolean libIsAtOffset(String str, int i) {
        int i2;
        int i3 = LIB_PREFIX_LEN;
        while (true) {
            int length = str.length();
            i2 = LIB_SUFFIX_LEN;
            if (i3 >= length - i2 || i >= sEncodedDeps.length || (str.codePointAt(i3) & 255) != sEncodedDeps[i]) {
                break;
            }
            i3++;
            i++;
        }
        if (i3 == str.length() - i2) {
            return true;
        }
        return false;
    }

    public static int verifyBytesAndGetOffset(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length == 0 || bArr2.length < bArr.length + 4) {
            return -1;
        }
        if (bArr2.length != bArr.length + 4 + ByteBuffer.wrap(bArr2, bArr.length, 4).getInt()) {
            return -1;
        }
        for (int i = 0; i < bArr.length; i++) {
            if (bArr[i] != bArr2[i]) {
                return -1;
            }
        }
        return bArr.length + 4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        if (r5 == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003e, code lost:
    
        r0 = getLibString(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0042, code lost:
    
        if (r0 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0045, code lost:
    
        r4.add(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004c, code lost:
    
        if (r4.size() != 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004e, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005b, code lost:
    
        return (java.lang.String[]) r4.toArray(new java.lang.String[r4.size()]);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String[] getDepsForLibAtOffset(int r6, int r7) {
        /*
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r6 = r6 + r7
            int r0 = com.facebook.soloader.NativeDeps.LIB_PREFIX_SUFFIX_LEN
            int r6 = r6 - r0
            r1 = 0
            r5 = 0
        Lb:
            byte[] r2 = com.facebook.soloader.NativeDeps.sEncodedDeps
            int r0 = r2.length
            r3 = 0
            if (r6 >= r0) goto L3c
            r2 = r2[r6]
            r0 = 10
            if (r2 == r0) goto L3c
            r0 = 32
            if (r2 != r0) goto L2a
            if (r5 == 0) goto L38
            java.lang.String r0 = getLibString(r1)
            if (r0 != 0) goto L24
            return r3
        L24:
            r4.add(r0)
            r1 = 0
            r5 = 0
            goto L38
        L2a:
            r0 = 48
            if (r2 < r0) goto L3b
            r0 = 57
            if (r2 > r0) goto L3b
            int r1 = r1 * 10
            int r0 = r2 + (-48)
            int r1 = r1 + r0
            r5 = 1
        L38:
            int r6 = r6 + 1
            goto Lb
        L3b:
            return r3
        L3c:
            if (r5 == 0) goto L48
            java.lang.String r0 = getLibString(r1)
            if (r0 != 0) goto L45
            return r3
        L45:
            r4.add(r0)
        L48:
            int r0 = r4.size()
            if (r0 != 0) goto L4f
            return r3
        L4f:
            int r0 = r4.size()
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.Object[] r0 = r4.toArray(r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.NativeDeps.getDepsForLibAtOffset(int, int):java.lang.String[]");
    }

    public static boolean processDepsBytes(byte[] bArr, byte[] bArr2) {
        int iVerifyBytesAndGetOffset;
        int libCount;
        if (bArr != null) {
            iVerifyBytesAndGetOffset = verifyBytesAndGetOffset(bArr, bArr2);
            if (iVerifyBytesAndGetOffset == -1) {
                return false;
            }
        } else {
            iVerifyBytesAndGetOffset = 0;
        }
        int iFindNextLine = findNextLine(bArr2, iVerifyBytesAndGetOffset);
        if (iFindNextLine >= bArr2.length || (libCount = parseLibCount(bArr2, iVerifyBytesAndGetOffset, (iFindNextLine - iVerifyBytesAndGetOffset) - 1)) <= 0) {
            return false;
        }
        sPrecomputedDeps = new HashMap(((int) (libCount / 1.0f)) + 1, 1.0f);
        sPrecomputedLibs = new ArrayList(libCount);
        indexDepsBytes(bArr2, iFindNextLine);
        if (sPrecomputedLibs.size() != libCount) {
            return false;
        }
        sEncodedDeps = bArr2;
        sInitialized = true;
        return true;
    }

    public static int parseLibCount(byte[] bArr, int i, int i2) {
        try {
            return Integer.parseInt(new String(bArr, i, i2));
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public static boolean useDepsFile(final Context context, boolean z, final boolean z2) {
        if (!z) {
            return useDepsFileFromApkSync(context, z2);
        }
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: com.facebook.soloader.NativeDeps.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ReentrantReadWriteLock reentrantReadWriteLock = NativeDeps.sWaitForDepsFileLock;
                reentrantReadWriteLock.writeLock().lock();
                NativeDeps.sUseDepsFileAsync = true;
                try {
                    NativeDeps.useDepsFileFromApkSync(context, z2);
                    reentrantReadWriteLock.getReadLockCount();
                    reentrantReadWriteLock.writeLock().unlock();
                    NativeDeps.sUseDepsFileAsync = false;
                } catch (Throwable th) {
                    ReentrantReadWriteLock reentrantReadWriteLock2 = NativeDeps.sWaitForDepsFileLock;
                    reentrantReadWriteLock2.getReadLockCount();
                    reentrantReadWriteLock2.writeLock().unlock();
                    NativeDeps.sUseDepsFileAsync = false;
                    throw th;
                }
            }
        }, "soloader-nativedeps-init"));
        return true;
    }
}
