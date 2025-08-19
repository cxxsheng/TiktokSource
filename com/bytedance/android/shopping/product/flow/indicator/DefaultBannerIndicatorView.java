package com.bytedance.android.shopping.product.flow.indicator;

import X.C0XNL;
import X.InterfaceC341840DLn;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.product.flow.banner.BannerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class DefaultBannerIndicatorView extends LinearLayout implements InterfaceC341840DLn {
    public final ArrayList<ImageView> a;
    public final int b;
    public final int c;
    public final int d;

    @Override // X.InterfaceC341840DLn
    public final void LIZIZ(BannerView bannerView) {
        Intrinsics.checkNotNullParameter(bannerView, "bannerView");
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.pro14.flo.ind1.DefaultBannerIndicatorView", "com_bytedance_android_shopping_product_flow_indicator_DefaultBannerIndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setUpViews(int i) {
        if (i <= 1) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        Iterator<ImageView> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().setVisibility(8);
        }
        int i2 = 0;
        do {
            ImageView imageView = (ImageView) CollectionsKt___CollectionsKt.getOrNull(this.a, i2);
            if (imageView == null) {
                imageView = new ImageView(getContext());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(new ViewGroup.LayoutParams(-2, -2));
                if (i2 != 0) {
                    layoutParams.leftMargin = this.d;
                }
                addView(imageView, layoutParams);
                this.a.add(imageView);
            }
            imageView.setVisibility(0);
            i2++;
        } while (i2 < i);
    }

    @Override // X.InterfaceC341840DLn
    public final void LIZ(int i, int i2) {
        LIZJ(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultBannerIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList<>();
        this.b = R.drawable.__res_0x7f08114f;
        this.c = R.drawable.__res_0x7f08115a;
        this.d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        setGravity(17);
        setBackgroundResource(R.drawable.__res_0x7f085a87);
        float f = 8;
        float f2 = (float) 7.5d;
        setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public final void LIZJ(int i, int i2) {
        setUpViews(i2);
        if (i2 <= 1) {
            return;
        }
        int i3 = 0;
        do {
            if (i2 <= 5) {
                if (i % i2 == i3) {
                    this.a.get(i3).setBackgroundResource(this.b);
                } else {
                    this.a.get(i3).setBackgroundResource(this.c);
                }
            } else {
                int i4 = i % i2;
                if (i4 == i3) {
                    this.a.get(i3).setBackgroundResource(this.b);
                } else if (i < 4) {
                    if (i4 != i3) {
                        this.a.get(i3).setBackgroundResource(this.c);
                    }
                    this.a.get(i2 - 2).setBackgroundResource(R.drawable.__res_0x7f08114a);
                    this.a.get(i2 - 1).setBackgroundResource(R.drawable.__res_0x7f081149);
                } else {
                    int i5 = i2 - 2;
                    if (i < i5) {
                        if (i4 != i3) {
                            this.a.get(i3).setBackgroundResource(this.c);
                        }
                        this.a.get(0).setBackgroundResource(R.drawable.__res_0x7f08111f);
                        this.a.get(1).setBackgroundResource(R.drawable.__res_0x7f081120);
                        this.a.get(i5).setBackgroundResource(R.drawable.__res_0x7f08114a);
                        this.a.get(i2 - 1).setBackgroundResource(R.drawable.__res_0x7f081149);
                    } else {
                        if (i4 != i3) {
                            this.a.get(i3).setBackgroundResource(this.c);
                        }
                        this.a.get(0).setBackgroundResource(R.drawable.__res_0x7f08111f);
                        this.a.get(1).setBackgroundResource(R.drawable.__res_0x7f081120);
                    }
                }
            }
            i3++;
        } while (i3 < i2);
    }
}
