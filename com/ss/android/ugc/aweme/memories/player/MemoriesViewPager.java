package com.ss.android.ugc.aweme.memories.player;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MemoriesViewPager extends ViewPager {
    public int a;
    public Function0<Boolean> b;
    public Function0<Boolean> c;

    public final Function0<Boolean> getScrollInterceptor() {
        return this.b;
    }

    public final Function0<Boolean> getSingleImageIndicator() {
        return this.c;
    }

    public final void setScrollInterceptor(Function0<Boolean> function0) {
        this.b = function0;
    }

    public final void setSingleImageIndicator(Function0<Boolean> function0) {
        this.c = function0;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.pl.MemoriesViewPager", "com_ss_android_ugc_aweme_memories_player_MemoriesViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        ViewParent parent;
        Function0<Boolean> function0;
        Function0<Boolean> function02;
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean z = false;
        if (ev.getAction() != 0 || (((function0 = this.c) != null && function0.invoke().booleanValue()) || this.a != 2 || (function02 = this.b) == null || !function02.invoke().booleanValue())) {
            int i = this.a;
            boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
            if (this.a == 1 && i == 2 && ev.getAction() == 0 && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(false);
            }
            z = zOnInterceptTouchEvent;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.pl.MemoriesViewPager", "com_ss_android_ugc_aweme_memories_player_MemoriesViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0B05
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                this.a.a = i;
            }
        });
    }
}
