package com.ss.android.ugc.aweme.commerce.sdk.push;

import X.C0O4A;
import X.C0XNL;
import X.C1027390cjW;
import X.C1149930fvA;
import X.C1149950fvC;
import X.C1894460zI1;
import Y.ACListenerS62S0100000_25;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.ec.host.api.fresco.IECHostFrescoService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerViewStyle;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushContent;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import defpackage.v2;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class NewShoppingInnerPushWidget extends BaseBannerView {
    public final String TAG = "NewShoppingInnerPushWidget";
    public final CircleImageView avatarIcon;
    public final FrameLayout avatarIconWrapper;
    public final CircleImageView avatarIv;
    public final View contentView;
    public InnerPushContent curInAppPushMessage;
    public final DmtTextView descriptionTv;
    public JSONObject extraStrJson;
    public final DmtTextView firstDescription;
    public final View mRootView;
    public final DmtTextView nameTv;
    public String realContext;
    public final ImageView rightArrow;

    public boolean com_ss_android_ugc_aweme_commerce_sdk_push_NewShoppingInnerPushWidget__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_commerce_sdk_push_NewShoppingInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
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
        logInAppPushEvent("show");
    }

    public NewShoppingInnerPushWidget() {
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d07be, this);
        this.mRootView = viewInflate;
        this.contentView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.content);
        this.avatarIv = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.avatar_iv);
        this.avatarIconWrapper = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bev);
        this.avatarIcon = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bet);
        this.nameTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.si5);
        this.firstDescription = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fxe);
        this.descriptionTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ehv);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tgh);
        this.rightArrow = imageView;
        imageView.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS62S0100000_25(this, 13));
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        if (z) {
            logInAppPushEvent("slide_up");
        }
    }

    private final void triggerEvent(boolean z) {
        final String str;
        if (z) {
            str = "business_push_message_click";
        } else {
            str = "business_push_message_show";
        }
        new C0O4A(str) { // from class: X.0fvB
            @Override // X.C0O4A
            public final void LJ() {
                String strOptString;
                String strOptString2;
                String strOptString3;
                CharSequence description;
                String strOptString4;
                String strOptString5;
                Pair[] pairArr = new Pair[8];
                JSONObject jSONObject = this.extraStrJson;
                Activity activity = null;
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("shop_type");
                } else {
                    strOptString = null;
                }
                pairArr[0] = TuplesKt.to("store_type", strOptString);
                JSONObject jSONObject2 = this.extraStrJson;
                if (jSONObject2 != null) {
                    strOptString2 = jSONObject2.optString("author_id");
                } else {
                    strOptString2 = null;
                }
                pairArr[1] = TuplesKt.to("author_id", strOptString2);
                JSONObject jSONObject3 = this.extraStrJson;
                if (jSONObject3 != null) {
                    strOptString3 = jSONObject3.optString("shop_id");
                } else {
                    strOptString3 = null;
                }
                pairArr[2] = TuplesKt.to("shop_id", strOptString3);
                InnerPushContent innerPushContent = this.curInAppPushMessage;
                if (innerPushContent != null) {
                    description = innerPushContent.getDescription();
                } else {
                    description = null;
                }
                pairArr[3] = TuplesKt.to("message_text", String.valueOf(description));
                JSONObject jSONObject4 = this.extraStrJson;
                if (jSONObject4 != null) {
                    strOptString4 = jSONObject4.optString("talk_id");
                } else {
                    strOptString4 = null;
                }
                pairArr[4] = TuplesKt.to("talk_id", strOptString4);
                JSONObject jSONObject5 = this.extraStrJson;
                if (jSONObject5 != null) {
                    strOptString5 = jSONObject5.optString("server_message_id");
                } else {
                    strOptString5 = null;
                }
                pairArr[5] = TuplesKt.to("server_message_id", strOptString5);
                IIMService iIMService = C1149950fvC.LIZ;
                Context context = this.getContext();
                if (context instanceof Activity) {
                    activity = (Activity) context;
                }
                pairArr[6] = TuplesKt.to("message_location", C1149950fvC.LJFF(activity));
                pairArr[7] = TuplesKt.to("pigeon_inner_push_widget_type", "new_shopping");
                LIZLLL(MapsKt__MapsKt.mapOf(pairArr));
            }
        }.LJI();
    }

    public final String getSchema(InnerPushContent innerPushContent) {
        Activity activity;
        String schema = innerPushContent.getSchema();
        IIMService iIMService = C1149950fvC.LIZ;
        Context context = getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        String strLIZJ = C1149950fvC.LIZJ(activity, innerPushContent);
        if (strLIZJ.length() > 0) {
            return strLIZJ;
        }
        return schema;
    }

    public final void recordBtmInfo(String str) {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        StartNodeInfo startNodeInfo = new StartNodeInfo();
        startNodeInfo.setType("inner_push");
        if (str != null) {
            startNodeInfo.getExtraInfo().putOpt("schema", str);
        }
        btmSDK.externalEvoke(startNodeInfo);
    }

    public final void logInAppPushEvent(String str) {
        InnerPushMessage message;
        Set<String> set = C1149930fvA.LIZ;
        C1149930fvA.LIZIZ(this.curInAppPushMessage, str);
        IIMService iIMService = C1149950fvC.LIZ;
        InnerPushContent innerPushContent = this.curInAppPushMessage;
        if (innerPushContent != null) {
            message = innerPushContent.getMessage();
        } else {
            message = null;
        }
        C1149950fvC.LIZLLL(message, str, "new_shopping");
        if (Intrinsics.areEqual(str, "click") || Intrinsics.areEqual(str, "show")) {
            triggerEvent(Intrinsics.areEqual(str, "click"));
        }
    }

    public final void openByDeepLink(String str) {
        if (str != null) {
            try {
                Intent intent = new Intent(getContext(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
                intent.setData(Uri.parse(str));
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    DeepLinkServiceImpl.LIZ().deeplink(currentActivity, intent, DeepLinkEnv$FromScene.INNER_PUSH);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.pus.new97", "opbdeelin", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog.e(this.TAG, th);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void showBannerContent(BannerInfo content) {
        String strOptString;
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof InnerPushContent)) {
            return;
        }
        InnerPushContent innerPushContent = (InnerPushContent) content;
        this.curInAppPushMessage = innerPushContent;
        this.extraStrJson = C1027390cjW.LJ(innerPushContent.getExtraStr());
        C1894460zI1 c1894460zI1 = C1894460zI1.LIZ;
        CircleImageView avatarIv = this.avatarIv;
        Intrinsics.checkNotNullExpressionValue(avatarIv, "avatarIv");
        String avatarUrl = innerPushContent.getAvatarUrl();
        c1894460zI1.getClass();
        IECHostFrescoService.DefaultImpls.bindImage(c1894460zI1, avatarIv, avatarUrl);
        JSONObject jSONObject = this.extraStrJson;
        String strOptString2 = null;
        if (jSONObject != null && jSONObject.optString("ext_image_url") != null) {
            this.avatarIconWrapper.setVisibility(0);
            CircleImageView avatarIcon = this.avatarIcon;
            Intrinsics.checkNotNullExpressionValue(avatarIcon, "avatarIcon");
            JSONObject jSONObject2 = this.extraStrJson;
            if (jSONObject2 != null) {
                strOptString = jSONObject2.optString("ext_image_url");
            } else {
                strOptString = null;
            }
            c1894460zI1.getClass();
            IECHostFrescoService.DefaultImpls.bindImage(c1894460zI1, avatarIcon, strOptString);
        } else {
            this.avatarIconWrapper.setVisibility(8);
        }
        this.nameTv.setText(innerPushContent.getTitle());
        DmtTextView dmtTextView = this.firstDescription;
        JSONObject jSONObject3 = this.extraStrJson;
        if (jSONObject3 != null) {
            strOptString2 = jSONObject3.optString("ext_title");
        }
        dmtTextView.setText(strOptString2);
        this.descriptionTv.setText(innerPushContent.getDescription());
    }

    public static boolean com_ss_android_ugc_aweme_commerce_sdk_push_NewShoppingInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(NewShoppingInnerPushWidget newShoppingInnerPushWidget, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(newShoppingInnerPushWidget.com_ss_android_ugc_aweme_commerce_sdk_push_NewShoppingInnerPushWidget__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, newShoppingInnerPushWidget);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.pus.new97", "com_ss_android_ugc_aweme_commerce_sdk_push_NewShoppingInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
