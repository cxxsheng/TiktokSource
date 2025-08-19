package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C0XNK;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FeedDoctorFrameLayout extends FrameLayout {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedDoctorFrameLayout(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedDoctorFrameLayout", "com_ss_android_ugc_aweme_feed_quick_presenter_FeedDoctorFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        if (FeedDoctorLayoutAb.LIZ() && getAlpha() != f) {
            Throwable th = new Throwable();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setAlpha with ");
            sb.append(f);
            sb.append(" tag = ");
            sb.append(getTag());
            ALog.w("feed_doctor", StringBuilderCache.release(sb), th);
            Ensure.ensureNotReachHere(th, "feed_doctor");
        }
        if (getAlpha() != f) {
            C0XNK.LJII.LJIILIIL("setAlpha", FeedDoctorLayoutAb.LIZ(), String.valueOf(f));
        }
        super.setAlpha(f);
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        if (FeedDoctorLayoutAb.LIZ() && getTranslationX() != f && f > 2000.0f) {
            Throwable th = new Throwable();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setTranslationX with ");
            sb.append(f);
            sb.append(" tag = ");
            sb.append(getTag());
            ALog.w("feed_doctor", StringBuilderCache.release(sb), th);
            Ensure.ensureNotReachHere(th, "feed_doctor");
        }
        if (getTranslationX() != f) {
            C0XNK.LJII.LJIILIIL("setTranslationX", FeedDoctorLayoutAb.LIZ(), String.valueOf(f));
        }
        super.setTranslationX(f);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (FeedDoctorLayoutAb.LIZ() && getVisibility() != i) {
            Throwable th = new Throwable();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVisibility with ");
            sb.append(i);
            sb.append(" tag = ");
            sb.append(getTag());
            ALog.w("feed_doctor", StringBuilderCache.release(sb), th);
            Ensure.ensureNotReachHere(th, "feed_doctor");
        }
        if (getVisibility() != i) {
            C0XNK.LJII.LJIILIIL("setVisibility", FeedDoctorLayoutAb.LIZ(), String.valueOf(i));
        }
        super.setVisibility(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedDoctorFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
