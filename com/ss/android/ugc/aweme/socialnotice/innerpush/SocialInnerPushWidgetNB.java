package com.ss.android.ugc.aweme.socialnotice.innerpush;

import X.C0XNL;
import X.C1754620veT;
import X.C19362310iI;
import X.C20553215Nv;
import X.C2245181CnR;
import X.RunnableC2244511CmM;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.push.PushBody;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService;
import com.ss.android.ugc.aweme.im.service.service.ILightInteractionService;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.ab.BannerPlatformExp;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1030S0100000_48;
import kotlin.jvm.internal.ALambdaS3S3300000_48;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class SocialInnerPushWidgetNB extends BaseBannerViewNormative {
    public final BaseNotice a;
    public TransmitHandler b;
    public SocialNotificationContent c;
    public int d;
    public EntryLightInteractionConf e;
    public final Lazy f;
    public final Function3<? super View, ? super View, ? super View, Unit> g;
    public final Function3<? super View, ? super View, ? super View, Unit> h;
    public final Function0<Unit> i;
    public final RunnableC2244511CmM j;

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public Function0<Unit> getMRootViewClickListener() {
        return this.i;
    }

    public final BaseNotice getNotice() {
        return this.a;
    }

    public final boolean getReplaceLight() {
        return ((Boolean) this.f.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final NormativeBannerMobParams providerMobParams() {
        IInnerPushService iInnerPushService = C2245181CnR.LIZ;
        InnerPushMessage message = null;
        InnerPushMobParams innerPushMobParamsLIZJ = C2245181CnR.LIZJ(this.c, "", getInnerPushRequestId(), null, false, "");
        NormativeBannerMobParams normativeBannerMobParams = new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
        SocialNotificationContent socialNotificationContent = this.c;
        InnerPushMessage message2 = null;
        if (socialNotificationContent != null) {
            message = socialNotificationContent.getMessage();
        }
        normativeBannerMobParams.setInnerPushMessage(message);
        normativeBannerMobParams.setGeneralParams(innerPushMobParamsLIZJ.getExtra());
        BannerPlatformExp bannerPlatformExp = BannerPlatformExp.INSTANCE;
        SocialNotificationContent socialNotificationContent2 = this.c;
        if (socialNotificationContent2 != null) {
            message2 = socialNotificationContent2.getMessage();
        }
        normativeBannerMobParams.setUseNewMobRule(bannerPlatformExp.accessedPlatform(message2));
        return normativeBannerMobParams;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowShow() {
        String fromUserId;
        InnerPushMessage message;
        PushBody pushBody;
        JSONObject jSONObject;
        int type;
        SocialNotificationContent socialNotificationContent = this.c;
        if (socialNotificationContent != null && socialNotificationContent.getNeedReportMetrics()) {
            IExternalInnerPushService innerPushService = IMProxy.get().getInnerPushService();
            SocialNotificationContent socialNotificationContent2 = this.c;
            if (socialNotificationContent2 != null) {
                type = socialNotificationContent2.getType();
            } else {
                type = -1;
            }
            innerPushService.LJIL(type);
        }
        SocialNotificationContent socialNotificationContent3 = this.c;
        String string = null;
        if (socialNotificationContent3 != null) {
            fromUserId = socialNotificationContent3.getFromUserId();
        } else {
            fromUserId = null;
        }
        String strLIZJ = C1754620veT.LIZJ(fromUserId);
        C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        StreakUIConfigParams streakUIConfigParamsLIZLLL = c20553215Nv.LIZLLL(context, strLIZJ);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        c20553215Nv.LJII(strLIZJ, streakUIConfigParamsLIZLLL, context2, new ALambdaS1030S0100000_48(this, 33));
        try {
            SocialNotificationContent socialNotificationContent4 = this.c;
            if (socialNotificationContent4 != null && (message = socialNotificationContent4.getMessage()) != null && (pushBody = message.getPushBody()) != null && (jSONObject = pushBody.f8107t) != null) {
                string = JSONObjectProtectorUtils.getString(jSONObject, "event_type");
            }
            if (Intrinsics.areEqual(string, "mate_apply")) {
                C19362310iI.LIZIZ.LJIIIZ(1);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.soc.inn.soc13", "owis", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        super.onWindowShow();
    }

    public final void bindAvatarIcon(int i) {
        BaseBannerViewNormative.setAvatarIconImgRes$default(this, i, 0, 2, (Object) null);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowDismiss(boolean z) {
        String fromUserId;
        TransmitHandler transmitHandler = this.b;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, this.j);
        }
        C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
        SocialNotificationContent socialNotificationContent = this.c;
        if (socialNotificationContent != null) {
            fromUserId = socialNotificationContent.getFromUserId();
        } else {
            fromUserId = null;
        }
        c20553215Nv.LJJIIJ(C1754620veT.LIZJ(fromUserId));
        super.onWindowDismiss(z);
    }

    public final boolean LIZLLL(SocialNotificationContent socialNotificationContent) {
        String extLiteInteractionSource;
        if (socialNotificationContent == null || socialNotificationContent.getType() != 99 || socialNotificationContent.getExtLiteInteraction() != 1 || StringUtils.isEmpty(socialNotificationContent.getExtLiteInteractionSource())) {
            return false;
        }
        ILightInteractionService interactionService = IMProxy.get().getInteractionService();
        SocialNotificationContent socialNotificationContent2 = this.c;
        if (socialNotificationContent2 == null || (extLiteInteractionSource = socialNotificationContent2.getExtLiteInteractionSource()) == null) {
            extLiteInteractionSource = "click_inner_push";
        }
        EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ = interactionService.LJIIIIZZ(extLiteInteractionSource, socialNotificationContent.getFromSecUid());
        this.e = entryLightInteractionConfLJIIIIZZ;
        if (entryLightInteractionConfLJIIIIZZ == null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.inn.soc13", "com_ss_android_ugc_aweme_socialnotice_innerpush_SocialInnerPushWidgetNB_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:247:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:248:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ab  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindBannerContent(com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo r23) {
        /*
            Method dump skipped, instructions count: 1344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInnerPushWidgetNB.bindBannerContent(com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1CmM] */
    public SocialInnerPushWidgetNB(BaseNotice baseNotice, AbsBaseInnerPushHandler handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.a = baseNotice;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 789));
        this.i = new ALambdaS879S0100000_48(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID);
        this.h = new ALambdaS1030S0100000_48(this, 30);
        this.g = new ALambdaS1030S0100000_48(this, 31);
        this.j = new Runnable() { // from class: X.1CmM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BaseBannerView.dismiss$default(this.a, false, false, null, 7, null);
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x020c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r19, android.view.View r20, int r21) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInnerPushWidgetNB.LIZ(android.view.View, android.view.View, int):void");
    }

    public final void LIZJ(View view, View view2, String str, String str2) {
        if (str == null) {
            return;
        }
        String innerPushEnterFrom = IMProxy.get().getInnerPushService().getInnerPushEnterFrom();
        if (this.e != null) {
            IMProxy.get().getContactService().LJJJJZI("", str, "visitor_push", true, new ALambdaS3S3300000_48(this, str2, view, view2, innerPushEnterFrom, str, 2));
            return;
        }
        IExternalInnerPushService innerPushService = IMProxy.get().getInnerPushService();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        innerPushService.LJJIIZI(context, str, "visitor_push", null, null, null, str2, getRootBannerView());
    }
}
