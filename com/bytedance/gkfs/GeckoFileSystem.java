package com.bytedance.gkfs;

import X.C1561060qcH;
import X.C2221251Bpw;
import X.C2221351Bq6;
import X.C2221451BqG;
import X.C2221481BqJ;
import X.C2221511BqM;
import X.C2221571BqS;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gkfs.io.GkFSError;
import com.bytedance.gkfs.storage.GkFSChunkStorage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS519S0200000_47;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Ref;

/* loaded from: classes43.dex */
public final class GeckoFileSystem {
    public static Application LIZLLL;
    public static final String[] LIZ = {".so", ".dex", ".gkfsf"};
    public static final C2221571BqS LIZIZ = new C2221571BqS();
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final C1561060qcH LJ = new C1561060qcH();

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x083e  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0850  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0875  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x03f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2221481BqJ LJ(java.io.File r37, java.io.File r38) {
        /*
            Method dump skipped, instructions count: 2208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gkfs.GeckoFileSystem.LJ(java.io.File, java.io.File):X.1BqJ");
    }

    public static C2221251Bpw LIZLLL() {
        Object objCreateFailure;
        if (!LIZJ.get()) {
            C1561060qcH.LIZLLL(LJ, "GeckoFileSystem", "invoke tidyUp without init", 0, false, 28);
            return null;
        }
        if (!((Boolean) UtilsKt.LIZIZ.getValue()).booleanValue()) {
            C1561060qcH.LIZ(LJ, "GeckoFileSystem", "invoke tidyUp in sub-process, skip", 0, true, 4);
            return null;
        }
        C1561060qcH.LIZ(LJ, "GeckoFileSystem", "start tidy up GkFS storage", 0, true, 4);
        try {
            objCreateFailure = GkFSChunkStorage.LIZJ();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gkfs.GeckoFileSystem", "tidyUp", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1561060qcH c1561060qcH = LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tidy up failed, cause by ");
            sb.append(thM1869exceptionOrNullimpl);
            C1561060qcH.LIZIZ(c1561060qcH, "GeckoFileSystem", StringBuilderCache.release(sb), thM1869exceptionOrNullimpl, false, 20);
        }
        ResultKt.throwOnFailure(objCreateFailure);
        return (C2221251Bpw) objCreateFailure;
    }

    public static boolean LIZ(File file) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        UtilsKt.LIZJ(file, new ALambdaS915S0100000_31(booleanRef, 65));
        boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file) & booleanRef.element;
        booleanRef.element = zCom_ss_android_ugc_aweme_lancet_FileLancet_delete;
        return zCom_ss_android_ugc_aweme_lancet_FileLancet_delete;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(android.content.Context r9) {
        /*
            java.util.concurrent.atomic.AtomicBoolean r0 = com.bytedance.gkfs.GeckoFileSystem.LIZJ
            r6 = 0
            r8 = 1
            boolean r0 = r0.compareAndSet(r6, r8)
            if (r0 == 0) goto Lab
            android.content.Context r0 = r9.getApplicationContext()
            if (r0 == 0) goto L6e
            android.app.Application r0 = (android.app.Application) r0
            com.bytedance.gkfs.GeckoFileSystem.LIZLLL = r0
            android.app.Application r1 = com.bytedance.gkfs.GeckoFileSystem.LIZLLL
            if (r1 != 0) goto L1d
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L1d:
            X.1Bpm r0 = X.AbstractC2221171Bpo.f4613m
            r0.getClass()
            java.io.File r2 = new java.io.File
            java.io.File r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(r1)
            java.lang.String r0 = "gkfs_chunk"
            r2.<init>(r1, r0)
            r2.mkdirs()
            X.AbstractC2221171Bpo.j = r2
            X.1Bpv r0 = new java.io.FileFilter() { // from class: X.1Bpv
                static {
                    /*
                        X.1Bpv r0 = new X.1Bpv
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.1Bpv) X.1Bpv.LIZ X.1Bpv
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2221241Bpv.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2221241Bpv.<init>():void");
                }

                @Override // java.io.FileFilter
                public final boolean accept(java.io.File r7) {
                    /*
                        r6 = this;
                        java.lang.String r0 = "file"
                        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r7, r0)
                        java.lang.String r5 = r7.getName()
                        java.lang.String r3 = "file.name"
                        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r5, r3)
                        java.lang.String r0 = "-rewriting"
                        r4 = 0
                        r2 = 2
                        r1 = 0
                        boolean r0 = kotlin.text.StringsKt.endsWith$default(r5, r0, r4, r2, r1)
                        if (r0 == 0) goto L1d
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r7)
                        return r4
                    L1d:
                        java.lang.String r0 = r7.getName()
                        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r3)
                        java.lang.String r3 = "-backup"
                        boolean r0 = kotlin.text.StringsKt.endsWith$default(r0, r3, r4, r2, r1)
                        if (r0 == 0) goto L6b
                        X.1Bpm r0 = X.AbstractC2221171Bpo.f4613m
                        r0.getClass()
                        X.1Bpk r1 = X.C2221151Bpm.LIZJ(r7)
                        X.1Bpk r0 = X.C2221131Bpk.LIZIZ
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L41
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r7)
                        return r4
                    L41:
                        java.io.File r0 = X.C2221151Bpm.LJFF(r1)
                        if (r0 != 0) goto L4a
                        kotlin.jvm.internal.Intrinsics.throwNpe()
                    L4a:
                        boolean r0 = r0.exists()
                        if (r0 == 0) goto L54
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r7)
                        return r4
                    L54:
                        java.io.File r2 = new java.io.File
                        java.lang.String r1 = r7.getAbsolutePath()
                        java.lang.String r0 = "file.absolutePath"
                        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
                        java.lang.String r0 = kotlin.text.StringsKt.removeSuffix(r1, r3)
                        r2.<init>(r0)
                        r7.renameTo(r2)
                        r0 = 1
                        return r0
                    L6b:
                        java.lang.String r1 = kotlin.io.FilesKt.getExtension(r7)
                        java.lang.String r0 = "gkfsb"
                        boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2221241Bpv.accept(java.io.File):boolean");
                }
            }
            java.io.File[] r7 = r2.listFiles(r0)
            java.lang.String r0 = "rootDir.listFiles { file…          }\n            }"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r7, r0)
            int r0 = r7.length
            if (r0 == 0) goto Lac
            r5 = r7[r6]
            int r4 = kotlin.collections.ArraysKt.getLastIndex(r7)
            if (r4 == 0) goto L76
            java.lang.String r3 = "file"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r5, r3)
            X.1Bpk r0 = X.C2221151Bpm.LIZJ(r5)
            int r2 = r0.LIZ
            if (r8 > r4) goto L76
        L55:
            r1 = r7[r8]
            X.1Bpm r0 = X.AbstractC2221171Bpo.f4613m
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r3)
            r0.getClass()
            X.1Bpk r0 = X.C2221151Bpm.LIZJ(r1)
            int r0 = r0.LIZ
            if (r2 >= r0) goto L69
            r5 = r1
            r2 = r0
        L69:
            if (r8 == r4) goto L76
            int r8 = r8 + 1
            goto L55
        L6e:
            kotlin.TypeCastException r1 = new kotlin.TypeCastException
            java.lang.String r0 = "null cannot be cast to non-null type android.app.Application"
            r1.<init>(r0)
            throw r1
        L76:
            if (r5 == 0) goto Lac
            X.1Bpk r0 = X.C2221151Bpm.LIZJ(r5)
        L7c:
            X.AbstractC2221171Bpo.h = r0
            com.bytedance.gkfs.storage.GkFSCombinedChunkIndexing r1 = new com.bytedance.gkfs.storage.GkFSCombinedChunkIndexing
            X.0qcH r0 = com.bytedance.gkfs.storage.GkFSChunkStorage.LIZ
            r1.<init>(r0)
            com.bytedance.gkfs.storage.GkFSChunkStorage.LIZIZ = r1
            com.bytedance.gkfs.GkFSExecutor r0 = com.bytedance.gkfs.GkFSExecutor.LIZJ
            r0.getClass()
            X.0qcH r2 = new X.0qcH
            r2.<init>()
        L91:
            com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor r1 = com.bytedance.gkfs.GkFSExecutor.LIZ
            X.1A9G r0 = new X.1A9G
            r0.<init>()
            r1.execute(r0)
            int r6 = r6 + 1
            r0 = 3
            if (r6 < r0) goto L91
            r0 = 41
            kotlin.jvm.internal.AFLambdaS345S0000000_47 r0 = kotlin.jvm.internal.AFLambdaS345S0000000_47.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS345S0000000_47 r0 = (kotlin.jvm.internal.AFLambdaS345S0000000_47) r0
            com.bytedance.geckox.GkFSUtils.LIZ(r0)
        Lab:
            return
        Lac:
            X.1Bpk r0 = X.C2221131Bpk.LIZIZ
            goto L7c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gkfs.GeckoFileSystem.LIZIZ(android.content.Context):void");
    }

    public static void LIZJ(File file, List list) {
        if (!((Boolean) UtilsKt.LIZIZ.getValue()).booleanValue()) {
            C1561060qcH.LIZ(LJ, "GeckoFileSystem", "invoke store in sub-process, skip", 0, true, 4);
            CollectionsKt__CollectionsKt.emptyList();
            return;
        }
        if (!LIZJ.get()) {
            C1561060qcH.LIZLLL(LJ, "GeckoFileSystem", "invoke store without init", 0, false, 28);
            CollectionsKt__CollectionsKt.emptyList();
            return;
        }
        if (!file.exists()) {
            File file2 = new File("");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(file);
            sb.append(" not exists");
            C2221351Bq6.LIZIZ(C2221451BqG.LIZ(file, file2, new IOException(StringBuilderCache.release(sb)), GkFSError.CHUNK_WRITE_ERROR));
            CollectionsKt__CollectionsKt.emptyList();
            return;
        }
        if (UtilsKt.LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("开始迁移");
            sb2.append(file);
            sb2.append(" 到GkFS");
            UtilsKt.LIZIZ(StringBuilderCache.release(sb2));
        }
        ArrayList arrayList = new ArrayList();
        UtilsKt.LIZJ(file, new ALambdaS519S0200000_47(list, arrayList, 15));
        C1561060qcH c1561060qcH = LJ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("finish storing ");
        sb3.append(file);
        C1561060qcH.LIZ(c1561060qcH, "GeckoFileSystem", StringBuilderCache.release(sb3), c1561060qcH.LIZ.getAndIncrement(), false, 8);
        if (UtilsKt.LIZ()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("迁移GkFS完成:");
            sb4.append(file);
            UtilsKt.LIZIZ(StringBuilderCache.release(sb4));
            StringBuilder sb5 = new StringBuilder("chunk size:");
            Iterator it = arrayList.iterator();
            long j = 0;
            long j2 = 0;
            while (it.hasNext()) {
                long j3 = 0;
                while (((C2221481BqJ) it.next()).LIZ.LIZJ.iterator().hasNext()) {
                    j3 += ((C2221511BqM) r4.next()).LIZJ.LJIIIIZZ;
                }
                j2 += j3;
            }
            sb5.append(j2);
            sb5.append("\ncdcCost:");
            Iterator it2 = arrayList.iterator();
            long j4 = 0;
            while (it2.hasNext()) {
                Iterator<T> it3 = ((C2221481BqJ) it2.next()).LIZJ.LIZLLL.values().iterator();
                long jLongValue = 0;
                while (it3.hasNext()) {
                    jLongValue += ((Number) it3.next()).longValue();
                }
                j4 += jLongValue;
            }
            sb5.append(j4);
            sb5.append("\ncdcTotalCost:");
            Iterator it4 = arrayList.iterator();
            long j5 = 0;
            while (it4.hasNext()) {
                j5 += ((C2221481BqJ) it4.next()).LIZJ.LJFF;
            }
            sb5.append(j5);
            sb5.append("\ntotalSize:");
            ArrayList arrayList2 = new ArrayList();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                Object next = it5.next();
                C2221481BqJ c2221481BqJ = (C2221481BqJ) next;
                if (c2221481BqJ.LIZJ.LIZ.LIZ && c2221481BqJ.LIZLLL.LIZJ.LIZ) {
                    arrayList2.add(next);
                }
            }
            Iterator it6 = arrayList2.iterator();
            long j6 = 0;
            while (it6.hasNext()) {
                j6 += ((C2221481BqJ) it6.next()).LIZLLL.LIZIZ;
            }
            sb5.append(j6);
            sb5.append("\ntotalTimeCost:");
            ArrayList arrayList3 = new ArrayList();
            Iterator it7 = arrayList.iterator();
            while (it7.hasNext()) {
                Object next2 = it7.next();
                C2221481BqJ c2221481BqJ2 = (C2221481BqJ) next2;
                if (c2221481BqJ2.LIZJ.LIZ.LIZ && c2221481BqJ2.LIZLLL.LIZJ.LIZ) {
                    arrayList3.add(next2);
                }
            }
            Iterator it8 = arrayList3.iterator();
            while (it8.hasNext()) {
                j += ((C2221481BqJ) it8.next()).LIZLLL.LJIIIZ;
            }
            sb5.append(j);
            String string = sb5.toString();
            C1561060qcH c1561060qcH2 = LJ;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("performance=");
            sb6.append(string);
            C1561060qcH.LIZ(c1561060qcH2, "GeckoFileSystem", StringBuilderCache.release(sb6), 0, false, 12);
        }
    }
}
