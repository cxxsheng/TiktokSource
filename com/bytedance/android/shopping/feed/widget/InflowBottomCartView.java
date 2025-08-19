package com.bytedance.android.shopping.feed.widget;

import X.C02YH;
import X.C0D55;
import X.C0DCA;
import X.C0DE8;
import X.C0DRN;
import X.C0XNL;
import X.C321390Cc2;
import X.C336930D2q;
import X.C337520D4x;
import X.C339470DCk;
import X.C339980DEj;
import X.C357840Dtj;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivity;
import com.bytedance.android.ec.model.PromotionDepositPresaleActivityKt;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductButtonStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPageConfigStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.android.shopping.data.api.AddCartListener;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class InflowBottomCartView extends FrameLayout {
    public final AnonymousClass2 a;
    public final ImageView b;
    public PromotionProductStruct c;
    public PromotionProductButtonStruct d;
    public C339980DEj e;

    public final AddCartListener getAddCartListener() {
        return this.a;
    }

    public PromotionProductStruct getPromotion() {
        return this.c;
    }

    public String getJumpUrl() {
        PromotionProductButtonStruct promotionProductButtonStruct = this.d;
        if (promotionProductButtonStruct != null) {
            return promotionProductButtonStruct.getOrderUrl();
        }
        return null;
    }

    public final void LIZIZ(String str) {
        View centerView;
        View viewLIZIZ;
        C339980DEj c339980DEj;
        C339980DEj c339980DEj2 = this.e;
        if (c339980DEj2 != null && (centerView = c339980DEj2.getCenterView()) != null && (viewLIZIZ = C336930D2q.LIZIZ()) != null) {
            if (str == null && ((c339980DEj = this.e) == null || (str = c339980DEj.getFirstImgUrl()) == null)) {
                str = "";
            }
            C0DRN.LIZ(centerView, viewLIZIZ, str, centerView.getWidth(), AFLambdaS303S0000000_7.get$arr$(396));
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.InflowBottomCartView", "com_bytedance_android_shopping_feed_widget_InflowBottomCartView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.bytedance.android.shopping.feed.widget.InflowBottomCartView$2] */
    public InflowBottomCartView(final Context context) {
        int iLIZIZ;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zLJ = C337520D4x.LJ(C337520D4x.LIZIZ());
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C357840Dtj.LIZIZ(24), C357840Dtj.LIZIZ(24));
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        imageView.setImageResource(R.drawable.__res_0x7f085ac4);
        if (zLJ) {
            iLIZIZ = C357840Dtj.LIZIZ(60);
        } else {
            iLIZIZ = C357840Dtj.LIZIZ(50);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(iLIZIZ, -1));
        C0D55.LIZIZ(imageView);
        addView(imageView);
        setBackgroundResource(R.drawable.__res_0x7f081b27);
        this.a = new AddCartListener() { // from class: com.bytedance.android.shopping.feed.widget.InflowBottomCartView.2
            @Override // com.bytedance.android.shopping.data.api.AddCartListener
            public final boolean needToast() {
                return AddCartListener.DefaultImpls.needToast(this);
            }

            @Override // com.bytedance.android.shopping.data.api.AddCartListener
            public final void onSuccess(int i) {
                View viewLIZIZ = C336930D2q.LIZIZ();
                if (viewLIZIZ != null) {
                    InflowBottomCartView inflowBottomCartView = InflowBottomCartView.this;
                    Context context2 = context;
                    if (C0DCA.LIZLLL() != 0 && 1 != 0) {
                        inflowBottomCartView.LIZIZ(null);
                    } else {
                        IECCommonService iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
                        if (iECCommonService != null) {
                            IECCommonService.DefaultImpls.addCartMotion$default(iECCommonService, inflowBottomCartView, viewLIZIZ, 50L, null, Boolean.TRUE, null, null, null, null, AFLambdaS303S0000000_7.get$arr$(395), 480, null);
                        }
                    }
                    FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
                    inflowBottomCartView.getClass();
                    feedProductEventTracker.getClass();
                    FeedProductEventTracker.LJIIIIZZ(context2, null);
                }
            }
        };
    }

    public final void LIZ(PromotionProductStruct promotion, PromotionProductButtonStruct promotionProductButtonStruct, View.OnClickListener onClickListener, C0DE8 c0de8) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        this.c = promotion;
        this.d = promotionProductButtonStruct;
        ActivityVO activityVOLIZJ = C339470DCk.LIZJ(promotion);
        PromotionProductPageConfigStruct pageComsConfig = promotion.getPageComsConfig();
        boolean z3 = false;
        if (pageComsConfig != null && pageComsConfig.getShoppingCart()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            setVisibility(0);
            PromotionProductPageConfigStruct pageComsConfig2 = promotion.getPageComsConfig();
            if (pageComsConfig2 != null && pageComsConfig2.getSetCartGray()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, null);
                PromotionDepositPresaleActivity depositPresaleActivity = activityVOLIZJ.getDepositPresaleActivity();
                if (depositPresaleActivity != null && PromotionDepositPresaleActivityKt.isInDepositPresale(depositPresaleActivity)) {
                    z3 = true;
                }
                if (z3 && C02YH.LIZ() == 1) {
                    this.b.setImageResource(R.drawable.__res_0x7f085ac5);
                    setBackgroundResource(R.drawable.__res_0x7f081b28);
                    this.b.setAlpha(0.34f);
                } else {
                    this.b.setImageResource(R.drawable.__res_0x7f085ac4);
                    this.b.setAlpha(0.34f);
                }
            } else {
                PromotionDepositPresaleActivity depositPresaleActivity2 = activityVOLIZJ.getDepositPresaleActivity();
                if (depositPresaleActivity2 != null && PromotionDepositPresaleActivityKt.isInDepositPresale(depositPresaleActivity2)) {
                    z3 = true;
                }
                if (z3 && C02YH.LIZ() == 1) {
                    this.b.setImageResource(R.drawable.__res_0x7f085ac5);
                    setBackgroundResource(R.drawable.__res_0x7f081b28);
                    this.b.setAlpha(1.0f);
                } else {
                    this.b.setImageResource(R.drawable.__res_0x7f085ac4);
                    this.b.setAlpha(1.0f);
                }
            }
        } else {
            setVisibility(8);
        }
        C321390Cc2.LIZIZ(this, null, null, new ALambdaS891S0100000_7(onClickListener, 374));
    }
}
