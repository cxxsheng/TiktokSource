package com.ss.android.ugc.campaign.coin.awardpendant.view;

import X.C0XNL;
import X.C1125840fIJ;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TimerItalicView extends View {
    public Paint a;
    public String b;
    public int c;
    public boolean d;
    public int e;
    public int f;
    public float g;
    public float h;

    public final void LIZ() {
        Paint paint;
        if (!this.d) {
            this.d = true;
            Paint paint2 = new Paint();
            this.a = paint2;
            paint2.setAntiAlias(true);
            Paint paint3 = this.a;
            if (paint3 != null) {
                paint3.setTextSkewX(-0.05f);
            }
            Context context = getContext();
            if (context != null) {
                try {
                    Typeface font = ResourcesCompat.getFont(context.getApplicationContext(), R.font.__res_0x7f090005);
                    if (font != null && (paint = this.a) != null) {
                        paint.setTypeface(font);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.awa.v.tim4", "gpri1fontyfac", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.awa.v.tim4", "com_ss_android_ugc_campaign_coin_awardpendant_view_TimerItalicView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final boolean LIZJ(C1125840fIJ c1125840fIJ) {
        String strLIZJ;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if (c1125840fIJ == null || (strLIZJ = c1125840fIJ.LIZJ()) == null) {
            strLIZJ = "";
        }
        if (Intrinsics.areEqual((Object) null, strLIZJ)) {
            return false;
        }
        if (TextUtils.isEmpty(strLIZJ)) {
            strLIZJ = "#FFFFFF";
        }
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZJ);
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.awa.v.tim4", "setecol", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.i("TimerItalicView", "suitText textColorStr:".concat(strLIZJ));
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
        }
        Paint paint = this.a;
        if (paint != null) {
            paint.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            return true;
        }
        return true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        try {
            super.onDraw(canvas);
            String str = this.b;
            if (str != null && (paint = this.a) != null && !TextUtils.isEmpty(str)) {
                float f = 2;
                float f2 = (this.e - this.g) / f;
                float f3 = paint.getFontMetrics().descent;
                float f4 = this.f;
                canvas.drawText(str, f2, (f4 - ((f4 - this.h) / f)) - f3, paint);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.awa.v.tim4", "odra", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("TimerItalicView", "onDraw " + th);
        }
    }

    public TimerItalicView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void LIZIZ(String str, C1125840fIJ c1125840fIJ) {
        boolean z;
        int iLIZLLL;
        try {
            LIZ();
            boolean zLIZJ = LIZJ(c1125840fIJ);
            boolean z2 = false;
            if (!Intrinsics.areEqual(this.b, str)) {
                this.b = str;
                z = true;
            } else {
                z = false;
            }
            if (c1125840fIJ == null) {
                iLIZLLL = 0;
            } else {
                iLIZLLL = c1125840fIJ.LIZLLL();
            }
            if (this.c != iLIZLLL) {
                this.c = iLIZLLL;
                float fDp2px = UnitUtils.dp2px(iLIZLLL);
                Paint paint = this.a;
                if (paint != null) {
                    paint.setTextSize(fDp2px);
                }
                this.h = fDp2px;
                z2 = true;
            }
            if (!zLIZJ && !z && !z2) {
                return;
            }
            Paint paint2 = this.a;
            if (paint2 != null) {
                if (TextUtils.isEmpty(str)) {
                    this.g = 0.0f;
                } else if (str != null) {
                    this.g = paint2.measureText(str);
                }
            }
            invalidate();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.awa.v.tim4", "sete", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("TimerItalicView", "setText " + th);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.e = i;
        this.f = i2;
    }
}
