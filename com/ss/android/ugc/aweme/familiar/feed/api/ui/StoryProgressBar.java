package com.ss.android.ugc.aweme.familiar.feed.api.ui;

import X.C018H;
import X.C0XNL;
import X.C1667560tO3;
import X.C2248551Css;
import X.InterfaceC1399450mPc;
import X.InterfaceC1665600tKt;
import X.InterfaceC1667660tOD;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.model.ProgressBarConfig;
import defpackage.v2;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class StoryProgressBar extends View implements InterfaceC1399450mPc {
    public static final /* synthetic */ int r = 0;
    public final RectF a;
    public final Path b;
    public final float[] c;
    public int d;
    public float drawPercentProgress;
    public int e;
    public int f;
    public float g;
    public long h;
    public ValueAnimator i;
    public float j;
    public float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9734m;
    public Set<InterfaceC1665600tKt> n;
    public InterfaceC1667660tOD o;
    public final Paint p;
    public final Paint q;

    @Override // X.InterfaceC1399450mPc
    public View getView() {
        return this;
    }

    public final Set<InterfaceC1665600tKt> getCustomProgressDrawer() {
        return this.n;
    }

    public final float getDrawPercentProgress() {
        return this.drawPercentProgress;
    }

    @Override // X.InterfaceC1399450mPc
    public float getHorizontalMarginTop() {
        return this.j;
    }

    public final float getMHorizontalDefaultHeight() {
        return this.k;
    }

    public final float getMHorizontalMarginTop() {
        return this.j;
    }

    public final InterfaceC1667660tOD getMProgressBarDrawPositionListener() {
        return this.o;
    }

    public final int getOrientation() {
        return this.d;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CornerPos {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CornerPos[] $VALUES;
        public static final CornerPos BOTTOM_LEFT;
        public static final CornerPos BOTTOM_RIGHT;
        public static final CornerPos TOP_LEFT;
        public static final CornerPos TOP_RIGHT;

        public static EnumEntries<CornerPos> getEntries() {
            return $ENTRIES;
        }

        public static CornerPos[] values() {
            return (CornerPos[]) $VALUES.clone();
        }

        static {
            CornerPos cornerPos = new CornerPos("TOP_LEFT", 0);
            TOP_LEFT = cornerPos;
            CornerPos cornerPos2 = new CornerPos("TOP_RIGHT", 1);
            TOP_RIGHT = cornerPos2;
            CornerPos cornerPos3 = new CornerPos("BOTTOM_RIGHT", 2);
            BOTTOM_RIGHT = cornerPos3;
            CornerPos cornerPos4 = new CornerPos("BOTTOM_LEFT", 3);
            BOTTOM_LEFT = cornerPos4;
            CornerPos[] cornerPosArr = {cornerPos, cornerPos2, cornerPos3, cornerPos4};
            $VALUES = cornerPosArr;
            $ENTRIES = EnumEntriesKt.enumEntries(cornerPosArr);
        }

        public static CornerPos valueOf(String str) {
            return (CornerPos) Enum.valueOf(CornerPos.class, str);
        }

        public CornerPos(String str, int i) {
        }
    }

    @Override // android.view.View
    public final boolean performLongClick() {
        boolean zPerformLongClick = super.performLongClick();
        if (zPerformLongClick) {
            this.l = true;
        }
        return zPerformLongClick;
    }

    public final void setMProgressBarDrawPositionListener(InterfaceC1667660tOD interfaceC1667660tOD) {
        this.o = interfaceC1667660tOD;
    }

    public final void setOrientation(int i) {
        this.d = i;
    }

    public final void setCustomProgressDrawer(Set<InterfaceC1665600tKt> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.n = set;
    }

    public final void setProgressBarConfig(ProgressBarConfig progressBarConfig) {
        if (progressBarConfig != null) {
            float f = progressBarConfig.LIZ;
            if (f > 0.0f) {
                this.j = f;
            }
        }
    }

    @Override // X.InterfaceC1399450mPc
    public void setProgressDrawer(InterfaceC1665600tKt interfaceC1665600tKt) {
        if (interfaceC1665600tKt == null) {
            return;
        }
        this.n.add(interfaceC1665600tKt);
    }

    public final void setAnimationInterval(long j) {
        if (j < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("animationInterval = ");
            sb.append(j);
            SafetyGuard.ensureNotReachHere(StringBuilderCache.release(sb));
            j = 0;
        }
        this.h = j;
    }

    public final void setDrawPercentProgress(float f) {
        boolean z = C018H.LIZ;
        if (C018H.LIZ) {
            if (f != this.drawPercentProgress) {
                this.drawPercentProgress = f;
                invalidate();
                return;
            }
            return;
        }
        this.drawPercentProgress = f;
        invalidate();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        Integer numValueOf;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getActionMasked())) != null) {
            zOnTouchEvent = true;
            if (numValueOf.intValue() == 1) {
                if (isEnabled() && isClickable() && !this.l) {
                    performClick();
                }
            } else if (numValueOf != null && (numValueOf.intValue() == 0 || numValueOf.intValue() == 3)) {
                this.l = false;
            }
            zOnTouchEvent = super.onTouchEvent(motionEvent);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.f.api.ui.StoryProgressBar", "com_ss_android_ugc_aweme_familiar_feed_api_ui_StoryProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryProgressBar(Context context) {
        float f;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new RectF();
        this.b = new Path();
        this.c = new float[8];
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#73FFFFFF");
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06008e);
        this.g = UIUtils.dip2Px(context, 1.5f);
        this.h = 300L;
        if (C2248551Css.LIZIZ.LJIILL()) {
            f = 0.0f;
        } else {
            f = 7.0f;
        }
        this.j = UIUtils.dip2Px(context, f);
        this.k = UIUtils.dip2Px(context, 3.0f);
        this.n = new LinkedHashSet();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.e);
        paint.setStyle(Paint.Style.FILL);
        this.p = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(this.f);
        paint2.setStyle(Paint.Style.FILL);
        this.q = paint2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0084  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r7) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.feed.api.ui.StoryProgressBar.onDraw(android.graphics.Canvas):void");
    }

    public final void LIZ(CornerPos cornerPos, float f) {
        int i = C1667560tO3.LIZ[cornerPos.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        float[] fArr = this.c;
                        fArr[6] = f;
                        fArr[7] = f;
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                float[] fArr2 = this.c;
                fArr2[4] = f;
                fArr2[5] = f;
                return;
            }
            float[] fArr3 = this.c;
            fArr3[2] = f;
            fArr3[3] = f;
            return;
        }
        float[] fArr4 = this.c;
        fArr4[0] = f;
        fArr4[1] = f;
    }

    public final void LIZIZ(float f, boolean z) {
        boolean z2;
        float f2 = this.drawPercentProgress;
        if (f > 0.0f && f <= f2) {
            clearAnimation();
            ValueAnimator valueAnimator = this.i;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            setDrawPercentProgress(f);
            return;
        }
        if (getWidth() > 0 && getHeight() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((z && z2 && f > f2 && f < 1.0f) || (this.f9734m && f == 1.0f && f2 > 0.9f)) {
            clearAnimation();
            ValueAnimator valueAnimator2 = this.i;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "drawPercentProgress", f2, f);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat.setDuration(this.h);
            objectAnimatorOfFloat.setAutoCancel(true);
            this.i = objectAnimatorOfFloat;
            objectAnimatorOfFloat.start();
            return;
        }
        clearAnimation();
        ValueAnimator valueAnimator3 = this.i;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        setDrawPercentProgress(f);
    }
}
