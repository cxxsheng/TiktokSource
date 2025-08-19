package com.ss.android.ugc.aweme.editSticker.text.view;

import X.C05U6;
import X.C0XNL;
import X.C291750BOw;
import X.InterfaceC1372180lhd;
import Y.ACListenerS41S0200000_29;
import Y.ARunnableS162S0200000_29;
import Y.ARunnableS365S0100000_29;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public class ColorSelectLayout extends FrameLayout {
    public static final int[] j = {-1, ViewCompat.MEASURED_STATE_MASK, -1425344, -27843, -864954, -805, -8863138, -8861530, -13265168, -14400333, -11053355, -469015, -5994149, -13479364, -13670003, -7170146, -13421773};
    public static final int[] k = {R.string.__res_0x7f1115ed, R.string.__res_0x7f1115dd, R.string.__res_0x7f1115eb, R.string.__res_0x7f1115e8, R.string.__res_0x7f1115ee, R.string.__res_0x7f1115e7, R.string.__res_0x7f1115e2, R.string.__res_0x7f1115e6, R.string.__res_0x7f1115e4, R.string.__res_0x7f1115df, R.string.__res_0x7f1115ea, R.string.__res_0x7f1115e9, R.string.__res_0x7f1115de, R.string.__res_0x7f1115e1, R.string.__res_0x7f1115e3, R.string.__res_0x7f1115e5, R.string.__res_0x7f1115e0};
    public final Context a;
    public final int b;
    public int c;
    public boolean d;
    public boolean e;
    public InterfaceC1372180lhd f;
    public final List<ColorCircleView> g;
    public LinearLayout h;
    public C291750BOw i;

    public final void LIZIZ() {
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            ColorCircleView colorCircleView = (ColorCircleView) it.next();
            if (colorCircleView.g) {
                LIZJ(colorCircleView, true);
                colorCircleView.g = false;
                colorCircleView.setSelected(false);
            }
        }
    }

    public final void LIZ() {
        ((ArrayList) this.g).clear();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.h);
        View view = new View(this.a);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) UIUtils.dip2Px(16.0f), -1);
        layoutParams.gravity = 16;
        this.h.addView(view, layoutParams);
        int i = 0;
        do {
            if (this.d) {
                this.c = (int) UIUtils.dip2Px(34.0f);
            }
            int i2 = this.c;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i2, i2);
            Context context = this.a;
            boolean z = this.d;
            ColorCircleView colorCircleView = new ColorCircleView(context, (AttributeSet) null);
            colorCircleView.h = z;
            int[] iArr = j;
            int i3 = iArr[i];
            colorCircleView.f = i3;
            colorCircleView.a.setColor(i3);
            colorCircleView.invalidate();
            colorCircleView.setTag(Integer.valueOf(iArr[i]));
            colorCircleView.setContentDescription(this.a.getString(k[i]));
            if (i == 16) {
                layoutParams2.rightMargin = (int) UIUtils.dip2Px(this.a, 16.0f);
            } else {
                layoutParams2.rightMargin = this.b;
            }
            if (!this.e || i > 0) {
                layoutParams2.leftMargin = (int) UIUtils.dip2Px(this.a, 2.0f);
            }
            layoutParams2.gravity = 16;
            this.h.addView(colorCircleView, layoutParams2);
            ((ArrayList) this.g).add(colorCircleView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(colorCircleView, new ACListenerS41S0200000_29(this, colorCircleView, 11));
            C05U6.LIZ(colorCircleView);
            i++;
        } while (i < 17);
    }

    public void setColorChangeListener(InterfaceC1372180lhd interfaceC1372180lhd) {
        this.f = interfaceC1372180lhd;
    }

    public void setIsInSubtitle(boolean z) {
        this.e = z;
    }

    public void setNewStyle(boolean z) {
        this.d = z;
        LIZ();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.v.col51", "com_ss_android_ugc_aweme_editSticker_text_view_ColorSelectLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setSelectColorView(int i) {
        LIZIZ();
        Iterator it = ((ArrayList) this.g).iterator();
        while (it.hasNext()) {
            ColorCircleView colorCircleView = (ColorCircleView) it.next();
            if (colorCircleView != null && ((Integer) colorCircleView.getTag()).intValue() == i) {
                LIZJ(colorCircleView, false);
                colorCircleView.g = true;
                colorCircleView.setSelected(true);
                this.i.LIZ(colorCircleView);
                TimonTransmit.android_view_View_postDelayed(this, new ARunnableS365S0100000_29(colorCircleView, 1), 100L);
                return;
            }
        }
    }

    public void setDefault(int i) {
        LIZIZ();
        ColorCircleView colorCircleView = (ColorCircleView) ((ArrayList) this.g).get(0);
        Iterator it = ((ArrayList) this.g).iterator();
        while (true) {
            if (it.hasNext()) {
                ColorCircleView colorCircleView2 = (ColorCircleView) it.next();
                if (colorCircleView2 != null && colorCircleView2.getColor() == i) {
                    colorCircleView = colorCircleView2;
                    break;
                }
            } else if (colorCircleView == null) {
                return;
            }
        }
        LIZJ(colorCircleView, false);
        colorCircleView.g = true;
        colorCircleView.setSelected(true);
        C291750BOw c291750BOw = this.i;
        c291750BOw.getClass();
        TimonTransmit.android_view_View_postDelayed(c291750BOw, new ARunnableS162S0200000_29(c291750BOw, colorCircleView, 1), 100L);
        int color = colorCircleView.getColor();
        InterfaceC1372180lhd interfaceC1372180lhd = this.f;
        if (interfaceC1372180lhd != null) {
            interfaceC1372180lhd.LIZ(color);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.c = getMeasuredHeight();
    }

    public ColorSelectLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = 80;
        this.g = new ArrayList();
        this.a = context;
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0408c9});
            this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, (int) UIUtils.dip2Px(context, 6.0f));
            typedArrayObtainStyledAttributes.recycle();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.edi1.tex.v.col51", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            this.b = (int) UIUtils.dip2Px(context, 6.0f);
        }
        this.c = (int) UIUtils.dip2Px(context, 30.0f);
        this.h = new LinearLayout(getContext());
        this.i = new C291750BOw(getContext());
        this.i.addView(this.h, new FrameLayout.LayoutParams(-1, -1));
        this.i.setHorizontalScrollBarEnabled(false);
        addView(this.i, new FrameLayout.LayoutParams(-1, -1));
        LIZ();
    }

    public final void LIZJ(View view, boolean z) {
        float f;
        float f2;
        float f3;
        if (this.d) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        float[] fArr = new float[2];
        float f4 = 1.2f;
        if (z) {
            f = 1.2f;
        } else {
            f = 1.0f;
        }
        fArr[0] = f;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 1.2f;
        }
        fArr[1] = f2;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", fArr);
        float[] fArr2 = new float[2];
        if (z) {
            f3 = 1.2f;
        } else {
            f3 = 1.0f;
        }
        fArr2[0] = f3;
        if (z) {
            f4 = 1.0f;
        }
        fArr2[1] = f4;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", fArr2);
        animatorSet.setDuration(200L);
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.start();
    }
}
