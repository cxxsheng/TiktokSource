package com.ss.android.ugc.pendant_base.presenter;

import X.AbstractC303550BoM;
import X.C0XNL;
import X.C1130750fQE;
import X.C1131490fRQ;
import X.C1132100fSP;
import X.C303490BoG;
import X.C303510BoI;
import X.C779860Ubl;
import X.InterfaceC1129910fOs;
import X.InterfaceC1130630fQ2;
import X.InterfaceC1130770fQG;
import X.InterfaceC1130790fQI;
import X.InterfaceC1130900fQT;
import X.InterfaceC303530BoK;
import X.ViewOnClickListenerC1129860fOn;
import X.ViewOnClickListenerC1129930fOu;
import android.animation.Animator;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant.safe_zone.ISafeZoneComponent;
import com.ss.android.ugc.pendant_base.pipeline.video.VideoPendantPosition;
import com.ss.android.ugc.pendant_base.presenter.PendantHideComponent;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class PendantHideComponent implements InterfaceC1130770fQG, View.OnClickListener, InterfaceC1130790fQI, InterfaceC1129910fOs {
    public final VideoCountPresenter a;
    public final Lazy b;
    public final Lazy c;
    public boolean d;
    public boolean e;
    public boolean f;

    @Override // X.InterfaceC1130770fQG
    public final void LJJJZ() {
    }

    @Override // X.InterfaceC1129910fOs
    public final void LLII() {
    }

    public static ViewOnClickListenerC1129860fOn LLLIIL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object tag = view.getTag(R.id.km9);
        if (tag instanceof ViewOnClickListenerC1129860fOn) {
            return (ViewOnClickListenerC1129860fOn) tag;
        }
        return null;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLIFFJFJJ(this, view);
        } else {
            OperateMonitor.onClick(view, PendantHideComponent.class.getName());
            LLIFFJFJJ(this, view);
        }
    }

    public PendantHideComponent(VideoCountPresenter videoCountPresenter) {
        Intrinsics.checkNotNullParameter(videoCountPresenter, "videoCountPresenter");
        this.a = videoCountPresenter;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(615));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(614));
    }

    public final boolean LJJLJ(View view) {
        PendantController pendantController = PendantController.a;
        boolean z = C1131490fRQ.LIZLLL;
        if (!C1131490fRQ.LIZJ || !z) {
            return false;
        }
        ISafeZoneComponent iSafeZoneComponent = (ISafeZoneComponent) this.b.getValue();
        if (iSafeZoneComponent != null) {
            UIExtKt.getActivity(view);
            iSafeZoneComponent.LJLIIIL();
        }
        if (!this.f) {
            return true;
        }
        return false;
    }

    public final ViewOnClickListenerC1129860fOn LLLFF(final View view) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(view, "view");
        ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOnLLLIIL = LLLIIL(view);
        if (viewOnClickListenerC1129860fOnLLLIIL != null) {
            return viewOnClickListenerC1129860fOnLLLIIL;
        }
        Context context = view.getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        final ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOn = new ViewOnClickListenerC1129860fOn(context);
        viewOnClickListenerC1129860fOn.setOnContentClickListener(this);
        viewOnClickListenerC1129860fOn.setOnDragUpListener(this);
        viewOnClickListenerC1129860fOn.LLZZZZ(VideoPendantPosition.LIZJ, VideoPendantPosition.LIZIZ);
        viewOnClickListenerC1129860fOn.LLZZZIL(0.0f, UIUtils.getStatusBarHeight(context) + UIUtils.dip2Px(context, 32.0f), 0.0f, UIUtils.dip2Px(context, 0.0f) + context.getResources().getDimension(R.dimen.__res_0x7f0708e5));
        view.setTag(R.id.km9, viewOnClickListenerC1129860fOn);
        viewOnClickListenerC1129860fOn.setTag(R.id.s9__res_0x7f0a7e8f, "watch_video_hide");
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            viewGroup.addView(viewOnClickListenerC1129860fOn, -2, -2);
            return viewOnClickListenerC1129860fOn;
        }
        C779860Ubl.LIZLLL("PendantHidePresenter", "view.parent=null, try addView next time");
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0fQ0
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                ViewGroup viewGroup2;
                Intrinsics.checkNotNullParameter(v, "v");
                ViewParent parent2 = view.getParent();
                if ((parent2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent2) != null) {
                    ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOn2 = viewOnClickListenerC1129860fOn;
                    Intrinsics.checkNotNull(viewOnClickListenerC1129860fOn2, "null cannot be cast to non-null type android.view.View");
                    viewGroup2.addView(viewOnClickListenerC1129860fOn2, -2, -2);
                }
                view.removeOnAttachStateChangeListener(this);
            }
        });
        return viewOnClickListenerC1129860fOn;
    }

    @Override // X.InterfaceC1129910fOs
    public final void LLILIL(InterfaceC1130900fQT interfaceC1130900fQT, boolean z) {
        View view;
        ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOnLLLIIL;
        if (interfaceC1130900fQT != null && (view = interfaceC1130900fQT.getView()) != null && (viewOnClickListenerC1129860fOnLLLIIL = LLLIIL(view)) != null) {
            viewOnClickListenerC1129860fOnLLLIIL.LLLILZLLLI(z);
        }
    }

    public static void LLIFFJFJJ(final PendantHideComponent pendantHideComponent, View view) {
        String strInvoke;
        Function0<String> eventPageProvider;
        pendantHideComponent.getClass();
        C1131490fRQ.LIZIZ = true;
        Keva.getRepo("pendant").storeBoolean("is_user_active", true);
        ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ = pendantHideComponent.a.LLZZ();
        if (viewOnClickListenerC1129930fOuLLZZ == null || (eventPageProvider = viewOnClickListenerC1129930fOuLLZZ.getEventPageProvider()) == null || (strInvoke = eventPageProvider.invoke()) == null) {
            strInvoke = "";
        }
        String simpleName = null;
        C1132100fSP.LJI(strInvoke, null, false);
        C1131490fRQ.LIZLLL(false);
        VideoCountPresenter videoCountPresenter = pendantHideComponent.a;
        videoCountPresenter.p.LIZJ.LJ(0.0f);
        videoCountPresenter.updateProgress(0.0f);
        AbstractC303550BoM abstractC303550BoM = new AbstractC303550BoM() { // from class: X.0fQ5
            public DelegateAnimatorListener _d_p;

            @Override // X.AbstractC303550BoM
            public final void LIZ() {
                this.b.a.showPendant(true, false);
            }

            {
                super(null);
            }
        };
        Iterator<InterfaceC1130900fQT> it = pendantHideComponent.a.b.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object obj = (InterfaceC1130900fQT) it.next();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.View");
            ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOnLLLIIL = LLLIIL((View) obj);
            if (viewOnClickListenerC1129860fOnLLLIIL != null) {
                viewOnClickListenerC1129860fOnLLLIIL.LJJIJL(true, Intrinsics.areEqual(viewOnClickListenerC1129860fOnLLLIIL, view), abstractC303550BoM, 0.0f);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(pendantHideComponent.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pre.PendantHideComponent", "com_ss_android_ugc_pendant_base_presenter_PendantHideComponent_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1130770fQG
    public final void LJJIJL(float f, final View view) {
        InterfaceC1130630fQ2 interfaceC1130630fQ2;
        View view2;
        View view3;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!LJJLJ(view)) {
            return;
        }
        Object tag = view.getTag(R.id.dx9);
        if (tag instanceof InterfaceC1130630fQ2) {
            interfaceC1130630fQ2 = (InterfaceC1130630fQ2) tag;
        } else {
            interfaceC1130630fQ2 = null;
        }
        if (interfaceC1130630fQ2 == null) {
            this.f = true;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final C303510BoI c303510BoI = new C303510BoI(context);
            TimonTransmit.android_view_View_post(c303510BoI, new Runnable() { // from class: X.0fKF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C303510BoI c303510BoI2 = c303510BoI;
                    c303510BoI2.setX(-UIUtils.dip2Px(c303510BoI2.getContext(), 132.0f));
                    c303510BoI.setY(C303490BoG.LIZ(r1.getContext()));
                }
            });
            c303510BoI.b = new InterfaceC303530BoK() { // from class: X.0fQ7
                @Override // X.InterfaceC303530BoK
                public final void LIZ(View floatView) {
                    Intrinsics.checkNotNullParameter(floatView, "floatView");
                    this.LIZ.f = false;
                }

                @Override // X.InterfaceC303530BoK
                public final void LIZIZ(View floatView) {
                    Intrinsics.checkNotNullParameter(floatView, "floatView");
                    this.LIZ.f = false;
                    view.setTag(R.id.dx9, floatView);
                }
            };
            ViewParent parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) parent;
            viewGroup.addView(c303510BoI, viewGroup.indexOfChild(view));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createMaskView, view=");
            sb.append(view);
            sb.append(", context=");
            sb.append(view.getContext());
            sb.append(", screenHeight=");
            sb.append(C303490BoG.LIZ(view.getContext()));
            C779860Ubl.LIZJ("PendantHidePresenter", StringBuilderCache.release(sb));
            return;
        }
        if (!this.d) {
            view.getWidth();
            Object parent2 = view.getParent();
            if ((parent2 instanceof View) && (view3 = (View) parent2) != null) {
                view3.getWidth();
            }
            ISafeZoneComponent iSafeZoneComponent = (ISafeZoneComponent) this.b.getValue();
            if (iSafeZoneComponent != null) {
                iSafeZoneComponent.LLLLLLLLLL(UIExtKt.getActivity(view));
            }
            ISafeZoneComponent iSafeZoneComponent2 = (ISafeZoneComponent) this.b.getValue();
            if (iSafeZoneComponent2 != null) {
                iSafeZoneComponent2.LLLLLLZ(UIExtKt.getActivity(view));
            }
            interfaceC1130630fQ2.LIZIZ();
            this.d = true;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showMaskView, view=");
            sb2.append(view);
            sb2.append(", context=");
            sb2.append(view.getContext());
            sb2.append(", screenHeight=");
            sb2.append(C303490BoG.LIZ(view.getContext()));
            C779860Ubl.LIZJ("PendantHidePresenter", StringBuilderCache.release(sb2));
        } else {
            view.getWidth();
            Object parent3 = view.getParent();
            if ((parent3 instanceof View) && (view2 = (View) parent3) != null) {
                view2.getWidth();
            }
            ISafeZoneComponent iSafeZoneComponent3 = (ISafeZoneComponent) this.b.getValue();
            if (iSafeZoneComponent3 != null) {
                iSafeZoneComponent3.LLLLLLLLLL(UIExtKt.getActivity(view));
            }
            ISafeZoneComponent iSafeZoneComponent4 = (ISafeZoneComponent) this.b.getValue();
            if (iSafeZoneComponent4 != null) {
                iSafeZoneComponent4.LLLLLLZ(UIExtKt.getActivity(view));
            }
            interfaceC1130630fQ2.LJJJI();
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        if (this.e != interfaceC1130630fQ2.LIZ(iArr[0], iArr[1] + view.getHeight(), view)) {
            boolean z = !this.e;
            this.e = z;
            interfaceC1130630fQ2.LJJIZ(z);
        }
    }

    @Override // X.InterfaceC1130790fQI
    public final void LIZLLL(float f, float f2, View view) {
        boolean z;
        VideoPendantPosition.LIZJ = f;
        VideoPendantPosition.LIZIZ = f2;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        IGoldBoosterService iGoldBoosterService = (IGoldBoosterService) this.c.getValue();
        if (f > C303490BoG.LIZIZ(applicationContext) / 2.0f) {
            z = true;
        } else {
            z = false;
        }
        iGoldBoosterService.updatePendantPosition(f, f2, z);
        Iterator<InterfaceC1130900fQT> it = this.a.b.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object obj = (InterfaceC1130900fQT) it.next();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.View");
            ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOnLLLIIL = LLLIIL((View) obj);
            if (viewOnClickListenerC1129860fOnLLLIIL != null && !Intrinsics.areEqual(viewOnClickListenerC1129860fOnLLLIIL, view)) {
                viewOnClickListenerC1129860fOnLLLIIL.LLZZZZ(f, f2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.0fQ3] */
    @Override // X.InterfaceC1130770fQG
    public final boolean LJJLIIJ(C1130750fQE view, float f, float f2, boolean z) {
        InterfaceC1130630fQ2 interfaceC1130630fQ2;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!z || !LJJLJ(view)) {
            return false;
        }
        Object tag = view.getTag(R.id.dx9);
        if ((tag instanceof InterfaceC1130630fQ2) && (interfaceC1130630fQ2 = (InterfaceC1130630fQ2) tag) != 0 && this.d) {
            this.d = false;
            interfaceC1130630fQ2.LJJIL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hideMaskView, view=");
            sb.append(view);
            sb.append(", context=");
            sb.append(view.getContext());
            sb.append(", screenHeight=");
            sb.append(C303490BoG.LIZ(view.getContext()));
            C779860Ubl.LIZJ("PendantHidePresenter", StringBuilderCache.release(sb));
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            if (interfaceC1130630fQ2.LJJJ() && interfaceC1130630fQ2.LIZ(iArr[0], iArr[1] + view.getHeight(), view)) {
                PointF pointFLJJJIL = interfaceC1130630fQ2.LJJJIL(view);
                Lazy lazy = VideoPendantPosition.LIZ;
                VideoPendantPosition.LIZJ = pointFLJJJIL.x;
                VideoPendantPosition.LIZIZ = pointFLJJJIL.y;
                IGoldBoosterService iGoldBoosterService = (IGoldBoosterService) this.c.getValue();
                float f3 = pointFLJJJIL.x;
                float f4 = pointFLJJJIL.y;
                if (f3 > C303490BoG.LIZIZ(applicationContext) / 2.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                iGoldBoosterService.updatePendantPosition(f3, f4, z2);
                final ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOnLLLFF = LLLFF(view);
                Iterator<InterfaceC1130900fQT> it = this.a.b.iterator();
                while (it.hasNext()) {
                    InterfaceC1130900fQT view2 = it.next();
                    Intrinsics.checkNotNull(view2);
                    Intrinsics.checkNotNullParameter(view2, "view");
                    ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOnLLLFF2 = LLLFF((View) view2);
                    Object obj = ((LinkedHashMap) this.a.c).get(view2);
                    if (!Intrinsics.areEqual(viewOnClickListenerC1129860fOnLLLFF2, viewOnClickListenerC1129860fOnLLLFF) && !Intrinsics.areEqual(obj, Boolean.FALSE)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    viewOnClickListenerC1129860fOnLLLFF2.LJJIJL(z3, false, null, 0.0f);
                }
                C1131490fRQ.LIZLLL(true);
                interfaceC1130630fQ2.LJJJJ(new AbstractC303550BoM(this) { // from class: X.0fQ3
                    public DelegateAnimatorListener _d_p;
                    public final /* synthetic */ PendantHideComponent c;

                    @Override // X.AbstractC303550BoM
                    public final void LIZ() {
                        final ViewOnClickListenerC1129860fOn viewOnClickListenerC1129860fOn = viewOnClickListenerC1129860fOnLLLFF;
                        final PendantHideComponent pendantHideComponent = this.c;
                        TimonTransmit.android_view_View_post(viewOnClickListenerC1129860fOn, new Runnable() { // from class: X.0fQ4
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ViewOnClickListenerC1129930fOu viewOnClickListenerC1129930fOuLLZZ = pendantHideComponent.a.LLZZ();
                                if (viewOnClickListenerC1129930fOuLLZZ != null) {
                                    viewOnClickListenerC1129930fOuLLZZ.setVisibility(8);
                                }
                                viewOnClickListenerC1129860fOn.LJJIJL(false, true, new Animator.AnimatorListener() { // from class: X.0fQ8
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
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
                                }, 0.0f);
                            }
                        });
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(null);
                        this.c = this;
                    }
                }, view);
                C1132100fSP.LJIIIIZZ(true);
                C1131490fRQ.LIZIZ = true;
                Keva.getRepo("pendant").storeBoolean("is_user_active", true);
                return true;
            }
            VideoPendantPosition.LIZJ = f;
            VideoPendantPosition.LIZIZ = f2;
            this.e = false;
            C1132100fSP.LJIIIIZZ(false);
        }
        return false;
    }
}
