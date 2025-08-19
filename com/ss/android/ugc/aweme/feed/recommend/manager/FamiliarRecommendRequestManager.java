package com.ss.android.ugc.aweme.feed.recommend.manager;

import X.C0LS7;
import X.C1212710hYQ;
import X.C1D34;
import X.C2253531D2e;
import X.C2253641D2p;
import X.C410670Fwk;
import X.C547230LRm;
import Y.ACListenerS265S0200000_48;
import Y.AConsumerS135S0100000_48;
import android.app.Activity;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendMobUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.FriendRecommendInfoStruct;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FamiliarRecommendRequestManager {
    public static final FamiliarRecommendRequestManager LIZ = new FamiliarRecommendRequestManager();
    public static Disposable LIZIZ;

    public final void LIZJ(final C2253531D2e param) {
        FriendRecommendInfoStruct friendRecommendInfoStruct;
        FriendRecommendLabelUserStruct friendRecommendLabelUserStruct;
        String str;
        Activity validTopActivity;
        Intrinsics.checkNotNullParameter(param, "param");
        if (!NetworkStateManager.getInstance().LIZ()) {
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.network_unavailable).show();
            return;
        }
        final Aweme aweme = param.LIZ;
        if (aweme == null) {
            return;
        }
        if (C1212710hYQ.LIZ() && (friendRecommendInfoStruct = aweme.friendRecommendInfo) != null && (friendRecommendLabelUserStruct = friendRecommendInfoStruct.primaryLabelUser) != null && (str = friendRecommendLabelUserStruct.recommendPostscript) != null && str.length() != 0 && (validTopActivity = ActivityStack.getValidTopActivity()) != null) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(validTopActivity);
            duxAlertDialogBuilder.title("是否取消推荐？");
            duxAlertDialogBuilder.message("取消推荐后，你写的留言将被删除");
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "暂不取消", new ACListenerS265S0200000_48(param, aweme, 0), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "取消推荐", new ACListenerS265S0200000_48(param, aweme, 1), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            DialogInterface.OnShowListener onShowListener = new DialogInterface.OnShowListener() { // from class: X.1D2z
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    Aweme aweme2 = aweme;
                    C2253531D2e c2253531D2e = param;
                    FamiliarRecommendMobUtils.LJII(aweme2, "show", c2253531D2e.LIZIZ, c2253531D2e.LJFF, c2253531D2e.LIZLLL);
                }
            };
            duxAlertDialogBuilder.getClass();
            duxAlertDialogBuilder.LIZIZ = onShowListener;
            duxAlertDialogBuilder.cancelable(true);
            DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
            GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(duxAlertDialogBuild, new DialogInterface.OnCancelListener() { // from class: X.1D30
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    Aweme aweme2 = aweme;
                    C2253531D2e c2253531D2e = param;
                    FamiliarRecommendMobUtils.LJII(aweme2, "cancel", c2253531D2e.LIZIZ, c2253531D2e.LJFF, c2253531D2e.LIZLLL);
                }
            });
            duxAlertDialogBuild.setCanceledOnTouchOutside(true);
            duxAlertDialogBuild.setCancelable(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
            return;
        }
        LIZIZ(aweme, param);
    }

    public final void LIZIZ(final Aweme aweme, C2253531D2e c2253531D2e) {
        final FriendRecommendLabelUserStruct friendRecommendLabelUserStruct;
        final String str = c2253531D2e.LIZIZ;
        C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
        if (c2253641D2p.LJJIJL(aweme)) {
            c2253641D2p.LJII(aweme);
        }
        final String str2 = "cancel_recommend_btn_click";
        LIZ(this, aweme, false, "cancel_recommend_btn_click", str);
        FriendRecommendInfoStruct friendRecommendInfoStruct = aweme.friendRecommendInfo;
        if (friendRecommendInfoStruct != null) {
            friendRecommendLabelUserStruct = friendRecommendInfoStruct.primaryLabelUser;
        } else {
            friendRecommendLabelUserStruct = null;
        }
        EventBusWrapper.post(new C547230LRm(false, new C0LS7(aweme.getAid(), "")));
        c2253641D2p.LJJJJJL(aweme.getAid(), "cancel_recommend_btn_click", str, false);
        Observable<BaseResponse> observableSubscribeOn = C410670Fwk.LIZ.requestFamiliarRecommendCancel(0L, 1L, DataTransferHelperKt.LJFF(aweme.getAid()), 0L).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        observableSubscribeOn.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) AFLambdaS354S0000000_2.get$arr$(123), 21), new AConsumerS135S0100000_48((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.feed.recommend.manager.FamiliarRecommendRequestManager$doRequestCancelRecomendInner$d$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                String str3;
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f112dd7, 0).show();
                FamiliarRecommendRequestManager.LIZ(FamiliarRecommendRequestManager.LIZ, aweme, true, str2, str);
                C2253641D2p.LIZIZ.LJJJJJL(aweme.getAid(), "cancel_recommend_btn_request_failed", str, true);
                String aid = aweme.getAid();
                FriendRecommendLabelUserStruct friendRecommendLabelUserStruct2 = friendRecommendLabelUserStruct;
                if (friendRecommendLabelUserStruct2 == null || (str3 = friendRecommendLabelUserStruct2.recommendPostscript) == null) {
                    str3 = "";
                }
                EventBusWrapper.post(new C547230LRm(true, new C0LS7(aid, str3)));
                return Unit.INSTANCE;
            }
        }, 21));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(final X.C2253531D2e r22, final java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.recommend.manager.FamiliarRecommendRequestManager.LIZLLL(X.1D2e, java.lang.String):void");
    }

    public static void LIZ(FamiliarRecommendRequestManager familiarRecommendRequestManager, Aweme aweme, boolean z, String str, String str2) {
        AwemeStatistics statistics;
        familiarRecommendRequestManager.getClass();
        if (aweme != null) {
            statistics = aweme.getStatistics();
        } else {
            statistics = null;
        }
        if (z) {
            if (statistics != null) {
                statistics.recommendCount++;
            }
        } else if (statistics != null && statistics.recommendCount >= 1 && statistics != null) {
            statistics.recommendCount--;
        }
        if (aweme != null) {
            aweme.setStatistics(statistics);
        }
        C1D34 c1d34 = new C1D34();
        c1d34.LIZ = aweme;
        c1d34.LIZIZ = Boolean.valueOf(z);
        if (str == null) {
            str = "";
        }
        c1d34.LIZJ = str;
        if (str2 == null) {
            str2 = "";
        }
        c1d34.LIZLLL = str2;
        C2253641D2p.LIZIZ.LJJLI(c1d34, false);
    }
}
