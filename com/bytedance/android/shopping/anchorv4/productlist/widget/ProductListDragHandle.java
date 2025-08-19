package com.bytedance.android.shopping.anchorv4.productlist.widget;

import X.C04E8;
import X.C0XNL;
import X.C357840Dtj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ProductListDragHandle extends FrameLayout {
    public static final int h = C357840Dtj.LIZ(64);
    public static final int i = C357840Dtj.LIZ(15);
    public float a;
    public C04E8 b;
    public final ImageView c;
    public boolean d;
    public Boolean e;
    public boolean f;
    public final int g;

    public final C04E8 getCallback() {
        return this.b;
    }

    public final void setCallback(C04E8 c04e8) {
        this.b = c04e8;
    }

    public final void setHandlePosition(boolean z) {
        int i2;
        float f;
        if (Intrinsics.areEqual(this.e, Boolean.valueOf(z))) {
            return;
        }
        this.e = Boolean.valueOf(z);
        ImageView imageView = this.c;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (z) {
            i2 = i;
        } else {
            i2 = 0;
        }
        layoutParams2.rightMargin = i2;
        layoutParams2.gravity = 5;
        this.c.setPivotX(i / 2.0f);
        this.c.setPivotY(h / 2.0f);
        ImageView imageView2 = this.c;
        if (z) {
            f = 180.0f;
        } else {
            f = 0.0f;
        }
        imageView2.setRotation(f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C04E8 c04e8;
        C04E8 c04e82;
        if (motionEvent != null) {
            Integer numValueOf = Integer.valueOf(motionEvent.getAction());
            boolean z = true;
            if (numValueOf != null) {
                if (numValueOf.intValue() == 0) {
                    requestDisallowInterceptTouchEvent(true);
                    this.a = motionEvent.getRawX();
                    this.d = false;
                    if (!Intrinsics.areEqual(this.e, Boolean.TRUE) && motionEvent.getX() <= C357840Dtj.LIZ(20)) {
                        z = false;
                    }
                    this.f = z;
                } else if (numValueOf.intValue() == 2) {
                    float rawX = motionEvent.getRawX() - this.a;
                    if (!this.d && this.f && Math.abs(rawX) >= this.g) {
                        this.d = true;
                    }
                    if (this.d) {
                        C04E8 c04e83 = this.b;
                        if (c04e83 != null) {
                            c04e83.LIZIZ(rawX);
                        }
                        this.a = motionEvent.getRawX();
                    }
                } else if (numValueOf.intValue() == 1) {
                    if (this.d) {
                        C04E8 c04e84 = this.b;
                        if (c04e84 != null) {
                            c04e84.LIZ();
                        }
                    } else if (this.f && (c04e82 = this.b) != null) {
                        c04e82.LIZJ();
                    }
                } else if (numValueOf.intValue() == 3 && this.d && (c04e8 = this.b) != null) {
                    c04e8.LIZ();
                }
            }
        }
        Boolean boolValueOf = Boolean.valueOf(this.f);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.productlist.w.ProductListDragHandle", "com_bytedance_android_shopping_anchorv4_productlist_widget_ProductListDragHandle_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductListDragHandle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = C357840Dtj.LIZ(3);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.__res_0x7f080458);
        addView(imageView, new FrameLayout.LayoutParams(i, -1));
    }
}
