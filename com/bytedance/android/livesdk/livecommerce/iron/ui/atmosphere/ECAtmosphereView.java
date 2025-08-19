package com.bytedance.android.livesdk.livecommerce.iron.ui.atmosphere;

import X.C0ORW;
import X.C0ORY;
import X.C0XNL;
import X.RunnableC623560ORb;
import android.animation.Animator;
import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.widget.ECHotAtmosphereView;
import com.bytedance.android.ec.model.response.ECAtmosphere;
import com.bytedance.android.ec.model.response.ECAtmosphereItem;
import com.bytedance.android.ec.model.response.ECHotAtmosphere;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.iron.ui.atmosphere.ECAtmosphereView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECAtmosphereView extends FrameLayout {
    public static final /* synthetic */ int k = 0;
    public final List<Object> a;
    public final List<Runnable> b;
    public RunnableC623560ORb c;
    public boolean d;
    public C0ORW e;
    public C0ORY f;
    public boolean g;
    public ViewPropertyAnimator h;
    public final ECHotAtmosphereView i;
    public final ECOtherAtmosphereView j;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECAtmosphereView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZLLL() {
        if (this.d && !this.g) {
            RunnableC623560ORb runnableC623560ORb = this.c;
            if (runnableC623560ORb != null) {
                runnableC623560ORb.run();
                this.c = null;
                return;
            }
            return;
        }
        this.d = true;
        Runnable runnable = (Runnable) CollectionsKt__MutableCollectionsKt.removeFirstOrNull(this.b);
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ((ArrayList) this.a).clear();
        ((ArrayList) this.b).clear();
        this.c = null;
        this.d = false;
        C0ORY c0ory = this.f;
        if (c0ory != null) {
            c0ory.cancel();
        }
        this.f = null;
        this.g = false;
        ViewPropertyAnimator viewPropertyAnimator = this.h;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.h = null;
        ECHotAtmosphereView eCHotAtmosphereView = this.i;
        eCHotAtmosphereView.resetState();
        eCHotAtmosphereView.setVisibility(8);
        eCHotAtmosphereView.setAlpha(0.0f);
        ECOtherAtmosphereView eCOtherAtmosphereView = this.j;
        eCOtherAtmosphereView.setVisibility(8);
        eCOtherAtmosphereView.setAlpha(0.0f);
        super.onDetachedFromWindow();
    }

    public final void setListener(C0ORW c0orw) {
        this.e = c0orw;
    }

    public final void LIZIZ(final ECHotAtmosphere hotAtmosphere) {
        Intrinsics.checkNotNullParameter(hotAtmosphere, "hotAtmosphere");
        ((ArrayList) this.a).clear();
        ((ArrayList) this.a).add(hotAtmosphere);
        ((ArrayList) this.b).clear();
        ((ArrayList) this.b).add(new Runnable() { // from class: X.0ORX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.j.setVisibility(8);
                ECAtmosphereView eCAtmosphereView = this.a;
                C0ORW c0orw = eCAtmosphereView.e;
                if (c0orw != null) {
                    c0orw.LIZIZ(eCAtmosphereView.i);
                }
                if (this.a.i.getVisibility() != 0) {
                    this.a.i.LJ(true, false, null);
                    ECAtmosphereView eCAtmosphereView2 = this.a;
                    eCAtmosphereView2.LIZJ(eCAtmosphereView2.i, true, -1L);
                }
                ECHotAtmosphereView eCHotAtmosphereView = this.a.i;
                eCHotAtmosphereView.setVisibleToUser(true, false);
                eCHotAtmosphereView.setHotAtmosphere(hotAtmosphere, true, false);
                C0ORW c0orw2 = this.a.e;
                if (c0orw2 != null) {
                    c0orw2.LJ();
                }
            }
        });
        LIZLLL();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.ui.atm.ECAtmosphereView", "com_bytedance_android_livesdk_livecommerce_iron_ui_atmosphere_ECAtmosphereView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(ECAtmosphere atmospheres) {
        List<ECAtmosphereItem> atmosphereItems;
        Intrinsics.checkNotNullParameter(atmospheres, "atmospheres");
        if (!(CollectionsKt___CollectionsKt.firstOrNull((List) this.a) instanceof ECHotAtmosphere) && (atmosphereItems = atmospheres.getAtmosphereItems()) != null && !atmosphereItems.isEmpty()) {
            for (final ECAtmosphereItem eCAtmosphereItem : atmosphereItems) {
                ((ArrayList) this.b).add(new Runnable() { // from class: X.0ORa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.i.setVisibility(8);
                        ECAtmosphereView eCAtmosphereView = this.a;
                        eCAtmosphereView.j.LIZ(eCAtmosphereItem, eCAtmosphereView.e);
                        ECAtmosphereView eCAtmosphereView2 = this.a;
                        eCAtmosphereView2.LIZJ(eCAtmosphereView2.j, true, Long.valueOf(eCAtmosphereItem.getShowDuration()));
                        C0ORW c0orw = this.a.e;
                        if (c0orw != null) {
                            c0orw.LIZ(eCAtmosphereItem);
                        }
                    }
                });
            }
            ((ArrayList) this.a).addAll(atmosphereItems);
            LIZLLL();
        }
    }

    public final void LIZJ(final View view, final boolean z, final Long l) {
        float f;
        long j;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(f);
        viewPropertyAnimatorAlpha.setListener(new Animator.AnimatorListener() { // from class: X.0ORZ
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
                view.setVisibility(0);
            }

            /* JADX WARN: Type inference failed for: r3v1, types: [X.0ORY] */
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z) {
                    Long l2 = l;
                    if (l2 != null && l2.longValue() > 0) {
                        ECAtmosphereView eCAtmosphereView = this;
                        eCAtmosphereView.g = false;
                        eCAtmosphereView.f = new CountDownTimer(l, this, view) { // from class: X.0ORY
                            public final /* synthetic */ ECAtmosphereView LIZ;
                            public final /* synthetic */ View LIZIZ;
                            public AsyncContext _async_context;

                            @Override // android.os.CountDownTimer
                            public final void onFinish() {
                                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                try {
                                    LIZ();
                                } finally {
                                    CallbackContextCarrier.restore(zReplay);
                                }
                            }

                            @Override // android.os.CountDownTimer
                            public final void onTick(long j2) {
                            }

                            public final void LIZ() {
                                ECLogService.INSTANCE.tag("ECAtmosphereView").d("CountDownTimer onFinish");
                                if (((ArrayList) this.LIZ.b).isEmpty()) {
                                    ECAtmosphereView eCAtmosphereView2 = this.LIZ;
                                    eCAtmosphereView2.c = new RunnableC623560ORb(eCAtmosphereView2, this.LIZIZ);
                                } else {
                                    this.LIZ.LIZJ(this.LIZIZ, false, null);
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(l.longValue(), l.longValue());
                                this.LIZ = eCAtmosphereView;
                                this.LIZIZ = view;
                            }
                        };
                        C0ORY c0ory = this.f;
                        if (c0ory != null) {
                            CallbackContextCarrier.captureAndSet(c0ory);
                            c0ory.start();
                            return;
                        }
                        return;
                    }
                    this.g = true;
                    return;
                }
                ECAtmosphereView eCAtmosphereView2 = this;
                eCAtmosphereView2.d = false;
                eCAtmosphereView2.LIZLLL();
            }
        });
        if (z) {
            j = 240;
        } else {
            j = 160;
        }
        viewPropertyAnimatorAlpha.setDuration(j);
        viewPropertyAnimatorAlpha.start();
        this.h = viewPropertyAnimatorAlpha;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ECAtmosphereView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = new ArrayList();
        this.b = new ArrayList();
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d3467, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.krh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.i = (ECHotAtmosphereView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.srm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.j = (ECOtherAtmosphereView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
