package com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive;

import X.C0FF8;
import X.C0XNL;
import X.C1373505Ja;
import X.C1382170lxk;
import X.C15NY;
import X.C1730050v0q;
import X.C1734970v8m;
import X.C1735060v8v;
import X.C1737590vD0;
import X.C1754050vdY;
import X.C1754620veT;
import X.C1847660y4X;
import X.C1849310y7C;
import X.C20433714qi;
import X.C20553215Nv;
import X.C2245441Cnr;
import X.C2245451Cns;
import X.C2245971Coi;
import X.C559490LqC;
import X.InterfaceC1861020yQ5;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.hardware.Hardware;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLightFriendActivePushAniTimeSetting;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerViewStyle;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS172S1100000_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS82S2100000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class ScenarioSayHelloWidget extends BaseBannerView {
    public static final C2245451Cns Companion = new Object() { // from class: X.1Cns
    };
    public DmtTextView actionTv;
    public final FrameLayout activeIcon;
    public final CircleImageView avatarIv;
    public final DmtTextView chatIconTv;
    public ScenarioSayHelloContent curScenarioSayHelloContent;
    public final DmtTextView descriptionTv;
    public EntryLightInteractionConf entryConf;
    public boolean isLightEnable;
    public final View mContentView;
    public final View mRootView;
    public final DmtTextView nameTv;
    public InterfaceC1861020yQ5 streak;

    public boolean com_ss_android_ugc_aweme_im_sdk_notification_legacy_friendactive_ScenarioSayHelloWidget__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_im_sdk_notification_legacy_friendactive_ScenarioSayHelloWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public BannerViewStyle getBannerViewStyle() {
        return BannerViewStyle.PUSH;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowShow() {
        long jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        C1754050vdY.LJ().LJLJJL(jCurrentTimeMillis + jLongValue);
        mobPushEvent("show");
    }

    public ScenarioSayHelloWidget() {
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d1c09, this);
        this.mRootView = viewInflate;
        this.mContentView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.content);
        this.avatarIv = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.avatar_iv);
        this.nameTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.si5);
        this.chatIconTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dfx);
        this.descriptionTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ehv);
        this.actionTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u7_);
        this.activeIcon = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bfp);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS40S0100000_2(this, 2845));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.actionTv, new ACListenerS40S0100000_2(this, 2846));
    }

    public final String getSayHelloText() {
        int type;
        String fromSecUid;
        ScenarioSayHelloContent scenarioSayHelloContent = this.curScenarioSayHelloContent;
        if (scenarioSayHelloContent != null) {
            type = scenarioSayHelloContent.getType();
        } else {
            type = 0;
        }
        if (C2245441Cnr.LIZ() && type != 0) {
            this.isLightEnable = true;
            LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rec_hello_conv_");
            sb.append(type);
            String strRelease = StringBuilderCache.release(sb);
            ScenarioSayHelloContent scenarioSayHelloContent2 = this.curScenarioSayHelloContent;
            if (scenarioSayHelloContent2 != null) {
                fromSecUid = scenarioSayHelloContent2.getFromSecUid();
            } else {
                fromSecUid = null;
            }
            EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ = lightInteractionService.LJIIIIZZ(strRelease, fromSecUid);
            this.entryConf = entryLightInteractionConfLJIIIIZZ;
            CharSequence charSequenceLJIIIZ = lightInteractionService.LJIIIZ(entryLightInteractionConfLJIIIIZZ, this.actionTv.getLineHeight());
            if (TextUtils.isEmpty(charSequenceLJIIIZ)) {
                return AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f1112cf);
            }
            return charSequenceLJIIIZ.toString();
        }
        return AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f1112cf);
    }

    public final void bindChatIconState(IMUser iMUser) {
        String uid;
        if (iMUser != null) {
            uid = iMUser.getUid();
        } else {
            uid = null;
        }
        initNewStreak(C1754620veT.LIZJ(uid));
    }

    public final void clickBanner(View view) {
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            mobPushEvent("click");
            BaseBannerView.dismiss$default(this, false, false, new ALambdaS879S0100000_48(this, 292), 3, null);
        }
    }

    public final void sendHelloText(String str) {
        BaseBannerView.dismiss$default(this, false, false, new ALambdaS82S2100000_48(this, str, C2245971Coi.LIZ(), 4), 3, null);
    }

    private final void sayHello(String str) {
        if (C2245441Cnr.LIZ() && this.entryConf != null) {
            C0FF8 c0ff8 = new C0FF8();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = "";
            userRequestParam.LIZIZ = str;
            c0ff8.LIZ.LJ = "notify_online_friends";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
            IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS172S1100000_48(this, str, 11));
            return;
        }
        sendHelloText(str);
    }

    public final void clickBtn(View view) {
        String fromSecUid;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            mobPushEvent("click");
            AhaUtil.Companion.getClass();
            Hardware.LIZ.vibrate().getClass();
            C559490LqC.LIZIZ(25L);
            ScenarioSayHelloContent scenarioSayHelloContent = this.curScenarioSayHelloContent;
            if (scenarioSayHelloContent != null && (fromSecUid = scenarioSayHelloContent.getFromSecUid()) != null) {
                sayHello(fromSecUid);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        if (z) {
            mobPushEvent("slide_up");
            Keva keva = C1754050vdY.LJ().LIZ;
            keva.storeInt("key_last_scenario_push_upstorke_time", keva.getInt("key_last_scenario_push_upstorke_time", 0) + 1);
        } else {
            C1754050vdY.LJ().LIZ.storeInt("key_last_scenario_push_upstorke_time", 0);
            C1754050vdY.LJ().LIZ.storeLong("key_scenario_push_can_show_time", 0L);
        }
    }

    private final void initNewStreak(String str) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (str == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.y_m)) == null) {
            return;
        }
        if (this.streak == null) {
            this.streak = C20553215Nv.LIZIZ.LJIILLIIL();
        }
        StreakUIConfigParams.Companion.getClass();
        C1849310y7C c1849310y7C = new C1849310y7C();
        c1849310y7C.LIZ.setIconWidth(14);
        c1849310y7C.LIZ.setIconHeight(18);
        c1849310y7C.LIZ.setIcon2TextMargin(2);
        c1849310y7C.LIZ.setTextSizeDp(14);
        C15NY c15ny = new C15NY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, str, "inner_push", false, c1849310y7C.LIZ, 32);
        DmtTextView dmtTextView = this.chatIconTv;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.streak;
        if (interfaceC1861020yQ5 != null) {
            interfaceC1861020yQ5.setViewVisibility(0);
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        InterfaceC1861020yQ5 interfaceC1861020yQ52 = this.streak;
        if (interfaceC1861020yQ52 != null) {
            interfaceC1861020yQ52.LIZ(c15ny);
        }
    }

    private final void mobPushEvent(String str) {
        try {
            ScenarioSayHelloContent scenarioSayHelloContent = this.curScenarioSayHelloContent;
            if (scenarioSayHelloContent != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("lite_interaction_name", String.valueOf(scenarioSayHelloContent.getType()));
                linkedHashMap.put("chat_type", "hello_interaction");
                InnerPushMobParams innerPushMobParams = new InnerPushMobParams("", new LinkedHashMap(), "");
                innerPushMobParams.setActionType(str);
                innerPushMobParams.setExtra(linkedHashMap);
                innerPushMobParams.setBannerRequestId(getInnerPushRequestId());
                InnerPushService.createIInnerPushServicebyMonsterPlugin(false).logInnerPush(innerPushMobParams, scenarioSayHelloContent.getInnerPushMessage());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.fri1.sce14", "mpuse", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mobPushEvent error, ");
            sb.append(e);
            IMLog.i(StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void showBannerContent(BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof ScenarioSayHelloContent)) {
            return;
        }
        ScenarioSayHelloContent scenarioSayHelloContent = (ScenarioSayHelloContent) content;
        this.curScenarioSayHelloContent = scenarioSayHelloContent;
        this.chatIconTv.setVisibility(8);
        InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.streak;
        if (interfaceC1861020yQ5 != null) {
            interfaceC1861020yQ5.setViewVisibility(8);
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = "";
        c0ff8.LIZ.LIZIZ = scenarioSayHelloContent.getFromSecUid();
        FriendActivePushHandler.Companion.getClass();
        c0ff8.LIZJ(FriendActivePushHandler.tag);
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS520S0200000_48(this, scenarioSayHelloContent, 58));
    }

    public final void sendLightText(IMUser iMUser) {
        String strLIZ = C2245971Coi.LIZ();
        if (getLeftShowTime() > ImLightFriendActivePushAniTimeSetting.LIZ()) {
            LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
            C1735060v8v c1735060v8v = new C1735060v8v();
            c1735060v8v.LJFF(this.entryConf);
            c1735060v8v.LJIILIIL(iMUser.getUid());
            c1735060v8v.LJI(new C1734970v8m("click_inner_push", "message", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "hello_interaction")), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "hello_interaction")), null, false, false, null, null, false, null, null, null, null, null, null, null, 0, null, null, 1048560));
            c1735060v8v.LIZIZ(new C1737590vD0(this.actionTv, this.avatarIv));
            c1735060v8v.LJII(new C1382170lxk(true, 2));
            lightInteractionService.LIZJ(c1735060v8v.LIZ());
            DmtTextView dmtTextView = this.actionTv;
            if (dmtTextView != null) {
                TimonTransmit.android_view_View_postDelayed(dmtTextView, new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.ScenarioSayHelloWidget.sendLightText.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BaseBannerView.dismiss$default(ScenarioSayHelloWidget.this, false, false, AFLambdaS346S0000000_48.get$arr$(311), 3, null);
                    }
                }, ImLightFriendActivePushAniTimeSetting.LIZ());
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            getRootBannerView();
            C1847660y4X.LIZ(iMUser, context, strLIZ, AFLambdaS346S0000000_48.get$arr$(312));
            return;
        }
        BaseBannerView.dismiss$default(this, false, false, new ALambdaS573S0200000_48(this, iMUser, 40), 3, null);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        getRootBannerView();
        C1847660y4X.LIZ(iMUser, context2, strLIZ, new ALambdaS879S0100000_48(this, 293));
    }

    public static boolean com_ss_android_ugc_aweme_im_sdk_notification_legacy_friendactive_ScenarioSayHelloWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ScenarioSayHelloWidget scenarioSayHelloWidget, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(scenarioSayHelloWidget.com_ss_android_ugc_aweme_im_sdk_notification_legacy_friendactive_ScenarioSayHelloWidget__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, scenarioSayHelloWidget);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.fri1.sce14", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_friendactive_ScenarioSayHelloWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
