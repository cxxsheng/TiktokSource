package com.ss.android.ugc.aweme.minigame.merge.views;

import X.C0XNL;
import X.C0ZPA;
import X.C1254720ieB;
import X.C1363090lSy;
import X.ViewOnTouchListenerC825390WJi;
import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class LiveWindowLayout extends RelativeLayout {
    public ConstraintLayout a;
    public FrameLayout b;
    public ImageView c;
    public FrameLayout d;
    public LiveWindowStatus e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public View.OnTouchListener k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f11263m;
    public final int n;
    public boolean o;
    public volatile boolean p;
    public volatile boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public Animator f11264t;
    public Animator u;
    public final Object v;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LiveWindowStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LiveWindowStatus[] $VALUES;
        public static final LiveWindowStatus LEFT;
        public static final LiveWindowStatus RIGHT;
        public final int direction;

        public static EnumEntries<LiveWindowStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getDirection() {
            return this.direction;
        }

        public static LiveWindowStatus[] values() {
            return (LiveWindowStatus[]) $VALUES.clone();
        }

        static {
            LiveWindowStatus liveWindowStatus = new LiveWindowStatus("LEFT", 0, -1);
            LEFT = liveWindowStatus;
            LiveWindowStatus liveWindowStatus2 = new LiveWindowStatus("RIGHT", 1, 1);
            RIGHT = liveWindowStatus2;
            LiveWindowStatus[] liveWindowStatusArr = {liveWindowStatus, liveWindowStatus2};
            $VALUES = liveWindowStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(liveWindowStatusArr);
        }

        public static LiveWindowStatus valueOf(String str) {
            return (LiveWindowStatus) Enum.valueOf(LiveWindowStatus.class, str);
        }

        public LiveWindowStatus(String str, int i, int i2) {
            this.direction = i2;
        }
    }

    public final void LIZ(Animator animator) {
        synchronized (this.v) {
            if (Intrinsics.areEqual(this.f11264t, animator)) {
                Animator animator2 = this.u;
                this.f11264t = animator2;
                this.u = null;
                if (animator2 != null) {
                    animator2.start();
                }
            }
        }
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        View.OnTouchListener viewOnTouchListenerC825390WJi;
        if (onTouchListener != null && C1254720ieB.LIZIZ) {
            viewOnTouchListenerC825390WJi = new ViewOnTouchListenerC825390WJi(onTouchListener);
        } else {
            viewOnTouchListenerC825390WJi = onTouchListener;
        }
        super.setOnTouchListener(viewOnTouchListenerC825390WJi);
        this.k = onTouchListener;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.vie3.LiveWindowLayout", "com_ss_android_ugc_aweme_minigame_merge_views_LiveWindowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        boolean zOnInterceptTouchEvent = false;
        if (action != 0) {
            if (action != 1) {
                if (action == 2 && (Math.abs(ev.getX() - this.l) > this.n || Math.abs(ev.getY() - this.f11263m) > this.n)) {
                    if (!this.o) {
                        this.o = true;
                    }
                    zOnInterceptTouchEvent = true;
                } else {
                    zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
                }
            } else if (this.o) {
                this.o = false;
                zOnInterceptTouchEvent = true;
            }
        } else {
            this.l = ev.getX();
            this.f11263m = ev.getY();
            View.OnTouchListener onTouchListener = this.k;
            if (onTouchListener != null) {
                onTouchListener.onTouch(this, ev);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.vie3.LiveWindowLayout", "com_ss_android_ugc_aweme_minigame_merge_views_LiveWindowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(LiveWindowStatus to) {
        int iLIZ;
        int iLIZ2;
        int iLIZ3;
        int iLIZ4;
        Intrinsics.checkNotNullParameter(to, "to");
        int i = C1363090lSy.LIZ[to.ordinal()];
        FrameLayout frameLayout = null;
        if (i != 1) {
            if (i == 2) {
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.LJ(R.layout.__res_0x7f0d2488, getContext());
                ConstraintLayout constraintLayout = this.a;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
                    constraintLayout = null;
                }
                constraintSet.applyTo(constraintLayout);
                FrameLayout frameLayout2 = this.b;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("arrowBackContainer");
                    frameLayout2 = null;
                }
                frameLayout2.setBackgroundResource(R.drawable.__res_0x7f0845d1);
                ImageView imageView = this.c;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("arrowBackIcon");
                    imageView = null;
                }
                imageView.setImageResource(R.drawable.__res_0x7f0845c0);
                if (this.q) {
                    FrameLayout frameLayout3 = this.b;
                    if (frameLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("arrowBackContainer");
                        frameLayout3 = null;
                    }
                    frameLayout3.setVisibility(0);
                } else {
                    FrameLayout frameLayout4 = this.b;
                    if (frameLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("arrowBackContainer");
                        frameLayout4 = null;
                    }
                    frameLayout4.setVisibility(4);
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            ConstraintSet constraintSet2 = new ConstraintSet();
            constraintSet2.LJ(R.layout.__res_0x7f0d2489, getContext());
            ConstraintLayout constraintLayout2 = this.a;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
                constraintLayout2 = null;
            }
            constraintSet2.applyTo(constraintLayout2);
            FrameLayout frameLayout5 = this.b;
            if (frameLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("arrowBackContainer");
                frameLayout5 = null;
            }
            frameLayout5.setBackgroundResource(R.drawable.__res_0x7f0845cc);
            ImageView imageView2 = this.c;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("arrowBackIcon");
                imageView2 = null;
            }
            imageView2.setImageResource(R.drawable.__res_0x7f0845bf);
            if (this.q) {
                FrameLayout frameLayout6 = this.b;
                if (frameLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("arrowBackContainer");
                    frameLayout6 = null;
                }
                frameLayout6.setVisibility(0);
            } else {
                FrameLayout frameLayout7 = this.b;
                if (frameLayout7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("arrowBackContainer");
                    frameLayout7 = null;
                }
                frameLayout7.setVisibility(4);
            }
        }
        if (this.r) {
            FrameLayout frameLayout8 = this.d;
            if (frameLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("floatContainer");
                frameLayout8 = null;
            }
            ViewGroup.LayoutParams layoutParams = frameLayout8.getLayoutParams();
            if (layoutParams != null) {
                if (this.s) {
                    iLIZ3 = C0ZPA.LIZ(this.g);
                } else {
                    iLIZ3 = C0ZPA.LIZ(this.h);
                }
                layoutParams.width = iLIZ3;
                if (this.s) {
                    iLIZ4 = C0ZPA.LIZ(this.g);
                } else {
                    iLIZ4 = C0ZPA.LIZ(this.f);
                }
                layoutParams.height = iLIZ4;
            }
            FrameLayout frameLayout9 = this.d;
            if (frameLayout9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("floatContainer");
            } else {
                frameLayout = frameLayout9;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        } else {
            FrameLayout frameLayout10 = this.d;
            if (frameLayout10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("floatContainer");
                frameLayout10 = null;
            }
            ViewGroup.LayoutParams layoutParams2 = frameLayout10.getLayoutParams();
            if (layoutParams2 != null) {
                if (this.s) {
                    iLIZ = C0ZPA.LIZ(this.g);
                } else {
                    iLIZ = C0ZPA.LIZ(this.f);
                }
                layoutParams2.width = iLIZ;
                if (this.s) {
                    iLIZ2 = C0ZPA.LIZ(this.g);
                } else {
                    iLIZ2 = C0ZPA.LIZ(this.h);
                }
                layoutParams2.height = iLIZ2;
            }
            FrameLayout frameLayout11 = this.d;
            if (frameLayout11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("floatContainer");
            } else {
                frameLayout = frameLayout11;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
        }
        this.e = to;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveWindowLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = LiveWindowStatus.LEFT;
        this.f = 100;
        this.g = 110;
        this.h = 178;
        this.i = 24;
        this.j = 12;
        this.n = 5;
        this.p = true;
        this.v = new Object();
    }
}
