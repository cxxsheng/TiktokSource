package com.bytedance.dux.selection;

import X.C0XNL;
import X.C1111104Gc;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.largefont.DuxLargeFontHelper;
import com.bytedance.dux.radio.DuxRadio;
import com.bytedance.dux.selection.DuxSelectionPanelItemView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public class DuxSelectionPanelItemView extends ConstraintLayout {
    public boolean a;
    public boolean b;
    public boolean c;
    public final DuxImageView d;
    public final DuxTextView e;
    public final DuxRadio f;
    public final DuxCheckBox g;
    public final View h;
    public final boolean i;
    public boolean j;
    public boolean k;

    public final boolean getAdaptLargeFont() {
        return this.i;
    }

    public final DuxCheckBox getCheckBox() {
        return this.g;
    }

    public final boolean getDisableRadio() {
        return this.j;
    }

    public final DuxImageView getIconView() {
        return this.d;
    }

    public final boolean getLimitLargeFontScale() {
        return this.c;
    }

    public final DuxRadio getRadioView() {
        return this.f;
    }

    public final boolean getSelect() {
        return this.k;
    }

    public final boolean getShowDivider() {
        return this.b;
    }

    public final DuxTextView getTextView() {
        return this.e;
    }

    public int getLayoutId() {
        if (this.i) {
            return R.layout.__res_0x7f0d0c38;
        }
        return R.layout.__res_0x7f0d0c37;
    }

    public final boolean D1() {
        if (this.j) {
            return this.k;
        }
        if (this.a) {
            return this.g.isChecked();
        }
        return this.f.isChecked();
    }

    public final void setDisableRadio(boolean z) {
        this.j = z;
    }

    public final void setLimitLargeFontScale(boolean z) {
        this.c = z;
    }

    public final void setMultiSelect(boolean z) {
        this.a = z;
    }

    public final void setSelect(boolean z) {
        this.k = z;
    }

    public final void setShowDivider(boolean z) {
        this.b = z;
    }

    private final void setDividerMode(boolean z) {
        if (z) {
            ViewExtensionsKt.LJIIIIZZ(this.h);
        } else {
            ViewExtensionsKt.makeGone(this.h);
        }
    }

    public final void setItemSelected(boolean z) {
        if (this.j) {
            this.k = z;
        } else if (this.a) {
            this.g.setChecked(z);
            this.k = z;
        } else {
            this.f.setChecked(z);
            this.k = z;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.du.sel5.DuxSelectionPanelItemView", "com_bytedance_dux_selection_DuxSelectionPanelItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSelectMode(boolean z) {
        this.a = z;
        if (z) {
            ViewExtensionsKt.LJIIIIZZ(this.g);
            ViewExtensionsKt.makeGone(this.f);
        } else {
            ViewExtensionsKt.makeGone(this.g);
            ViewExtensionsKt.LJIIIIZZ(this.f);
        }
        setItemSelected(D1());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxSelectionPanelItemView(Context context, AttributeSet attributeSet, boolean z, boolean z2, Boolean bool, boolean z3) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = z;
        this.b = z2;
        this.c = z3;
        Lazy lazy = DuxLargeFontHelper.LIZ;
        boolean zLIZ = DuxLargeFontHelper.LIZ(DuxComponent.SELECTION, bool);
        this.i = zLIZ;
        ViewGroup.inflate(context, getLayoutId(), this);
        if (!zLIZ) {
            setMinHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DuxImageView duxImageView = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = duxImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_text);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.e = duxTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vbb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DuxRadio duxRadio = (DuxRadio) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.f = duxRadio;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.checkbox);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        DuxCheckBox duxCheckBox = (DuxCheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.g = duxCheckBox;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        duxCheckBox.setClickable(false);
        setSelectMode(this.a);
        setDividerMode(this.b);
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.0Wdq
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                DuxSelectionPanelItemView duxSelectionPanelItemView = this.a;
                if (duxSelectionPanelItemView.a && duxSelectionPanelItemView.D1()) {
                    host.setSelected(true);
                }
            }
        });
        if (this.c) {
            C1111104Gc.LIZ(20, 20, duxImageView);
            C1111104Gc.LIZJ(duxTextView, 15.0f);
            duxRadio.setLimitLargeFontScale(true);
            duxCheckBox.LJ();
        }
    }
}
