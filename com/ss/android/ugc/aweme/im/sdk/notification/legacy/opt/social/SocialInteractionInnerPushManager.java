package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.social;

import X.C116P;
import X.C1754270vdu;
import X.C2245831CoU;
import X.C2246801Cq3;
import X.InterfaceC205053155k;
import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPushInLiveExperiment;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialNotificationContent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

/* loaded from: classes44.dex */
public final class SocialInteractionInnerPushManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS346S0000000_48.get$arr$(340));

    public static boolean LIZJ() {
        AccountProxyService.loginService().LJJI("SocialInteractionInnerPushManager shouldShowInnerPush 开始判断");
        AccountProxyService.loginService().LJJI("SocialInteractionInnerPushManager shouldAddToTempList 开始判断");
        AccountProxyService.loginService().LJJI("SocialInteractionInnerPushManager shouldAddToTempList 判断成功");
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        if (C2246801Cq3.LJI()) {
            AccountProxyService.loginService().LJJI("SocialInteractionInnerPushManager enableAggregate true");
            return false;
        }
        if (!((IInnerPushService) LIZ.getValue()).checkShowNotification().getPass()) {
            AccountProxyService.loginService().LJJI("SocialInteractionInnerPushManager checkShowNotification false");
            return false;
        }
        AccountProxyService.loginService().LJJI("SocialInteractionInnerPushManager shouldShowInnerPush 判断成功");
        return true;
    }

    public static boolean LIZIZ() {
        boolean z;
        IIMXRtcProxy xrtcProxy;
        IIMMainProxy proxy;
        IIMXRtcProxy xrtcProxy2;
        AccountProxyService.loginService().LJJI("SocialInteractionInnerPushManager shouldShowAssembleInnerPush 开始判断");
        if (!InnerPushService.createIInnerPushServicebyMonsterPlugin(false).shouldAddToAssembleList().getPass()) {
            AccountProxyService.loginService().LJJI("SocialInteractionInnerPushManager shouldAddToAssembleList false");
            return false;
        }
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            return false;
        }
        C2246801Cq3 c2246801Cq3 = C2246801Cq3.LIZ;
        if (((Number) ImPushInLiveExperiment.LIZ.getValue()).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (C2246801Cq3.LJIJ(topActivity, z)) {
            AccountProxyService.loginService().LJJI("SocialInteractionInnerPushManager isLivePlaying true");
            return false;
        }
        if (!((IInnerPushService) LIZ.getValue()).checkShowNotification().getPass()) {
            AccountProxyService.loginService().LJJI("SocialInteractionInnerPushManager checkShowNotification false");
            return false;
        }
        if (NotificationManager.LIZ().LJJJLL(ActivityStack.getTopActivity())) {
            AccountProxyService.loginService().LJJI("SocialInteractionInnerPushManager isInPublishPage true");
            return false;
        }
        IIMMainProxy proxy2 = C1754270vdu.LIZ().getProxy();
        if (proxy2 != null && (xrtcProxy = proxy2.getXrtcProxy()) != null && xrtcProxy.LJIIJJI() && (proxy = C1754270vdu.LIZ().getProxy()) != null && (xrtcProxy2 = proxy.getXrtcProxy()) != null && !xrtcProxy2.LIZ()) {
            AccountProxyService.loginService().LJJI("SocialInteractionInnerPushManager isChatCalling true");
            return false;
        }
        Activity topActivity2 = ActivityStack.getTopActivity();
        if (topActivity2 != null && NotificationManager.LIZ().isInRedPacket(topActivity2)) {
            AccountProxyService.loginService().LJJI("SocialInteractionInnerPushManager isInRedPackActivity true");
            return false;
        }
        if (C2245831CoU.LIZLLL()) {
            AccountProxyService.loginService().LJJI("SocialInteractionInnerPushManager isShakeAShakePushShowing true");
            return false;
        }
        AccountProxyService.loginService().LJJI("SocialInteractionInnerPushManager shouldShowAssembleInnerPush 判断成功");
        return true;
    }

    public static void LIZ(SocialNotificationContent socialNotificationContent, final DuxTextView duxTextView, final Function1 function1) {
        String fromUserId;
        String fromSecUid;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC205053155k follow = platformAbility.getFollow();
        C116P c116p = null;
        if (socialNotificationContent != null) {
            fromUserId = socialNotificationContent.getFromUserId();
            fromSecUid = socialNotificationContent.getFromSecUid();
        } else {
            fromUserId = null;
            fromSecUid = null;
        }
        platformAbility.getRelation().LJJJJZ();
        platformAbility.getRelation().LJIL();
        if (duxTextView != null) {
            c116p = new C116P() { // from class: X.0FOk
                @Override // X.C116P
                public final void LIZIZ(String str) {
                }

                @Override // X.C116P
                public final void LIZ() {
                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), C0FEA.LIZ(R.string.__res_0x7f113ff1));
                    DuxTextView duxTextView2 = duxTextView;
                    duxTextView2.setText(C0FEA.LIZ(R.string.__res_0x7f113fff));
                    duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView2.getContext(), R.color.__res_0x7f060192));
                }

                @Override // X.C116P
                public final void LIZJ() {
                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), C0FEA.LIZ(R.string.__res_0x7f113ff2));
                    DuxTextView duxTextView2 = duxTextView;
                    duxTextView2.setText(C0FEA.LIZ(R.string.__res_0x7f113ffe));
                    duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView2.getContext(), R.color.__res_0x7f060192));
                }

                @Override // X.C116P
                public final void onFailed(Exception exc) {
                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), C0FEA.LIZ(R.string.__res_0x7f113ff0));
                    Function1<View, Unit> function12 = function1;
                    if (function12 != null) {
                        ViewExtensionFunctionsKt.onDebounceClick(500L, duxTextView, function12);
                    }
                }
            };
        }
        follow.LIZ(fromUserId, fromSecUid, 1, 35, -1, 1, null, c116p);
    }
}
