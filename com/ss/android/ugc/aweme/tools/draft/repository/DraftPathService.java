package com.ss.android.ugc.aweme.tools.draft.repository;

import X.C1FEY;
import X.C2268221DjV;
import X.C427300GiT;
import X.C427920GjT;
import X.C429850Gma;
import X.C500380Jd3;
import X.InterfaceC429180GlV;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.ss.android.ugc.aweme.draft.DraftFileUtils;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.repository.DraftCopyException;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import java.io.IOException;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class DraftPathService implements InterfaceC429180GlV {
    public static final /* synthetic */ int LIZIZ = 0;
    public final File LIZ;

    @Override // X.InterfaceC429180GlV
    public final File LJFF() {
        return this.LIZ;
    }

    public static final class Companion {
        public static DraftPathService LIZ(AwemeDraft draft) {
            Intrinsics.checkNotNullParameter(draft, "draft");
            return LIZJ(draft.LJJIII());
        }

        public static DraftPathService LIZJ(String str) {
            if (str == null) {
                str = C500380Jd3.LIZ();
            }
            return new DraftPathService(new File(C2268221DjV.LIZ().LIZ().getFileProvider().LIZJ(str)), str);
        }

        public static DraftPathService LIZIZ(VideoPublishEditModel model) {
            String strJoinToString$default;
            Intrinsics.checkNotNullParameter(model, "model");
            if (model.getEditContextModel().getCreationId() == null) {
                try {
                    File file = new File(model.legacyWorkDir());
                    boolean zLJJLL = VideoPublishEditModelExtKt.LJJLL(model);
                    if (file.isDirectory()) {
                        Throwable th = new Throwable();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("creation ID == null! isNewMultiEditDraft = ");
                        sb.append(zLJJLL);
                        sb.append(", old draft exist, list = ");
                        File[] fileArrListFiles = file.listFiles();
                        if (fileArrListFiles == null) {
                            strJoinToString$default = null;
                        } else {
                            strJoinToString$default = ArraysKt___ArraysKt.joinToString$default(fileArrListFiles, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, AFLambdaS362S0000000_9.get$arr$(448), 31, (Object) null);
                        }
                        sb.append(strJoinToString$default);
                        String strRelease = StringBuilderCache.release(sb);
                        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                        EnsureManager.ensureNotReachHere(th, strRelease);
                    } else {
                        Throwable th2 = new Throwable();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("creation ID == null! isNewMultiEditDraft = ");
                        sb2.append(zLJJLL);
                        sb2.append(", old draft does not exist.");
                        String strRelease2 = StringBuilderCache.release(sb2);
                        CreativeMonitorExperiment creativeMonitorExperiment2 = CreativeMonitorExperiment.LIZ;
                        EnsureManager.ensureNotReachHere(th2, strRelease2);
                    }
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.t.dr.rep.dra76", "w", "java/lang/Throwable", ProfileManager.VERSION);
                    CreativeMonitorExperiment creativeMonitorExperiment3 = CreativeMonitorExperiment.LIZ;
                    EnsureManager.ensureNotReachHere(th3, (String) null);
                }
            }
            return LIZJ(model.getEditContextModel().getCreationId());
        }
    }

    @Override // X.InterfaceC429180GlV
    public final File LIZLLL(DraftResourceType resourceType) {
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        if (resourceType == DraftResourceType.ROOT) {
            return this.LIZ;
        }
        return FilesKt__UtilsKt.resolve(this.LIZ, resourceType.getNameSpace());
    }

    public final boolean LJIIIIZZ(File file) {
        boolean zContains$default;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C2268221DjV.LIZIZ());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.rep.dra26", "isint1fi", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null) {
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            String path = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            zContains$default = StringsKt__StringsKt.contains$default((CharSequence) absolutePath, (CharSequence) path, false, 2, (Object) null);
        } else {
            zContains$default = false;
        }
        String absolutePath2 = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        String sDir = C1FEY.LIZ;
        Intrinsics.checkNotNullExpressionValue(sDir, "sDir");
        if (!StringsKt__StringsKt.contains$default((CharSequence) absolutePath2, (CharSequence) sDir, false, 2, (Object) null) && !zContains$default) {
            return false;
        }
        return true;
    }

    public DraftPathService(File draftRootDir, String creationId) {
        Intrinsics.checkNotNullParameter(draftRootDir, "draftRootDir");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ = draftRootDir;
    }

    @Override // X.InterfaceC429180GlV
    public final File LJII(String name, DraftResourceType resourceType) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        return FilesKt__UtilsKt.resolve(LIZLLL(resourceType), name);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIIZ(java.io.File r3, java.lang.String r4) {
        /*
            if (r4 == 0) goto L12
            com.ss.android.ugc.aweme.publish.EditorAnrCrashFixSwitch$Config r0 = com.ss.android.ugc.aweme.publish.EditorAnrCrashFixSwitch.LIZ()     // Catch: java.lang.Throwable -> L2d
            boolean r0 = r0.getOuterImportSourceFileNameTooLongOpt()     // Catch: java.lang.Throwable -> L2d
            if (r0 == 0) goto L14
            boolean r0 = com.ss.android.ugc.tools.utils.FileAdapterUtils.LJIJJLI(r4)     // Catch: java.lang.Throwable -> L2d
            if (r0 == 0) goto L14
        L12:
            r0 = 0
            goto L25
        L14:
            java.lang.String r1 = r3.getCanonicalPath()     // Catch: java.lang.Throwable -> L2d
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L2d
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r0 = r0.getCanonicalPath()     // Catch: java.lang.Throwable -> L2d
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L2d
        L25:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L2d
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L2d
            goto L40
        L2d:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.t.dr.rep.dra26"
            java.lang.String r2 = "issamfi"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r2)
        L40:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L49
            r2 = r1
        L49:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r0 = r2.booleanValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.repository.DraftPathService.LJIIIZ(java.io.File, java.lang.String):boolean");
    }

    @Override // X.InterfaceC429180GlV
    public final Pair LIZIZ(File desDir, DraftResourceType resourceType) {
        Intrinsics.checkNotNullParameter(desDir, "desDir");
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        File fileLIZLLL = LIZLLL(resourceType);
        if (!fileLIZLLL.exists()) {
            FileHelper.LIZJ(fileLIZLLL.getPath(), false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[restoreDirRecursively]: use file to restore: ");
        sb.append(fileLIZLLL);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[restoreDirRecursively]: start, ");
        sb2.append(fileLIZLLL.getPath());
        sb2.append(" => ");
        sb2.append(desDir.getPath());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
        String strLIZIZ = DraftFileUtils.LIZIZ(C427920GjT.LIZ(fileLIZLLL), C427920GjT.LIZ(desDir));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[restoreDirRecursively]: end, retCode = ");
        sb3.append(strLIZIZ);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
        return new Pair(fileLIZLLL, strLIZIZ);
    }

    public final File LJIIJ(File srcDir, DraftResourceType resourceType) {
        Intrinsics.checkNotNullParameter(srcDir, "srcDir");
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        File fileLIZLLL = LIZLLL(resourceType);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[saveDirRecursively]: start, ");
        sb.append(srcDir.getPath());
        sb.append(" => ");
        sb.append(fileLIZLLL.getPath());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        String strLIZIZ = DraftFileUtils.LIZIZ(C427920GjT.LIZ(srcDir), C427920GjT.LIZ(fileLIZLLL));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[saveDirRecursively]: end, retCode = ");
        sb2.append(strLIZIZ);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
        DraftCopyException.Companion.getClass();
        C427300GiT.LIZ(strLIZIZ);
        return fileLIZLLL;
    }

    @Override // X.InterfaceC429180GlV
    public final boolean LJI(File file, DraftResourceType resourceType) throws IOException {
        File parentFile;
        String canonicalPath;
        File parentFile2;
        String canonicalPath2;
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        int i = C429850Gma.LIZ[resourceType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        File parentFile3 = file.getParentFile();
                        if (parentFile3 == null || (parentFile2 = parentFile3.getParentFile()) == null || (canonicalPath2 = parentFile2.getCanonicalPath()) == null) {
                            return false;
                        }
                        return canonicalPath2.equals(this.LIZ.getCanonicalPath());
                    }
                    File parentFile4 = file.getParentFile();
                    if (parentFile4 == null || (parentFile = parentFile4.getParentFile()) == null || (canonicalPath = parentFile.getCanonicalPath()) == null) {
                        return false;
                    }
                    String canonicalPath3 = this.LIZ.getCanonicalPath();
                    Intrinsics.checkNotNullExpressionValue(canonicalPath3, "getCanonicalPath(...)");
                    return StringsKt__StringsKt.contains$default((CharSequence) canonicalPath, (CharSequence) canonicalPath3, false, 2, (Object) null);
                }
                String canonicalPath4 = file.getCanonicalPath();
                Intrinsics.checkNotNullExpressionValue(canonicalPath4, "getCanonicalPath(...)");
                String canonicalPath5 = LIZLLL(resourceType).getCanonicalPath();
                Intrinsics.checkNotNullExpressionValue(canonicalPath5, "getCanonicalPath(...)");
                return StringsKt__StringsKt.contains$default((CharSequence) canonicalPath4, (CharSequence) canonicalPath5, false, 2, (Object) null);
            }
            String canonicalPath6 = file.getCanonicalPath();
            Intrinsics.checkNotNullExpressionValue(canonicalPath6, "getCanonicalPath(...)");
            String canonicalPath7 = LIZLLL(resourceType).getCanonicalPath();
            Intrinsics.checkNotNullExpressionValue(canonicalPath7, "getCanonicalPath(...)");
            return StringsKt__StringsKt.contains$default((CharSequence) canonicalPath6, (CharSequence) canonicalPath7, false, 2, (Object) null);
        }
        String canonicalPath8 = file.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(canonicalPath8, "getCanonicalPath(...)");
        String canonicalPath9 = this.LIZ.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(canonicalPath9, "getCanonicalPath(...)");
        return StringsKt__StringsKt.contains$default((CharSequence) canonicalPath8, (CharSequence) canonicalPath9, false, 2, (Object) null);
    }

    @Override // X.InterfaceC429180GlV
    public final File LIZ(String str, String name, DraftResourceType resourceType) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        File fileLJII = LJII(name, resourceType);
        if (LJIIIZ(fileLJII, str)) {
            DraftMonitorLog.LIZIZ("[saveFile]: skip");
            return fileLJII;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[saveFile]: start, ");
        sb.append(str);
        sb.append(" => ");
        sb.append(fileLJII.getPath());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        String strLIZJ = DraftFileUtils.LIZJ(str, fileLJII.getPath());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[saveFile]: end, retCode = ");
        sb2.append(strLIZJ);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
        DraftCopyException.Companion.getClass();
        C427300GiT.LIZ(strLIZJ);
        return fileLJII;
    }

    @Override // X.InterfaceC429180GlV
    public final File LIZJ(String srcFilePath, String name, DraftResourceType resourceType) {
        Intrinsics.checkNotNullParameter(srcFilePath, "srcFilePath");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        File fileLJII = LJII(name, resourceType);
        if (LJIIIZ(fileLJII, srcFilePath)) {
            DraftMonitorLog.LIZIZ("[saveFile]: skip");
            return fileLJII;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[saveFile]: start, ");
        sb.append(srcFilePath);
        sb.append(" => ");
        sb.append(fileLJII.getPath());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        String strLIZJ = DraftFileUtils.LIZJ(srcFilePath, fileLJII.getPath());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[saveFile]: end, retCode = ");
        sb2.append(strLIZJ);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
        if (!Intrinsics.areEqual(strLIZJ, "success")) {
            return null;
        }
        return fileLJII;
    }

    @Override // X.InterfaceC429180GlV
    public final Pair<File, String> LJ(String srcFilePath, String name, DraftResourceType resourceType) {
        Intrinsics.checkNotNullParameter(srcFilePath, "srcFilePath");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        File fileLJII = LJII(name, resourceType);
        if (LJIIIZ(fileLJII, srcFilePath)) {
            DraftMonitorLog.LIZIZ("[saveFile]: skip");
            return new Pair<>(fileLJII, FreeSpaceBox.TYPE);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[saveFile]: start, ");
        sb.append(srcFilePath);
        sb.append(" => ");
        sb.append(fileLJII.getPath());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        String strLIZJ = DraftFileUtils.LIZJ(srcFilePath, fileLJII.getPath());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[saveFile]: end, retCode = ");
        sb2.append(strLIZJ);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
        if (!Intrinsics.areEqual(strLIZJ, "success")) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("error: ");
            sb3.append(strLIZJ);
            sb3.append(", ");
            sb3.append(name);
            sb3.append(", ");
            sb3.append(srcFilePath);
            sb3.append(", ");
            sb3.append(fileLJII.getPath());
            return new Pair<>(null, StringBuilderCache.release(sb3));
        }
        return new Pair<>(fileLJII, "success");
    }
}
