package com.bytedance.android.shopping.feed.fullproductinflow.view.cartview;

import X.C0XNL;
import X.C1886380z4z;
import X.C2162908Sq;
import X.C321390Cc2;
import X.C336930D2q;
import X.C337690D5o;
import X.C337700D5p;
import X.C339620DCz;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes53.dex */
public final class InflowFullCartView extends ConstraintLayout {
    public final TextView a;
    public final ECDraweeView b;
    public final FrameLayout c;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAddShopCart(C337700D5p event) {
        Intrinsics.checkNotNullParameter(event, "event");
        E1(event.LIZ);
    }

    public final void E1(int i) {
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("InflowFullCartView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("product count = ");
        sb.append(i);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        if (i == 0) {
            FrameLayout frameLayout = this.c;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        } else {
            FrameLayout frameLayout2 = this.c;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(0);
            }
        }
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(String.valueOf(i));
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.ful.v.cartview.InflowFullCartView", "com_bytedance_android_shopping_feed_fullproductinflow_view_cartview_InflowFullCartView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void D1(C339620DCz inflowProduct) {
        int iIntValue;
        ECUrlModel eCUrlModelLIZ;
        int dp;
        ECUrlModel eCUrlModelLIZ2;
        ECUrlModel eCUrlModelLIZ3;
        Integer numLIZIZ;
        Intrinsics.checkNotNullParameter(inflowProduct, "inflowProduct");
        C337690D5o c337690D5oLJIIL = inflowProduct.LJIIL();
        C336930D2q.LIZ = new WeakReference<>(this.b);
        int dp2 = 0;
        if (c337690D5oLJIIL != null && (numLIZIZ = c337690D5oLJIIL.LIZIZ()) != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = 0;
        }
        E1(iIntValue);
        ECDraweeView eCDraweeView = this.b;
        if (eCDraweeView != null) {
            ViewGroup.LayoutParams layoutParams = eCDraweeView.getLayoutParams();
            if (layoutParams != null) {
                if (c337690D5oLJIIL != null && (eCUrlModelLIZ3 = c337690D5oLJIIL.LIZ()) != null) {
                    dp = eCDraweeView.getDp(Integer.valueOf(eCUrlModelLIZ3.getWidth()));
                } else {
                    dp = 0;
                }
                layoutParams.width = dp;
                if (c337690D5oLJIIL != null && (eCUrlModelLIZ2 = c337690D5oLJIIL.LIZ()) != null) {
                    dp2 = eCDraweeView.getDp(Integer.valueOf(eCUrlModelLIZ2.getHeight()));
                }
                layoutParams.height = dp2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams);
            }
            if (c337690D5oLJIIL != null) {
                eCUrlModelLIZ = c337690D5oLJIIL.LIZ();
            } else {
                eCUrlModelLIZ = null;
            }
            ImageHelper.LIZIZ(eCDraweeView, eCUrlModelLIZ, new C1886380z4z("ec_goods_feed", "ec_goods_feed_default"), null, null, null, null);
        }
        C321390Cc2.LIZIZ(this, null, null, new ALambdaS480S0200000_7(c337690D5oLJIIL, this, 95));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InflowFullCartView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        C2162908Sq.LIZ(context, R.layout.__res_0x7f0d0de8, this, true);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.usm);
        this.c = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.usn);
        this.b = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bw2);
    }
}
