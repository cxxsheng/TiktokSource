package com.ss.android.ugc.aweme.commerce.sdk.push;

import X.C0XNL;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.view.MotionEvent;
import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene;
import com.ss.android.ugc.aweme.innerpush.api.banner.AvatarResType;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ShoppingMallLowerPriceWidget extends BaseBannerViewNormative {
    public ShoppingMallLowerPriceContent content;
    public final Function0<Unit> mRootViewClickListener;

    public boolean com_ss_android_ugc_aweme_commerce_sdk_push_ShoppingMallLowerPriceWidget__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_commerce_sdk_push_ShoppingMallLowerPriceWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public Function0<Unit> getMRootViewClickListener() {
        return this.mRootViewClickListener;
    }

    private final void releaseControl() {
        String keyParams;
        Pair[] pairArr = new Pair[2];
        ShoppingMallLowerPriceContent shoppingMallLowerPriceContent = this.content;
        String planParams = null;
        if (shoppingMallLowerPriceContent != null) {
            keyParams = shoppingMallLowerPriceContent.getKeyParams();
        } else {
            keyParams = null;
        }
        pairArr[0] = TuplesKt.to("key", keyParams);
        ShoppingMallLowerPriceContent shoppingMallLowerPriceContent2 = this.content;
        if (shoppingMallLowerPriceContent2 != null) {
            planParams = shoppingMallLowerPriceContent2.getPlanParams();
        }
        pairArr[1] = TuplesKt.to("plan", planParams);
        ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "ec.event.mallRequestShow", "sceneID", MapsKt__MapsKt.mapOf(TuplesKt.to("actionType", "hide"), TuplesKt.to("bizParams", MapsKt__MapsKt.mapOf(pairArr))), true, true));
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public NormativeBannerMobParams providerMobParams() {
        NormativeBannerMobParams normativeBannerMobParams = new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
        normativeBannerMobParams.getGeneralParams().put("business_type", "shopping_product");
        normativeBannerMobParams.getGeneralParams().put("group_tag", "promote_consum");
        normativeBannerMobParams.getGeneralParams().put("type_tag", "Product_discounts");
        return normativeBannerMobParams;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        super.onWindowDismiss(z);
        releaseControl();
    }

    private final void bindDescription(ShoppingMallLowerPriceContent shoppingMallLowerPriceContent) {
        String text = shoppingMallLowerPriceContent.getText();
        if (text != null) {
            BaseBannerViewNormative.setDescriptionMain$default(this, text, false, 0, 6, null);
        }
    }

    private final void bindHeadImage(ShoppingMallLowerPriceContent shoppingMallLowerPriceContent) {
        BaseBannerViewNormative.setAvatarLeftImgRes$default(this, shoppingMallLowerPriceContent.getAvatarUrl(), (AvatarResType) null, (String) null, 6, (Object) null);
    }

    private final void bindTailText(ShoppingMallLowerPriceContent shoppingMallLowerPriceContent) {
        BaseBannerViewNormative.setTailText$default(this, shoppingMallLowerPriceContent.getTailText(), false, false, 6, null);
    }

    private final void bindTitle(ShoppingMallLowerPriceContent shoppingMallLowerPriceContent) {
        String title = shoppingMallLowerPriceContent.getTitle();
        if (title != null) {
            BaseBannerViewNormative.setTitleMain$default(this, title, 0, 2, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingMallLowerPriceWidget(IInnerPushHandler handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.mRootViewClickListener = new ALambdaS879S0100000_48(this, 82);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public void bindBannerContent(BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof ShoppingMallLowerPriceContent)) {
            return;
        }
        ShoppingMallLowerPriceContent shoppingMallLowerPriceContent = (ShoppingMallLowerPriceContent) content;
        this.content = shoppingMallLowerPriceContent;
        bindHeadImage(shoppingMallLowerPriceContent);
        bindTitle(shoppingMallLowerPriceContent);
        bindDescription(shoppingMallLowerPriceContent);
        bindTailText(shoppingMallLowerPriceContent);
    }

    private final void openByDeepLink(String str) {
        if (str != null) {
            try {
                Intent intent = new Intent(getContext(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
                intent.setData(Uri.parse(str));
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    DeepLinkServiceImpl.LIZ().deeplink(currentActivity, intent, DeepLinkEnv$FromScene.INNER_PUSH);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.pus.sho139", "opbdeelin", "java/lang/Throwable", ProfileManager.VERSION);
                ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(th);
            }
        }
    }

    public static boolean com_ss_android_ugc_aweme_commerce_sdk_push_ShoppingMallLowerPriceWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ShoppingMallLowerPriceWidget shoppingMallLowerPriceWidget, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(shoppingMallLowerPriceWidget.com_ss_android_ugc_aweme_commerce_sdk_push_ShoppingMallLowerPriceWidget__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, shoppingMallLowerPriceWidget);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.pus.sho139", "com_ss_android_ugc_aweme_commerce_sdk_push_ShoppingMallLowerPriceWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
