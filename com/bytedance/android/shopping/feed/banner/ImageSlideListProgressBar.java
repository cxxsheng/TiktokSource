package com.bytedance.android.shopping.feed.banner;

import X.AbstractViewOnClickListenerC324150CgU;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.banner.ImageSlideListProgressBar;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class ImageSlideListProgressBar extends LinearLayout {
    public final Context a;
    public int b;
    public final int c;
    public Function1<? super Boolean, Unit> d;
    public boolean e;

    public final boolean getMIsClickEnabled() {
        return this.e;
    }

    public final Function1<Boolean, Unit> getOnProgressBarSelected() {
        return this.d;
    }

    public final void setMIsClickEnabled(boolean z) {
        this.e = z;
    }

    public final void setOnProgressBarSelected(Function1<? super Boolean, Unit> function1) {
        this.d = function1;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.ban.ImageSlideListProgressBar", "com_bytedance_android_shopping_feed_banner_ImageSlideListProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setImageSlideListProgressBar(int i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        this.b = 0;
        if (i <= 1) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        final int i2 = 0;
        do {
            final Context mContext = this.a;
            Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
            FrameLayout frameLayout = new FrameLayout(mContext) { // from class: X.03vd
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(mContext, null, 0);
                    Intrinsics.checkNotNullParameter(mContext, "context");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(mContext), R.layout.__res_0x7f0d0d36, this, true);
                    Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.eyx), "findViewById(...)");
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
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.f.ban.ImageSlideProgressBar", "com_bytedance_android_shopping_feed_banner_ImageSlideProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            };
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
            if (i2 != i - 1) {
                layoutParams.setMargins(0, 0, this.c, 0);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
            if (this.e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new AbstractViewOnClickListenerC324150CgU() { // from class: X.03ve
                    @Override // X.AbstractViewOnClickListenerC324150CgU
                    public final void LIZ(View v) {
                        Function1<Boolean, Unit> onProgressBarSelected;
                        boolean z;
                        Intrinsics.checkNotNullParameter(v, "v");
                        ImageSlideListProgressBar imageSlideListProgressBar = this.g;
                        if (imageSlideListProgressBar.b != i2 && (onProgressBarSelected = imageSlideListProgressBar.getOnProgressBarSelected()) != null) {
                            if (i2 > this.g.b) {
                                z = true;
                            } else {
                                z = false;
                            }
                            onProgressBarSelected.invoke(Boolean.valueOf(z));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(null, null, 3);
                    }
                });
            }
            addView(frameLayout);
            i2++;
        } while (i2 < i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageSlideListProgressBar(Context ctx, AttributeSet attributeSet) {
        super(ctx, attributeSet, 0);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.a = getContext();
        this.c = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 5.0d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
