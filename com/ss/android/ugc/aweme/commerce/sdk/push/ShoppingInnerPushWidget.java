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
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class ShoppingInnerPushWidget extends BaseBannerView {
    public final String TAG = "ShoppingInnerPushWidget";
    public final CircleImageView avatarIcon;
    public final CircleImageView avatarIv;
    public final View contentView;
    public InnerPushContent curInAppPushMessage;
    public final DmtTextView descriptionTv;
    public JSONObject extraStrJson;
    public final DmtTextView firstDescription;
    public final View mRootView;
    public final DmtTextView nameTv;

    public boolean com_ss_android_ugc_aweme_commerce_sdk_push_ShoppingInnerPushWidget__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_commerce_sdk_push_ShoppingInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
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

    public final String getSchemeHost() {
        String schema;
        InnerPushContent innerPushContent = this.curInAppPushMessage;
        if (innerPushContent == null || (schema = innerPushContent.getSchema()) == null) {
            schema = "";
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "?", false, 2, (Object) null)) {
            String strSubstring = schema.substring(0, StringsKt__StringsKt.indexOf$default((CharSequence) schema, "?", 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return schema;
    }

    public final void recordBtmInfo() {
        InnerPushContent innerPushContent = this.curInAppPushMessage;
        if (innerPushContent != null && innerPushContent.getSchema() != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            StartNodeInfo startNodeInfo = new StartNodeInfo();
            startNodeInfo.setType("inner_push");
            startNodeInfo.getExtraInfo().putOpt("schema", innerPushContent.getSchema());
            btmSDK.externalEvoke(startNodeInfo);
        }
    }

    public ShoppingInnerPushWidget() {
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d07be, this);
        this.mRootView = viewInflate;
        this.contentView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.content);
        this.avatarIv = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.avatar_iv);
        this.avatarIcon = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bet);
        this.nameTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.si5);
        this.firstDescription = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fxe);
        this.descriptionTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ehv);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS62S0100000_25(this, 14));
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        if (z) {
            logInAppPushEvent("slide_up");
        }
    }

    private final boolean isEcomNativeScheme(String str) {
        if (str == null || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "//ecomcs_im/chat", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    private final void triggerEvent(boolean z) {
        final String str;
        if (z) {
            str = "business_push_message_click";
        } else {
            str = "business_push_message_show";
        }
        new C0O4A(str) { // from class: X.0fv8
            @Override // X.C0O4A
            public final void LJ() {
                String strOptString;
                String strOptString2;
                String strOptString3;
                CharSequence description;
                String strOptString4;
                String strOptString5;
                Pair[] pairArr = new Pair[9];
                pairArr[0] = TuplesKt.to("shop_inner_scheme", this.getSchemeHost());
                JSONObject jSONObject = this.extraStrJson;
                Activity activity = null;
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("shop_type");
                } else {
                    strOptString = null;
                }
                pairArr[1] = TuplesKt.to("store_type", strOptString);
                JSONObject jSONObject2 = this.extraStrJson;
                if (jSONObject2 != null) {
                    strOptString2 = jSONObject2.optString("author_id");
                } else {
                    strOptString2 = null;
                }
                pairArr[2] = TuplesKt.to("author_id", strOptString2);
                JSONObject jSONObject3 = this.extraStrJson;
                if (jSONObject3 != null) {
                    strOptString3 = jSONObject3.optString("shop_id");
                } else {
                    strOptString3 = null;
                }
                pairArr[3] = TuplesKt.to("shop_id", strOptString3);
                InnerPushContent innerPushContent = this.curInAppPushMessage;
                if (innerPushContent != null) {
                    description = innerPushContent.getDescription();
                } else {
                    description = null;
                }
                pairArr[4] = TuplesKt.to("message_text", String.valueOf(description));
                JSONObject jSONObject4 = this.extraStrJson;
                if (jSONObject4 != null) {
                    strOptString4 = jSONObject4.optString("talk_id");
                } else {
                    strOptString4 = null;
                }
                pairArr[5] = TuplesKt.to("talk_id", strOptString4);
                JSONObject jSONObject5 = this.extraStrJson;
                if (jSONObject5 != null) {
                    strOptString5 = jSONObject5.optString("server_message_id");
                } else {
                    strOptString5 = null;
                }
                pairArr[6] = TuplesKt.to("server_message_id", strOptString5);
                IIMService iIMService = C1149950fvC.LIZ;
                Context context = this.getContext();
                if (context instanceof Activity) {
                    activity = (Activity) context;
                }
                pairArr[7] = TuplesKt.to("message_location", C1149950fvC.LJFF(activity));
                pairArr[8] = TuplesKt.to("pigeon_inner_push_widget_type", "old_shopping");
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
        C1149950fvC.LIZLLL(message, str, "old_shopping");
        if (Intrinsics.areEqual(str, "click") || Intrinsics.areEqual(str, "show")) {
            triggerEvent(Intrinsics.areEqual(str, "click"));
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void showBannerContent(BannerInfo content) {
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
        this.nameTv.setText(innerPushContent.getTitle());
        this.descriptionTv.setText(innerPushContent.getDescription());
    }

    public final void openByDeepLink(String str) {
        if (str != null) {
            try {
                final Intent intent = new Intent(getContext(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
                intent.setData(Uri.parse(str));
                final Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    if (isEcomNativeScheme(str)) {
                        IMLog.i(this.TAG, "is Ecom Native");
                        ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0fv7
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                IMLog.i(this.a.TAG, "jump Native scheme in IO Thread");
                                this.a.openDeepLinkImpl(currentActivity, intent);
                            }
                        });
                    } else {
                        openDeepLinkImpl(currentActivity, intent);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.pus.sho87", "opbdeelin", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog.e(this.TAG, th);
            }
        }
    }

    public final void openDeepLinkImpl(Activity activity, Intent intent) {
        DeepLinkServiceImpl.LIZ().deeplink(activity, intent, DeepLinkEnv$FromScene.INNER_PUSH);
    }

    public static boolean com_ss_android_ugc_aweme_commerce_sdk_push_ShoppingInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ShoppingInnerPushWidget shoppingInnerPushWidget, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(shoppingInnerPushWidget.com_ss_android_ugc_aweme_commerce_sdk_push_ShoppingInnerPushWidget__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, shoppingInnerPushWidget);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.pus.sho87", "com_ss_android_ugc_aweme_commerce_sdk_push_ShoppingInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
