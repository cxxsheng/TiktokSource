package com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb;

import X.C0FF8;
import X.C0XNL;
import X.C1729700v0H;
import X.C1730050v0q;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1754620veT;
import X.C20433714qi;
import X.C20553215Nv;
import X.C2245271Cna;
import X.C2245441Cnr;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xrtc.proxy.IMXRtcProxyImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.IMFriendOnlinePushEmphasize;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActivePushHandler;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.experiment.ABImPushBannerBtnBgSettings;
import com.ss.android.ugc.aweme.im.service.experiment.ABImPushBannerUIOpt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.innerpush.api.banner.AvatarResType;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS1030S0100000_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS55S0100100_29;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FriendActiveNotificationWidgetNB extends BaseBannerViewNormative {
    public FriendActiveContent a;
    public IMUser b;
    public EntryLightInteractionConf c;
    public String d;
    public TransmitHandler e;
    public boolean f;
    public boolean g;
    public boolean h;
    public String i;
    public final Function0<Unit> j;
    public final FriendActiveNotificationWidgetNB$dismissRunnable$1 k;

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public Function0<Unit> getMRootViewClickListener() {
        return this.j;
    }

    public final void recordBtmInfo() {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        StartNodeInfo startNodeInfo = new StartNodeInfo();
        startNodeInfo.setType("inner_push");
        btmSDK.externalEvoke(startNodeInfo);
    }

    private final String getSayHelloUrl() {
        if (C2245441Cnr.LIZ()) {
            EntryLightInteractionConf entryLightInteractionConf = this.c;
            if (entryLightInteractionConf != null) {
                return entryLightInteractionConf.LJ();
            }
            return null;
        }
        FriendActiveContent friendActiveContent = this.a;
        if (friendActiveContent != null) {
            return friendActiveContent.getRemindActionText();
        }
        return null;
    }

    private final String getSayHelloText() {
        String remindActionText;
        String strLJFF = null;
        if (C2245441Cnr.LIZ()) {
            EntryLightInteractionConf entryLightInteractionConf = this.c;
            if (entryLightInteractionConf != null) {
                strLJFF = entryLightInteractionConf.LJFF();
            }
            if (!TextUtils.isEmpty(strLJFF)) {
                return strLJFF;
            }
        } else {
            FriendActiveContent friendActiveContent = this.a;
            if (friendActiveContent != null) {
                remindActionText = friendActiveContent.getRemindActionText();
            } else {
                remindActionText = null;
            }
            if (!TextUtils.isEmpty(remindActionText)) {
                FriendActiveContent friendActiveContent2 = this.a;
                if (friendActiveContent2 == null) {
                    return null;
                }
                return friendActiveContent2.getRemindActionText();
            }
        }
        return "打招呼";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowShow() {
        String uid;
        long jLongValue;
        IMUser iMUser = this.b;
        if (iMUser != null) {
            uid = iMUser.getUid();
        } else {
            uid = null;
        }
        String strLIZJ = C1754620veT.LIZJ(uid);
        C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        StreakUIConfigParams streakUIConfigParamsLIZLLL = c20553215Nv.LIZLLL(context, strLIZJ);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        c20553215Nv.LJII(strLIZJ, streakUIConfigParamsLIZLLL, context2, new ALambdaS1030S0100000_48(this, 8));
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        C1754050vdY.LJ().LJLJJL(jCurrentTimeMillis + jLongValue);
        super.onWindowShow();
    }

    public final void bindActionTv() {
        Integer launchRemindType;
        String remindActionText;
        String remindActionText2;
        String remindActionText3;
        InnerPushMessage innerPushMessage;
        FriendActiveContent friendActiveContent = this.a;
        String remindActionText4 = null;
        if (friendActiveContent != null) {
            launchRemindType = friendActiveContent.getLaunchRemindType();
            if (launchRemindType != null && launchRemindType.intValue() == 0) {
                return;
            }
        } else {
            launchRemindType = null;
        }
        if (launchRemindType != null && launchRemindType.intValue() == 2) {
            setTailLeftImgRes(R.drawable.__res_0x7f083223);
            this.h = true;
            return;
        }
        String str = "";
        if (launchRemindType == null) {
            return;
        }
        if (launchRemindType.intValue() == 1) {
            if (ABImPushBannerUIOpt.LIZ() == 1) {
                String sayHelloText = getSayHelloText();
                if (sayHelloText != null) {
                    str = sayHelloText;
                }
                EntryLightInteractionConf entryLightInteractionConf = this.c;
                if (entryLightInteractionConf != null) {
                    remindActionText4 = entryLightInteractionConf.LJ();
                }
                setTailText(str, remindActionText4, 0, true);
            } else if (ABImPushBannerUIOpt.LIZ() == 2) {
                EntryLightInteractionConf entryLightInteractionConf2 = this.c;
                if (entryLightInteractionConf2 != null) {
                    remindActionText4 = entryLightInteractionConf2.LIZIZ();
                }
                BaseBannerViewNormative.setTailCircleLayerImgRes$default(this, remindActionText4, 0, (String) ABImPushBannerBtnBgSettings.LIZ.getValue(), 2, null);
            } else if (ABImPushBannerUIOpt.LIZ() == 3) {
                EntryLightInteractionConf entryLightInteractionConf3 = this.c;
                if (entryLightInteractionConf3 != null) {
                    remindActionText4 = entryLightInteractionConf3.LIZIZ();
                }
                BaseBannerViewNormative.setTailCircleLayerImgRes$default(this, remindActionText4, 0, C2245271Cna.LIZ(this.c), 2, null);
            } else {
                String sayHelloText2 = getSayHelloText();
                if (sayHelloText2 != null) {
                    str = sayHelloText2;
                }
                Lazy lazy = IMFriendOnlinePushEmphasize.LIZ;
                FriendActiveContent friendActiveContent2 = this.a;
                if (friendActiveContent2 != null && (innerPushMessage = friendActiveContent2.getInnerPushMessage()) != null) {
                    remindActionText4 = innerPushMessage.getBusinessType();
                }
                BaseBannerViewNormative.setTailText$default(this, str, false, IMFriendOnlinePushEmphasize.LIZ(remindActionText4), 2, null);
            }
            this.g = true;
            return;
        }
        if (launchRemindType.intValue() == 3) {
            FriendActiveContent friendActiveContent3 = this.a;
            if (friendActiveContent3 != null) {
                remindActionText4 = friendActiveContent3.getRemindActionText();
            }
            if (!TextUtils.isEmpty(remindActionText4)) {
                FriendActiveContent friendActiveContent4 = this.a;
                if (friendActiveContent4 != null && (remindActionText3 = friendActiveContent4.getRemindActionText()) != null) {
                }
                BaseBannerViewNormative.setTailText$default(this, str, false, false, 6, null);
                this.g = true;
                return;
            }
            remindActionText3 = "邀请";
            str = remindActionText3;
            BaseBannerViewNormative.setTailText$default(this, str, false, false, 6, null);
            this.g = true;
            return;
        }
        if (launchRemindType.intValue() != 6) {
            return;
        }
        FriendActiveContent friendActiveContent5 = this.a;
        if (friendActiveContent5 != null && friendActiveContent5.isMissCallFeedRemind()) {
            FriendActiveContent friendActiveContent6 = this.a;
            if (friendActiveContent6 != null) {
                remindActionText4 = friendActiveContent6.getRemindActionText();
            }
            if (!TextUtils.isEmpty(remindActionText4)) {
                FriendActiveContent friendActiveContent7 = this.a;
                if (friendActiveContent7 != null && (remindActionText2 = friendActiveContent7.getRemindActionText()) != null) {
                }
                BaseBannerViewNormative.setTailText$default(this, str, false, false, 6, null);
                this.g = true;
                return;
            }
            remindActionText2 = "一起看";
            str = remindActionText2;
            BaseBannerViewNormative.setTailText$default(this, str, false, false, 6, null);
            this.g = true;
            return;
        }
        FriendActiveContent friendActiveContent8 = this.a;
        if (friendActiveContent8 != null && friendActiveContent8.isMissCallGameRemind()) {
            FriendActiveContent friendActiveContent9 = this.a;
            if (friendActiveContent9 != null) {
                remindActionText4 = friendActiveContent9.getRemindActionText();
            }
            if (!TextUtils.isEmpty(remindActionText4)) {
                FriendActiveContent friendActiveContent10 = this.a;
                if (friendActiveContent10 != null && (remindActionText = friendActiveContent10.getRemindActionText()) != null) {
                }
                BaseBannerViewNormative.setTailText$default(this, str, false, false, 6, null);
                this.g = true;
                return;
            }
            remindActionText = "一起玩";
            str = remindActionText;
            BaseBannerViewNormative.setTailText$default(this, str, false, false, 6, null);
            this.g = true;
            return;
        }
        setTailLeftImgRes(R.drawable.__res_0x7f083223);
        this.h = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams providerMobParams() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb.FriendActiveNotificationWidgetNB.providerMobParams():com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb.FriendActiveNotificationWidgetNB$dismissRunnable$1] */
    public FriendActiveNotificationWidgetNB(IInnerPushHandler handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f = true;
        this.j = new ALambdaS879S0100000_48(this, 294);
        this.k = new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb.FriendActiveNotificationWidgetNB$dismissRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BaseBannerView.dismiss$default(this.a, false, false, AFLambdaS346S0000000_48.get$arr$(316), 3, null);
            }
        };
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.fri1.nb.FriendActiveNotificationWidgetNB", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_friendactive_nb_FriendActiveNotificationWidgetNB_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final void bindBannerContent(BannerInfo content) {
        IIMXRtcProxy iIMXRtcProxyLJJJLZIJ;
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof FriendActiveContent)) {
            return;
        }
        FriendActiveContent friendActiveContent = (FriendActiveContent) content;
        this.a = friendActiveContent;
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = "";
        c0ff8.LIZ.LIZIZ = friendActiveContent.getFromSecUid();
        FriendActivePushHandler.Companion.getClass();
        c0ff8.LIZJ(FriendActivePushHandler.tag);
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS932S0100000_48(this, 226));
        if (friendActiveContent.isMissCallRemind() && (iIMXRtcProxyLJJJLZIJ = IMXRtcProxyImpl.LJJJLZIJ()) != null) {
            iIMXRtcProxyLJJJLZIJ.LJIJJ(Long.valueOf(friendActiveContent.getRoomId()), Long.valueOf(friendActiveContent.getLastCallTime()), friendActiveContent.getFromSecUid());
        }
        setTailTextClickListener(new ALambdaS1030S0100000_48(this, 6));
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowDismiss(boolean z) {
        String uid;
        C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
        IMUser iMUser = this.b;
        if (iMUser != null) {
            uid = iMUser.getUid();
        } else {
            uid = null;
        }
        c20553215Nv.LJJIIJ(C1754620veT.LIZJ(uid));
        super.onWindowDismiss(z);
        if (z) {
            C1754050vdY.LJ().LIZ();
        } else {
            C1754050vdY.LJ().LIZ.storeInt("key_last_scenario_push_online_time", 0);
            C1754050vdY.LJ().LIZ.storeLong("key_online_push_can_show_time", 0L);
        }
        TransmitHandler transmitHandler = this.e;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, this.k);
        }
    }

    public final void LIZ(IMUser iMUser) {
        String secUid;
        String uid;
        String title;
        this.b = iMUser;
        LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
        UrlModel avatarThumb = null;
        if (iMUser != null) {
            secUid = iMUser.getSecUid();
        } else {
            secUid = null;
        }
        this.c = lightInteractionService.LJIIIIZZ("click_inner_push", secUid);
        if (iMUser != null) {
            uid = iMUser.getUid();
        } else {
            uid = null;
        }
        String strLIZJ = C1754620veT.LIZJ(uid);
        this.i = strLIZJ;
        C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        StreakUIConfigParams streakUIConfigParamsLIZLLL = c20553215Nv.LIZLLL(context, strLIZJ);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        c20553215Nv.LJJIJIIJI(streakUIConfigParamsLIZLLL, strLIZJ, context2, new ALambdaS1030S0100000_48(this, 7));
        c20553215Nv.LJJIJL(strLIZJ, new ALambdaS520S0200000_48(this, iMUser, 59));
        setAvatarSmallIconPaintGreen(true);
        FriendActiveContent friendActiveContent = this.a;
        if (friendActiveContent != null) {
            if (iMUser != null) {
                title = C1729700v0H.LJIILL(iMUser, true, "app_push.name.friend_online", null);
            } else {
                title = null;
            }
            if (TextUtils.isEmpty(title) && (title = friendActiveContent.getTitle()) == null) {
                title = "你的好友";
            }
            this.d = title;
            if (title == null) {
                title = "";
            }
            BaseBannerViewNormative.setTitleMain$default(this, title, 0, 2, null);
            BaseBannerViewNormative.setDescriptionMain$default(this, friendActiveContent.getContent(), false, 0, 6, null);
            String imageUrl = friendActiveContent.getImageUrl();
            if (imageUrl != null && imageUrl.length() != 0) {
                BaseBannerViewNormative.setAvatarLeftImgRes$default(this, friendActiveContent.getImageUrl(), (AvatarResType) null, "FriendActiveNotificationWidgetNB1", 2, (Object) null);
            } else {
                if (iMUser != null) {
                    avatarThumb = iMUser.getAvatarThumb();
                }
                setAvatarLeftImgRes(avatarThumb, "FriendActiveNotificationWidgetNB2");
            }
            bindActionTv();
        }
    }

    public final void checkCallIsAlive(FriendActiveContent friendActiveContent, Function1<? super Boolean, Unit> function1) {
        IIMXRtcProxy iIMXRtcProxyLJJJLZIJ = IMXRtcProxyImpl.LJJJLZIJ();
        if (iIMXRtcProxyLJJJLZIJ != null && iIMXRtcProxyLJJJLZIJ.LJIIJJI() && friendActiveContent.getRoomId() != 0 && friendActiveContent.getRoomId() == iIMXRtcProxyLJJJLZIJ.LJIIJ()) {
            long roomId = friendActiveContent.getRoomId();
            IIMXRtcProxy xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy();
            if (xrtcProxy != null) {
                xrtcProxy.LJJIJIIJIL(String.valueOf(roomId), null, new ALambdaS55S0100100_29(this, roomId, 8));
            }
            function1.invoke(Boolean.TRUE);
            return;
        }
        function1.invoke(Boolean.FALSE);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r19, android.view.View r20, android.view.View r21) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb.FriendActiveNotificationWidgetNB.LIZIZ(java.lang.String, android.view.View, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0219  */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(final com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb.FriendActiveNotificationWidgetNB r12, boolean r13, boolean r14, boolean r15, android.view.View r16, android.view.View r17, int r18) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb.FriendActiveNotificationWidgetNB.LIZJ(com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.nb.FriendActiveNotificationWidgetNB, boolean, boolean, boolean, android.view.View, android.view.View, int):void");
    }
}
