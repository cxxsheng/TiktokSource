package com.bytedance.android.shopping.feed.widget;

import X.C0DCA;
import X.C0DCX;
import X.C0DCY;
import X.C0DE8;
import X.C0XNL;
import X.C321390Cc2;
import X.C339370DCa;
import X.C357840Dtj;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductButtonStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class InflowBottomMemberView extends AppCompatTextView {
    public PromotionProductStruct a;
    public PromotionProductButtonStruct b;
    public C0DCX c;
    public C0DE8 d;

    public PromotionProductStruct getPromotion() {
        return this.a;
    }

    public String getJumpUrl() {
        PromotionProductButtonStruct promotionProductButtonStruct = this.b;
        if (promotionProductButtonStruct != null) {
            return promotionProductButtonStruct.getOrderUrl();
        }
        return null;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0DCX c0dcx = this.c;
        if (c0dcx != null) {
            ECLiveHybridUtil.unregisterJsEventSubscriber("shop_member_open_success", c0dcx);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.InflowBottomMemberView", "com_bytedance_android_shopping_feed_widget_InflowBottomMemberView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InflowBottomMemberView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setTextSize(15.0f);
        setTypeface(Typeface.defaultFromStyle(1));
        setTextColor(-1);
        setGravity(17);
        setBackgroundResource(R.drawable.__res_0x7f08115e);
        setMaxLines(1);
        setHeight(C357840Dtj.LIZIZ(36));
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0DCX, com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber] */
    public final void LJIJJ(PromotionProductStruct promotion, PromotionProductButtonStruct promotionProductButtonStruct, View.OnClickListener onClickListener, C0DE8 c0de8) {
        String string;
        String extra;
        PromotionProductButtonStruct buyButton;
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        this.a = promotion;
        this.b = promotionProductButtonStruct;
        if (C0DCA.LJIILLIIL()) {
            this.d = c0de8;
        }
        if (promotionProductButtonStruct == null || (string = promotionProductButtonStruct.getText()) == null) {
            string = ResUtilKt.getString(R.string.__res_0x7f111738);
        }
        setText(string);
        PromotionProductExtraStruct extraInfo = promotion.getExtraInfo();
        if (extraInfo != null && (buyButton = extraInfo.getBuyButton()) != null) {
            extra = buyButton.getExtra();
        } else {
            extra = null;
        }
        C339370DCa c339370DCaLIZ = C0DCY.LIZ(extra);
        if (c339370DCaLIZ != null && c339370DCaLIZ.LIZ == 2 && !C0DCY.LIZ) {
            setText(c339370DCaLIZ.LIZIZ);
            if (!C0DCY.LIZ && this.c == null) {
                ?? r1 = new IECJsEventSubscriber() { // from class: X.0DCX
                    @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
                    public void onReceiveJsEvent(JSONObject params) {
                        ProductFeedViewModel productFeedViewModel;
                        Intrinsics.checkNotNullParameter(params, "params");
                        if (!C0DCA.LJIILLIIL() ? C0DCY.LIZIZ == hashCode() : C0DCY.LIZIZ == this.LIZ.hashCode()) {
                            C0DE8 c0de82 = this.LIZ.d;
                            if (c0de82 != null && (productFeedViewModel = c0de82.LJIJ) != null) {
                                productFeedViewModel.pl1(true);
                            }
                            C0DCY.LIZ = true;
                            this.LIZ.performClick();
                        }
                        C0DCX c0dcx = this.LIZ.c;
                        if (c0dcx != null) {
                            ECLiveHybridUtil.unregisterJsEventSubscriber("shop_member_open_success", c0dcx);
                        }
                        this.LIZ.c = null;
                    }
                };
                this.c = r1;
                ECLiveHybridUtil.registerJsEventSubscriber("shop_member_open_success", r1);
            }
        }
        C321390Cc2.LIZIZ(this, null, null, new ALambdaS891S0100000_7(onClickListener, 376));
    }
}
