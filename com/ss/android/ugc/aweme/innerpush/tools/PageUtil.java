package com.ss.android.ugc.aweme.innerpush.tools;

import X.C03HC;
import X.C21337418Vl;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.INotificationManager;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushIgnoreCheckSituations;
import com.ss.android.ugc.aweme.main.IMainActivity;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class PageUtil {
    public static final PageUtil INSTANCE = new PageUtil();
    public static final ArrayList<String> dyPayPageList = CollectionsKt__CollectionsKt.arrayListOf("com.android.ttcjpaysdk.outer.pay.view.OuterPayLoginContainerActivity", "com.android.ttcjpaysdk.bdpay.counter.outer.CJPayOuterCounterActivity", "com.android.ttcjpaysdk.bdpay.paymentmethod.ui.PaymentMethodActivity", "com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity", "com.android.ttcjpaysdk.bdpay.counter.outer.NewOuterCounterActivity", "com.android.ttcjpaysdk.thirdparty.front.counter.dypay.activity.DyPayStandardActivity", "com.ss.android.ugc.aweme.cjpay.DyPayRooterActivity", "com.ss.android.ugc.aweme.cjpay.NfcRooterActivity", "com.android.ttcjpaysdk.ocr.activity.CJPayOCRBankCardActivity", "com.android.ttcjpaysdk.ocr.activity.CJPayOCRIDCardActivity", "com.android.ttcjpaysdk.ocr.activity.CJPayOCRIdentityActivity", "com.android.ttcjpaysdk.ocr.activity.CJPayOCRActivity");
    public static final Lazy imService$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS344S0000000_46.get$arr$(361));

    public final Activity getCurrentActivity() {
        return AppMonitor.INSTANCE.getCurrentActivity();
    }

    private final IIMService getImService() {
        return (IIMService) imService$delegate.getValue();
    }

    public final boolean isInHalfChatRoom() {
        getCurrentActivity();
        return NotificationManager.LIZ().LJJIIJZLJL();
    }

    public final boolean isInPublishPage() {
        return NotificationManager.LIZ().LJJJLL(getCurrentActivity());
    }

    public final boolean isShakeAShakePushShowing() {
        return ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getInnerPushService().LJIILLIIL();
    }

    public final boolean isChatThemePage() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        String localClassName = currentActivity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        return StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "im.business.chatthemesettingpge.ChatThemeSettingActivity", false, 2, (Object) null);
    }

    public final boolean isDYPayPage() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        return dyPayPageList.contains(currentActivity.getClass().getName());
    }

    public final boolean isFilePreviewPage() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        String localClassName = currentActivity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        return StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "im.business.filepreviewpage.FilePreviewActivity", false, 2, (Object) null);
    }

    public final boolean isHuolongguoGroupRedPacketActivity() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        String localClassName = currentActivity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        return StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "HuolongguoRedPacketActivity", false, 2, (Object) null);
    }

    public final boolean isInFansDetailActivity() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        String localClassName = currentActivity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        return StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "socialnotice.fans.FansDetailActivity", false, 2, (Object) null);
    }

    public final boolean isInFormatPage() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        String localClassName = currentActivity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        return StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "com.bytedance.android.formatimpl.enterroom.FormatPlayActivity", false, 2, (Object) null);
    }

    public final boolean isInFormatVoiceChatPage() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        String localClassName = currentActivity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        return StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "com.bytedance.android.formatimpl.profit.FormatVoiceChatActivity", false, 2, (Object) null);
    }

    public final boolean isInLivePlay() {
        String localClassName;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null || (localClassName = currentActivity.getLocalClassName()) == null) {
            return false;
        }
        return StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "live.LivePlayActivity", false, 2, (Object) null);
    }

    public final boolean isInNotificationDetailActivity() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        String localClassName = currentActivity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        return StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "socialnotice.view.activity.NotificationDetailActivity", false, 2, (Object) null);
    }

    public final boolean isInRedPackActivity() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        return NotificationManager.LIZ().isInRedPacket(currentActivity);
    }

    public final boolean isInRelationSelectActivity() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        String localClassName = currentActivity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        return StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "im.sdk.relations.RelationSelectActivity", false, 2, (Object) null);
    }

    public final boolean isInSocialGame() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        String localClassName = currentActivity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "com.minigame.social.SocialZoomActivity", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public final boolean isInUrgeDetailPage() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        String localClassName = currentActivity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        return StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "notification.UrgeDetailActivityV2", false, 2, (Object) null);
    }

    public final boolean isLegouChatPage() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        String localClassName = currentActivity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        return StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "homepage.message.activity.LegouMessageChatPageActivity", false, 2, (Object) null);
    }

    public final boolean isTwiceVerifyShowing() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        String localClassName = currentActivity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        return StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "com.bytedance.sdk.account.twice_verify.TwiceVerifyWebActivity", false, 2, (Object) null);
    }

    public final boolean isAntiAddictionShowing() {
        try {
            if (!ComplianceServiceProvider.antiAddictionService().LJJJJZI()) {
                if (!ComplianceServiceProvider.antiAddictionService().LJJJJL()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.t.pag16", "isantadd1sho5", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public final boolean isChatCalling() {
        IIMXRtcProxy xrtcProxy;
        IIMMainProxy imMainProxy;
        IIMXRtcProxy xrtcProxy2;
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        IIMMainProxy imMainProxy2 = iIMServiceCreateIIMServicebyMonsterPlugin.getImMainProxy();
        if (imMainProxy2 == null || (xrtcProxy = imMainProxy2.getXrtcProxy()) == null || !xrtcProxy.LJIIJJI() || (imMainProxy = iIMServiceCreateIIMServicebyMonsterPlugin.getImMainProxy()) == null || (xrtcProxy2 = imMainProxy.getXrtcProxy()) == null || xrtcProxy2.LIZ()) {
            return false;
        }
        return true;
    }

    public final CheckResult canShowInnerNotification() {
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return new CheckResult(false, "teen_mode");
        }
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return new CheckResult(false, "error");
        }
        INotificationManager iNotificationManagerLIZ = NotificationManager.LIZ();
        if (!iNotificationManagerLIZ.LJIIL(currentActivity) && !iNotificationManagerLIZ.LJJIII(currentActivity)) {
            if (NotificationManager.LIZ().LJJIL(currentActivity)) {
                return new CheckResult(false, "media_choose");
            }
            Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
            C21337418Vl value = C03HC.LIZ().LIZIZ.getValue();
            if (value != null && value.LIZ && !getImService().getExperimentService().LJII()) {
                return new CheckResult(false, "splash_ad");
            }
            return new CheckResult(true, "");
        }
        return new CheckResult(false, "im_scene");
    }

    public final boolean isMainActivity(Activity activity) {
        return activity instanceof IMainActivity;
    }

    public final CheckResult canShowInnerNotification(InnerPushIgnoreCheckSituations[] ignoreCheckSituations) {
        Intrinsics.checkNotNullParameter(ignoreCheckSituations, "ignoreCheckSituations");
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return new CheckResult(false, "teen_mode");
        }
        INotificationManager iNotificationManagerLIZ = NotificationManager.LIZ();
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return new CheckResult(false, "error");
        }
        if ((iNotificationManagerLIZ.LJIIL(currentActivity) || iNotificationManagerLIZ.LJJIII(currentActivity)) && !ArraysKt___ArraysKt.contains(ignoreCheckSituations, InnerPushIgnoreCheckSituations.MESSAGE)) {
            return new CheckResult(false, "im_scene");
        }
        if (iNotificationManagerLIZ.LJJIL(currentActivity)) {
            return new CheckResult(false, "media_choose");
        }
        Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
        C21337418Vl value = C03HC.LIZ().LIZIZ.getValue();
        if (value != null && value.LIZ && !getImService().getExperimentService().LJII()) {
            return new CheckResult(false, "splash_ad");
        }
        return new CheckResult(true, "");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isLivePlaying(android.app.Activity r7, boolean r8) {
        /*
            r6 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r4 = 0
            r3 = 2
            java.lang.String r5 = "getLocalClassName(...)"
            r2 = 0
            if (r8 != 0) goto L1b
            java.lang.String r1 = r7.getLocalClassName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            java.lang.String r0 = "live.LivePlayActivity"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r2, r3, r4)
            if (r0 != 0) goto L6e
        L1b:
            java.lang.String r1 = r7.getLocalClassName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            java.lang.String r0 = "live.LiveBroadcastActivity"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r2, r3, r4)
            if (r0 != 0) goto L6e
            java.lang.String r1 = r7.getLocalClassName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            java.lang.String r0 = "live.TransparentLiveBroadcastActivity"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r2, r3, r4)
            if (r0 != 0) goto L6e
            java.lang.String r1 = r7.getLocalClassName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            java.lang.String r0 = "detail.ui.LiveDetailActivity"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r2, r3, r4)
            if (r0 != 0) goto L6e
            java.lang.String r1 = r7.getLocalClassName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            java.lang.String r0 = "live.LiveShortVideoActivity"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r2, r3, r4)
            if (r0 != 0) goto L6e
            java.lang.String r1 = r7.getLocalClassName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            java.lang.String r0 = "live.LiveBgBroadcastActivity"
            boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r2, r3, r4)
            if (r0 == 0) goto L6f
            r0 = -1
            boolean r0 = X.C928740aAP.LIZIZ(r0)
            if (r0 != 0) goto L6f
        L6e:
            r2 = 1
        L6f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.innerpush.tools.PageUtil.isLivePlaying(android.app.Activity, boolean):boolean");
    }
}
