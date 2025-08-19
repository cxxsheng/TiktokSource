package com.bytedance.dux.titlebar;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DuxContainerTitleBar extends DuxTitleBar {
    public ImageView f;
    public ImageView g;
    public FrameLayout h;
    public ImageView i;
    public View j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f7520m;
    public int n;

    public final ImageView getEndButton() {
        return this.i;
    }

    public final FrameLayout getEndContainer() {
        return this.h;
    }

    public final int getMEnd0Color() {
        return this.f7520m;
    }

    public final int getMEnd1Color() {
        return this.n;
    }

    public final int getMStart0Color() {
        return this.k;
    }

    public final int getMStart1Color() {
        return this.l;
    }

    public final ImageView getStartButton0() {
        return this.f;
    }

    public final ImageView getStartButton1() {
        return this.g;
    }

    public final void LJ() {
        LIZIZ(this.f, this.g, this.i);
        LIZJ(this.a);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ImageView startButton0 = getStartButton0();
        if (startButton0 != null) {
            ViewExtensionsKt.LIZIZ(startButton0, DuxUnitExtensionKt.dp2px(44), DuxUnitExtensionKt.dp2px(44), false);
        }
        ImageView startButton1 = getStartButton1();
        if (startButton1 != null) {
            ViewExtensionsKt.LIZIZ(startButton1, DuxUnitExtensionKt.dp2px(44), DuxUnitExtensionKt.dp2px(44), false);
        }
        ImageView endButton = getEndButton();
        if (endButton != null) {
            ViewExtensionsKt.LIZIZ(endButton, DuxUnitExtensionKt.dp2px(44), DuxUnitExtensionKt.dp2px(44), false);
        }
    }

    public final void setMEnd0Color(int i) {
        this.f7520m = i;
    }

    public final void setMEnd1Color(int i) {
        this.n = i;
    }

    public final void setMStart0Color(int i) {
        this.k = i;
    }

    public final void setMStart1Color(int i) {
        this.l = i;
    }

    @Override // com.bytedance.dux.titlebar.DuxTitleBar
    public void setDividerLineBackground(int i) {
        View view = this.j;
        if (view != null) {
            view.setBackgroundColor(i);
        }
    }

    @Override // com.bytedance.dux.titlebar.DuxTitleBar
    public final void LIZLLL(boolean z) {
        int i;
        View view = this.j;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    @Override // com.bytedance.dux.titlebar.DuxTitleBar, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.tit.DuxContainerTitleBar", "com_bytedance_dux_titlebar_DuxContainerTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxContainerTitleBar(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet, 0, null);
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.b) {
            i = R.layout.__res_0x7f0d0c31;
        } else {
            i = R.layout.__res_0x7f0d0c30;
        }
        FrameLayout.inflate(context, i, this);
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nkk);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nkm);
        this.h = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hp1);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mxw);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.line);
        LJ();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04010c, R.attr.__res_0x7f04020d, R.attr.__res_0x7f04025f, R.attr.__res_0x7f04031a, R.attr.__res_0x7f040411, R.attr.__res_0x7f0404fe}, 0, 0);
            try {
                setTitle(typedArrayObtainStyledAttributes.getString(1));
                setTitleColor(typedArrayObtainStyledAttributes.getColor(2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary)));
                setTitleSizePixel(typedArrayObtainStyledAttributes.getDimension(3, getTitleFontSize()));
                int color = typedArrayObtainStyledAttributes.getColor(5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0600f2));
                LIZLLL(typedArrayObtainStyledAttributes.getBoolean(4, false));
                setDividerLineBackground(color);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }
}
