package com.ss.android.ugc.aweme.search.filter.component.board;

import X.C0XNL;
import X.C1044620dBJ;
import X.C1214150hak;
import X.C879860YWv;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class BaseBoardTextView extends LinearLayout {
    public final ImageView a;
    public final LinearLayout b;
    public final DmtTextView c;
    public final DmtTextView d;
    public boolean e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseBoardTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final ImageView getFilterIconLeft() {
        return this.a;
    }

    public final DmtTextView getFilterMainTitleText() {
        return this.c;
    }

    public final DmtTextView getFilterSubTitleText() {
        return this.d;
    }

    public final LinearLayout getFilterTitleContent() {
        return this.b;
    }

    public final boolean getMIsSelected() {
        return this.e;
    }

    public final void setMIsSelected(boolean z) {
        this.e = z;
    }

    public final void setMainTitleText(int i) {
        this.c.setVisibility(0);
        this.c.setText(i);
    }

    public final void setMainTitleTextColor(Integer num) {
        if (num != null) {
            num.intValue();
            this.c.setTextColor(num.intValue());
        }
    }

    public final void setSubTitleText(int i) {
        this.d.setVisibility(0);
        this.d.setText(i);
    }

    public final void setSubTitleTextColor(Integer num) {
        if (num != null) {
            num.intValue();
            this.d.setTextColor(num.intValue());
        }
    }

    public final void setMainTitleText(String str) {
        if (str != null && str.length() != 0) {
            this.c.setVisibility(0);
            this.c.setText(str);
        } else {
            this.c.setVisibility(8);
        }
    }

    public final void setMainTitleTextSize(Double d) {
        if (d != null) {
            d.doubleValue();
            this.c.setTextSize(0, UnitUtils.sp2px(d.doubleValue()));
        }
    }

    public final void setSubTitleText(String str) {
        if (str != null && str.length() != 0) {
            this.d.setVisibility(0);
            this.d.setText(str);
        } else {
            this.d.setVisibility(8);
        }
    }

    public final void setSubTitleTextSize(Double d) {
        if (d != null) {
            d.doubleValue();
            this.d.setTextSize(0, UnitUtils.sp2px(d.doubleValue()));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.boa.BaseBoardTextView", "com_ss_android_ugc_aweme_search_filter_component_board_BaseBoardTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(Boolean bool, boolean z) {
        this.e = z;
        boolean z2 = false;
        if (z) {
            TextPaint paint = this.c.getPaint();
            if (paint != null) {
                paint.setFakeBoldText(true);
            }
            TextPaint paint2 = this.d.getPaint();
            if (paint2 != null) {
                if (bool == null || Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    z2 = true;
                }
                paint2.setFakeBoldText(z2);
                return;
            }
            return;
        }
        TextPaint paint3 = this.c.getPaint();
        if (paint3 != null) {
            paint3.setFakeBoldText(false);
        }
        TextPaint paint4 = this.d.getPaint();
        if (paint4 == null) {
            return;
        }
        paint4.setFakeBoldText(false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseBoardTextView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d31e2, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ioj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ipn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.io0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ipg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }

    public final void LIZIZ(int i, int i2, int i3, Drawable drawable) {
        if (drawable == null) {
            this.a.setVisibility(8);
            return;
        }
        this.a.setVisibility(0);
        this.a.setImageDrawable(drawable);
        IndicatorExternalsKt.LIZ(this.a, DuxUnitExtensionKt.dp2px(i));
        C1044620dBJ.LJJJLL(this.a, DuxUnitExtensionKt.dp2px(i2));
        C1214150hak.LJII(this.a, DuxUnitExtensionKt.dp2px(i3));
    }

    public final void LIZJ(int i, int i2, Integer num, int i3) {
        if (num == null) {
            this.a.setVisibility(8);
            return;
        }
        this.a.setVisibility(0);
        WeakReference<Context> weakReference = C879860YWv.LIZ;
        ImageView imageView = this.a;
        int iIntValue = num.intValue();
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        imageView.setImageResource(iIntValue);
        IndicatorExternalsKt.LIZ(this.a, DuxUnitExtensionKt.dp2px(i));
        C1044620dBJ.LJJJLL(this.a, DuxUnitExtensionKt.dp2px(i2));
        C1214150hak.LJII(this.a, DuxUnitExtensionKt.dp2px(i3));
    }
}
