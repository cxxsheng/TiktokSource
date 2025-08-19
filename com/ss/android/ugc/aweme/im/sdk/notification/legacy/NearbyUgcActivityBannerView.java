package com.ss.android.ugc.aweme.im.sdk.notification.legacy;

import X.C0XNL;
import X.C1109590es6;
import Y.ACListenerS50S0100000_13;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerViewStyle;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class NearbyUgcActivityBannerView extends BaseBannerView {
    public static final C1109590es6 Companion = new Object() { // from class: X.0es6
    };
    public NearbyUgcActInfo mContent;
    public final SmartImageView mCoverImage;
    public final View mRootView;
    public final TextView mSubtitle;
    public final TextView mTitle;

    public boolean com_ss_android_ugc_aweme_im_sdk_notification_legacy_NearbyUgcActivityBannerView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_im_sdk_notification_legacy_NearbyUgcActivityBannerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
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
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_publish_rereward_guide", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "in_app_push"), TuplesKt.to("activity_name", "ugc_publish_v2")), "com.ss.android.ugc.aweme.im.sdk.notification.legacy.NearbyUgcActivityBannerView", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.NearbyUgcActivityBannerView", "onWindowShow", "()V", "0");
        reportSpecInnerPush("show", "nearby_ugc");
    }

    public final void recordBtmInfo() {
        String schema;
        NearbyUgcActInfo nearbyUgcActInfo = this.mContent;
        if (nearbyUgcActInfo != null && nearbyUgcActInfo.getSchema() != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            StartNodeInfo startNodeInfo = new StartNodeInfo();
            startNodeInfo.setType("inner_push");
            JSONObject extraInfo = startNodeInfo.getExtraInfo();
            NearbyUgcActInfo nearbyUgcActInfo2 = this.mContent;
            if (nearbyUgcActInfo2 != null) {
                schema = nearbyUgcActInfo2.getSchema();
            } else {
                schema = null;
            }
            extraInfo.putOpt("schema", schema);
            btmSDK.externalEvoke(startNodeInfo);
        }
    }

    public NearbyUgcActivityBannerView() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1bb3, this);
        this.mRootView = viewInflate;
        this.mCoverImage = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b3);
        this.mTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_title);
        this.mSubtitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_subtitle);
        if (viewInflate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS50S0100000_13(this, 191));
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        if (z) {
            mobClick("close");
            reportSpecInnerPush("slide_up", "nearby_ugc");
        }
    }

    public final void mobClick(String str) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_publish_rereward_guide", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "in_app_push"), TuplesKt.to("activity_name", "ugc_publish_v2"), TuplesKt.to("click_method", str)), "com.ss.android.ugc.aweme.im.sdk.notification.legacy.NearbyUgcActivityBannerView", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.NearbyUgcActivityBannerView", "mobClick", "(Ljava/lang/String;)V", "0");
        reportSpecInnerPush("click", "nearby_ugc");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void showBannerContent(BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof NearbyUgcActInfo)) {
            return;
        }
        NearbyUgcActInfo nearbyUgcActInfo = (NearbyUgcActInfo) content;
        this.mContent = nearbyUgcActInfo;
        LightenImageRequestBuilder lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load(Uri.parse(nearbyUgcActInfo.getCoverUrl()));
        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.into(this.mCoverImage);
        lightenImageRequestBuilderCom_ss_android_ugc_aweme_lancet_im_LightenLancet_load.display();
        TextView textView = this.mTitle;
        if (textView != null) {
            textView.setText(nearbyUgcActInfo.getTitle());
        }
        TextView textView2 = this.mSubtitle;
        if (textView2 != null) {
            textView2.setText(nearbyUgcActInfo.getSubTitle());
        }
    }

    public static boolean com_ss_android_ugc_aweme_im_sdk_notification_legacy_NearbyUgcActivityBannerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(NearbyUgcActivityBannerView nearbyUgcActivityBannerView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(nearbyUgcActivityBannerView.com_ss_android_ugc_aweme_im_sdk_notification_legacy_NearbyUgcActivityBannerView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, nearbyUgcActivityBannerView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.NearbyUgcActivityBannerView", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_NearbyUgcActivityBannerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void reportSpecInnerPush(String actionType, String chatType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("chat_type", chatType);
        InnerPushService.createIInnerPushServicebyMonsterPlugin(false).logInnerPush(new InnerPushMobParams(actionType, linkedHashMap, ""), null);
    }
}
