package com.ss.android.ugc.aweme.commerce.sdk.push;

import X.C2076207y1;
import X.C2247031CqQ;
import X.C2247041CqR;
import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.handler.IMCBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class ShoppingMallLowerPriceHandler extends IMCBaseInnerPushHandler {
    public static final C2247041CqR Companion = new Object() { // from class: X.1CqR
    };
    public boolean hasHalfPageIsShowing;
    public boolean hasPopupIsShowing;
    public boolean isInMall;
    public int shouldOpenPush = 1;
    public String planParams = "default";
    public String key = "common_mall_push_shopping_product";

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public String businessType() {
        return "shopping_product";
    }

    public final boolean getHasHalfPageIsShowing() {
        return this.hasHalfPageIsShowing;
    }

    public final boolean getHasPopupIsShowing() {
        return this.hasPopupIsShowing;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getPlanParams() {
        return this.planParams;
    }

    public final int getShouldOpenPush() {
        return this.shouldOpenPush;
    }

    public final boolean isInMall() {
        return this.isInMall;
    }

    public final void setHasHalfPageIsShowing(boolean z) {
        this.hasHalfPageIsShowing = z;
    }

    public final void setHasPopupIsShowing(boolean z) {
        this.hasPopupIsShowing = z;
    }

    public final void setInMall(boolean z) {
        this.isInMall = z;
    }

    public final void setShouldOpenPush(int i) {
        this.shouldOpenPush = i;
    }

    public final void setKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.key = str;
    }

    public final void setPlanParams(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.planParams = str;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        InnerPushMessage innerPushMessage = (InnerPushMessage) CollectionsKt___CollectionsKt.lastOrNull((List) messages);
        if (innerPushMessage != null) {
            showInnerPush(innerPushMessage);
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler, com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public CheckResult shouldShowInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        paramsLog(message);
        if (this.shouldOpenPush != 0 && this.isInMall && !this.hasPopupIsShowing && !this.hasHalfPageIsShowing) {
            requestEvent(this.key, this.planParams);
            return new CheckResult(true, "");
        }
        logTrack(5, message);
        return new CheckResult(false, "");
    }

    private final void paramsLog(InnerPushMessage innerPushMessage) {
        Map<String, Object> map = C2076207y1.LIZ;
        String templateTag = innerPushMessage.getTemplateTag();
        String str = "";
        if (templateTag == null) {
            templateTag = "";
        }
        map.put("templateTag", templateTag);
        Object templateId = innerPushMessage.getTemplateId();
        if (templateId == null) {
            templateId = "";
        }
        map.put("templateId", templateId);
        String pushType = innerPushMessage.getPushType();
        if (pushType == null) {
            pushType = "";
        }
        map.put("pushType", pushType);
        map.put("id", Long.valueOf(innerPushMessage.getId()));
        String title = innerPushMessage.getTitle();
        if (title == null) {
            title = "";
        }
        map.put(MiPushMessage.KEY_TITLE, title);
        String text = innerPushMessage.getText();
        if (text == null) {
            text = "";
        }
        map.put("text", text);
        String openUrl = innerPushMessage.getOpenUrl();
        if (openUrl == null) {
            openUrl = "";
        }
        map.put("openUrl", openUrl);
        String imageUrl = innerPushMessage.getImageUrl();
        if (imageUrl != null) {
            str = imageUrl;
        }
        map.put("imageUrl", str);
        map.put("groupId", Long.valueOf(innerPushMessage.getGroupId()));
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void showInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!this.isInMall) {
            logTrack(5, message);
            return;
        }
        C2247031CqQ c2247031CqQ = ShoppingMallLowerPriceContent.Companion;
        String key = this.key;
        String plan = this.planParams;
        c2247031CqQ.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(plan, "plan");
        ShoppingMallLowerPriceContent shoppingMallLowerPriceContent = new ShoppingMallLowerPriceContent();
        shoppingMallLowerPriceContent.setTitle(message.getTitle());
        shoppingMallLowerPriceContent.setText(message.getText());
        shoppingMallLowerPriceContent.setAvatarUrl(message.getImageUrl());
        shoppingMallLowerPriceContent.setSchema(message.getOpenUrl());
        shoppingMallLowerPriceContent.setBusinessType(message.getBusinessType());
        shoppingMallLowerPriceContent.setPushMessage(message);
        shoppingMallLowerPriceContent.setKeyParams(key);
        shoppingMallLowerPriceContent.setPlanParams(plan);
        addInnerPushRequest(new InnerPushRequest(imcBusinessKey(), InnerPushPriority.Priority30, getBannerConfig(shoppingMallLowerPriceContent, message, imcBusinessKey()), KickInnerPushPolicy.None, message, AFLambdaS346S0000000_48.get$arr$(83)));
        logTrack(1, message);
    }

    private final void requestEvent(String str, String str2) {
        ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "ec.event.mallRequestShow", "sceneID", MapsKt__MapsKt.mapOf(TuplesKt.to("actionType", "request"), TuplesKt.to("bizParams", MapsKt__MapsKt.mapOf(TuplesKt.to("key", str), TuplesKt.to("plan", str2)))), true, true));
    }

    private final void logTrack(int i, InnerPushMessage innerPushMessage) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
            jSONObject.put("plan", this.planParams);
            jSONObject.put("status", i);
            jSONObject.put("business_type", "shopping_product");
            jSONObject.put("group_tag", "promote_consum");
            jSONObject.put("type_tag", "Product_discounts");
            String templateTag = innerPushMessage.getTemplateTag();
            String str = "";
            if (templateTag == null) {
                templateTag = "";
            }
            jSONObject.put("templateTag", templateTag);
            Object templateId = innerPushMessage.getTemplateId();
            if (templateId == null) {
                templateId = "";
            }
            jSONObject.put("templateId", templateId);
            jSONObject.put("id", Long.valueOf(innerPushMessage.getId()));
            String title = innerPushMessage.getTitle();
            if (title == null) {
                title = "";
            }
            jSONObject.put(MiPushMessage.KEY_TITLE, title);
            String text = innerPushMessage.getText();
            if (text == null) {
                text = "";
            }
            jSONObject.put("text", text);
            String openUrl = innerPushMessage.getOpenUrl();
            if (openUrl == null) {
                openUrl = "";
            }
            jSONObject.put("openUrl", openUrl);
            String imageUrl = innerPushMessage.getImageUrl();
            if (imageUrl != null) {
                str = imageUrl;
            }
            jSONObject.put("imageUrl", str);
            jSONObject.put("groupId", Long.valueOf(innerPushMessage.getGroupId()));
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("iesec_mall_product_push_event", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.push.ShoppingMallLowerPriceHandler", "com.ss.android.ugc.aweme.commerce.sdk.push.ShoppingMallLowerPriceHandler", "logTrack", "(ILcom/ss/android/ugc/aweme/innerpush/api/model/InnerPushMessage;)V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.pus.sho90", "ltra", "java/lang/Throwable", ProfileManager.VERSION);
            ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(th);
        }
    }

    private final BannerWindowConfig getBannerConfig(BannerInfo bannerInfo, InnerPushMessage innerPushMessage, String str) {
        return new BannerWindowConfig(new ShoppingMallLowerPriceWidget(this), bannerInfo, str);
    }
}
