package com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LargeCardRecyclerView extends RecyclerView {
    public Function3<? super View, ? super Aweme, ? super String, Unit> a;
    public Function1<? super String, Unit> b;
    public Function0<Unit> c;
    public final GestureDetector d;

    public final Function3<View, Aweme, String, Unit> getAwemeListener() {
        return this.a;
    }

    public final Function0<Unit> getCardClickListener() {
        return this.c;
    }

    public final Function1<String, Unit> getCardLongPressListener() {
        return this.b;
    }

    public final GestureDetector getGestureDetector() {
        return this.d;
    }

    public final void setAwemeListener(Function3<? super View, ? super Aweme, ? super String, Unit> function3) {
        this.a = function3;
    }

    public final void setCardClickListener(Function0<Unit> function0) {
        this.c = function0;
    }

    public final void setCardLongPressListener(Function1<? super String, Unit> function1) {
        this.b = function1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.f.fa.gre.v.LargeCardRecyclerView", "com_ss_android_ugc_aweme_im_sdk_feed_familiar_greet_view_LargeCardRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.d;
        Intrinsics.checkNotNull(motionEvent);
        Boolean boolValueOf = Boolean.valueOf(gestureDetector.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.f.fa.gre.v.LargeCardRecyclerView", "com_ss_android_ugc_aweme_im_sdk_feed_familiar_greet_view_LargeCardRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LargeCardRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LargeCardRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new GestureDetector(context, new GestureDetector.OnGestureListener() { // from class: X.0B93
            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                return true;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onShowPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function1<String, Unit> cardLongPressListener = this.a.getCardLongPressListener();
                if (cardLongPressListener != null) {
                    cardLongPressListener.invoke("click_follow_card");
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                View viewFindChildViewUnder = this.a.findChildViewUnder(e.getX(), e.getY());
                if (viewFindChildViewUnder != null) {
                    RecyclerView.ViewHolder childViewHolder = this.a.getChildViewHolder(viewFindChildViewUnder);
                    Intrinsics.checkNotNull(childViewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.adapter.AbsAwemeViewHolder");
                    AbstractC1331410kds abstractC1331410kds = (AbstractC1331410kds) childViewHolder;
                    Function3<View, Aweme, String, Unit> awemeListener = this.a.getAwemeListener();
                    if (awemeListener != null) {
                        awemeListener.invoke(viewFindChildViewUnder, abstractC1331410kds.a, "");
                        return false;
                    }
                    return false;
                }
                Function0<Unit> cardClickListener = this.a.getCardClickListener();
                if (cardClickListener == null) {
                    return false;
                }
                cardClickListener.invoke();
                return false;
            }
        });
    }
}
