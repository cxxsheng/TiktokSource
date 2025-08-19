package com.ss.android.ugc.aweme.profile.panda.utils;

import X.C19315810an;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.FollowBackGuideParams;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.FollowRequestIntensifyManager;
import com.ss.android.ugc.aweme.service.RelationService;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS89S2100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FollowRequestIntensifyManager {
    public static final FollowRequestIntensifyManager LIZ = new FollowRequestIntensifyManager();
    public static WeakReference<DuxAlertDialog> LIZIZ;

    public static void LIZIZ(final FollowBackGuideParams followBackGuideParams) {
        boolean z;
        DuxAlertDialog duxAlertDialog;
        Intrinsics.checkNotNullParameter(followBackGuideParams, "followBackGuideParams");
        User curUser = AccountProxyService.userService().getCurUser();
        Context contextLIZIZ = followBackGuideParams.LIZIZ();
        if (contextLIZIZ == null) {
            return;
        }
        if (curUser != null && curUser.isSecret()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            CrashlyticsWrapper.log(4, "FollowRequest", "showFollowBackDialog fail:非私密账号");
            return;
        }
        User userLJ = followBackGuideParams.LJ();
        if (userLJ != null && C19315810an.LJFF(userLJ)) {
            WeakReference<DuxAlertDialog> weakReference = LIZIZ;
            if (weakReference != null && (duxAlertDialog = weakReference.get()) != null && duxAlertDialog.isShowing()) {
                CrashlyticsWrapper.log(4, "FollowRequest", "showFollowBackDialog fail: 引导回关弹窗同一时间只能展示一个");
                return;
            }
            final String strLIZLLL = followBackGuideParams.LIZLLL();
            final String str = "";
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            String strLIZJ = followBackGuideParams.LIZJ();
            if (strLIZJ != null) {
                str = strLIZJ;
            }
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(contextLIZIZ);
            duxAlertDialogBuilder.title((String) FollowBackGuideTitleSettings.LIZ.getValue());
            duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f116ed1, new ALambdaS89S2100000_38(strLIZLLL, str, followBackGuideParams, 0));
            duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f116ed2, new ALambdaS89S2100000_38(followBackGuideParams, str, strLIZLLL, 1));
            Drawable drawableLIZIZ = RelationService.INSTANCE.getRelationUtils().LIZIZ(R.drawable.__res_0x7f0850b6, R.color.TextReverse, contextLIZIZ);
            if (drawableLIZIZ != null) {
                duxAlertDialogBuilder.LJFF(drawableLIZIZ);
            } else {
                duxAlertDialogBuilder.LJ(R.drawable.__res_0x7f0850b6);
            }
            int iDp2px = DuxUnitExtensionKt.dp2px(60);
            int iDp2px2 = DuxUnitExtensionKt.dp2px(60);
            duxAlertDialogBuilder.LJIILLIIL = Integer.valueOf(iDp2px);
            duxAlertDialogBuilder.LJIIZILJ = Integer.valueOf(iDp2px2);
            duxAlertDialogBuilder.LJJIJLIJ = 0;
            duxAlertDialogBuilder.LIZIZ = new DialogInterface.OnShowListener() { // from class: X.10sn
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    String uid;
                    FollowRequestIntensifyManager followRequestIntensifyManager = FollowRequestIntensifyManager.LIZ;
                    String str2 = strLIZLLL;
                    String str3 = str;
                    User userLJ2 = followBackGuideParams.LJ();
                    if (userLJ2 != null) {
                        uid = userLJ2.getUid();
                    } else {
                        uid = null;
                    }
                    followRequestIntensifyManager.getClass();
                    FollowRequestIntensifyManager.LIZ("secret_follow_back_popup", "show", str2, str3, uid);
                }
            };
            duxAlertDialogBuilder.onDismiss(new DialogInterface.OnDismissListener() { // from class: X.10so
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    FollowRequestIntensifyManager.LIZIZ = null;
                }
            });
            DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
            duxAlertDialogBuild.setCancelable(true);
            duxAlertDialogBuild.setCanceledOnTouchOutside(false);
            LIZIZ = new WeakReference<>(duxAlertDialogBuild);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
            return;
        }
        CrashlyticsWrapper.log(4, "FollowRequest", "showFollowBackDialog fail: 已关注");
    }

    public static void LIZ(String event, String eventType, String enterMethod, String enterFrom, String str) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", eventType);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.utils.FollowRequestIntensifyManager", "com.ss.android.ugc.aweme.profile.panda.utils.FollowRequestIntensifyManager", "mobFollowRequestEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
