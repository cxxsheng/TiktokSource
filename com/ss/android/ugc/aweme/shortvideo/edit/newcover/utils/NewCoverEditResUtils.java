package com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils;

import X.C2268221DjV;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes11.dex */
public final class NewCoverEditResUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJII(int i) {
        return (((i >> 16) & 255) & 255) == 255 && ((i & 255) & 255) == 255 && (((i >> 8) & 255) & 255) == 255;
    }

    public static String LIZIZ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        File fileLJFF = LJFF(creationId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileLJFF.getAbsolutePath());
        sb.append(File.separator);
        sb.append("export_cover.png");
        String absolutePath = FileUtils.LJII(StringBuilderCache.release(sb), true).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public static File LIZJ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        File fileLJFF = LJFF(creationId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileLJFF.getAbsolutePath());
        sb.append(File.separator);
        sb.append("album_backup.png");
        File fileLJII = FileUtils.LJII(StringBuilderCache.release(sb), true);
        Intrinsics.checkNotNull(fileLJII);
        return fileLJII;
    }

    public static File LIZLLL(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        File fileLJFF = LJFF(creationId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileLJFF.getAbsolutePath());
        sb.append(File.separator);
        sb.append("album_backup_temp.png");
        File fileLJII = FileUtils.LJII(StringBuilderCache.release(sb), true);
        Intrinsics.checkNotNull(fileLJII);
        return fileLJII;
    }

    public static File LJ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        File fileLJFF = LJFF(creationId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileLJFF.getAbsolutePath());
        sb.append(File.separator);
        sb.append("clip_cover.png");
        File fileLJII = FileUtils.LJII(StringBuilderCache.release(sb), true);
        Intrinsics.checkNotNull(fileLJII);
        return fileLJII;
    }

    public static File LJFF(String str) {
        File file = new File(C2268221DjV.LIZ().LJJIJL().LIZ(str, DraftResourceType.COVER), "new_cover_edit");
        if (!file.exists()) {
            FileUtils.LJII(file.getAbsolutePath(), false);
        }
        return file;
    }

    public static File LJI(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        File fileLJFF = LJFF(creationId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(fileLJFF.getAbsolutePath());
        sb.append(File.separator);
        sb.append("clip_cover_");
        sb.append(System.currentTimeMillis());
        sb.append(".png");
        File fileLJII = FileUtils.LJII(StringBuilderCache.release(sb), true);
        Intrinsics.checkNotNull(fileLJII);
        return fileLJII;
    }

    public static void LIZ(String srcFile, String destFile) {
        Intrinsics.checkNotNullParameter(srcFile, "srcFile");
        Intrinsics.checkNotNullParameter(destFile, "destFile");
        FileUtils.LJFF(srcFile, destFile);
    }

    public static boolean LJIIIIZZ(Bitmap bitmap, String filePath, Function0 function0) {
        FileOutputStream fileOutputStream;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (!Intrinsics.areEqual("mounted", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
            return false;
        }
        File file = new File(filePath);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.ut.new25", "sabittsd", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th) {
            th = th;
            fileOutputStream = fileOutputStream2;
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.flush();
            try {
                fileOutputStream.close();
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.edi.new4.ut.new25", "sabittsd", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (function0 != null) {
                function0.invoke();
            }
            return true;
        } catch (Exception e4) {
            e = e4;
            fileOutputStream2 = fileOutputStream;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.ut.new25", "sabittsd", "java/lang/Exception", ProfileManager.VERSION);
            try {
                Intrinsics.checkNotNull(fileOutputStream2);
                fileOutputStream2.close();
                return false;
            } catch (Exception e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.sho.edi.new4.ut.new25", "sabittsd", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                Intrinsics.checkNotNull(fileOutputStream);
                fileOutputStream.close();
                throw th;
            } catch (Exception e6) {
                CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.sho.edi.new4.ut.new25", "sabittsd", "java/lang/Exception", ProfileManager.VERSION);
                throw th;
            }
        }
    }

    public static void LJIIIZ(CoroutineScope scope, Bitmap bitmap, String filePath, Function0 function0) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        BuildersKt__Builders_commonKt.launch$default(scope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new NewCoverEditResUtils$saveBitmapToSDAsync$1(bitmap, filePath, function0, null), 2, null);
    }
}
