package com.ss.android.ugc.aweme.im.sdk.chat.messagecard.birthdaywishes;

import X.C0FF8;
import X.C0XNL;
import X.C1382170lxk;
import X.C1733930v76;
import X.C1734970v8m;
import X.C1735050v8u;
import X.C1735060v8v;
import X.C1737590vD0;
import X.C1744080vNT;
import X.C1748520vUd;
import X.C1748690vUu;
import X.C1847660y4X;
import X.C2245971Coi;
import X.C580930Mjg;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLightFriendActivePushAniTimeSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.messagecard.birthdaywishes.BirthDayWishPushContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActivePushHandler;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerViewStyle;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class BirthDayBannerWidget extends BaseBannerView {
    public final TextView action;
    public final CircleImageView avatar;
    public final View bannerView;
    public final CircleImageView birthdayIcon;
    public BirthDayWishPushContent content;
    public final TextView description;
    public final TextView name;
    public final TextView tag;

    public boolean com_ss_android_ugc_aweme_im_sdk_chat_messagecard_birthdaywishes_BirthDayBannerWidget__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_im_sdk_chat_messagecard_birthdaywishes_BirthDayBannerWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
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
        mobPushEvent("show");
    }

    public final void clickBanner() {
        BaseBannerView.dismiss$default(this, false, false, new ALambdaS879S0100000_48(this, 217), 3, null);
    }

    public BirthDayBannerWidget() {
        View bannerView = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d169a, this);
        this.bannerView = bannerView;
        this.avatar = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bannerView, R.id.avatar_iv);
        this.name = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bannerView, R.id.si5);
        this.description = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bannerView, R.id.ehv);
        TextView action = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bannerView, R.id.u7_);
        this.action = action;
        this.birthdayIcon = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bannerView, R.id.bz3);
        this.tag = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bannerView, R.id.rya);
        Intrinsics.checkNotNullExpressionValue(bannerView, "bannerView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(bannerView, new ACListenerS16S0200000_2(bannerView, this, 692));
        Intrinsics.checkNotNullExpressionValue(action, "action");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(action, new ACListenerS16S0200000_2(action, this, 693));
    }

    public final void clickBtn() {
        String secUid;
        String uid;
        String secUid2;
        String uid2;
        String fromSecUid;
        IMUser user;
        IMUser user2;
        IMUser user3;
        IMUser user4;
        LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
        BirthDayWishPushContent birthDayWishPushContent = this.content;
        if (birthDayWishPushContent != null && (user4 = birthDayWishPushContent.getUser()) != null) {
            secUid = user4.getSecUid();
        } else {
            secUid = null;
        }
        EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ = lightInteractionService.LJIIIIZZ("birthday_wish", secUid);
        C1733930v76 c1733930v76 = C1733930v76.LIZ;
        BirthDayWishPushContent birthDayWishPushContent2 = this.content;
        if (birthDayWishPushContent2 != null && (user3 = birthDayWishPushContent2.getUser()) != null) {
            uid = user3.getUid();
        } else {
            uid = null;
        }
        BirthDayWishPushContent birthDayWishPushContent3 = this.content;
        if (birthDayWishPushContent3 != null && (user2 = birthDayWishPushContent3.getUser()) != null) {
            secUid2 = user2.getSecUid();
        } else {
            secUid2 = null;
        }
        C1735060v8v c1735060v8v = new C1735060v8v();
        c1735060v8v.LJFF(entryLightInteractionConfLJIIIIZZ);
        BirthDayWishPushContent birthDayWishPushContent4 = this.content;
        if (birthDayWishPushContent4 != null && (user = birthDayWishPushContent4.getUser()) != null) {
            uid2 = user.getUid();
        } else {
            uid2 = null;
        }
        c1735060v8v.LJIILIIL(uid2);
        c1735060v8v.LIZIZ(new C1737590vD0(this.action, this.avatar));
        c1735060v8v.LJII(new C1382170lxk(true, 2));
        C1734970v8m c1734970v8m = new C1734970v8m((String) null, (String) null, 7);
        c1734970v8m.LIZ = "click_inner_push";
        c1734970v8m.LIZIZ = "message";
        c1734970v8m.LJ = "message";
        c1734970v8m.LIZJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "birthday_remind"));
        c1734970v8m.LIZLLL = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "birthday_remind"));
        c1735060v8v.LJI(c1734970v8m);
        C1735050v8u c1735050v8uLIZ = c1735060v8v.LIZ();
        View bannerView = this.bannerView;
        Intrinsics.checkNotNullExpressionValue(bannerView, "bannerView");
        C1744080vNT.LJI(bannerView, c1735050v8uLIZ, LinkScene.INNER_PUSH);
        c1733930v76.getClass();
        C1733930v76.LIZ(uid, secUid2, c1735050v8uLIZ);
        if (entryLightInteractionConfLJIIIIZZ != null) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = "";
            BirthDayWishPushContent birthDayWishPushContent5 = this.content;
            if (birthDayWishPushContent5 != null) {
                fromSecUid = birthDayWishPushContent5.getFromSecUid();
            } else {
                fromSecUid = null;
            }
            c0ff8.LIZ.LIZIZ = fromSecUid;
            FriendActivePushHandler.Companion.getClass();
            c0ff8.LIZJ(FriendActivePushHandler.tag);
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(c0ff8.LIZ, null);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            getRootBannerView();
            C1847660y4X.LIZ(iMUserLJIILJJIL, context, C2245971Coi.LIZ(), AFLambdaS346S0000000_48.get$arr$(269));
        }
        C580930Mjg.LIZJ(new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.messagecard.birthdaywishes.BirthDayBannerWidget.clickBtn.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BaseBannerView.dismiss$default(BirthDayBannerWidget.this, false, false, AFLambdaS346S0000000_48.get$arr$(270), 3, null);
            }
        }, ImLightFriendActivePushAniTimeSetting.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        if (z) {
            mobPushEvent("slide_up");
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void showBannerContent(final BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof BirthDayWishPushContent)) {
            return;
        }
        BirthDayWishPushContent birthDayWishPushContent = (BirthDayWishPushContent) content;
        this.content = birthDayWishPushContent;
        TimonTransmit.android_view_View_post(this.name, new Runnable() { // from class: X.1Cnz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.name.setText(((BirthDayWishPushContent) content).getTitle());
                this.a.description.setText(((BirthDayWishPushContent) content).getContent());
                String relationTag = ((BirthDayWishPushContent) content).getRelationTag();
                if (relationTag != null) {
                    this.a.tag.setText(relationTag);
                }
                this.a.bindAvatarIfNeed((BirthDayWishPushContent) content);
                FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.a.birthdayIcon);
                BannerInfo bannerInfo = content;
                frescoLoadParams.setCallerId("cause_BirthDayBannerWidget");
                frescoLoadParams.LIZLLL = ((BirthDayWishPushContent) bannerInfo).getBirthdayUrl();
                ImFrescoHelper.loadFresco(frescoLoadParams);
            }
        });
        View bannerView = this.bannerView;
        Intrinsics.checkNotNullExpressionValue(bannerView, "bannerView");
        C1744080vNT.LIZJ(bannerView, C1748520vUd.LIZLLL(birthDayWishPushContent.getUser()));
    }

    public final void bindAvatarIfNeed(BirthDayWishPushContent birthDayWishPushContent) {
        List<String> urlList;
        if (!TextUtils.isEmpty(birthDayWishPushContent.getImageUrl())) {
            ImFrescoHelper.LIZIZ(this.avatar, birthDayWishPushContent.getImageUrl(), "BirthDayBannerWidget0");
            return;
        }
        IMUser user = birthDayWishPushContent.getUser();
        if (user != null) {
            UrlModel avatarThumb = user.getAvatarThumb();
            if (avatarThumb != null) {
                urlList = avatarThumb.getUrlList();
            } else {
                urlList = null;
            }
            if (C1748690vUu.LIZIZ(urlList)) {
                ImFrescoHelper.LIZ(this.avatar, avatarThumb, "BirthDayBannerWidget2");
                return;
            } else {
                ImFrescoHelper.LIZ.getClass();
                ImFrescoHelper.LJJIL("BirthDayBannerWidget2", "");
                return;
            }
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = "";
        c0ff8.LIZ.LIZIZ = birthDayWishPushContent.getFromSecUid();
        FriendActivePushHandler.Companion.getClass();
        c0ff8.LIZJ(FriendActivePushHandler.tag);
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS926S0100000_42(this, 266));
    }

    public final void mobPushEvent(String str) {
        try {
            BirthDayWishPushContent birthDayWishPushContent = this.content;
            if (birthDayWishPushContent != null && !TextUtils.isEmpty("birthday_remind")) {
                Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "birthday_remind"), TuplesKt.to("chat_type", "birthday_remind"), TuplesKt.to("enter_from", C2245971Coi.LIZ()));
                InnerPushMobParams innerPushMobParams = new InnerPushMobParams("", new LinkedHashMap(), "");
                innerPushMobParams.setActionType(str);
                innerPushMobParams.setExtra(mapMutableMapOf);
                InnerPushService.createIInnerPushServicebyMonsterPlugin(false).logInnerPush(innerPushMobParams, birthDayWishPushContent.getInnerPushMessage());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mes2.bir.bir4", "mpuse", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mobPushEvent error, ");
            sb.append(e);
            IMLog.i(StringBuilderCache.release(sb));
        }
    }

    public static boolean com_ss_android_ugc_aweme_im_sdk_chat_messagecard_birthdaywishes_BirthDayBannerWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(BirthDayBannerWidget birthDayBannerWidget, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(birthDayBannerWidget.com_ss_android_ugc_aweme_im_sdk_chat_messagecard_birthdaywishes_BirthDayBannerWidget__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, birthDayBannerWidget);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mes2.bir.bir4", "com_ss_android_ugc_aweme_im_sdk_chat_messagecard_birthdaywishes_BirthDayBannerWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
