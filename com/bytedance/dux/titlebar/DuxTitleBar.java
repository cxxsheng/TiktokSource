package com.bytedance.dux.titlebar;

import X.C0XNL;
import X.C1111104Gc;
import X.C840130Wqm;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.largefont.DuxLargeFontHelper;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;

/* loaded from: classes14.dex */
public abstract class DuxTitleBar extends FrameLayout {
    public static final DuxComponent e = DuxComponent.TITLE_BAR;
    public TextView a;
    public boolean b;
    public boolean c;
    public C840130Wqm d;

    public abstract void LIZLLL(boolean z);

    public abstract void setDividerLineBackground(int i);

    public TextView getTitleView() {
        return this.a;
    }

    public int getIconSize() {
        C840130Wqm c840130Wqm = this.d;
        if (c840130Wqm != null) {
            Integer numLIZIZ = c840130Wqm.LIZIZ();
            if (numLIZIZ != null) {
                return DuxUnitExtensionKt.dp2px(numLIZIZ.intValue());
            }
            return LIZ(24);
        }
        return LIZ(24);
    }

    public float getButtonFontSize() {
        C840130Wqm c840130Wqm = this.d;
        if (c840130Wqm != null) {
            Float fLIZJ = c840130Wqm.LIZJ();
            if (fLIZJ != null) {
                return DuxUnitExtensionKt.dp2px(fLIZJ.floatValue());
            }
            return LIZ(15);
        }
        return LIZ(15);
    }

    public float getTitleFontSize() {
        C840130Wqm c840130Wqm = this.d;
        if (c840130Wqm != null) {
            Float fLIZLLL = c840130Wqm.LIZLLL();
            if (fLIZLLL != null) {
                return DuxUnitExtensionKt.dp2px(fLIZLLL.floatValue());
            }
            return LIZ(17);
        }
        return LIZ(17);
    }

    public void setAdaptLargeFont(Boolean bool) {
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.b = DuxLargeFontHelper.LIZ(e, bool);
    }

    public void setTitle(int i) {
        TextView textView = this.a;
        if (textView == null) {
            return;
        }
        textView.setText(i);
    }

    public void setTitleColor(int i) {
        TextView textView = this.a;
        if (textView == null) {
            return;
        }
        textView.setTextColor(i);
    }

    public void setTitleSize(float f) {
        TextView textView = this.a;
        if (textView == null) {
            return;
        }
        textView.setTextSize(f);
    }

    public void setTitleSizePixel(float f) {
        TextView textView = this.a;
        if (textView == null) {
            return;
        }
        textView.setTextSize(0, f);
    }

    public final int LIZ(int i) {
        if (this.b) {
            if (this.c) {
                return C1111104Gc.LIZIZ(Integer.valueOf(i));
            }
            return DuxUnitExtensionKt.LJ(i);
        }
        return DuxUnitExtensionKt.dp2px(i);
    }

    public final void LIZIZ(View... viewArr) {
        for (View view : viewArr) {
            view.getLayoutParams().width = getIconSize() + (DuxUnitExtensionKt.dp2px(10) * 2);
        }
    }

    public void setTitle(CharSequence charSequence) {
        TextView textView = this.a;
        if (textView == null) {
            return;
        }
        textView.setText(charSequence);
    }

    public final void LIZJ(TextView... textViewArr) {
        if (this.b && this.c && this.d == null) {
            for (TextView textView : textViewArr) {
                textView.setTextSize(0, C1111104Gc.LIZLLL(Float.valueOf(textView.getTextSize())));
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.du.tit.DuxTitleBar", "com_bytedance_dux_titlebar_DuxTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public DuxTitleBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.b = DuxLargeFontHelper.LIZ(e, null);
        this.c = false;
    }

    public DuxTitleBar(Context context, AttributeSet attributeSet, int i, Boolean bool) {
        super(context, attributeSet, i);
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.b = DuxLargeFontHelper.LIZ(e, null);
        this.c = false;
        setAdaptLargeFont(bool);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04010c, R.attr.__res_0x7f040533, R.attr.__res_0x7f040534, R.attr.__res_0x7f040541, R.attr.__res_0x7f04085e});
            if (typedArrayObtainStyledAttributes.hasValue(0)) {
                setAdaptLargeFont(Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(0, false)));
            }
            boolean z = typedArrayObtainStyledAttributes.getBoolean(4, false);
            this.c = z;
            this.d = C840130Wqm.LJFF.LIZ(z);
            typedArrayObtainStyledAttributes.recycle();
        }
        if (getBackground() == null) {
            setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGPrimary));
        }
    }
}
