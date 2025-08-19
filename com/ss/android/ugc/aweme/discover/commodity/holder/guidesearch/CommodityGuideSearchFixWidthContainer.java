package com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch;

import X.C0XNL;
import X.C938603ev;
import X.InterfaceC818260Vwb;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CommodityGuideSearchFixWidthContainer extends FrameLayout {
    public final ILargeFontModeService a;
    public float b;
    public final float c;
    public float d;
    public float e;
    public InterfaceC818260Vwb f;
    public int g;

    public final float getDefaultItemWidth() {
        return this.c;
    }

    public final float getFontScale() {
        return this.b;
    }

    public final InterfaceC818260Vwb getItemOversizeListener() {
        return this.f;
    }

    public final float getMaxItemWidth() {
        return this.e;
    }

    public final float getMinItemWidth() {
        return this.d;
    }

    public final int getPosition() {
        return this.g;
    }

    public final void setFontScale(float f) {
        this.b = f;
    }

    public final void setItemOversizeListener(InterfaceC818260Vwb interfaceC818260Vwb) {
        this.f = interfaceC818260Vwb;
    }

    public final void setMinItemWidth(float f) {
        this.d = f;
    }

    public final void setPosition(int i) {
        this.g = i;
    }

    public final void setMaxItemWidth(float f) {
        if (f != Float.MAX_VALUE) {
            f *= this.b;
        }
        this.e = f;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.gui3.CommodityGuideSearchFixWidthContainer", "com_ss_android_ugc_aweme_discover_commodity_holder_guidesearch_CommodityGuideSearchFixWidthContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommodityGuideSearchFixWidthContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        this.a = iLargeFontModeServiceLIZ;
        this.b = iLargeFontModeServiceLIZ.getFontMode().getFontScale() >= 1.0f ? iLargeFontModeServiceLIZ.getFontMode().getFontScale() : 1.0f;
        float fLIZ = C938603ev.LIZ(81);
        this.c = fLIZ;
        this.d = fLIZ;
        this.e = C938603ev.LIZ(92) * this.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        float measuredWidth = getMeasuredWidth();
        float f = this.e;
        if (measuredWidth > f) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f, 1073741824), i2);
            InterfaceC818260Vwb interfaceC818260Vwb = this.f;
            if (interfaceC818260Vwb != null) {
                interfaceC818260Vwb.LIZ(UIUtils.px2dip(getContext(), this.e) / this.a.getFontMode().getFontScale(), this.g, this.a.isLargeFontMode());
                return;
            }
            return;
        }
        float f2 = this.d;
        if (measuredWidth > f2 && measuredWidth <= f) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f, 1073741824), i2);
        } else {
            if (measuredWidth > f2) {
                return;
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f2, 1073741824), i2);
        }
    }
}
