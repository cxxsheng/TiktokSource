package com.ss.android.ugc.aweme.discover.commodity.view;

import X.C0XNL;
import X.InterfaceC1220280hkd;
import X.RunnableC1220400hkp;
import Y.AUListenerS211S0100000_26;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.view.adapter.ExtendAlbumV2Adapter;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS602S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class ExtendAlbumViewV2 extends FrameLayout {
    public final ExtendAlbumV2Adapter a;
    public final float b;
    public final ValueAnimator c;
    public final ValueAnimator d;
    public final long e;
    public List<? extends View> f;
    public final int g;
    public final RunnableC1220400hkp h;

    public final List<View> getDependViews() {
        return this.f;
    }

    public final boolean LIZ() {
        if (getContext() != null && isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    public final void LIZIZ() {
        if (!LIZ()) {
            return;
        }
        setVisibility(4);
        ALambdaS857S0100000_26 aLambdaS857S0100000_26 = new ALambdaS857S0100000_26(this, 103);
        if (LIZ()) {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().getAlbumPhotoMedia(4, 0, new ALambdaS602S0200000_26(this, (ExtendAlbumViewV2) aLambdaS857S0100000_26, (Function0<Unit>) 2));
        }
    }

    public final void setDependViews(List<? extends View> list) {
        this.f = list;
    }

    public final void setOnItemClickListener(InterfaceC1220280hkd interfaceC1220280hkd) {
        this.a.c = interfaceC1220280hkd;
    }

    public final void setOnMoreBtnClickListener(View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.a.d = clickListener;
    }

    public final void LIZJ(float f) {
        setTranslationY(this.b * f);
        List<? extends View> list = this.f;
        if (list != null) {
            for (View view : list) {
                if (view != null) {
                    view.setTranslationY((-(1 - f)) * this.g);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.v.ExtendAlbumViewV2", "com_ss_android_ugc_aweme_discover_commodity_view_ExtendAlbumViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0hkp] */
    public ExtendAlbumViewV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ExtendAlbumV2Adapter extendAlbumV2Adapter = new ExtendAlbumV2Adapter(context2);
        this.a = extendAlbumV2Adapter;
        this.b = ExtendAlbumV2Adapter.h + ExtendAlbumV2Adapter.f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.c = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = valueAnimatorOfFloat2;
        this.e = 5000L;
        this.g = (int) UIUtils.dip2Px(getContext(), 52.0f);
        this.h = new Runnable() { // from class: X.0hkp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.c.cancel();
                this.a.d.start();
            }
        };
        FrameLayout.inflate(getContext(), R.layout.__res_0x7f0d27bf, this);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tah);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
            recyclerView.setAdapter(extendAlbumV2Adapter);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0hko
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, int i, RecyclerView parent) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    super.getItemOffsets(outRect, i, parent);
                    float f = ExtendAlbumV2Adapter.f;
                    float f2 = ExtendAlbumV2Adapter.g;
                    float f3 = 2;
                    outRect.left = (int) (f2 / f3);
                    outRect.right = (int) (f2 / f3);
                    if (i == 0) {
                        outRect.left = 0;
                    }
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null && i == adapter.getItemCount()) {
                        outRect.right = 0;
                    }
                }
            });
        }
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS211S0100000_26(this, 10));
        valueAnimatorOfFloat2.setDuration(300L);
        valueAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS211S0100000_26(this, 11));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0hkq
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.setVisibility(8);
            }
        });
    }
}
