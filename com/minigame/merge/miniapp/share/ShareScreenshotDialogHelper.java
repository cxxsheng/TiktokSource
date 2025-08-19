package com.minigame.merge.miniapp.share;

import X.C491500J9d;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.share.ShareScreenshotDialogHelper;
import java.io.File;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ShareScreenshotDialogHelper {
    public static WeakReference<Dialog> LIZ;

    public static void LIZ(BdpAppContext appContext, Activity activity, Bitmap snapshot, final Function2 shareClickListener) {
        Dialog dialog;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        Intrinsics.checkNotNullParameter(shareClickListener, "shareClickListener");
        WeakReference<Dialog> weakReference = LIZ;
        if (weakReference != null && (dialog = weakReference.get()) != null && dialog.isShowing()) {
            return;
        }
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
        try {
            File fileLJFF = C491500J9d.LJFF(applicationContext);
            Intrinsics.checkNotNullExpressionValue(fileLJFF, "getSnapshotDir(context)");
            if (!fileLJFF.exists()) {
                fileLJFF.mkdirs();
            }
            byte[] bArrLIZIZ = C491500J9d.LIZIZ(snapshot);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("share_snapshot_");
            sb.append(System.currentTimeMillis());
            sb.append(".jpeg");
            File file = new File(fileLJFF, StringBuilderCache.release(sb));
            IOUtils.writeBytesToFile(file.getAbsolutePath(), bArrLIZIZ);
            final String absolutePath = file.getAbsolutePath();
            if (absolutePath != null && !TextUtils.isEmpty(absolutePath)) {
                ShareScreenshotDialog shareScreenshotDialog = new ShareScreenshotDialog(appContext, activity, snapshot, new Function1<String, Unit>() { // from class: com.minigame.merge.miniapp.share.ShareScreenshotDialogHelper$showDialog$dialog$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        shareClickListener.invoke(absolutePath, str);
                        return Unit.INSTANCE;
                    }
                });
                LIZ = new WeakReference<>(shareScreenshotDialog);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(shareScreenshotDialog, new DialogInterface.OnDismissListener() { // from class: X.0J8p
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        ShareScreenshotDialogHelper.LIZ = null;
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(shareScreenshotDialog);
                BdpPool.postMain(5000L, AFLambdaS307S0000000_11.get$arr$(370));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.sha.ShareScreenshotDialogHelper", "saveSnapshot", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("write share snapshot failed, e=");
            sb2.append(e);
            BdpLogger.e("ShareScreenshotDialogHelper", StringBuilderCache.release(sb2));
        }
    }
}
