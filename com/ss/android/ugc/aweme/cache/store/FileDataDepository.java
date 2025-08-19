package com.ss.android.ugc.aweme.cache.store;

import O.O;
import X.C1241140iIH;
import X.C1GEM;
import X.InterfaceC1241110iIE;
import X.InterfaceC1241130iIG;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS500S0200000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes21.dex */
public final class FileDataDepository implements C1GEM {
    public final String LIZ;
    public final boolean LIZIZ;
    public final InterfaceC1241110iIE LIZJ;
    public final InterfaceC1241130iIG LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final int LJI;
    public final Lazy LJII;

    public final synchronized List<String> LJFF() {
        String[] stringArray;
        stringArray = ((Keva) this.LJII.getValue()).getStringArray("id_list", new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return ArraysKt___ArraysKt.toMutableList(stringArray);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    @Override // X.C1GEM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized java.util.List<java.lang.String> LIZLLL() {
        /*
            r9 = this;
            monitor-enter(r9)
            r0 = 0
            java.lang.String r7 = r9.LJ(r0)     // Catch: java.lang.Throwable -> L65
            if (r7 != 0) goto Le
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Throwable -> L65
            monitor-exit(r9)
            return r0
        Le:
            java.util.List r0 = r9.LJFF()     // Catch: java.lang.Throwable -> L65
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L65
            r6.<init>()     // Catch: java.lang.Throwable -> L65
            java.util.Iterator r8 = r0.iterator()     // Catch: java.lang.Throwable -> L65
        L1b:
            boolean r0 = r8.hasNext()     // Catch: java.lang.Throwable -> L65
            if (r0 == 0) goto L63
            java.lang.Object r5 = r8.next()     // Catch: java.lang.Throwable -> L65
            r4 = r5
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L65
            X.0iIG r0 = r9.LIZLLL     // Catch: java.lang.Throwable -> L65
            r3 = 1
            if (r0 == 0) goto L35
            boolean r0 = r0.LIZ(r4)     // Catch: java.lang.Throwable -> L65
            if (r0 != 0) goto L35
            r0 = 1
            goto L36
        L35:
            r0 = 0
        L36:
            if (r0 != 0) goto L5c
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L65
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L65
            r1.append(r7)     // Catch: java.lang.Throwable -> L65
            java.lang.String r0 = java.io.File.separator     // Catch: java.lang.Throwable -> L65
            r1.append(r0)     // Catch: java.lang.Throwable -> L65
            r1.append(r4)     // Catch: java.lang.Throwable -> L65
            java.lang.String r0 = ".pb"
            r1.append(r0)     // Catch: java.lang.Throwable -> L65
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L65
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L65
            boolean r0 = r2.exists()     // Catch: java.lang.Throwable -> L65
            if (r0 == 0) goto L5c
            goto L5d
        L5c:
            r3 = 0
        L5d:
            if (r3 == 0) goto L1b
            r6.add(r5)     // Catch: java.lang.Throwable -> L65
            goto L1b
        L63:
            monitor-exit(r9)
            return r6
        L65:
            r0 = move-exception
            monitor-exit(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.cache.store.FileDataDepository.LIZLLL():java.util.List");
    }

    @Override // X.C1GEM
    public final synchronized void LIZJ(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        for (Aweme aweme : list) {
            LJI(aweme);
            String aid = aweme.getAid();
            Intrinsics.checkNotNull(aid);
            LJII(aid, true);
            InterfaceC1241110iIE interfaceC1241110iIE = this.LIZJ;
            if (interfaceC1241110iIE != null) {
                interfaceC1241110iIE.LIZJ(aweme);
            }
        }
    }

    @Override // X.C1GEM
    public final synchronized void LIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        LJII(id, false);
        if (this.LJFF) {
            String strLJ = LJ(false);
            if (strLJ == null) {
                return;
            }
            new StringBuilder();
            File file = new File(O.C(strLJ, File.separator, id, ".pb"));
            try {
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ca.sto.FileDataDepository", "cled", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // X.C1GEM
    public final synchronized void LIZIZ(Set<String> keepSet) {
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(keepSet, "keepSet");
        try {
            List<String> listLJFF = LJFF();
            CollectionsKt__MutableCollectionsKt.removeAll((List) listLJFF, (Function1) new ALambdaS500S0200000_27((Set) keepSet, (Set<String>) this, (FileDataDepository) 15));
            ((Keva) this.LJII.getValue()).storeStringArray("id_list", (String[]) listLJFF.toArray(new String[0]));
            String strLJ = LJ(false);
            if (strLJ != null) {
                File file = new File(strLJ);
                if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
                    for (File file2 : fileArrListFiles) {
                        String name = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (!keepSet.contains(StringsKt__StringsJVMKt.replace$default(name, ".pb", "", false, 4, (Object) null))) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ca.sto.FileDataDepository", "cleal", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJ(boolean r7) {
        /*
            r6 = this;
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(r0)
            java.lang.String r3 = r0.getAbsolutePath()
            r5 = 0
            if (r3 != 0) goto L12
            return r5
        L12:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = java.io.File.separator
            java.lang.String r1 = r6.LIZ
            java.lang.String r0 = "items"
            java.lang.String r2 = O.O.C(r3, r2, r1, r2, r0)
            java.io.File r1 = new java.io.File
            r1.<init>(r2)
            boolean r0 = r1.exists()     // Catch: java.lang.Throwable -> L3a
            if (r0 != 0) goto L34
            if (r7 == 0) goto L38
            boolean r0 = r1.mkdirs()     // Catch: java.lang.Throwable -> L3a
            if (r0 == 0) goto L38
        L34:
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L3a
            goto L4d
        L38:
            r2 = r5
            goto L34
        L3a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ca.sto.FileDataDepository"
            java.lang.String r0 = "gcaitdirpat"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r2)
        L4d:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 != 0) goto L54
            r5 = r2
        L54:
            java.lang.String r5 = (java.lang.String) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.cache.store.FileDataDepository.LJ(boolean):java.lang.String");
    }

    @Override // X.C1GEM
    public final synchronized Aweme loadData(String id) {
        FileInputStream fileInputStream;
        Intrinsics.checkNotNullParameter(id, "id");
        if (this.LIZIZ) {
            LJII(id, false);
        }
        String strLJ = LJ(false);
        if (strLJ == null) {
            return null;
        }
        new StringBuilder();
        File file = new File(O.C(strLJ, File.separator, id, ".pb"));
        if (file.exists()) {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    Aweme awemeDecode = Aweme.ADAPTER.decode(fileInputStream);
                    if (awemeDecode != null) {
                        return awemeDecode;
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ca.sto.FileDataDepository", "lod", "java/lang/Throwable", ProfileManager.VERSION);
                        FileUtils.LIZIZ(fileInputStream);
                        return null;
                    } finally {
                        FileUtils.LIZIZ(fileInputStream);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
            }
            FileUtils.LIZIZ(fileInputStream);
        }
        return null;
    }

    public final synchronized void LJI(Aweme aweme) {
        FileOutputStream fileOutputStream;
        String strLJ = LJ(true);
        if (strLJ == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJ);
        sb.append(File.separator);
        String aid = aweme.getAid();
        Intrinsics.checkNotNull(aid);
        sb.append(aid);
        sb.append(".temp");
        File file = new File(StringBuilderCache.release(sb));
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ca.sto.FileDataDepository", "cfi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (Throwable th) {
            th = th;
        }
        try {
            Aweme.ADAPTER.encode((OutputStream) fileOutputStream, (FileOutputStream) aweme);
            String absolutePath = file.getAbsolutePath();
            StringBuilder sb2 = StringBuilderCache.get();
            Intrinsics.checkNotNull(absolutePath);
            String strSubstring = absolutePath.substring(0, absolutePath.length() - 4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb2.append(strSubstring);
            sb2.append("pb");
            FileHelper.LJIL(absolutePath, StringBuilderCache.release(sb2));
            FileUtils.LIZIZ(fileOutputStream);
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ca.sto.FileDataDepository", "storeData", "java/lang/Throwable", ProfileManager.VERSION);
            } finally {
                FileUtils.LIZIZ(fileOutputStream2);
            }
        }
    }

    public final synchronized void LJII(String str, boolean z) {
        List<String> listLJFF = LJFF();
        if (z) {
            if (listLJFF.contains(str)) {
                return;
            }
            listLJFF.add(str);
            if (listLJFF.size() > this.LJI) {
                listLJFF.remove(0);
            }
        } else {
            if (!listLJFF.remove(str)) {
                return;
            }
            InterfaceC1241110iIE interfaceC1241110iIE = this.LIZJ;
            if (interfaceC1241110iIE != null) {
                interfaceC1241110iIE.LIZIZ(str);
            }
        }
        ((Keva) this.LJII.getValue()).storeStringArray("id_list", (String[]) listLJFF.toArray(new String[0]));
    }

    public FileDataDepository(String name, C1241140iIH c1241140iIH, C1241140iIH c1241140iIH2, boolean z, boolean z2, int i, int i2) {
        c1241140iIH = (i2 & 4) != 0 ? null : c1241140iIH;
        c1241140iIH2 = (i2 & 8) != 0 ? null : c1241140iIH2;
        z = (i2 & 16) != 0 ? false : z;
        z2 = (i2 & 32) != 0 ? true : z2;
        i = (i2 & 64) != 0 ? UserPublishActiveness.INVALID_VALUE : i;
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = true;
        this.LIZJ = c1241140iIH;
        this.LIZLLL = c1241140iIH2;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = i;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 135));
    }
}
