package com.ss.android.ugc.aweme.search.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;

/* loaded from: classes15.dex */
public class SearchRoundImageView extends SearchImageView {
    public boolean h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f12152m;

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public void setDrawDiffCorners(boolean z) {
        this.h = z;
    }

    public void setOutlineColor(int i) throws Resources.NotFoundException {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), i);
    }

    @Override // com.ss.android.ugc.aweme.search.view.SearchImageView, com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.v.SearchRoundImageView", "com_ss_android_ugc_aweme_search_view_SearchRoundImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SearchRoundImageView(Context context) throws Resources.NotFoundException {
        super(context);
        int i = this.d;
        this.i = i;
        this.j = i;
        this.k = i;
        this.l = i;
        this.f12152m = true;
        UIUtils.dip2Px(getContext(), 0.5f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0600f2);
    }

    @Override // com.ss.android.ugc.aweme.search.view.SearchImageView, android.view.View
    public final void draw(Canvas canvas) {
        this.b.reset();
        this.c.set(0.0f, 0.0f, getWidth(), getHeight());
        if (this.h) {
            Path path = this.b;
            RectF rectF = this.c;
            int i = this.i;
            int i2 = this.j;
            int i3 = this.l;
            int i4 = this.k;
            path.addRoundRect(rectF, new float[]{i, i, i2, i2, i3, i3, i4, i4}, Path.Direction.CW);
            canvas.clipPath(this.b);
            LJIIL(canvas);
            if (this.f12152m) {
                canvas.drawPath(this.b, this.a);
                return;
            }
            return;
        }
        super.draw(canvas);
    }

    public SearchRoundImageView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        int i = this.d;
        this.i = i;
        this.j = i;
        this.k = i;
        this.l = i;
        this.f12152m = true;
        UIUtils.dip2Px(getContext(), 0.5f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0600f2);
    }

    public final void LJIILIIL(float f, boolean z, boolean z2, boolean z3, boolean z4) {
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), f);
        if (z) {
            this.i = iDip2Px;
        } else {
            this.i = 0;
        }
        if (z2) {
            this.j = iDip2Px;
        } else {
            this.j = 0;
        }
        if (z3) {
            this.l = iDip2Px;
        } else {
            this.l = 0;
        }
        if (z4) {
            this.k = iDip2Px;
        } else {
            this.k = 0;
        }
    }
}
