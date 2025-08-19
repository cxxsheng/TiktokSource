package com.ss.android.ugc.aweme.profile.ui.view;

import X.C04B5;
import X.C0XNL;
import X.C1692760u2h;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ProfileEditLocationSideBar extends View {
    public List<String> a;
    public final int b;
    public final TextPaint c;
    public int d;
    public int e;
    public int f;
    public C04B5 g;

    public final C04B5 getOnSelectListener() {
        return this.g;
    }

    public final void setOnSelectListener(C04B5 c04b5) {
        this.g = c04b5;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = this.f + this.b;
        for (String str : this.a) {
            float width = getWidth() - ((int) UIUtils.dip2Px(getContext(), 15.0f));
            TextPaint textPaint = this.c;
            TextPaint textPaint2 = null;
            if (textPaint == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paint");
                textPaint = null;
            }
            float fMeasureText = width + (textPaint.measureText(str) / 2);
            TextPaint textPaint3 = this.c;
            if (textPaint3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paint");
                textPaint3 = null;
            }
            float f2 = f - textPaint3.getFontMetrics().bottom;
            TextPaint textPaint4 = this.c;
            if (textPaint4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paint");
            } else {
                textPaint2 = textPaint4;
            }
            canvas.drawText(str, fMeasureText, f2, textPaint2);
            f += this.f + this.b;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        Integer numValueOf;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null && (numValueOf.intValue() == 0 || numValueOf.intValue() == 2)) {
            int y = (int) (motionEvent.getY() / (this.f + this.b));
            if (y < this.a.size() && y >= 0) {
                C04B5 c04b5 = this.g;
                if (c04b5 != null) {
                    c04b5.LIZ(this.a.get(y));
                }
                zOnTouchEvent = true;
            } else {
                zOnTouchEvent = false;
            }
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.v.ProfileEditLocationSideBar", "com_ss_android_ugc_aweme_profile_ui_view_ProfileEditLocationSideBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setItem(List<String> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.a = items;
        if (!items.isEmpty()) {
            TextPaint textPaint = this.c;
            TextPaint textPaint2 = null;
            if (textPaint == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paint");
                textPaint = null;
            }
            this.d = ((int) textPaint.measureText(items.get(0))) + ((int) UIUtils.dip2Px(getContext(), 20.0f));
            TextPaint textPaint3 = this.c;
            if (textPaint3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paint");
                textPaint3 = null;
            }
            float f = textPaint3.getFontMetrics().descent;
            TextPaint textPaint4 = this.c;
            if (textPaint4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paint");
            } else {
                textPaint2 = textPaint4;
            }
            int i = ((int) (f - textPaint2.getFontMetrics().ascent)) + 1;
            this.f = i;
            this.e = (i * items.size()) + (this.b * items.size());
        }
        requestLayout();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(this.d, this.e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileEditLocationSideBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = CollectionsKt__CollectionsKt.emptyList();
        ProfileLargeFontModeUtil.LIZ.getClass();
        float fLJIIZILJ = ProfileLargeFontModeUtil.LJIIZILJ(10);
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198);
        this.b = DimensUtilKt.getDp(Double.valueOf(1.5d));
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        textPaint.setTextSize(fLJIIZILJ);
        synchronized (C1692760u2h.LIZ()) {
        }
        textPaint.setTypeface(null);
        textPaint.setTextAlign(Paint.Align.RIGHT);
        this.c = textPaint;
    }
}
