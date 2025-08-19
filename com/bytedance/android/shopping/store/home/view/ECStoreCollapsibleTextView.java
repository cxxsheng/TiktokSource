package com.bytedance.android.shopping.store.home.view;

import X.C0XNL;
import X.C2232401CIx;
import X.C357840Dtj;
import X.C600090NYu;
import X.InterfaceC600120NYx;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.home.view.ECStoreCollapsibleTextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECStoreCollapsibleTextView extends LinearLayout {
    public static final int o = C357840Dtj.LIZIZ(12);
    public static final int p = C357840Dtj.LIZIZ(4);
    public static final int q = C357840Dtj.LIZIZ(8);
    public static final int r = C357840Dtj.LIZIZ(16);
    public static final int s = C357840Dtj.LIZIZ(16);

    /* renamed from: t, reason: collision with root package name */
    public static final float f7246t = DimensUtilKt.getDpFloat(Double.valueOf(1.5d));
    public static final int u = 521541667;
    public C600090NYu a;
    public ImageView b;
    public ImageView c;
    public View d;
    public TextView e;
    public View f;
    public float g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public C2232401CIx f7247m;
    public InterfaceC600120NYx n;

    public final boolean getNeedShowRedSearch() {
        return this.k;
    }

    public final C600090NYu getStyleConfig() {
        return this.a;
    }

    public final void LIZ() {
        View textView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        setOrientation(0);
        this.b = new ImageView(getContext());
        int i = r;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i);
        int i2 = o;
        int i3 = q;
        layoutParams.setMargins(i2, i3, p, i3);
        addView(this.b, layoutParams);
        InterfaceC600120NYx interfaceC600120NYx = this.n;
        if (interfaceC600120NYx == null || (textView = interfaceC600120NYx.LIZIZ(this)) == null) {
            textView = new TextView(getContext());
        }
        this.d = textView;
        addView(textView);
        setGravity(16);
        setBackground(new GradientDrawable());
    }

    public final void setNeedShowRedSearch(boolean z) {
        this.k = z;
    }

    public final void setStyleConfig(C600090NYu c600090NYu) {
        this.a = c600090NYu;
    }

    public final void setCollapseEnable(boolean z) {
        if (this.h != z) {
            this.h = z;
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0NYw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ECStoreCollapsibleTextView eCStoreCollapsibleTextView = this.a;
                    eCStoreCollapsibleTextView.LIZIZ(eCStoreCollapsibleTextView.g);
                }
            });
        }
    }

    public final void setComponentCreator(InterfaceC600120NYx creator) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        this.n = creator;
        LIZ();
    }

    public final void setSearchCameraClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ImageView imageView = this.c;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, listener);
        }
    }

    public final void setSearchTextViewListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        TextView textView = this.e;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, listener);
        }
    }

    public final void LIZJ(float f) {
        ImageView imageView = this.b;
        if (imageView != null) {
            if (this.j == 0) {
                this.j = s;
            }
            int i = s;
            this.j = i;
            int i2 = (int) (i + (f * (((int) (1.5f * r1)) - i)));
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = i2;
            layoutParams.height = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        }
    }

    public final void LIZLLL(float f) {
        if (f > 0.0f) {
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            View view = this.f;
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            ImageView imageView2 = this.c;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            View view2 = this.f;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        ImageView imageView3 = this.c;
        if (imageView3 != null) {
            imageView3.setAlpha(f);
        }
        View view3 = this.f;
        if (view3 != null) {
            view3.setAlpha(f);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.v.ECStoreCollapsibleTextView", "com_bytedance_android_shopping_store_home_view_ECStoreCollapsibleTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setStrokeColor(int[] colors) {
        GradientDrawable gradientDrawable;
        GradientDrawable gradientDrawable2;
        Intrinsics.checkNotNullParameter(colors, "colors");
        int[][] iArr = {LinearLayout.EMPTY_STATE_SET};
        Drawable background = getBackground();
        if ((background instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) background) != null) {
            gradientDrawable2.setStroke((int) f7246t, new ColorStateList(iArr, colors));
        }
        Drawable background2 = getBackground();
        if ((background2 instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background2) != null) {
            gradientDrawable.setCornerRadius(getMeasuredHeight() / 2.0f);
        }
    }

    public final void LIZIZ(float f) {
        int i;
        GradientDrawable gradientDrawable;
        int iBlendARGB;
        Integer num;
        int iIntValue;
        TextView textView;
        this.g = f;
        if (this.f7247m == null) {
            View view = this.d;
            if ((view instanceof TextView) && (textView = (TextView) view) != null) {
                textView.setText(this.f7247m);
            }
        }
        C600090NYu c600090NYu = this.a;
        if (c600090NYu != null && (num = c600090NYu.LJ) != null) {
            int iIntValue2 = num.intValue();
            Integer num2 = c600090NYu.LJFF;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = iIntValue2;
            }
            int iBlendARGB2 = ColorUtils.blendARGB(iIntValue2, iIntValue, this.g);
            TextView textView2 = this.e;
            if (textView2 != null) {
                textView2.setTextColor(iBlendARGB2);
            }
        }
        C600090NYu c600090NYu2 = this.a;
        if (c600090NYu2 != null) {
            Integer num3 = c600090NYu2.LJIIIZ;
            if (num3 != null && c600090NYu2.LJIIIIZZ != null) {
                iBlendARGB = ColorUtils.blendARGB(num3.intValue(), c600090NYu2.LJIIIIZZ.intValue(), this.g);
            } else {
                iBlendARGB = ColorUtils.blendARGB(-15329245, -1, this.g);
            }
            int i2 = (int) (153 + (this.g * 102));
            ImageView imageView = this.b;
            if (imageView != null) {
                imageView.setColorFilter(iBlendARGB);
                imageView.setAlpha(i2);
            }
            invalidate();
        }
        C600090NYu c600090NYu3 = this.a;
        if (c600090NYu3 != null) {
            if (this.h) {
                i = c600090NYu3.LIZIZ & ViewCompat.MEASURED_SIZE_MASK;
            } else {
                i = c600090NYu3.LIZIZ;
            }
            this.l = ColorUtils.blendARGB(c600090NYu3.LIZ, i, this.g);
            Drawable background = getBackground();
            if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                gradientDrawable.setColor(this.l);
            }
        }
        if (this.h) {
            if (this.i > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.width = (int) (getMeasuredHeight() + ((1 - this.g) * (this.i - r4)));
                layoutParams.height = getMeasuredHeight();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
            }
            LIZJ(f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECStoreCollapsibleTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = -1;
        LIZ();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.i = RangesKt___RangesKt.coerceAtLeast(this.i, View.MeasureSpec.getSize(i));
    }
}
