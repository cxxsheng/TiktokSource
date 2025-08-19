package com.bytedance.reparo.core;

import X.AbstractC2331411G7s;
import X.C0H7X;
import X.C1G78;
import X.C1G7F;
import X.C1G7H;
import X.C1G7Q;
import X.C1G80;
import X.C21750819xf;
import X.C2320401FlT;
import X.C2331381G7p;
import X.C2331391G7q;
import X.C638502Ui;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.reparo.core.WandTrick;
import com.bytedance.reparo.core.exception.PatchException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes47.dex */
public abstract class WandTrick {
    public static volatile WandTrick LJ;
    public static File LJFF;
    public volatile boolean LIZ;
    public boolean LIZIZ;
    public Context LIZJ;
    public int LIZLLL = Integer.MIN_VALUE;

    public static native Object allocObject(Class cls);

    public static native Object callMethodDirect(Class cls, Object obj, Object obj2, Object[] objArr, Object[] objArr2, String str, Class cls2);

    public static native Object createInstance(Class cls, Constructor constructor, Object[] objArr, Object[] objArr2);

    private native int deoptimizeNative(Object[] objArr, int[] iArr, boolean z, String[] strArr, String[] strArr2, long[] jArr);

    private native int initNative(boolean z, String str, boolean z2, String[] strArr);

    public static native void removeClassesFromClassLinker(String[] strArr, Object obj);

    public abstract AbstractC2331411G7s LIZ(Application application, boolean z, Map<Class, C1G80> map, List<String> list, List<String> list2, List<Object> list3, C1G7H c1g7h, C1G7F c1g7f);

    public native void changeClinitToPreverified(Class cls);

    public native void changeConstructorToPublic(Constructor constructor);

    public native void changeFieldToPublic(Field field);

    public native void changeMethodProtectedToPublic(Method method);

    public native void changeMethodToPreverified(Object obj);

    public native void clearPointerArrayMemory(long j, int i);

    public native Constructor getClinitMethod(Class cls);

    public native boolean isSoLoaded(String str);

    public native int redefineClassesNative(Class[] clsArr, byte[][] bArr, Object[] objArr, int[] iArr, Object[] objArr2, String[] strArr, String[] strArr2, long[] jArr);

    public native int replaceMethodNative(Object[] objArr, Object[] objArr2, int[] iArr, String[] strArr, String[] strArr2, long[] jArr);

    public static WandTrick LJ() {
        if (LJ == null) {
            synchronized (WandTrick.class) {
                if (LJ == null) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        LJ = new WandTrick() { // from class: X.1G7k
                            @Override // com.bytedance.reparo.core.WandTrick
                            public final AbstractC2331411G7s LIZ(final Application application, final boolean z, Map<Class, C1G80> map, final List<String> list, final List<String> list2, final List<Object> list3, final C1G7H c1g7h, final C1G7F c1g7f) throws IllegalAccessException, NoSuchFieldException, IOException, SecurityException, IllegalArgumentException {
                                String str;
                                c1g7h.LIZIZ("read_patch_dex");
                                final HashMap map2 = (HashMap) map;
                                final byte[][] bArr = new byte[map2.size()][];
                                int size = map2.size();
                                final Class[] clsArr = new Class[size];
                                int i = 0;
                                for (Class cls : map2.keySet()) {
                                    FileInputStream fileInputStream = null;
                                    try {
                                        C1G80 c1g80 = (C1G80) map2.get(cls);
                                        if (c1g80 != null) {
                                            str = c1g80.LIZ;
                                        } else {
                                            str = null;
                                        }
                                        if (!TextUtils.isEmpty(str)) {
                                            FileInputStream fileInputStream2 = new FileInputStream(str);
                                            try {
                                                byte[] bArr2 = new byte[fileInputStream2.available()];
                                                fileInputStream2.read(bArr2);
                                                bArr[i] = bArr2;
                                                clsArr[i] = cls;
                                                i++;
                                                fileInputStream = fileInputStream2;
                                            } catch (Throwable th) {
                                                th = th;
                                                fileInputStream = fileInputStream2;
                                                try {
                                                    CatcherTrace.reportThrowable(th, "c.b.reparo.co.ClassWand", "applyPatch", "java/lang/Throwable", ProfileManager.VERSION);
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append("Failed to read dex: ");
                                                    sb.append(cls.getName());
                                                    throw new Exception(StringBuilderCache.release(sb), th);
                                                } catch (Throwable th2) {
                                                    if (fileInputStream != null) {
                                                        try {
                                                            fileInputStream.close();
                                                            throw th2;
                                                        } catch (IOException e) {
                                                            CatcherTrace.reportThrowable(e, "c.b.reparo.co.PatchUtils", "closeSafely", "java/io/IOException", ProfileManager.VERSION);
                                                            C2331391G7q.LIZJ("closeSafely", e);
                                                            throw th2;
                                                        }
                                                    }
                                                    throw th2;
                                                }
                                            }
                                        }
                                        if (fileInputStream != null) {
                                            try {
                                                fileInputStream.close();
                                            } catch (IOException e2) {
                                                CatcherTrace.reportThrowable(e2, "c.b.reparo.co.PatchUtils", "closeSafely", "java/io/IOException", ProfileManager.VERSION);
                                                C2331391G7q.LIZJ("closeSafely", e2);
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                }
                                final ArrayList arrayList = new ArrayList();
                                for (int i2 = 0; i2 < size; i2++) {
                                    Class<?> cls2 = clsArr[i2];
                                    Constructor clinitMethod = getClinitMethod(cls2);
                                    if (clinitMethod != null) {
                                        arrayList.add(clinitMethod);
                                    }
                                    arrayList.addAll(WandTrick.LIZJ(cls2));
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Constructor<?> constructor : cls2.getDeclaredConstructors()) {
                                        if (constructor.getDeclaringClass() == cls2) {
                                            arrayList2.add(constructor);
                                        }
                                    }
                                    arrayList.addAll(arrayList2);
                                }
                                final ArrayList arrayList3 = new ArrayList();
                                if (Build.VERSION.SDK_INT < 28) {
                                    Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("java.lang.reflect.Executable").getDeclaredField("accessFlags");
                                    declaredField.setAccessible(true);
                                    Iterator it = arrayList.iterator();
                                    while (it.hasNext()) {
                                        Object next = it.next();
                                        int i3 = declaredField.getInt(next);
                                        if (Build.VERSION.SDK_INT == 26) {
                                            if ((i3 & 1024) != 0 || (i3 & 8388608) != 0) {
                                                arrayList3.add(next);
                                            }
                                        } else if ((i3 & 1024) != 0 || (i3 & ViewCompat.MEASURED_STATE_TOO_SMALL) != 0) {
                                            arrayList3.add(next);
                                        }
                                    }
                                }
                                c1g7h.LIZ("read_patch_dex");
                                return new AbstractC2331411G7s(c1g7f, list3, application, z, map2, list, list2, c1g7h, clsArr, bArr, arrayList, arrayList3) { // from class: X.1G7m
                                    public final C2331281G7f LIZJ;
                                    public final /* synthetic */ List LIZLLL;
                                    public final /* synthetic */ Map LJ;
                                    public final /* synthetic */ List LJFF;
                                    public final /* synthetic */ List LJI;
                                    public final /* synthetic */ C1G7H LJII;
                                    public final /* synthetic */ Class[] LJIIIIZZ;
                                    public final /* synthetic */ byte[][] LJIIIZ;
                                    public final /* synthetic */ ArrayList LJIIJ;
                                    public final /* synthetic */ ArrayList LJIIJJI;

                                    @Override // X.AbstractC2331411G7s
                                    public final boolean LIZIZ(int i4) {
                                        return i4 == 0;
                                    }

                                    @Override // X.AbstractC2331411G7s
                                    public final int LIZ() throws Exception {
                                        Object objValueOf;
                                        ArrayList arrayList4 = new ArrayList();
                                        arrayList4.addAll(this.LIZLLL);
                                        int iLIZIZ = LIZIZ(this.LJ, this.LJFF, this.LJI, arrayList4, this.LJII);
                                        if (iLIZIZ != 0) {
                                            C2331281G7f c2331281G7f = this.LIZJ;
                                            if (!C2331281G7f.LJI) {
                                                c2331281G7f.getClass();
                                                return iLIZIZ;
                                            }
                                            c2331281G7f.LIZ();
                                            return iLIZIZ;
                                        }
                                        this.LJII.LIZIZ("redefineClassesNative");
                                        String[] strArr = new String[10];
                                        C2331331G7k c2331331G7k = this.LJIIL;
                                        Class[] clsArr2 = this.LJIIIIZZ;
                                        byte[][] bArr3 = this.LJIIIZ;
                                        Object[] array = this.LJIIJ.toArray();
                                        C2331331G7k c2331331G7k2 = this.LJIIL;
                                        Object[] array2 = this.LJIIJ.toArray();
                                        c2331331G7k2.getClass();
                                        int[] iArrLJFF = WandTrick.LJFF(array2);
                                        Object[] array3 = this.LJIIJJI.toArray();
                                        String[] strArr2 = new String[100];
                                        this.LJII.LJ.add(strArr2);
                                        long[] jArr = new long[100];
                                        this.LJII.LJFF.add(jArr);
                                        int iRedefineClassesNative = c2331331G7k.redefineClassesNative(clsArr2, bArr3, array, iArrLJFF, array3, strArr, strArr2, jArr);
                                        this.LJII.LIZ("redefineClassesNative");
                                        C2331381G7p.LIZLLL("redefine", strArr);
                                        if (iRedefineClassesNative == -9) {
                                            C2331281G7f c2331281G7f2 = this.LIZJ;
                                            if (!C2331281G7f.LJI) {
                                                c2331281G7f2.getClass();
                                                return iRedefineClassesNative;
                                            }
                                            c2331281G7f2.LIZ();
                                            return iRedefineClassesNative;
                                        }
                                        if (iRedefineClassesNative == 0) {
                                            C2331281G7f c2331281G7f3 = this.LIZJ;
                                            if (C2331281G7f.LJI) {
                                                if (c2331281G7f3.LJFF.LIZJ.LJIIJJI && c2331281G7f3.LIZJ() < c2331281G7f3.LIZIZ) {
                                                    c2331281G7f3.LIZIZ();
                                                }
                                                return 0;
                                            }
                                            c2331281G7f3.getClass();
                                            return 0;
                                        }
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("Failure in redefinition, ret: ");
                                        if (iRedefineClassesNative > 0) {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("+");
                                            sb3.append(iRedefineClassesNative);
                                            objValueOf = StringBuilderCache.release(sb3);
                                        } else {
                                            objValueOf = Integer.valueOf(iRedefineClassesNative);
                                        }
                                        sb2.append(objValueOf);
                                        throw new Exception(StringBuilderCache.release(sb2));
                                    }

                                    {
                                        this.LIZLLL = list3;
                                        this.LJ = map2;
                                        this.LJFF = list;
                                        this.LJI = list2;
                                        this.LJII = c1g7h;
                                        this.LJIIIIZZ = clsArr;
                                        this.LJIIIZ = bArr;
                                        this.LJIIJ = arrayList;
                                        this.LJIIJJI = arrayList3;
                                        this.LIZJ = new C2331281G7f(c1g7f, C0H7X.LIZ(this.LJIIL.LIZJ));
                                    }
                                };
                            }
                        };
                    } else {
                        LJ = new WandTrick() { // from class: X.1G7j
                            public final ArrayList<ClassLoader> LJI = new ArrayList<>();

                            /* JADX WARN: Code restructure failed: missing block: B:244:0x06c3, code lost:
                            
                                r11.add(r3);
                                r10.add(r1);
                                r6 = r6 + 1;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:256:0x06f3, code lost:
                            
                                if (r2 == null) goto L342;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:257:0x06f5, code lost:
                            
                                r11.add(r6);
                                com.bytedance.reparo.core.PatchConstructorHelper.collectConstructorClass(r6);
                                r10.add(r2);
                                r7 = r7 + 1;
                             */
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:22:0x0082  */
                            /* JADX WARN: Removed duplicated region for block: B:29:0x00c6  */
                            /* JADX WARN: Removed duplicated region for block: B:32:0x00d0  */
                            /* JADX WARN: Removed duplicated region for block: B:59:0x01c1 A[PHI: r1
                              0x01c1: PHI (r1v1 int) = (r1v0 int), (r1v69 int) binds: [B:31:0x00ce, B:285:0x01c1] A[DONT_GENERATE, DONT_INLINE]] */
                            /* JADX WARN: Removed duplicated region for block: B:62:0x01d7 A[LOOP:29: B:60:0x01d1->B:62:0x01d7, LOOP_END] */
                            /* JADX WARN: Removed duplicated region for block: B:71:0x022d  */
                            /* JADX WARN: Removed duplicated region for block: B:74:0x0238  */
                            @Override // com.bytedance.reparo.core.WandTrick
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final X.AbstractC2331411G7s LIZ(final android.app.Application r20, final boolean r21, java.util.Map<java.lang.Class, X.C1G80> r22, final java.util.List<java.lang.String> r23, final java.util.List<java.lang.String> r24, final java.util.List<java.lang.Object> r25, final X.C1G7H r26, final X.C1G7F r27) throws java.lang.Exception {
                                /*
                                    Method dump skipped, instructions count: 1930
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C2331321G7j.LIZ(android.app.Application, boolean, java.util.Map, java.util.List, java.util.List, java.util.List, X.1G7H, X.1G7F):X.1G7s");
                            }
                        };
                    }
                }
            }
        }
        return LJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WandTrick() {
        /*
            r8 = this;
            r8.<init>()
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r8.LIZLLL = r0
            java.io.File r0 = com.bytedance.reparo.core.WandTrick.LJFF
            r5 = 1
            r7 = 0
            if (r0 == 0) goto L37
            java.lang.String[] r6 = X.C2320401FlT.LIZ
            int r4 = r6.length
            r3 = 0
        L11:
            if (r7 >= r4) goto L35
            r2 = r6[r7]
            java.io.File r1 = new java.io.File
            java.io.File r0 = com.bytedance.reparo.core.WandTrick.LJFF
            r1.<init>(r0, r2)
            boolean r0 = r1.exists()
            if (r0 == 0) goto L32
            java.lang.String r0 = r1.getAbsolutePath()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(r0)
            java.lang.String r0 = "libreparo.so"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L32
            r3 = 1
        L32:
            int r7 = r7 + 1
            goto L11
        L35:
            if (r3 != 0) goto L3c
        L37:
            java.lang.String r0 = "reparo"
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(r0)
        L3c:
            java.lang.String r0 = "jato"
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(r0)     // Catch: java.lang.Throwable -> L42
            goto L5e
        L42:
            r0 = move-exception
            java.lang.String r4 = "c.b.reparo.co.WandTrick"
            java.lang.String r3 = "<i"
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r1 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r3, r2, r1)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            java.lang.String r0 = "jatolite"
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(r0)     // Catch: java.lang.Throwable -> L57
            goto L5e
        L57:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r3, r2, r1)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L5e:
            r8.LIZ = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.reparo.core.WandTrick.<init>():void");
    }

    public static WandTrick LIZLLL() {
        LJ();
        if (LJ.LIZLLL == Integer.MIN_VALUE) {
            synchronized (LJ) {
                if (LJ.LIZLLL == Integer.MIN_VALUE) {
                    LJ.LJI(C1G78.LIZIZ().LJ);
                }
            }
        }
        if (LJ.LIZLLL == 0) {
            return LJ;
        }
        int i = LJ.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Failed to initialize wand trick, load skipped, initialize ret = ");
        sb.append(i);
        throw new PatchException(StringBuilderCache.release(sb), i);
    }

    public class DummyInnerClass {
        private void first() {
        }

        private void second() {
        }

        public DummyInnerClass() {
        }
    }

    public static ArrayList LIZJ(Class cls) {
        ArrayList arrayList = new ArrayList();
        for (Method method : C638502Ui.LJFF(cls).LIZIZ) {
            if (method.getDeclaringClass() == cls) {
                arrayList.add(method);
            }
        }
        return arrayList;
    }

    public static boolean LJII(String str) {
        for (String str2 : C2320401FlT.LIZ) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static int[] LJFF(Object[] objArr) {
        int length = objArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            if (obj instanceof Method) {
                iArr[i] = ((Method) obj).getModifiers();
            } else if (obj instanceof Constructor) {
                iArr[i] = ((Constructor) obj).getModifiers();
            } else {
                iArr[i] = 0;
            }
        }
        return iArr;
    }

    public final void LJI(C1G7Q c1g7q) {
        C21750819xf c21750819xf;
        synchronized (this) {
            try {
                if (this.LIZLLL != Integer.MIN_VALUE) {
                    return;
                }
                c21750819xf = new C21750819xf(c1g7q.LIZIZ(), C0H7X.LIZ(this.LIZJ));
                try {
                    if (C21750819xf.LJ) {
                        c21750819xf.LIZ();
                    }
                    this.LIZIZ = true;
                    Application application = c1g7q.LIZ;
                    this.LIZJ = application;
                    if (c1g7q.LJFF == null) {
                        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(C0H7X.LIZ(application));
                        sb.append("_init.info");
                        c1g7q.LJFF = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, StringBuilderCache.release(sb));
                    }
                    String absolutePath = c1g7q.LJFF.getAbsolutePath();
                    int i = 0;
                    if ((this.LIZJ.getApplicationInfo().flags & 2) != 0 && !c1g7q.LJI) {
                        C2331391G7q.LIZIZ("Hotfix disabled under debuggable mode.");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.LIZJ, "Hotfix disabled under debuggable mode.", 0));
                        this.LIZLLL = -1;
                        c21750819xf.LIZIZ();
                        return;
                    }
                    if (this.LIZ) {
                        String[] strArr = new String[10];
                        this.LIZLLL = initNative(this.LIZIZ, absolutePath, c1g7q.LJII, strArr);
                        do {
                            String str = strArr[i];
                            if (str == null) {
                                break;
                            }
                            C2331381G7p.LIZ.LIZIZ(str);
                            i++;
                        } while (i < 10);
                    } else {
                        this.LIZLLL = -2;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("initialize wand trick complete, ret = ");
                    sb2.append(this.LIZLLL);
                    C2331381G7p.LIZJ("WandTrick", StringBuilderCache.release(sb2));
                    if (this.LIZLLL != -13) {
                        c21750819xf.LIZIZ();
                    }
                } catch (Throwable th) {
                    th = th;
                    if (this.LIZLLL != -13 && c21750819xf != null) {
                        c21750819xf.LIZIZ();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                c21750819xf = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZIZ(java.util.Map r22, java.util.List r23, java.util.List r24, java.util.List r25, X.C1G7H r26) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.reparo.core.WandTrick.LIZIZ(java.util.Map, java.util.List, java.util.List, java.util.List, X.1G7H):int");
    }
}
