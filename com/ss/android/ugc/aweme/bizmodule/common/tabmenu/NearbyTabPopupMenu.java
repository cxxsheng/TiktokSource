package com.ss.android.ugc.aweme.bizmodule.common.tabmenu;

import X.C0XNL;
import X.C1001630c3y;
import X.C1002310c54;
import X.C1003050c6G;
import X.C1003060c6H;
import X.C1003140c6P;
import X.C1003150c6Q;
import X.C1007220cCz;
import X.C1007470cDO;
import X.C840900Ws1;
import X.C972480bIx;
import X.C972830bJW;
import X.C979700bUb;
import X.C981520bXX;
import X.C985030bdC;
import X.C994330bsC;
import X.C995390btu;
import X.InterfaceC1002600c5X;
import X.InterfaceC994440bsN;
import Y.AConsumerS110S0100000_23;
import Y.AFunctionS456S0100000_23;
import Y.ATListenerS629S0100000_23;
import Y.AUListenerS208S0100000_23;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.basicmodule.selectcity.backup.CityListCache;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.NearbyTabPopupMenu;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuAdapter;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.data.NearbyTabPopupCloseType;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.data.NearbyTabPopupMenuItemType;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.data.NearbyTabPopupMenuStyle;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.ALambdaS93S0110000_23;
import kotlin.jvm.internal.ALambdaS960S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class NearbyTabPopupMenu extends FrameLayout {
    public static final /* synthetic */ int y = 0;
    public final ConstraintLayout a;
    public final RecyclerView b;
    public NearbyTabPopupMenuAdapter c;
    public NearbyPageType d;
    public NearbyContainerViewModel e;
    public InterfaceC1002600c5X f;
    public C1001630c3y g;
    public final View h;
    public final View i;
    public final View j;
    public final View k;
    public ValueAnimator l;

    /* renamed from: m, reason: collision with root package name */
    public ValueAnimator f8731m;
    public ValueAnimator n;
    public ValueAnimator o;
    public ValueAnimator p;
    public ValueAnimator q;
    public Disposable r;
    public Disposable s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8732t;
    public final float u;
    public boolean v;
    public long w;
    public boolean x;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.s;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void LJ() {
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.q;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.n;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimator4 = this.o;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
    }

    public final boolean LJIIJJI() {
        if (System.currentTimeMillis() - this.w > 500) {
            this.w = System.currentTimeMillis();
            return true;
        }
        return false;
    }

    public static boolean LIZJ(NearbyPageType nearbyPageType) {
        if (nearbyPageType == null) {
            return false;
        }
        C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
        NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(nearbyPageType);
        if (nearbyTabPopupMenuManagerLIZ == null || !nearbyTabPopupMenuManagerLIZ.LJII()) {
            return false;
        }
        return true;
    }

    private final void setTouchEventExit(View view) {
        if (LIZJ(this.d) && view != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS629S0100000_23(this, 3));
        }
    }

    public final ValueAnimator LJFF(final boolean z) {
        float f = 0.0f;
        float f2 = 1.0f;
        if (!z) {
            f2 = 0.0f;
            f = 1.0f;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0100000_23(this, 6));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0c6X
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                View view = this.a.j;
                if (view != null) {
                    view.setVisibility(0);
                }
                View view2 = this.a.k;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                ConstraintLayout constraintLayout = this.a.a;
                if (constraintLayout != null) {
                    constraintLayout.setAlpha(1.0f);
                }
                ConstraintLayout constraintLayout2 = this.a.a;
                if (constraintLayout2 != null) {
                    constraintLayout2.setVisibility(0);
                }
                if (z) {
                    View view3 = this.a.j;
                    if (view3 != null) {
                        view3.setAlpha(0.0f);
                    }
                    View view4 = this.a.k;
                    if (view4 != null) {
                        view4.setAlpha(1.0f);
                    }
                } else {
                    View view5 = this.a.j;
                    if (view5 != null) {
                        view5.setAlpha(1.0f);
                    }
                    View view6 = this.a.k;
                    if (view6 != null) {
                        view6.setAlpha(0.0f);
                    }
                }
                this.a.x = true;
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener(this) { // from class: X.0c6Y
            public DelegateAnimatorListener _d_p;
            public final /* synthetic */ NearbyTabPopupMenu b;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                if (z) {
                    View view = this.b.j;
                    if (view != null) {
                        view.setAlpha(1.0f);
                    }
                    View view2 = this.b.k;
                    if (view2 != null) {
                        view2.setAlpha(0.0f);
                    }
                    View view3 = this.b.k;
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                } else {
                    View view4 = this.b.k;
                    if (view4 != null) {
                        view4.setAlpha(1.0f);
                    }
                    View view5 = this.b.j;
                    if (view5 != null) {
                        view5.setAlpha(0.0f);
                    }
                    View view6 = this.b.j;
                    if (view6 != null) {
                        view6.setVisibility(8);
                    }
                }
                this.b.x = false;
            }

            {
                this.b = this;
            }
        });
        C1007220cCz.LIZIZ(valueAnimatorOfFloat, false);
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator LJI(final boolean z) {
        float f = 0.0f;
        float f2 = 1.0f;
        if (!z) {
            f2 = 0.0f;
            f = 1.0f;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0100000_23(this, 7));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0c6S
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                View view = this.a.j;
                if (view != null) {
                    view.setAlpha(0.0f);
                }
                View view2 = this.a.j;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                View view3 = this.a.k;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                ConstraintLayout constraintLayout = this.a.a;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(0);
                }
                if (z) {
                    NearbyTabPopupMenu nearbyTabPopupMenu = this.a;
                    ConstraintLayout constraintLayout2 = nearbyTabPopupMenu.a;
                    if (constraintLayout2 != null) {
                        constraintLayout2.setTranslationY(-nearbyTabPopupMenu.u);
                    }
                    View view4 = this.a.k;
                    if (view4 != null) {
                        view4.setAlpha(0.0f);
                    }
                    ConstraintLayout constraintLayout3 = this.a.a;
                    if (constraintLayout3 != null) {
                        constraintLayout3.setAlpha(0.0f);
                        return;
                    }
                    return;
                }
                ConstraintLayout constraintLayout4 = this.a.a;
                if (constraintLayout4 != null) {
                    constraintLayout4.setTranslationY(0.0f);
                }
                View view5 = this.a.k;
                if (view5 != null) {
                    view5.setAlpha(1.0f);
                }
                ConstraintLayout constraintLayout5 = this.a.a;
                if (constraintLayout5 == null) {
                    return;
                }
                constraintLayout5.setAlpha(1.0f);
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener(this) { // from class: X.0c6V
            public DelegateAnimatorListener _d_p;
            public final /* synthetic */ NearbyTabPopupMenu b;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                if (!z) {
                    NearbyTabPopupMenu nearbyTabPopupMenu = this.b;
                    ConstraintLayout constraintLayout = nearbyTabPopupMenu.a;
                    if (constraintLayout != null) {
                        constraintLayout.setTranslationY(-nearbyTabPopupMenu.u);
                    }
                    View view = this.b.k;
                    if (view != null) {
                        view.setAlpha(0.0f);
                    }
                    ConstraintLayout constraintLayout2 = this.b.a;
                    if (constraintLayout2 != null) {
                        constraintLayout2.setAlpha(0.0f);
                    }
                    View view2 = this.b.k;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                    ConstraintLayout constraintLayout3 = this.b.a;
                    if (constraintLayout3 != null) {
                        constraintLayout3.setVisibility(8);
                        return;
                    }
                    return;
                }
                ConstraintLayout constraintLayout4 = this.b.a;
                if (constraintLayout4 != null) {
                    constraintLayout4.setTranslationY(0.0f);
                }
                View view3 = this.b.k;
                if (view3 != null) {
                    view3.setAlpha(1.0f);
                }
                ConstraintLayout constraintLayout5 = this.b.a;
                if (constraintLayout5 == null) {
                    return;
                }
                constraintLayout5.setAlpha(1.0f);
            }

            {
                this.b = this;
            }
        });
        C1007220cCz.LIZIZ(valueAnimatorOfFloat, z);
        valueAnimatorOfFloat.setDuration(160L);
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator LJII(final boolean z) {
        float f = 0.0f;
        float f2 = 1.0f;
        if (!z) {
            f2 = 0.0f;
            f = 1.0f;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0100000_23(this, 8));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0c6T
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                View view = this.a.k;
                if (view != null) {
                    view.setAlpha(0.0f);
                }
                View view2 = this.a.k;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                View view3 = this.a.j;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                ConstraintLayout constraintLayout = this.a.a;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(0);
                }
                if (z) {
                    NearbyTabPopupMenu nearbyTabPopupMenu = this.a;
                    ConstraintLayout constraintLayout2 = nearbyTabPopupMenu.a;
                    if (constraintLayout2 != null) {
                        constraintLayout2.setTranslationY(-nearbyTabPopupMenu.u);
                    }
                    View view4 = this.a.j;
                    if (view4 != null) {
                        view4.setAlpha(0.0f);
                    }
                    ConstraintLayout constraintLayout3 = this.a.a;
                    if (constraintLayout3 != null) {
                        constraintLayout3.setAlpha(0.0f);
                        return;
                    }
                    return;
                }
                ConstraintLayout constraintLayout4 = this.a.a;
                if (constraintLayout4 != null) {
                    constraintLayout4.setTranslationY(0.0f);
                }
                View view5 = this.a.j;
                if (view5 != null) {
                    view5.setAlpha(1.0f);
                }
                ConstraintLayout constraintLayout5 = this.a.a;
                if (constraintLayout5 == null) {
                    return;
                }
                constraintLayout5.setAlpha(1.0f);
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener(this) { // from class: X.0c6W
            public DelegateAnimatorListener _d_p;
            public final /* synthetic */ NearbyTabPopupMenu b;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                if (!z) {
                    NearbyTabPopupMenu nearbyTabPopupMenu = this.b;
                    ConstraintLayout constraintLayout = nearbyTabPopupMenu.a;
                    if (constraintLayout != null) {
                        constraintLayout.setTranslationY(-nearbyTabPopupMenu.u);
                    }
                    View view = this.b.j;
                    if (view != null) {
                        view.setAlpha(0.0f);
                    }
                    ConstraintLayout constraintLayout2 = this.b.a;
                    if (constraintLayout2 != null) {
                        constraintLayout2.setAlpha(0.0f);
                    }
                    View view2 = this.b.j;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                    ConstraintLayout constraintLayout3 = this.b.a;
                    if (constraintLayout3 != null) {
                        constraintLayout3.setVisibility(8);
                        return;
                    }
                    return;
                }
                ConstraintLayout constraintLayout4 = this.b.a;
                if (constraintLayout4 != null) {
                    constraintLayout4.setTranslationY(0.0f);
                }
                View view3 = this.b.j;
                if (view3 != null) {
                    view3.setAlpha(1.0f);
                }
                ConstraintLayout constraintLayout5 = this.b.a;
                if (constraintLayout5 == null) {
                    return;
                }
                constraintLayout5.setAlpha(1.0f);
            }

            {
                this.b = this;
            }
        });
        C1007220cCz.LIZIZ(valueAnimatorOfFloat, z);
        valueAnimatorOfFloat.setDuration(160L);
        return valueAnimatorOfFloat;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.com.tabmenu.NearbyTabPopupMenu", "com_ss_android_ugc_aweme_bizmodule_common_tabmenu_NearbyTabPopupMenu_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIIZ(boolean z) {
        Disposable disposableSubscribe;
        Observable<NearbyCities> observableLJIIIZ;
        Observable<NearbyCities> observableSubscribeOn;
        Observable<NearbyCities> observableObserveOn;
        NearbyPageType nearbyPageType = this.d;
        if (nearbyPageType == NearbyPageType.TAB_NEARBY && LIZJ(nearbyPageType)) {
            if (C1003150c6Q.LJ) {
                Disposable disposable = this.r;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.r = Observable.just(1).map(new AFunctionS456S0100000_23(new ALambdaS907S0100000_23(this, 265), 9)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS93S0110000_23(this, z, 3), 30), new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(141), 30));
            } else {
                LJIIL(CityListCache.getCacheNode(this.d), z);
            }
            if (!z) {
                Disposable disposable2 = this.s;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
                NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(nearbyPageType);
                if (nearbyTabPopupMenuManagerLIZ != null && (observableLJIIIZ = nearbyTabPopupMenuManagerLIZ.LJIIIZ("")) != null && (observableSubscribeOn = observableLJIIIZ.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                    disposableSubscribe = observableObserveOn.subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS93S0110000_23(this, z, 4), 30), new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(142), 30));
                } else {
                    disposableSubscribe = null;
                }
                this.s = disposableSubscribe;
            }
        }
    }

    public static boolean LJIIJ(NearbyCities.CityBean cityBean, NearbyCities.CityBean cityBean2) {
        String code;
        String name;
        String code2 = null;
        if (cityBean != null) {
            code = cityBean.getCode();
        } else {
            code = null;
        }
        if (cityBean2 != null) {
            code2 = cityBean2.getCode();
        }
        if (!Intrinsics.areEqual(code, code2)) {
            String str = "";
            if (cityBean == null || ((name = cityBean.cityName) == null && (name = cityBean.getName()) == null)) {
                name = "";
            }
            if (cityBean2 != null) {
                String str2 = cityBean2.cityName;
                if (str2 == null) {
                    String name2 = cityBean2.getName();
                    if (name2 != null) {
                        str = name2;
                    }
                } else {
                    str = str2;
                }
            }
            if (!Intrinsics.areEqual(name, str)) {
                return false;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyTabPopupMenu(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = UtilsKt.LIZ;
        this.u = UnitUtils.dp2px(30);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d26e8, this, true);
        this.a = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.r2u);
        this.b = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.r2v);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.r2s);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.r2q);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.r2t);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.r2r);
    }

    public final void LIZIZ(NearbyTabPopupMenuStyle nearbyTabPopupMenuStyle, boolean z) {
        if (z) {
            ValueAnimator valueAnimator = this.l;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = this.f8731m;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            if (nearbyTabPopupMenuStyle == NearbyTabPopupMenuStyle.DARK) {
                ValueAnimator valueAnimator3 = this.f8731m;
                if (valueAnimator3 != null) {
                    valueAnimator3.start();
                    return;
                }
                return;
            }
            ValueAnimator valueAnimator4 = this.l;
            if (valueAnimator4 == null) {
                return;
            }
            valueAnimator4.start();
            return;
        }
        if (nearbyTabPopupMenuStyle == NearbyTabPopupMenuStyle.DARK) {
            View view = this.h;
            if (view != null) {
                view.setAlpha(0.0f);
            }
            View view2 = this.j;
            if (view2 != null) {
                view2.setAlpha(0.0f);
            }
            View view3 = this.i;
            if (view3 != null) {
                view3.setAlpha(1.0f);
            }
            View view4 = this.k;
            if (view4 == null) {
                return;
            }
            view4.setAlpha(1.0f);
            return;
        }
        View view5 = this.h;
        if (view5 != null) {
            view5.setAlpha(1.0f);
        }
        View view6 = this.j;
        if (view6 != null) {
            view6.setAlpha(1.0f);
        }
        View view7 = this.i;
        if (view7 != null) {
            view7.setAlpha(0.0f);
        }
        View view8 = this.k;
        if (view8 == null) {
            return;
        }
        view8.setAlpha(0.0f);
    }

    public final void LIZ(NearbyTabPopupCloseType closeType, boolean z) {
        NearbyFeedStyle nearbyFeedStyleLJFF;
        NearbyTabPopupMenuStyle nearbyTabPopupMenuStyle;
        InterfaceC994440bsN interfaceC994440bsNLIZJ;
        String str;
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        if (!this.f8732t) {
            return;
        }
        C1001630c3y c1001630c3y = this.g;
        if (c1001630c3y != null) {
            C1007470cDO c1007470cDO = new C1007470cDO();
            int i = C1003060c6H.LIZJ[closeType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            str = "leave_homepage_fresh";
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        str = "changepanel_inner";
                    }
                } else {
                    str = "changepanel_outer";
                }
            } else {
                str = "top_fresh_tab";
            }
            c1007470cDO.LJFF("close_type", str);
            c1007470cDO.LJ(c1001630c3y.LIZIZ());
            Map<String, String> map = c1007470cDO.LIZ;
            Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
            C1002310c54.LIZJ("homepage_fresh_changepanel_close", map);
        }
        InterfaceC1002600c5X interfaceC1002600c5X = this.f;
        if (interfaceC1002600c5X != null && (interfaceC994440bsNLIZJ = interfaceC1002600c5X.LIZJ()) != null) {
            nearbyFeedStyleLJFF = interfaceC994440bsNLIZJ.LJFF();
        } else {
            nearbyFeedStyleLJFF = null;
        }
        if (nearbyFeedStyleLJFF == NearbyFeedStyle.DUAL) {
            nearbyTabPopupMenuStyle = NearbyTabPopupMenuStyle.LIGHT;
        } else {
            nearbyTabPopupMenuStyle = NearbyTabPopupMenuStyle.DARK;
        }
        if (z) {
            if (nearbyTabPopupMenuStyle == NearbyTabPopupMenuStyle.DARK) {
                LJ();
                ValueAnimator valueAnimator = this.q;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
            } else {
                LJ();
                ValueAnimator valueAnimator2 = this.o;
                if (valueAnimator2 != null) {
                    valueAnimator2.start();
                }
            }
        } else {
            ConstraintLayout constraintLayout = this.a;
            if (constraintLayout != null) {
                constraintLayout.setTranslationY(-this.u);
            }
            ConstraintLayout constraintLayout2 = this.a;
            if (constraintLayout2 != null) {
                constraintLayout2.setAlpha(0.0f);
            }
            ConstraintLayout constraintLayout3 = this.a;
            if (constraintLayout3 != null) {
                constraintLayout3.setVisibility(8);
            }
            View view = this.k;
            if (view != null) {
                view.setAlpha(0.0f);
            }
            View view2 = this.k;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            View view3 = this.j;
            if (view3 != null) {
                view3.setAlpha(0.0f);
            }
            View view4 = this.j;
            if (view4 != null) {
                view4.setVisibility(8);
            }
        }
        this.f8732t = false;
    }

    public final void LIZLLL(C1003050c6G c1003050c6G, NearbyPageType nearbyPageType) {
        NearbyCities.CityBean current;
        boolean z;
        C979700bUb undertakeCityHandler;
        C1001630c3y c1001630c3y = this.g;
        if (c1001630c3y != null) {
            c1001630c3y.LIZJ(c1003050c6G);
        }
        NearbyCities.CityBean cityBean = c1003050c6G.LIZLLL;
        if (cityBean != null) {
            C972480bIx c972480bIx = NewNearbyUndertakeManager.Companion;
            NearbyPageType nearbyPageType2 = this.d;
            if (nearbyPageType2 == null) {
                nearbyPageType2 = NearbyPageType.TAB_NEARBY;
            }
            c972480bIx.getClass();
            NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType2);
            if (newNearbyUndertakeManagerLIZ != null && (undertakeCityHandler = newNearbyUndertakeManagerLIZ.getUndertakeCityHandler()) != null) {
                undertakeCityHandler.LIZLLL = new JSONObject();
            }
            HashMap map = new HashMap();
            String name = cityBean.getName();
            if (name != null) {
                map.put("tab_city", name);
                map.put("city_name", name);
            }
            String code = cityBean.getCode();
            if (code != null) {
                map.put("nearby_city_code", code);
                map.put("tab_city_code_L2", code);
                String str = cityBean.districtCode;
                if (str == null && (str = cityBean.adCode) == null) {
                    str = "";
                }
                map.put("tab_city_code_L3", str);
            }
            NearbyPageType nearbyPageType3 = this.d;
            if (nearbyPageType3 == null) {
                nearbyPageType3 = NearbyPageType.TAB_NEARBY;
            }
            C994330bsC.LJIIJ(nearbyPageType3, "click_top_icon_city", map);
            C981520bXX.LIZLLL(cityBean, nearbyPageType);
            NearbyCities cacheNode = CityListCache.getCacheNode(nearbyPageType);
            if (cacheNode != null) {
                current = cacheNode.getCurrent();
            } else {
                current = null;
            }
            NearbyCities.CityBean cityBean2 = c1003050c6G.LIZLLL;
            if (current != null && cityBean2 != null && current.getCode().equals(cityBean2.getCode()) && current.getName().equals(cityBean2.getName())) {
                z = true;
            } else {
                z = false;
            }
            EventBusWrapper.post(new C995390btu(cityBean, z, this.d, true));
            LIZ(NearbyTabPopupCloseType.PANEL_INNER, true);
            C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
            NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(nearbyPageType);
            if (nearbyTabPopupMenuManagerLIZ != null) {
                nearbyTabPopupMenuManagerLIZ.LJIIJJI();
            }
        }
    }

    public final void LJIIL(NearbyCities nearbyCities, boolean z) {
        NearbyTabPopupMenuAdapter nearbyTabPopupMenuAdapter;
        InterfaceC994440bsN interfaceC994440bsNLIZJ;
        NearbyFeedStyle nearbyFeedStyleLJFF;
        if (this.x) {
            return;
        }
        NearbyTabPopupMenuStyle darkStyle = NearbyTabPopupMenuStyle.DARK;
        ArrayList arrayList = new ArrayList();
        InterfaceC1002600c5X interfaceC1002600c5X = this.f;
        if (interfaceC1002600c5X != null && (interfaceC994440bsNLIZJ = interfaceC1002600c5X.LIZJ()) != null && (nearbyFeedStyleLJFF = interfaceC994440bsNLIZJ.LJFF()) != null) {
            NearbyFeedStyle nearbyFeedStyle = NearbyFeedStyle.FULL;
            if (nearbyFeedStyleLJFF != nearbyFeedStyle) {
                darkStyle = NearbyTabPopupMenuStyle.LIGHT;
            }
            arrayList.add(C1003140c6P.LIZIZ("切换视图", darkStyle));
            if (nearbyFeedStyleLJFF == nearbyFeedStyle) {
                arrayList.add(C1003140c6P.LIZ(nearbyFeedStyleLJFF, darkStyle));
                arrayList.add(C1003140c6P.LIZ(nearbyFeedStyleLJFF.opposite(), darkStyle));
            } else {
                arrayList.add(C1003140c6P.LIZ(nearbyFeedStyleLJFF.opposite(), darkStyle));
                arrayList.add(C1003140c6P.LIZ(nearbyFeedStyleLJFF, darkStyle));
            }
        }
        arrayList.add(C1003140c6P.LIZIZ("切换城市", darkStyle));
        if (nearbyCities != null) {
            NearbyCities.CityBean current = nearbyCities.getCurrent();
            if (current != null) {
                Intrinsics.checkNotNullParameter(darkStyle, "darkStyle");
                C1003050c6G c1003050c6G = new C1003050c6G(0);
                NearbyTabPopupMenuItemType nearbyTabPopupMenuItemType = NearbyTabPopupMenuItemType.LOCATION_CITY_BTN;
                Intrinsics.checkNotNullParameter(nearbyTabPopupMenuItemType, "<set-?>");
                c1003050c6G.LIZ = nearbyTabPopupMenuItemType;
                c1003050c6G.LIZLLL = current;
                c1003050c6G.LJ = darkStyle;
                arrayList.add(c1003050c6G);
            }
            NearbyCities.CityBean current2 = nearbyCities.getCurrent();
            List[] listArr = {nearbyCities.getOld(), nearbyCities.getHot(), nearbyCities.getAll()};
            ArrayList arrayList2 = new ArrayList();
            int i = 0;
            loop0: do {
                List list = listArr[i];
                if (list != null && (!list.isEmpty())) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : list) {
                        if (!LJIIJ((NearbyCities.CityBean) obj, current2)) {
                            arrayList3.add(obj);
                        }
                    }
                    Iterator it = arrayList3.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            NearbyCities.CityBean cityBean = (NearbyCities.CityBean) it.next();
                            if (!arrayList2.isEmpty()) {
                                Iterator it2 = arrayList2.iterator();
                                while (it2.hasNext()) {
                                    if (LJIIJ((NearbyCities.CityBean) it2.next(), cityBean)) {
                                        break;
                                    }
                                }
                            }
                            arrayList2.add(cityBean);
                            if (arrayList2.size() >= 4) {
                                break loop0;
                            }
                        } else {
                            if (arrayList2.size() < 4) {
                                break;
                                break;
                            }
                            break;
                        }
                    }
                    i++;
                } else {
                    i++;
                }
            } while (i < 3);
            Intrinsics.checkNotNullParameter(darkStyle, "darkStyle");
            ArrayList arrayList4 = new ArrayList();
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                NearbyCities.CityBean cityBean2 = (NearbyCities.CityBean) it3.next();
                Intrinsics.checkNotNullParameter(cityBean2, "cityBean");
                C1003050c6G c1003050c6G2 = new C1003050c6G(0);
                NearbyTabPopupMenuItemType nearbyTabPopupMenuItemType2 = NearbyTabPopupMenuItemType.COMM_CITY_BTN;
                Intrinsics.checkNotNullParameter(nearbyTabPopupMenuItemType2, "<set-?>");
                c1003050c6G2.LIZ = nearbyTabPopupMenuItemType2;
                c1003050c6G2.LIZLLL = cityBean2;
                c1003050c6G2.LJ = darkStyle;
                arrayList4.add(c1003050c6G2);
            }
            arrayList.addAll(arrayList4);
        }
        Intrinsics.checkNotNullParameter(darkStyle, "darkStyle");
        C1003050c6G c1003050c6G3 = new C1003050c6G(0);
        NearbyTabPopupMenuItemType nearbyTabPopupMenuItemType3 = NearbyTabPopupMenuItemType.ALL_CITIES_BTN;
        Intrinsics.checkNotNullParameter(nearbyTabPopupMenuItemType3, "<set-?>");
        c1003050c6G3.LIZ = nearbyTabPopupMenuItemType3;
        c1003050c6G3.LJ = darkStyle;
        arrayList.add(c1003050c6G3);
        if (!z) {
            LIZIZ(darkStyle, false);
        }
        if (!this.x && (nearbyTabPopupMenuAdapter = this.c) != null) {
            nearbyTabPopupMenuAdapter.updateData(arrayList);
        }
    }

    public final void LJIIIIZZ(NearbyPageType pageType, InterfaceC1002600c5X containerAbility, NearbyContainerViewModel nearbyContainerVM, C1001630c3y c1001630c3y) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(containerAbility, "containerAbility");
        Intrinsics.checkNotNullParameter(nearbyContainerVM, "nearbyContainerVM");
        this.d = pageType;
        C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
        NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(pageType);
        if (nearbyTabPopupMenuManagerLIZ != null && nearbyTabPopupMenuManagerLIZ.LJII()) {
            this.f = containerAbility;
            this.e = nearbyContainerVM;
            this.g = c1001630c3y;
            NearbyTabPopupMenuAdapter nearbyTabPopupMenuAdapter = new NearbyTabPopupMenuAdapter();
            this.c = nearbyTabPopupMenuAdapter;
            nearbyTabPopupMenuAdapter.b = new ALambdaS960S0100000_23(this, 13);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 6);
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0c6O
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    C1003050c6G c1003050c6G;
                    NearbyTabPopupMenuItemType nearbyTabPopupMenuItemType;
                    NearbyTabPopupMenuAdapter nearbyTabPopupMenuAdapter2 = this.LIZ.c;
                    if (nearbyTabPopupMenuAdapter2 != null && (((c1003050c6G = (C1003050c6G) CollectionsKt___CollectionsKt.getOrNull(nearbyTabPopupMenuAdapter2.a, i)) != null && (nearbyTabPopupMenuItemType = c1003050c6G.LIZ) != null) || (nearbyTabPopupMenuItemType = NearbyTabPopupMenuItemType.COMM_CITY_BTN) != null)) {
                        int i2 = C1003090c6K.LIZ[nearbyTabPopupMenuItemType.ordinal()];
                        if (i2 == 1) {
                            return 6;
                        }
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 == 5) {
                                        return 6;
                                    }
                                } else {
                                    return 2;
                                }
                            } else {
                                return 4;
                            }
                        } else {
                            return 3;
                        }
                    }
                    return 1;
                }
            });
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(gridLayoutManager);
            }
            RecyclerView recyclerView2 = this.b;
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(this.c);
            }
            RecyclerView recyclerView3 = this.b;
            if (recyclerView3 != null) {
                Lazy lazy = UtilsKt.LIZ;
                final int iDp2px = UnitUtils.dp2px(4);
                recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration(iDp2px) { // from class: X.05UU
                    public final int a;

                    {
                        this.a = iDp2px;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        int i = this.a;
                        outRect.left = i;
                        outRect.right = i;
                        outRect.top = i;
                        outRect.bottom = i;
                    }
                });
            }
            RecyclerView recyclerView4 = this.b;
            if (recyclerView4 != null) {
                recyclerView4.setOverScrollMode(2);
            }
            RecyclerView recyclerView5 = this.b;
            ViewGroup.LayoutParams layoutParams = null;
            if (recyclerView5 != null) {
                recyclerView5.setItemAnimator(null);
            }
            RecyclerView recyclerView6 = this.b;
            if (recyclerView6 != null) {
                layoutParams = recyclerView6.getLayoutParams();
            }
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                Lazy lazy2 = UtilsKt.LIZ;
                marginLayoutParams.topMargin = UnitUtils.dp2px(44) + C840900Ws1.LIZLLL();
            }
            ConstraintLayout constraintLayout = this.a;
            if (constraintLayout != null) {
                constraintLayout.setTranslationY(-this.u);
            }
            setTouchEventExit(this.j);
            setTouchEventExit(this.k);
            if (LIZJ(this.d)) {
                this.n = LJII(true);
                this.o = LJII(false);
                this.p = LJI(true);
                this.q = LJI(false);
                this.l = LJFF(true);
                this.f8731m = LJFF(false);
            }
            NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ2 = C985030bdC.LIZ(pageType);
            if (nearbyTabPopupMenuManagerLIZ2 != null) {
                NearbyTabPopupMenuManager.LJIIL(nearbyTabPopupMenuManagerLIZ2);
            }
        }
    }
}
