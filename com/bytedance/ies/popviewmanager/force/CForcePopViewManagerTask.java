package com.bytedance.ies.popviewmanager.force;

import X.AbstractC19821912aE;
import X.AbstractC19822712aM;
import X.AbstractC792370Uvw;
import X.AbstractC856610XcG;
import X.C112J;
import X.C11DC;
import X.C11DT;
import X.C19527511Li;
import X.C19819312Zo;
import X.C19820912a4;
import X.C19821012a5;
import X.C19821112a6;
import X.C19822212aH;
import X.C19823012aP;
import X.C320920CbH;
import X.C548430LWc;
import X.C548940LYb;
import X.C856020XbJ;
import X.C856290Xbk;
import X.C856480Xc3;
import X.C856600XcF;
import X.InterfaceC19820312Zy;
import X.InterfaceC19821612aB;
import X.InterfaceC19822512aK;
import X.InterfaceC19822612aL;
import X.InterfaceC320650Caq;
import X.InterfaceC856030XbK;
import X.InterfaceC856300Xbl;
import X.InterfaceC856580XcD;
import X.InterfaceC856630XcI;
import android.app.Dialog;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.IExceptionHandlerKt;
import com.bytedance.ies.popviewmanager.IPopViewTask;
import com.bytedance.ies.popviewmanager.MobHelper;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.helper.EmptyTask;
import com.bytedance.ies.popviewmanager.triggerbarrier.PopViewShowingManager;
import com.bytedance.ies.popviewmanager.utils.CommonUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS165S1200000_39;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class CForcePopViewManagerTask implements C11DC, Function4<String, PopViewState, PopViewState, Boolean, Unit> {
    public static final Method k;
    public CallbackRunnable _d_p;
    public final ForceTrigger a;
    public final C112J b;
    public final InterfaceC19822612aL c;
    public final AbstractC792370Uvw d;
    public final CoroutineScope e;
    public final C19821012a5 f;
    public final AbstractC856610XcG g;
    public final String h;
    public final String i;
    public AbstractC19822712aM j;

    @Override // X.C11DC
    public final void Hh(String registryId) {
        Intrinsics.checkNotNullParameter(registryId, "registryId");
    }

    @Override // X.C11DC
    public final long Tm() {
        return -1L;
    }

    @Override // X.C11DC
    public final C548940LYb fJ() {
        return null;
    }

    @Override // X.C11DC
    public final boolean isRunning() {
        return true;
    }

    @Override // X.C11DC
    public final Trigger getTrigger() {
        return this.a;
    }

    @Override // X.C11DC
    public final List<String> JC() {
        C19821112a6 c19821112a6 = this.f.LIZ;
        if (c19821112a6 != null) {
            return CollectionsKt__CollectionsJVMKt.listOf(c19821112a6.LIZJ);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C11DC
    public final void PM() {
        AbstractC792370Uvw abstractC792370Uvw = this.d;
        if (abstractC792370Uvw != null) {
            abstractC792370Uvw.a.set(false);
            CommonUtilsKt.LIZ(new ALambdaS564S0200000_39(this, abstractC792370Uvw, 81));
        }
    }

    @Override // X.C11DC
    public final List<Pair<C11DT, WeakReference<C112J>>> Xv() {
        C19821112a6 c19821112a6 = this.f.LIZ;
        if (c19821112a6 != null) {
            return CollectionsKt__CollectionsJVMKt.listOf(new Pair(c19821112a6.LIZIZ, new WeakReference(this.b)));
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C11DC
    public final List<C11DT> Zo() {
        C19821112a6 c19821112a6 = this.f.LIZ;
        if (c19821112a6 != null) {
            return CollectionsKt__CollectionsJVMKt.listOf(c19821112a6.LIZIZ);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    static {
        Method method;
        Method[] declaredMethods = IPopViewTask.class.getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
        int length = declaredMethods.length;
        int i = 0;
        while (true) {
            if (i < length) {
                method = declaredMethods[i];
                if (Intrinsics.areEqual(method.getName(), "getRootView")) {
                    break;
                } else {
                    i++;
                }
            } else {
                method = null;
                break;
            }
        }
        k = method;
    }

    public final void LIZLLL() {
        InterfaceC19821612aB interfaceC19821612aB;
        PopViewManager.LIZ.getClass();
        InterfaceC320650Caq interfaceC320650Caq = PopViewManager.LIZIZ().LJJIJ;
        if (interfaceC320650Caq == null) {
            return;
        }
        Collection collectionValues = PopViewShowingManager.LIZIZ().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (C856290Xbk c856290Xbk : CollectionsKt___CollectionsKt.toList(collectionValues)) {
            PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
            String str = c856290Xbk.LIZIZ;
            popViewManagerDelegate.getClass();
            C19820912a4 c19820912a4LJI = PopViewManagerDelegate.LJI(str);
            if (c19820912a4LJI != null && (interfaceC19821612aB = c19820912a4LJI.LIZ) != null && interfaceC320650Caq.LIZIZ(this.c, interfaceC19821612aB)) {
                PopViewManagerDelegate.LIZIZ(interfaceC19821612aB);
                C19527511Li.LIZ(new ALambdaS564S0200000_39(this, c856290Xbk, 82));
                List<InterfaceC856580XcD> listLIZ = interfaceC320650Caq.LIZ();
                if (listLIZ != null) {
                    Iterator<T> it = listLIZ.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC856580XcD) it.next()).LIZ(new C320920CbH(this.c, interfaceC19821612aB));
                    }
                }
            }
        }
    }

    public final void LIZJ() {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        View view;
        InterfaceC856630XcI interfaceC856630XcI = this.g;
        if (interfaceC856630XcI instanceof InterfaceC19820312Zy) {
            interfaceC856630XcI.getStateWrapper().LJ();
            C19821012a5 c19821012a5 = this.f;
            AbstractC856610XcG abstractC856610XcG = this.g;
            c19821012a5.LIZ(new C19821112a6(abstractC856610XcG, abstractC856610XcG, this.c.getId(), this.c.getBarrierCondition(), this.b));
            Object obj = this.g;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.ies.popviewmanager.ICustomPopViewTask");
            ((InterfaceC19820312Zy) obj).showPopView(this.b, this.g.getStateWrapper());
            LIZ(this.b, this.i, null);
            PopViewManager.LIZ.getClass();
            if (PopViewManager.LIZIZ().LJJIFFI && C19822212aH.LIZ()) {
                C19819312Zo.LIZ(this.c.getId());
                return;
            }
            return;
        }
        if (!(interfaceC856630XcI instanceof IPopViewTask)) {
            return;
        }
        Intrinsics.checkNotNull(interfaceC856630XcI, "null cannot be cast to non-null type com.bytedance.ies.popviewmanager.IPopViewTask<*>");
        Object objLIZLLL = ((IPopViewTask) interfaceC856630XcI).LIZLLL(this.b);
        if (objLIZLLL == null) {
            C19527511Li.LIZ(new ALambdaS870S0100000_39(this, 433));
            this.g.getStateWrapper().LIZJ();
            return;
        }
        Method method = k;
        if (method != null) {
            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.g, new Object[]{objLIZLLL});
        } else {
            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
        }
        if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof View) {
            view = (View) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        } else {
            view = null;
        }
        PopViewManager.LIZ.getClass();
        if (PopViewManager.LIZIZ().LJJIFFI && C19822212aH.LIZ()) {
            C19819312Zo.LIZ(this.c.getId());
        }
        this.g.getStateWrapper().LJ();
        this.f.LIZ(new C19821112a6(objLIZLLL, this.g, this.c.getId(), this.c.getBarrierCondition(), this.b));
        if (view != null) {
            LIZ(this.b, this.i, objLIZLLL);
            LIZIZ(view);
        } else {
            BuildersKt__Builders_commonKt.launch$default(this.e, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new CForcePopViewManagerTask$showPopView$2(this, objLIZLLL, null), 2, null);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object next;
        PopViewManager.LIZ.getClass();
        List<InterfaceC19822512aK> list = PopViewManager.LIZIZ().LJIJJLI;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    InterfaceC19822512aK interfaceC19822512aK = (InterfaceC19822512aK) next;
                    PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
                    String id = interfaceC19822512aK.getId();
                    popViewManagerDelegate.getClass();
                    if (PopViewManagerDelegate.LJIIIIZZ(id) && interfaceC19822512aK.LIZ(this.b, this.i, this.a, new C856480Xc3(this.c, this.g.getStateWrapper(), this.g))) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InterfaceC19822512aK interfaceC19822512aK2 = (InterfaceC19822512aK) next;
            if (interfaceC19822512aK2 != null) {
                C19527511Li.LIZ(new ALambdaS564S0200000_39(this, interfaceC19822512aK2, 80));
                this.g.getStateWrapper().LIZLLL();
                C19527511Li.LIZ(new ALambdaS870S0100000_39(this, 432));
                return;
            }
        }
        try {
            LIZLLL();
            LIZJ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.popviewmanager.force.CForcePopViewManagerTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
            this.g.getStateWrapper().LIZJ();
            IExceptionHandlerKt.LIZIZ("CForcePopViewManagerTask showPopView", e, true);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.bytedance.ies.popviewmanager.force.CForcePopViewManagerTask$registerObserver$1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.bytedance.ies.popviewmanager.force.CForcePopViewManagerTask$registerObserver$2] */
    public final void LIZIZ(final View view) {
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = new View.OnAttachStateChangeListener() { // from class: com.bytedance.ies.popviewmanager.force.CForcePopViewManagerTask$registerObserver$1
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                booleanRef.element = true;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener2;
                Intrinsics.checkNotNullParameter(v, "v");
                C19527511Li.LIZ(new ALambdaS870S0100000_39(this, 427));
                this.g.getStateWrapper().LIZIZ();
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                View.OnAttachStateChangeListener onAttachStateChangeListener = null;
                if (viewTreeObserver != null) {
                    ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener3 = objectRef.element;
                    if (onGlobalLayoutListener3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onGlobalLayoutListener");
                        onGlobalLayoutListener2 = null;
                    } else {
                        onGlobalLayoutListener2 = onGlobalLayoutListener3;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, onGlobalLayoutListener2);
                }
                View view2 = view;
                View.OnAttachStateChangeListener onAttachStateChangeListener2 = objectRef2.element;
                if (onAttachStateChangeListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onAttachStateListener");
                } else {
                    onAttachStateChangeListener = onAttachStateChangeListener2;
                }
                view2.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            }
        };
        objectRef.element = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.ies.popviewmanager.force.CForcePopViewManagerTask$registerObserver$2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener2;
                if (booleanRef.element) {
                    return;
                }
                final PopViewState state = this.g.getState();
                if (view.getVisibility() != 0 && state == PopViewState.ON_SHOWED) {
                    final View view2 = view;
                    final CForcePopViewManagerTask cForcePopViewManagerTask = this;
                    final Ref.ObjectRef<ViewTreeObserver.OnGlobalLayoutListener> objectRef3 = objectRef;
                    final Ref.ObjectRef<View.OnAttachStateChangeListener> objectRef4 = objectRef2;
                    TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: com.bytedance.ies.popviewmanager.force.CForcePopViewManagerTask$registerObserver$2.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener3;
                            if (view2.getVisibility() != 0 && state == PopViewState.ON_SHOWED) {
                                C19527511Li.LIZ(new ALambdaS870S0100000_39(cForcePopViewManagerTask, 428));
                                cForcePopViewManagerTask.g.getStateWrapper().LIZIZ();
                                ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
                                View.OnAttachStateChangeListener onAttachStateChangeListener = null;
                                if (viewTreeObserver != null) {
                                    ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener4 = objectRef3.element;
                                    if (onGlobalLayoutListener4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("onGlobalLayoutListener");
                                        onGlobalLayoutListener3 = null;
                                    } else {
                                        onGlobalLayoutListener3 = onGlobalLayoutListener4;
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, onGlobalLayoutListener3);
                                }
                                View view3 = view2;
                                View.OnAttachStateChangeListener onAttachStateChangeListener2 = objectRef4.element;
                                if (onAttachStateChangeListener2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("onAttachStateListener");
                                } else {
                                    onAttachStateChangeListener = onAttachStateChangeListener2;
                                }
                                view3.removeOnAttachStateChangeListener(onAttachStateChangeListener);
                            }
                        }
                    }, 160L);
                    return;
                }
                CForcePopViewManagerTask cForcePopViewManagerTask2 = this;
                if (!(cForcePopViewManagerTask2.g instanceof EmptyTask)) {
                    return;
                }
                C19527511Li.LIZ(new ALambdaS870S0100000_39(cForcePopViewManagerTask2, 429));
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                View.OnAttachStateChangeListener onAttachStateChangeListener = null;
                if (viewTreeObserver != null) {
                    ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener3 = objectRef.element;
                    if (onGlobalLayoutListener3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onGlobalLayoutListener");
                        onGlobalLayoutListener2 = null;
                    } else {
                        onGlobalLayoutListener2 = onGlobalLayoutListener3;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, onGlobalLayoutListener2);
                }
                View view3 = view;
                View.OnAttachStateChangeListener onAttachStateChangeListener2 = objectRef2.element;
                if (onAttachStateChangeListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onAttachStateListener");
                } else {
                    onAttachStateChangeListener = onAttachStateChangeListener2;
                }
                view3.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            }
        };
        this.b.LIZIZ.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: com.bytedance.ies.popviewmanager.force.CForcePopViewManagerTask$registerObserver$3
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener2;
                C19527511Li.LIZ(new ALambdaS870S0100000_39(this.a, 430));
                this.a.b.LIZIZ.getLifecycle().removeObserver(this);
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                View.OnAttachStateChangeListener onAttachStateChangeListener = null;
                if (viewTreeObserver != null) {
                    ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener3 = objectRef.element;
                    if (onGlobalLayoutListener3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onGlobalLayoutListener");
                        onGlobalLayoutListener2 = null;
                    } else {
                        onGlobalLayoutListener2 = onGlobalLayoutListener3;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, onGlobalLayoutListener2);
                }
                View view2 = view;
                View.OnAttachStateChangeListener onAttachStateChangeListener2 = objectRef2.element;
                if (onAttachStateChangeListener2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onAttachStateListener");
                } else {
                    onAttachStateChangeListener = onAttachStateChangeListener2;
                }
                view2.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            }
        });
        C19527511Li.LIZ(new ALambdaS870S0100000_39(this, 431));
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        View.OnAttachStateChangeListener onAttachStateChangeListener = null;
        if (viewTreeObserver != null) {
            T t2 = objectRef.element;
            if (t2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("onGlobalLayoutListener");
                onGlobalLayoutListener = null;
            } else {
                onGlobalLayoutListener = (ViewTreeObserver.OnGlobalLayoutListener) t2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, onGlobalLayoutListener);
        }
        T t3 = objectRef2.element;
        if (t3 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("onAttachStateListener");
        } else {
            onAttachStateChangeListener = (View.OnAttachStateChangeListener) t3;
        }
        view.addOnAttachStateChangeListener(onAttachStateChangeListener);
    }

    @Override // X.C11DC
    public final void T8(AbstractC19822712aM reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C19527511Li.LIZ(new ALambdaS870S0100000_39(this, 426));
        this.j = reason;
        JobKt__JobKt.cancel$default(this.e.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        C19821012a5 c19821012a5 = this.f;
        C19821112a6 c19821112a6 = c19821012a5.LIZ;
        if (c19821112a6 != null) {
            Lazy lazy = PopViewShowingManager.LIZ;
            String registryId = c19821112a6.LIZJ;
            Intrinsics.checkNotNullParameter(registryId, "registryId");
            PopViewShowingManager.LIZIZ().remove(registryId);
            ((ConcurrentHashMap) PopViewShowingManager.LIZIZ.getValue()).remove(registryId);
            PopViewShowingManager.LJI();
        }
        c19821012a5.LIZ = null;
    }

    @Override // X.C11DC
    public final void aG(AbstractC19822712aM dismissReason) {
        Object obj;
        Intrinsics.checkNotNullParameter(dismissReason, "dismissReason");
        this.j = dismissReason;
        C19821112a6 c19821112a6 = this.f.LIZ;
        if (c19821112a6 != null && (obj = c19821112a6.LIZ) != null) {
            C19527511Li.LIZ(new ALambdaS870S0100000_39(this, 424));
            try {
                if (obj instanceof Dialog) {
                    ((Dialog) obj).dismiss();
                    return;
                }
                if (obj instanceof DialogFragment) {
                    ((DialogFragment) obj).dismissAllowingStateLoss();
                    return;
                }
                if (obj instanceof PopupWindow) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss((PopupWindow) obj);
                    return;
                }
                if (obj instanceof View) {
                    ((View) obj).setVisibility(8);
                    return;
                }
                if (obj instanceof InterfaceC856300Xbl) {
                    ((InterfaceC856300Xbl) obj).dismissPopView();
                } else if (obj instanceof AbstractC19821912aE) {
                    ((AbstractC19821912aE) obj).dismiss();
                    ((AbstractC19821912aE) obj).getStateWrapper().LIZIZ();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.popviewmanager.force.CForcePopViewManagerTask", "dismissReal", "java/lang/Exception", ProfileManager.VERSION);
                IExceptionHandlerKt.LIZIZ("CForcePopViewManagerTask Any dismissReal", e, false);
            }
        }
    }

    public static void LIZ(C112J c112j, String str, Object obj) {
        try {
            PopViewManager.LIZ.getClass();
            List<InterfaceC856030XbK> list = PopViewManager.LIZIZ().LJIIL;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceC856030XbK) it.next()).LIZIZ(new C856020XbJ(c112j, str, obj));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.popviewmanager.force.CForcePopViewManagerTask", "notifyForceShowPopView", "java/lang/Throwable", ProfileManager.VERSION);
                        IExceptionHandlerKt.LIZIZ("notifyForceShowPopView", th, true);
                    }
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.popviewmanager.force.CForcePopViewManagerTask", "notifyForceShowPopView", "java/lang/Throwable", ProfileManager.VERSION);
            IExceptionHandlerKt.LIZIZ("notifyForceShowPopView", th2, true);
        }
    }

    public CForcePopViewManagerTask(ForceTrigger trigger, C112J context, InterfaceC19822612aL registry, AbstractC792370Uvw abstractC792370Uvw) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.a = trigger;
        this.b = context;
        this.c = registry;
        this.d = abstractC792370Uvw;
        this.e = CoroutineScopeKt.CoroutineScope(JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(new C548430LWc(CoroutineExceptionHandler.Key)));
        this.f = new C19821012a5();
        Object task = registry.getTask();
        Intrinsics.checkNotNull(task, "null cannot be cast to non-null type com.bytedance.ies.popviewmanager.BaseStateTask");
        AbstractC856610XcG abstractC856610XcG = (AbstractC856610XcG) task;
        this.g = abstractC856610XcG;
        String tag = trigger.getTag();
        this.h = tag;
        this.i = registry.getId();
        this.j = C19823012aP.LIZJ;
        abstractC856610XcG.init$popview_release();
        abstractC856610XcG.bindTaskIdToState$popview_release(registry.getId());
        abstractC856610XcG.bindTriggerIdToState$popview_release(tag);
        C856600XcF stateWrapper = abstractC856610XcG.getStateWrapper();
        stateWrapper.getClass();
        stateWrapper.LIZLLL = this;
        C856600XcF stateWrapper2 = abstractC856610XcG.getStateWrapper();
        stateWrapper2.getClass();
        stateWrapper2.LJI(PopViewState.ON_PENDING);
    }

    @Override // kotlin.jvm.functions.Function4
    public final Unit invoke(String str, PopViewState popViewState, PopViewState popViewState2, Boolean bool) {
        String str2 = str;
        PopViewState fromState = popViewState;
        PopViewState toState = popViewState2;
        bool.booleanValue();
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        C19527511Li.LIZ(new ALambdaS165S1200000_39(str2, fromState, toState, 20));
        if (str2 != null) {
            PopViewState popViewState3 = PopViewState.ON_SHOWED;
            if (toState == popViewState3) {
                MobHelper mobHelper = MobHelper.LIZ;
                String str3 = this.h;
                String str4 = this.i;
                mobHelper.getClass();
                MobHelper.LJ(str3, str4);
            }
            if (fromState == popViewState3) {
                C19821012a5 c19821012a5 = this.f;
                C19821112a6 c19821112a6 = c19821012a5.LIZ;
                if (c19821112a6 != null) {
                    Lazy lazy = PopViewShowingManager.LIZ;
                    String registryId = c19821112a6.LIZJ;
                    Intrinsics.checkNotNullParameter(registryId, "registryId");
                    PopViewShowingManager.LIZIZ().remove(registryId);
                    ((ConcurrentHashMap) PopViewShowingManager.LIZIZ.getValue()).remove(registryId);
                    PopViewShowingManager.LJI();
                }
                c19821012a5.LIZ = null;
                if (toState == PopViewState.ON_FAILED) {
                    MobHelper mobHelper2 = MobHelper.LIZ;
                    String str5 = this.h;
                    String str6 = this.i;
                    mobHelper2.getClass();
                    MobHelper.LIZLLL(str5, str6, "cancel");
                    C19527511Li.LIZ(new ALambdaS105S1000000_7(str2, 90));
                } else if (toState == PopViewState.ON_DISMISSED) {
                    MobHelper mobHelper3 = MobHelper.LIZ;
                    String str7 = this.h;
                    String str8 = this.i;
                    mobHelper3.getClass();
                    MobHelper.LIZLLL(str7, str8, "end");
                }
            }
            if (toState == PopViewState.ON_DISMISSED || toState == PopViewState.ON_FAILED || toState == PopViewState.ON_IGNORED) {
                C19527511Li.LIZ(new ALambdaS870S0100000_39(this, 425));
                PopViewManager popViewManager = PopViewManager.LIZ;
                ForceTrigger trigger = this.a;
                AbstractC19822712aM stopReason = this.j;
                popViewManager.getClass();
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                Intrinsics.checkNotNullParameter(stopReason, "stopReason");
                PopViewManagerDelegate.LIZ.getClass();
                PopViewManagerDelegate.LJIJJ(trigger, true, stopReason);
                C19821012a5 c19821012a52 = this.f;
                C19821112a6 c19821112a62 = c19821012a52.LIZ;
                if (c19821112a62 != null) {
                    Lazy lazy2 = PopViewShowingManager.LIZ;
                    String registryId2 = c19821112a62.LIZJ;
                    Intrinsics.checkNotNullParameter(registryId2, "registryId");
                    PopViewShowingManager.LIZIZ().remove(registryId2);
                    ((ConcurrentHashMap) PopViewShowingManager.LIZIZ.getValue()).remove(registryId2);
                    PopViewShowingManager.LJI();
                }
                c19821012a52.LIZ = null;
            }
        }
        return Unit.INSTANCE;
    }
}
