package com.ss.android.ugc.aweme.commerce.sdk.push;

import X.C0O4A;
import X.C0XNL;
import X.C1027390cjW;
import X.C1149930fvA;
import X.C1149950fvC;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.push.EcomCsInnerPushWidget;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.innerpush.api.banner.AvatarResType;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.handler.IMCBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushContent;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class EcomCsInnerPushWidget extends BaseBannerViewNormative {
    public final String a;
    public InnerPushContent b;
    public JSONObject c;
    public final NormativeBannerMobParams d;
    public final Function0<Unit> e;

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public Function0<Unit> getMRootViewClickListener() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowShow() {
        super.onWindowShow();
        logInAppPushEvent("show");
    }

    public final String getSchemeHost() {
        String schema;
        InnerPushContent innerPushContent = this.b;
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

    /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final NormativeBannerMobParams providerMobParams() {
        LinkedHashMap linkedHashMap;
        String str;
        Set<String> set = C1149930fvA.LIZ;
        InnerPushContent innerPushContent = this.b;
        if (innerPushContent == null) {
            linkedHashMap = new LinkedHashMap();
        } else {
            linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(C1149930fvA.LIZ(innerPushContent.getExtraStr()));
            if (Intrinsics.areEqual(innerPushContent.getBusinessType(), "fans_groups")) {
                str = "enter_fans_group";
            } else {
                str = "";
            }
            linkedHashMap.put("im_push_type", str);
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
        this.d.getGeneralParams().putAll(linkedHashMap);
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowDismiss(boolean z) {
        super.onWindowDismiss(z);
        if (z) {
            logInAppPushEvent("slide_up");
        }
    }

    public final void logInAppPushEvent(String str) {
        InnerPushMessage message;
        final String str2;
        IIMService iIMService = C1149950fvC.LIZ;
        InnerPushContent innerPushContent = this.b;
        if (innerPushContent != null) {
            message = innerPushContent.getMessage();
        } else {
            message = null;
        }
        C1149950fvC.LIZLLL(message, str, "platform_shopping");
        if (Intrinsics.areEqual(str, "click") || Intrinsics.areEqual(str, "show")) {
            if (Intrinsics.areEqual(str, "click")) {
                str2 = "business_push_message_click";
            } else {
                str2 = "business_push_message_show";
            }
            new C0O4A(str2) { // from class: X.0fv9
                @Override // X.C0O4A
                public final void LJ() {
                    CharSequence description;
                    Activity activity;
                    Iterator<String> itKeys;
                    String strOptString;
                    Pair[] pairArr = new Pair[4];
                    pairArr[0] = TuplesKt.to("shop_inner_scheme", this.getSchemeHost());
                    InnerPushContent innerPushContent2 = this.b;
                    if (innerPushContent2 != null) {
                        description = innerPushContent2.getDescription();
                    } else {
                        description = null;
                    }
                    pairArr[1] = TuplesKt.to("message_text", String.valueOf(description));
                    IIMService iIMService2 = C1149950fvC.LIZ;
                    Context context = this.getContext();
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                    } else {
                        activity = null;
                    }
                    pairArr[2] = TuplesKt.to("message_location", C1149950fvC.LJFF(activity));
                    pairArr[3] = TuplesKt.to("pigeon_inner_push_widget_type", "platform_shopping");
                    Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    JSONObject jSONObject = this.c;
                    if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
                        EcomCsInnerPushWidget ecomCsInnerPushWidget = this;
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            if (C1149930fvA.LIZ.contains(next)) {
                                JSONObject jSONObject2 = ecomCsInnerPushWidget.c;
                                if (jSONObject2 != null) {
                                    strOptString = jSONObject2.optString(next);
                                } else {
                                    strOptString = null;
                                }
                                mapMutableMapOf.put(next, strOptString);
                            }
                        }
                    }
                    LIZLLL(mapMutableMapOf);
                }
            }.LJI();
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.pus.eco36", "com_ss_android_ugc_aweme_commerce_sdk_push_EcomCsInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EcomCsInnerPushWidget(IMCBaseInnerPushHandler handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.a = "EcomCsInnerPushWidget";
        this.d = new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
        this.e = new ALambdaS856S0100000_25(this, 134);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final void bindBannerContent(BannerInfo content) {
        int i;
        AvatarResType avatarResType;
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof InnerPushContent)) {
            return;
        }
        InnerPushContent innerPushContent = (InnerPushContent) content;
        this.b = innerPushContent;
        this.c = C1027390cjW.LJ(innerPushContent.getExtraStr());
        setBannerStyle("high");
        JSONObject jSONObjectLIZLLL = C1027390cjW.LIZLLL(innerPushContent.getExtraStr());
        String strOptString = jSONObjectLIZLLL.optString("avatar_style");
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() > 0) {
            setAvatarStyle(strOptString);
        } else {
            setAvatarStyle("circle");
        }
        String strOptString2 = jSONObjectLIZLLL.optString("ext_button_text");
        Intrinsics.checkNotNull(strOptString2);
        if (strOptString2.length() > 0) {
            i = 6;
            avatarResType = null;
            BaseBannerViewNormative.setTailText$default(this, strOptString2, false, false, 6, null);
        } else {
            i = 6;
            avatarResType = null;
            BaseBannerViewNormative.setTailText$default(this, "回复", false, false, 6, null);
        }
        BaseBannerViewNormative.setAvatarIconImgRes$default(this, jSONObjectLIZLLL.optString("ext_image_url"), 0, 2, avatarResType);
        BaseBannerViewNormative.setAvatarLeftImgRes$default((BaseBannerViewNormative) this, innerPushContent.getAvatarUrl(), avatarResType, (String) avatarResType, i, (Object) avatarResType);
        String title = innerPushContent.getTitle();
        if (title == null) {
            title = "";
        }
        BaseBannerViewNormative.setTitleMain$default(this, title, 0, 2, avatarResType);
        BaseBannerViewNormative.setDescriptionMain$default(this, innerPushContent.getDescription(), false, 0, i, avatarResType);
    }
}
