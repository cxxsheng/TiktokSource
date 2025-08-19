package com.ss.android.ugc.aweme.discover.commodity.view;

import X.C0XNL;
import X.InterfaceC1220280hkd;
import X.InterfaceC1220340hkj;
import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.widget.GridSpacingItemDecoration;
import com.ss.android.ugc.aweme.discover.commodity.view.adapter.ExtendAlbumAdapter;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS344S0300000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class ExtendAlbumView extends FrameLayout {
    public final FrameLayout a;
    public final FrameLayout b;
    public final ExtendAlbumAdapter c;
    public final int d;
    public int e;
    public int f;
    public List<? extends View> g;
    public int h;
    public InterfaceC1220280hkd i;
    public Disposable j;
    public final Set<String> k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1220340hkj f9398m;

    public final boolean LIZJ() {
        if (getContext() != null && this.h != 0 && isAttachedToWindow()) {
            return true;
        }
        return false;
    }

    public final void LIZLLL() {
        ExtendAlbumAdapter extendAlbumAdapter;
        if (!LIZJ()) {
            return;
        }
        setVisibility(4);
        ALambdaS910S0100000_26 aLambdaS910S0100000_26 = new ALambdaS910S0100000_26(this, 45);
        if (LIZJ() && (extendAlbumAdapter = this.c) != null) {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().getAlbumPhotoMedia(this.h * 4, 0, new ALambdaS344S0300000_26(this, (ExtendAlbumView) extendAlbumAdapter, (ExtendAlbumAdapter) aLambdaS910S0100000_26, (Function1<? super String, Unit>) 1));
        }
    }

    public final void setHideListener(InterfaceC1220340hkj interfaceC1220340hkj) {
        this.f9398m = interfaceC1220340hkj;
    }

    public final void setOnItemClickListener(InterfaceC1220280hkd interfaceC1220280hkd) {
        this.i = interfaceC1220280hkd;
    }

    public final void setAnimSetView(List<? extends View> viewSet) {
        Intrinsics.checkNotNullParameter(viewSet, "viewSet");
        this.g = viewSet;
    }

    public final void LIZIZ(final int i) {
        if (!LIZJ()) {
            return;
        }
        Disposable disposable = this.j;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.j = null;
        if (i == 10011) {
            InterfaceC1220340hkj interfaceC1220340hkj = this.f9398m;
            if (interfaceC1220340hkj != null) {
                interfaceC1220340hkj.LIZ(i);
            }
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0hki
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!this.LIZJ()) {
                        return;
                    }
                    this.LIZ(i);
                }
            }, 300L);
            return;
        }
        LIZ(i);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.v.ExtendAlbumView", "com_ss_android_ugc_aweme_discover_commodity_view_ExtendAlbumView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(final int i) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator interpolator;
        if (!LIZJ()) {
            return;
        }
        if (getVisibility() == 0) {
            ViewPropertyAnimator listener = animate().translationY(this.e).setInterpolator(new AccelerateDecelerateInterpolator()).setListener(new Animator.AnimatorListener() { // from class: X.0hkg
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
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (this.LIZJ()) {
                        this.setVisibility(8);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    InterfaceC1220340hkj interfaceC1220340hkj;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    int i2 = i;
                    if (i2 != 10011 && (interfaceC1220340hkj = this.f9398m) != null) {
                        interfaceC1220340hkj.LIZ(i2);
                    }
                }
            });
            if (i == 10014) {
                listener.setDuration(100L);
            } else {
                listener.setDuration(300L);
            }
            listener.start();
        }
        List<? extends View> list = this.g;
        if (list != null) {
            for (View view : list) {
                if (view != null && view.getVisibility() == 0 && (viewPropertyAnimatorAnimate = view.animate()) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(0.0f)) != null && (interpolator = viewPropertyAnimatorTranslationY.setInterpolator(new AccelerateDecelerateInterpolator())) != null) {
                    if (i == 10014) {
                        interpolator.setDuration(100L).start();
                    } else {
                        interpolator.setDuration(300L).start();
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtendAlbumView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = 2;
        this.k = new LinkedHashSet();
        GestureDetector.SimpleOnGestureListener simpleOnGestureListener = new GestureDetector.SimpleOnGestureListener() { // from class: X.0hkh
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                float y;
                Intrinsics.checkNotNullParameter(e2, "e2");
                float y2 = e2.getY();
                if (motionEvent != null) {
                    y = motionEvent.getY();
                } else {
                    y = 0.0f;
                }
                if (y2 > y) {
                    this.a.LIZIZ(10012);
                    return true;
                }
                this.a.LIZIZ(10011);
                return true;
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2fd4, this, true);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._03d_res_0x7f0ab019);
        this.a = frameLayout;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 1849));
        }
        this.b = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.af__res_0x7f0a078d);
        ExAlbumGestureDetectView exAlbumGestureDetectView = (ExAlbumGestureDetectView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lfm);
        ExtendAlbumAdapter extendAlbumAdapter = new ExtendAlbumAdapter(context);
        this.c = extendAlbumAdapter;
        WrapGridLayoutManager wrapGridLayoutManager = new WrapGridLayoutManager(null, 4);
        wrapGridLayoutManager.setInitialPrefetchItemCount(4);
        wrapGridLayoutManager.setRecycleChildrenOnDetach(true);
        if (exAlbumGestureDetectView != null) {
            exAlbumGestureDetectView.setGestureListener(simpleOnGestureListener);
            exAlbumGestureDetectView.setHasFixedSize(true);
            exAlbumGestureDetectView.setItemViewCacheSize(4);
            exAlbumGestureDetectView.setLayoutManager(wrapGridLayoutManager);
            exAlbumGestureDetectView.addItemDecoration(new GridSpacingItemDecoration(4, (int) UIUtils.dip2Px(exAlbumGestureDetectView.getContext(), 2.0f), false));
            exAlbumGestureDetectView.setAdapter(extendAlbumAdapter);
        }
        this.d = (int) UIUtils.dip2Px(context, 16.0f);
        setVisibility(4);
    }
}
