package com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.controllers;

import X.AbstractC215261196a;
import X.C085A;
import X.C146D;
import X.C196U;
import X.InterfaceC215275196o;
import X.ViewOnAttachStateChangeListenerC215274196n;
import X.ViewOnLayoutChangeListenerC215276196p;
import X.ViewTreeObserverOnGlobalLayoutListenerC215280196t;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.controllers.ExpandClickAreaController;
import com.ss.android.ugc.aweme.commercialize.experiment.NativeButtonHideDescAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ExpandClickAreaController extends AbstractC215261196a {
    public View f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final int f9136m;
    public final ViewOnLayoutChangeListenerC215276196p n;
    public final ViewTreeObserverOnGlobalLayoutListenerC215280196t o;
    public ViewTreeObserver p;
    public final ViewOnAttachStateChangeListenerC215274196n q;

    @Override // X.AbstractC215261196a
    public final List<View> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(this.f);
    }

    public final int[] LJIIIZ() {
        return (int[]) this.l.getValue();
    }

    @Override // X.AbstractC215261196a
    public final void LIZJ() {
        this.e.addOnLayoutChangeListener(this.n);
        this.e.addOnAttachStateChangeListener(this.q);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.e.getViewTreeObserver(), this.o);
    }

    @Override // X.AbstractC215261196a
    public final void LJ() {
        View view = this.f;
        if (view != null) {
            view.setVisibility(8);
        }
        this.e.removeOnLayoutChangeListener(this.n);
        this.e.removeOnAttachStateChangeListener(this.q);
        ViewTreeObserver viewTreeObserver = this.p;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.o);
            this.p = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.196p] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.196t] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.196n] */
    public ExpandClickAreaController(final C146D provider, C196U buttonData, InterfaceC215275196o nativeButtonComponentView) {
        super(provider, buttonData, nativeButtonComponentView);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(buttonData, "buttonData");
        Intrinsics.checkNotNullParameter(nativeButtonComponentView, "nativeButtonComponentView");
        this.g = -1;
        this.h = -1;
        this.i = -1;
        this.j = -1;
        this.k = -1;
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(306));
        this.f9136m = (int) C085A.LIZIZ(12);
        this.n = new View.OnLayoutChangeListener() { // from class: X.196p
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(final View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                Handler handlerLJIIIIZZ = provider.LJIIIIZZ(0, null);
                final ExpandClickAreaController expandClickAreaController = this;
                handlerLJIIIIZZ.post(new Runnable() { // from class: X.196m
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        RelativeLayout.LayoutParams layoutParams;
                        ExpandClickAreaController expandClickAreaController2 = expandClickAreaController;
                        View view2 = view;
                        Intrinsics.checkNotNull(view2);
                        if (NativeButtonHideDescAB.LIZ(expandClickAreaController2.a.getAweme())) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(expandClickAreaController2.a.getRootView(), R.id.fwq);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(expandClickAreaController2.a.getRootView(), R.id.b99);
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight() == 0) {
                                View view3 = expandClickAreaController2.f;
                                if (view3 != null) {
                                    view3.setVisibility(8);
                                }
                                View view4 = expandClickAreaController2.f;
                                if (view4 != null) {
                                    view4.setClickable(false);
                                    return;
                                }
                                return;
                            }
                            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(expandClickAreaController2.a.getRootView(), R.id.ig__res_0x7f0a3aac).getAlpha() < 1.0f) {
                                View view5 = expandClickAreaController2.f;
                                if (view5 != null) {
                                    view5.setVisibility(8);
                                }
                                View view6 = expandClickAreaController2.f;
                                if (view6 == null) {
                                    return;
                                }
                                view6.setClickable(false);
                                return;
                            }
                            View view7 = expandClickAreaController2.f;
                            if (view7 != null) {
                                view7.setVisibility(0);
                            }
                            View view8 = expandClickAreaController2.f;
                            if (view8 != null) {
                                view8.setClickable(true);
                            }
                            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(expandClickAreaController2.a.getRootView(), R.id.yq);
                            if (viewGroup == null) {
                                return;
                            }
                            View view9 = expandClickAreaController2.f;
                            if (view9 == null) {
                                View view10 = new View(expandClickAreaController2.a.getContext());
                                expandClickAreaController2.f = view10;
                                view10.setId(R.id._07_res_0x7f0a0492);
                                SceneContextHookUtil.setViewInvokePoint(view10, "com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.controllers.ExpandClickAreaController.expandClickArea()");
                                View view11 = expandClickAreaController2.f;
                                if (view11 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view11, expandClickAreaController2.b.LJIILIIL);
                                }
                                viewGroup.addView(expandClickAreaController2.f);
                                layoutParams = new RelativeLayout.LayoutParams(view2.getWidth() + (expandClickAreaController2.f9136m * 2), view2.getHeight() + (expandClickAreaController2.f9136m * 2));
                                layoutParams.addRule(12);
                            } else {
                                ViewGroup.LayoutParams layoutParams2 = view9.getLayoutParams();
                                if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                                    layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
                                } else {
                                    layoutParams = null;
                                }
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewGroup, expandClickAreaController2.LJIIIZ());
                            int i9 = expandClickAreaController2.LJIIIZ()[0];
                            int i10 = expandClickAreaController2.LJIIIZ()[1];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, expandClickAreaController2.LJIIIZ());
                            int i11 = expandClickAreaController2.LJIIIZ()[0];
                            int i12 = expandClickAreaController2.LJIIIZ()[1];
                            if (i10 == expandClickAreaController2.h && expandClickAreaController2.i == viewGroup.getPaddingBottom() && i9 == expandClickAreaController2.g && i12 == expandClickAreaController2.k && i11 == expandClickAreaController2.j) {
                                return;
                            }
                            expandClickAreaController2.g = i9;
                            expandClickAreaController2.h = i10;
                            expandClickAreaController2.j = i11;
                            expandClickAreaController2.k = i12;
                            expandClickAreaController2.i = viewGroup.getPaddingBottom();
                            int height = (((viewGroup.getHeight() - viewGroup.getPaddingBottom()) + i10) - i12) - view2.getHeight();
                            int i13 = i11 - i9;
                            if (layoutParams != null) {
                                layoutParams.bottomMargin = height - expandClickAreaController2.f9136m;
                                layoutParams.leftMargin = i13 - expandClickAreaController2.f9136m;
                            }
                            View view12 = expandClickAreaController2.f;
                            if (view12 == null) {
                                return;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view12, layoutParams);
                        }
                    }
                });
            }
        };
        this.o = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.196t
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (this.a.e.isShown()) {
                    View view = this.a.f;
                    if (view != null) {
                        view.setVisibility(0);
                        return;
                    }
                    return;
                }
                View view2 = this.a.f;
                if (view2 == null) {
                    return;
                }
                view2.setVisibility(8);
            }
        };
        this.q = new View.OnAttachStateChangeListener() { // from class: X.196n
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.p = v.getViewTreeObserver();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                ExpandClickAreaController expandClickAreaController = this.a;
                ViewTreeObserver viewTreeObserver = expandClickAreaController.p;
                if (viewTreeObserver != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, expandClickAreaController.o);
                }
                this.a.p = null;
            }
        };
    }
}
