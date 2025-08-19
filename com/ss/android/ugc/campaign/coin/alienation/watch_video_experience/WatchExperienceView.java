package com.ss.android.ugc.campaign.coin.alienation.watch_video_experience;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterText;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class WatchExperienceView extends View {
    public Paint a;
    public String b;
    public int c;
    public boolean d;
    public int e;
    public int f;
    public float g;
    public float h;
    public float i;
    public float j;
    public final int k;

    public final void LIZ() {
        if (!this.d) {
            this.d = true;
            Paint paint = new Paint();
            this.a = paint;
            paint.setAntiAlias(true);
            Context context = getContext();
            if (context != null) {
                try {
                    Typeface fontSync = DuxFontHelper.INSTANCE.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
                    if (fontSync == null) {
                        fontSync = Typeface.DEFAULT;
                        if (fontSync == null) {
                            return;
                        }
                    }
                    Paint paint2 = this.a;
                    if (paint2 != null) {
                        paint2.setTypeface(fontSync);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ali1.watch_video_experience.WatchExperienceView", "gpri1fontyfac", "java/lang/Exception", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ali1.watch_video_experience.WatchExperienceView", "com_ss_android_ugc_campaign_coin_alienation_watch_video_experience_WatchExperienceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final boolean LIZJ(CoinPendantConfCenterText coinPendantConfCenterText) {
        String textColor;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if (coinPendantConfCenterText == null || (textColor = coinPendantConfCenterText.getTextColor()) == null) {
            textColor = "";
        }
        if (Intrinsics.areEqual((Object) null, textColor)) {
            return false;
        }
        if (TextUtils.isEmpty(textColor)) {
            textColor = "#FFFFFF";
        }
        try {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor);
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ali1.watch_video_experience.WatchExperienceView", "setecol", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.i("WatchExperienceView", "suitText textColorStr:".concat(textColor));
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
                float f2 = (this.e - this.i) / f;
                paint.getFontMetrics();
                canvas.drawText(str, f2, (this.f / 2) - ((this.g + this.h) / f), paint);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.ali1.watch_video_experience.WatchExperienceView", "odra", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("WatchExperienceView", "onDraw " + th);
        }
    }

    public WatchExperienceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = UnitUtils.dp2px(1);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ((int) this.j) + this.k);
    }

    public final void LIZIZ(String str, CoinPendantConfCenterText coinPendantConfCenterText) {
        boolean z;
        int iIntValue;
        float fDescent;
        float fAscent;
        Integer textSize;
        try {
            LIZ();
            boolean zLIZJ = LIZJ(coinPendantConfCenterText);
            boolean z2 = false;
            if (!Intrinsics.areEqual(this.b, str)) {
                this.b = str;
                z = true;
            } else {
                z = false;
            }
            if (coinPendantConfCenterText == null || (textSize = coinPendantConfCenterText.getTextSize()) == null) {
                iIntValue = 0;
            } else {
                iIntValue = textSize.intValue();
            }
            if (this.c != iIntValue) {
                this.c = iIntValue;
                float fDp2px = UnitUtils.dp2px(iIntValue);
                Paint paint = this.a;
                if (paint != null) {
                    paint.setTextSize(fDp2px);
                }
                this.j = fDp2px;
                Paint paint2 = this.a;
                if (paint2 != null) {
                    fDescent = paint2.descent();
                } else {
                    fDescent = 0.0f;
                }
                this.g = fDescent;
                Paint paint3 = this.a;
                if (paint3 != null) {
                    fAscent = paint3.ascent();
                } else {
                    fAscent = 0.0f;
                }
                this.h = fAscent;
                z2 = true;
            }
            if (!zLIZJ && !z && !z2) {
                return;
            }
            Paint paint4 = this.a;
            if (paint4 != null) {
                if (TextUtils.isEmpty(str)) {
                    this.i = 0.0f;
                } else if (str != null) {
                    this.i = paint4.measureText(str);
                }
            }
            invalidate();
            requestLayout();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.ali1.watch_video_experience.WatchExperienceView", "sete", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("WatchExperienceView", "setText " + th);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.e = i;
        this.f = i2;
    }
}
