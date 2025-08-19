package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import X.C1740710vI2;
import android.database.Cursor;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes5.dex */
public final class FileManageUtil {
    public static final FileManageUtil LIZ = new FileManageUtil();

    public static int LIZ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-248216916);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static File LJ() {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1740710vI2.LIZJ()), "im/chat_files/download");
        try {
            if (!file.exists()) {
                file.mkdirs();
            }
            kotlin.Result.m1866constructorimpl(Unit.INSTANCE);
            return file;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.filepreviewpage.biz.fil11", "gdowfol2", "java/lang/Throwable", ProfileManager.VERSION);
            kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
            return file;
        }
    }

    public static File LJFF() {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1740710vI2.LIZJ()), "im/chat_files/share");
        try {
            if (!file.exists()) {
                file.mkdirs();
            }
            kotlin.Result.m1866constructorimpl(Unit.INSTANCE);
            return file;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.filepreviewpage.biz.fil11", "gshfol2", "java/lang/Throwable", ProfileManager.VERSION);
            kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
            return file;
        }
    }

    public static File LIZLLL(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        File fileLJ = LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(message.getUuid());
        sb.append(".enc");
        return new File(fileLJ, StringBuilderCache.release(sb));
    }

    public static File LJI(String md5) {
        Intrinsics.checkNotNullParameter(md5, "md5");
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1740710vI2.LIZJ()), "im/chat_files/store");
        try {
            if (!file.exists()) {
                file.mkdirs();
            }
            kotlin.Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.filepreviewpage.biz.fil11", "gsto1fol2", "java/lang/Throwable", ProfileManager.VERSION);
            kotlin.Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return new File(file, md5);
    }

    public static void LJIIIZ(FragmentActivity fragmentActivity, String str) {
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(fragmentActivity);
        duxAlertDialogBuilder.title(str);
        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f114284, AFLambdaS417S0000000_4.get$arr$(65));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
    }

    public static void LJIIJ(FragmentActivity activity, Function1 onChosen) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onChosen, "onChosen");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ProcessLifecycleOwner.Companion.get()), null, null, new FileManageUtil$startFileChoose$1(onChosen, activity, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(androidx.fragment.app.FragmentActivity r13, kotlin.coroutines.Continuation<? super java.util.List<X.C579600MhX>> r14) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileManageUtil.LIZIZ(androidx.fragment.app.FragmentActivity, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LJII(FragmentActivity activity, String filePath, FileContent fileContent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(fileContent, "fileContent");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ProcessLifecycleOwner.Companion.get()), null, null, new FileManageUtil$openFileByThirdApp$1(filePath, fileContent, activity, null), 3, null);
    }

    public static void LJIIIIZZ(FilePreviewActivity activity, String filePath, String fileName) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ProcessLifecycleOwner.Companion.get()), null, null, new FileManageUtil$saveFileToExternal$1(activity, filePath, fileName, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0209  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(android.app.Activity r25, java.lang.String r26, java.lang.String r27, kotlin.coroutines.Continuation<? super kotlin.Unit> r28) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileManageUtil.LIZJ(android.app.Activity, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
