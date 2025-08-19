package com.bytedance.ies.popviewmanager;

import X.AbstractC19821912aE;
import X.AbstractC19822712aM;
import X.AbstractC19823412aT;
import X.AbstractC792390Uvy;
import X.AbstractC856610XcG;
import X.C0UNU;
import X.C112J;
import X.C11DC;
import X.C11DT;
import X.C11EK;
import X.C19527511Li;
import X.C19820912a4;
import X.C19821212a7;
import X.C19822212aH;
import X.C19823012aP;
import X.C19823312aS;
import X.C502490JgS;
import X.C548450LWe;
import X.C548940LYb;
import X.C548990LYg;
import X.C792380Uvx;
import X.C856010XbI;
import X.C856290Xbk;
import X.C856600XcF;
import X.InterfaceC19820312Zy;
import X.InterfaceC19821612aB;
import X.InterfaceC856030XbK;
import X.InterfaceC856300Xbl;
import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.MobHelper;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.ies.popviewmanager.debug.PopViewRegistryInfo;
import com.bytedance.ies.popviewmanager.helper.EmptyTask;
import com.bytedance.ies.popviewmanager.monitor.TaskRunningMsgManager;
import com.bytedance.ies.popviewmanager.persistence.PopViewMobRepoHelper;
import com.bytedance.ies.popviewmanager.triggerbarrier.PopViewShowingManager;
import com.bytedance.ies.popviewmanager.triggerbarrier.TriggerShowingPopViewMapWrapper;
import com.bytedance.ies.popviewmanager.triggerbarrier.WaitShow;
import com.bytedance.ies.popviewmanager.triggerbarrier.WaitShowAndBlock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS102S1000000_1;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS131S1000000_38;
import kotlin.jvm.internal.ALambdaS132S1000000_39;
import kotlin.jvm.internal.ALambdaS165S1200000_39;
import kotlin.jvm.internal.ALambdaS183S0101000_39;
import kotlin.jvm.internal.ALambdaS215S1100000_39;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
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
public final class CPopViewManagerTask implements C11DC, Function4<String, PopViewState, PopViewState, Boolean, Unit> {
    public static final Method v;
    public CallbackRunnable _d_p;
    public final C112J a;
    public final Trigger b;
    public final SortedMap<Integer, List<C19820912a4>> c;
    public final long d;
    public final int e;
    public final boolean f;
    public final AtomicInteger g;
    public final Queue<List<C19820912a4>> h;
    public final CoroutineScope i;
    public final CopyOnWriteArraySet<String> j;
    public final ConcurrentHashMap<String, C19820912a4> k;
    public final AtomicInteger l;

    /* renamed from: m, reason: collision with root package name */
    public AbstractC19822712aM f7597m;
    public final TriggerShowingPopViewMapWrapper n;
    public final ConcurrentHashMap<String, Object> o;
    public final ConcurrentHashMap<String, C19820912a4> p;
    public final AtomicInteger q;
    public final TaskRunningMsgManager r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7598t;
    public final Lazy u;

    @Override // X.C11DC
    public final void PM() {
    }

    @Override // X.C11DC
    public final Trigger getTrigger() {
        return this.b;
    }

    @Override // X.C11DC
    public final long Tm() {
        return this.r.LIZJ;
    }

    @Override // X.C11DC
    public final List<String> JC() {
        ArrayList arrayList = new ArrayList();
        Set<String> setKeySet = this.n.LIZ().keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        arrayList.addAll(setKeySet);
        return arrayList;
    }

    @Override // X.C11DC
    public final boolean isRunning() {
        if (this.h == null || (!r0.isEmpty()) || CoroutineScopeKt.isActive(this.i)) {
            return true;
        }
        return false;
    }

    static {
        Method method;
        new Object() { // from class: X.12aR
        };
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
        v = method;
    }

    public final void LJIIL() {
        String str;
        C19820912a4 c19820912a4;
        Queue<List<C19820912a4>> queue = this.h;
        if (queue == null) {
            return;
        }
        List<C19820912a4> listPeek = queue.peek();
        if (listPeek == null || (c19820912a4 = (C19820912a4) CollectionsKt___CollectionsKt.firstOrNull((List) listPeek)) == null || (str = c19820912a4.LIZIZ) == null) {
            str = "";
        }
        TaskRunningMsgManager taskRunningMsgManager = this.r;
        taskRunningMsgManager.getClass();
        C548990LYg c548990LYg = taskRunningMsgManager.LIZIZ().get(str);
        if (c548990LYg != null) {
            c548990LYg.LIZLLL += System.currentTimeMillis() - c548990LYg.LIZIZ;
        }
    }

    @Override // X.C11DC
    public final List<Pair<C11DT, WeakReference<C112J>>> Xv() {
        ArrayList arrayList = new ArrayList();
        WeakReference weakReference = new WeakReference(this.a);
        Collection<C19820912a4> collectionValues = this.n.LIZ().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(new Pair(((C19820912a4) it.next()).LJI, weakReference));
        }
        return arrayList;
    }

    @Override // X.C11DC
    public final List<C11DT> Zo() {
        ArrayList arrayList = new ArrayList();
        Collection<C19820912a4> collectionValues = this.n.LIZ().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(((C19820912a4) it.next()).LJI);
        }
        return arrayList;
    }

    @Override // X.C11DC
    public final C548940LYb fJ() {
        Enumeration<String> enumerationKeys = this.p.keys();
        Intrinsics.checkNotNullExpressionValue(enumerationKeys, "keys(...)");
        ArrayList list = Collections.list(enumerationKeys);
        Intrinsics.checkNotNullExpressionValue(list, "list(...)");
        return new C548940LYb(this.r.LIZIZ.get(), list, this.r.LIZIZ());
    }

    public final void LJIIIIZZ() {
        if (this.g.decrementAndGet() > 0) {
            return;
        }
        LJIILIIL();
        if (this.l.get() <= 0 && this.n.LIZ().isEmpty()) {
            C19527511Li.LIZ(new ALambdaS870S0100000_39(this, 389));
            PopViewManager popViewManager = PopViewManager.LIZ;
            Trigger trigger = this.b;
            AbstractC19822712aM stopReason = this.f7597m;
            popViewManager.getClass();
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            Intrinsics.checkNotNullParameter(stopReason, "stopReason");
            PopViewManagerDelegate.LIZ.getClass();
            PopViewManagerDelegate.LJIJJ(trigger, true, stopReason);
            LJIIJ();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.r.LIZJ = System.currentTimeMillis() - this.d;
        if (this.c.isEmpty()) {
            C19527511Li.LIZ(new ALambdaS870S0100000_39(this, 389));
            PopViewManager popViewManager = PopViewManager.LIZ;
            Trigger trigger = this.b;
            AbstractC19822712aM stopReason = this.f7597m;
            popViewManager.getClass();
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            Intrinsics.checkNotNullParameter(stopReason, "stopReason");
            PopViewManagerDelegate.LIZ.getClass();
            PopViewManagerDelegate.LJIJJ(trigger, true, stopReason);
            LJIIJ();
            return;
        }
        LJIILIIL();
    }

    public final void LJIIJ() {
        if (this.h != null) {
            Collection<List<C19820912a4>> collectionValues = this.c.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                for (C19820912a4 c19820912a4 : (List) it.next()) {
                    c19820912a4.LJI.getStateWrapper().LIZLLL = null;
                    c19820912a4.LJI.release$popview_release();
                    c19820912a4.LJI = EmptyTask.b;
                }
            }
        }
        this.o.clear();
        this.l.set(0);
        TriggerShowingPopViewMapWrapper triggerShowingPopViewMapWrapper = this.n;
        Set<String> setKeySet = triggerShowingPopViewMapWrapper.LIZ().keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        triggerShowingPopViewMapWrapper.LIZ().clear();
        Lazy lazy = PopViewShowingManager.LIZ;
        if (!setKeySet.isEmpty()) {
            for (Object obj : setKeySet) {
                PopViewShowingManager.LIZIZ().remove(obj);
                ((ConcurrentHashMap) PopViewShowingManager.LIZIZ.getValue()).remove(obj);
            }
            PopViewShowingManager.LJI();
        }
        this.q.set(0);
        Object listener = this.u.getValue();
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((Set) PopViewShowingManager.LIZLLL.getValue()).remove(listener);
        Object listener2 = this.f7598t.getValue();
        Intrinsics.checkNotNullParameter(listener2, "listener");
        ((Set) PopViewShowingManager.LIZJ.getValue()).remove(listener2);
    }

    public final void LJIILIIL() {
        C19820912a4 c19820912a4;
        String str;
        C19820912a4 c19820912a42;
        String str2;
        if (this.h == null) {
            return;
        }
        if (this.q.get() != 0) {
            C19527511Li.LIZ(new ALambdaS870S0100000_39(this, 413));
            return;
        }
        final String str3 = "";
        Queue<List<C19820912a4>> queue = null;
        if (PopViewShowingManager.LIZLLL() && this.q.compareAndSet(0, 2)) {
            Queue<List<C19820912a4>> queue2 = this.h;
            if (queue2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPendingRegistryGroup");
            } else {
                queue = queue2;
            }
            List<C19820912a4> listPeek = queue.peek();
            if (listPeek != null && (c19820912a42 = (C19820912a4) CollectionsKt___CollectionsKt.firstOrNull((List) listPeek)) != null && (str2 = c19820912a42.LIZIZ) != null) {
                str3 = str2;
            }
            C19527511Li.LIZ(new Function0<String>() { // from class: com.bytedance.ies.popviewmanager.CPopViewManagerTask$tryToRunNextRegistryGroup$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PopViewManagerTask queue paused by block popview. state ");
                    sb.append(this.this$0.q.get());
                    sb.append(" id ");
                    sb.append(str3);
                    return StringBuilderCache.release(sb);
                }
            });
            CPopViewManagerTask$blockedAwakeListener$2$1 listener = (CPopViewManagerTask$blockedAwakeListener$2$1) this.u.getValue();
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((Set) PopViewShowingManager.LIZLLL.getValue()).add(listener);
            if (!PopViewShowingManager.LIZLLL()) {
                listener.LIZ();
            }
            this.r.LIZ(str3);
            return;
        }
        if (PopViewShowingManager.LJ()) {
            Queue<List<C19820912a4>> queue3 = this.h;
            if (queue3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPendingRegistryGroup");
                queue3 = null;
            }
            List<C19820912a4> listPeek2 = queue3.peek();
            if (listPeek2 != null && (!(listPeek2 instanceof Collection) || !listPeek2.isEmpty())) {
                Iterator<T> it = listPeek2.iterator();
                while (it.hasNext()) {
                    C11EK barrierCondition = ((C19820912a4) it.next()).LIZ.getBarrierCondition();
                    Intrinsics.checkNotNullParameter(barrierCondition, "<this>");
                    if ((barrierCondition instanceof WaitShow) || (barrierCondition instanceof WaitShowAndBlock)) {
                        if (this.q.compareAndSet(0, 1)) {
                            Queue<List<C19820912a4>> queue4 = this.h;
                            if (queue4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mPendingRegistryGroup");
                            } else {
                                queue = queue4;
                            }
                            List<C19820912a4> listPeek3 = queue.peek();
                            if (listPeek3 != null && (c19820912a4 = (C19820912a4) CollectionsKt___CollectionsKt.firstOrNull((List) listPeek3)) != null && (str = c19820912a4.LIZIZ) != null) {
                                str3 = str;
                            }
                            C19527511Li.LIZ(new ALambdaS215S1100000_39(this, str3, 30));
                            Lazy lazy = PopViewShowingManager.LIZ;
                            CPopViewManagerTask$waitingAwakeListener$2$1 listener2 = (CPopViewManagerTask$waitingAwakeListener$2$1) this.f7598t.getValue();
                            Intrinsics.checkNotNullParameter(listener2, "listener");
                            ((Set) PopViewShowingManager.LIZJ.getValue()).add(listener2);
                            if (!PopViewShowingManager.LJ()) {
                                listener2.LIZ();
                            }
                            this.r.LIZ(str3);
                            return;
                        }
                    }
                }
            }
        }
        BuildersKt__Builders_commonKt.launch$default(this.i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new CPopViewManagerTask$tryToRunNextRegistryGroup$4(this, null), 2, null);
    }

    @Override // X.C11DC
    public final void Hh(String registryId) {
        Intrinsics.checkNotNullParameter(registryId, "registryId");
        Object obj = this.o.get(registryId);
        if (obj != null) {
            C19527511Li.LIZ(new ALambdaS102S1000000_1(registryId, 5));
            LJ(obj);
        }
    }

    @Override // X.C11DC
    public final void T8(AbstractC19822712aM reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C19527511Li.LIZ(new ALambdaS870S0100000_39(this, 395));
        this.f7597m = reason;
        JobKt__JobKt.cancel$default(this.i.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        LJIIJ();
    }

    public static boolean LIZJ(AbstractC856610XcG abstractC856610XcG) {
        Object objCreateFailure;
        try {
            Intrinsics.checkNotNull(abstractC856610XcG, "null cannot be cast to non-null type com.bytedance.ies.popviewmanager.ICanShowWithOtherTriggerTask");
            objCreateFailure = Boolean.valueOf(abstractC856610XcG.canShowWithOtherTriggerPop());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.popviewmanager.CPopViewManagerTask", "canShowWithOtherTriggerSafely", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    @Override // X.C11DC
    public final void aG(AbstractC19822712aM reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.f7597m = reason;
        for (Map.Entry<String, Object> entry : this.o.entrySet()) {
            C19527511Li.LIZ(new ALambdaS832S0100000_1(entry, 68));
            LJ(entry.getValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZLLL(Function1<? super C19820912a4, Boolean> function1) {
        Collection<C19820912a4> collectionValues = this.n.LIZ().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            for (Object obj : collectionValues) {
                Intrinsics.checkNotNull(obj);
                if (!function1.invoke(obj).booleanValue()) {
                    return false;
                }
            }
        }
        Collection<C19820912a4> collectionValues2 = this.p.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        if (!collectionValues2.isEmpty()) {
            for (Object obj2 : collectionValues2) {
                Intrinsics.checkNotNull(obj2);
                if (!function1.invoke(obj2).booleanValue()) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public final void LJ(Object obj) {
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
            CatcherTrace.reportThrowable(e, "c.b.ie.popviewmanager.CPopViewManagerTask", "dismissReal", "java/lang/Exception", ProfileManager.VERSION);
            IExceptionHandlerKt.LIZIZ("Any dismissReal.", e, false);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, com.bytedance.ies.popviewmanager.CPopViewManagerTask$registerObserver$1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.bytedance.ies.popviewmanager.CPopViewManagerTask$registerObserver$2] */
    public final void LJIIIZ(final C19820912a4 c19820912a4, final View view) {
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = new View.OnAttachStateChangeListener() { // from class: com.bytedance.ies.popviewmanager.CPopViewManagerTask$registerObserver$1
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v2) {
                Intrinsics.checkNotNullParameter(v2, "v");
                booleanRef.element = true;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v2) {
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener2;
                Intrinsics.checkNotNullParameter(v2, "v");
                C19527511Li.LIZ(new ALambdaS870S0100000_39(c19820912a4, 403));
                c19820912a4.LJI.getStateWrapper().LIZIZ();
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
        objectRef.element = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.ies.popviewmanager.CPopViewManagerTask$registerObserver$2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener2;
                if (booleanRef.element) {
                    return;
                }
                final PopViewState state = c19820912a4.LJI.getState();
                if (view.getVisibility() != 0 && state == PopViewState.ON_SHOWED) {
                    final View view2 = view;
                    final C19820912a4 c19820912a42 = c19820912a4;
                    final Ref.ObjectRef<ViewTreeObserver.OnGlobalLayoutListener> objectRef3 = objectRef;
                    final Ref.ObjectRef<View.OnAttachStateChangeListener> objectRef4 = objectRef2;
                    TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: com.bytedance.ies.popviewmanager.CPopViewManagerTask$registerObserver$2.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener3;
                            if (view2.getVisibility() != 0 && state == PopViewState.ON_SHOWED) {
                                C19527511Li.LIZ(new ALambdaS870S0100000_39(c19820912a42, 404));
                                c19820912a42.LJI.getStateWrapper().LIZIZ();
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
                C19820912a4 c19820912a43 = c19820912a4;
                if (!(c19820912a43.LJI instanceof EmptyTask)) {
                    return;
                }
                C19527511Li.LIZ(new ALambdaS870S0100000_39(c19820912a43, 405));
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
        this.a.LIZIZ.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: com.bytedance.ies.popviewmanager.CPopViewManagerTask$registerObserver$3
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener2;
                C19527511Li.LIZ(new ALambdaS870S0100000_39(c19820912a4, 406));
                this.a.a.LIZIZ.getLifecycle().removeObserver(this);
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
        C19527511Li.LIZ(new ALambdaS870S0100000_39(c19820912a4, 407));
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

    public final boolean LIZIZ(final C19820912a4 c19820912a4, C112J c112j) {
        final String str;
        InterfaceC19820312Zy interfaceC19820312Zy;
        AtomicBoolean atomicBooleanIsOnShowedOverCheckTime;
        AbstractC856610XcG abstractC856610XcG;
        C856600XcF stateWrapper;
        LifecycleOwner lifecycleOwner;
        if (!this.f) {
            AbstractC856610XcG abstractC856610XcG2 = c19820912a4.LJI;
            Intrinsics.checkNotNull(abstractC856610XcG2, "null cannot be cast to non-null type com.bytedance.ies.popviewmanager.ICanShowWithOtherTriggerTask");
            if (!abstractC856610XcG2.canShowWithOtherTriggerPop()) {
                C19527511Li.LIZ(new ALambdaS870S0100000_39(c19820912a4, 385));
                List<Pair<C11DT, WeakReference<C112J>>> listLJ = PopViewManager.LJ(c19820912a4.LIZLLL);
                String name = null;
                if (!(listLJ instanceof Collection) || !listLJ.isEmpty()) {
                    Iterator<T> it = listLJ.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        C112J c112j2 = (C112J) ((Reference) pair.getSecond()).get();
                        if (c112j2 == null || (lifecycleOwner = c112j2.LIZIZ) == null || lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                            if (!((C11DT) pair.getFirst()).canShowWithOtherTriggerPop()) {
                                Object first = pair.getFirst();
                                C19527511Li.LIZ(new ALambdaS870S0100000_39(c19820912a4, 386));
                                c19820912a4.LJI.getStateWrapper().LIZLLL();
                                MobHelper mobHelper = MobHelper.LIZ;
                                final CopyOnWriteArraySet<String> mobHistory = this.j;
                                mobHelper.getClass();
                                Intrinsics.checkNotNullParameter(mobHistory, "mobHistory");
                                PopViewManager.LIZ.getClass();
                                Handler handler = PopViewManager.LIZIZ().LJI;
                                if (handler != null) {
                                    handler.post(new Runnable() { // from class: X.12a1
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            if (!mobHistory.contains(c19820912a4.LIZIZ)) {
                                                MobHelper mobHelper2 = MobHelper.LIZ;
                                                C19820912a4 c19820912a42 = c19820912a4;
                                                mobHelper2.getClass();
                                                MobHelper.LJII(c19820912a42, 5);
                                                mobHistory.add(c19820912a4.LIZIZ);
                                            }
                                        }
                                    });
                                } else if (!mobHistory.contains(c19820912a4.LIZIZ)) {
                                    MobHelper.LJII(c19820912a4, 5);
                                    mobHistory.add(c19820912a4.LIZIZ);
                                }
                                final String taskId = c19820912a4.LIZIZ;
                                if (!(first instanceof AbstractC856610XcG) || (abstractC856610XcG = (AbstractC856610XcG) first) == null || (stateWrapper = abstractC856610XcG.getStateWrapper()) == null || (str = stateWrapper.LIZIZ) == null) {
                                    str = "error_id";
                                }
                                Intrinsics.checkNotNullParameter(taskId, "taskId");
                                Handler handler2 = PopViewManager.LIZIZ().LJI;
                                if (handler2 != null) {
                                    handler2.post(new Runnable() { // from class: X.0Uvd
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            PopViewManager.LIZ.getClass();
                                            Function2<String, HashMap<String, String>, Unit> function2 = PopViewManager.LIZIZ().LJIILIIL;
                                            if (function2 != null) {
                                                HashMap<String, String> map = new HashMap<>();
                                                map.put("task_id", taskId);
                                                map.put("other_task_id", str);
                                                function2.invoke("popview_view_fail_by_other_trigger", map);
                                            }
                                        }
                                    });
                                } else {
                                    Function2<String, HashMap<String, String>, Unit> function2 = PopViewManager.LIZIZ().LJIILIIL;
                                    if (function2 != null) {
                                        HashMap<String, String> map = new HashMap<>();
                                        map.put("task_id", taskId);
                                        map.put("other_task_id", str);
                                        function2.invoke("popview_view_fail_by_other_trigger", map);
                                    }
                                }
                                int i = PopViewManager.LIZIZ().LJJII;
                                if (C19822212aH.LIZ() && i > 0 && (first instanceof InterfaceC19820312Zy) && (interfaceC19820312Zy = (InterfaceC19820312Zy) first) != null && (atomicBooleanIsOnShowedOverCheckTime = interfaceC19820312Zy.isOnShowedOverCheckTime()) != null && atomicBooleanIsOnShowedOverCheckTime.get()) {
                                    PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
                                    Trigger trigger = c19820912a4.LIZLLL;
                                    popViewManagerDelegate.getClass();
                                    Intrinsics.checkNotNullParameter(trigger, "trigger");
                                    CopyOnWriteArraySet<Trigger> copyOnWriteArraySet = PopViewManagerDelegate.LJIIJ;
                                    if (!copyOnWriteArraySet.contains(trigger)) {
                                        String id = c19820912a4.LIZIZ;
                                        InterfaceC19821612aB registry = c19820912a4.LIZ;
                                        Context context = c112j.LIZ;
                                        if (first != null) {
                                            name = first.getClass().getName();
                                        }
                                        Intrinsics.checkNotNullParameter(id, "id");
                                        Intrinsics.checkNotNullParameter(registry, "registry");
                                        Intrinsics.checkNotNullParameter(context, "context");
                                        PopViewRegistryInfo registryInfo = C19821212a7.LIZ(registry);
                                        Intrinsics.checkNotNullParameter(registryInfo, "registryInfo");
                                        StringBuilder sb = StringBuilderCache.get();
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("因为其他弹窗长时间处于展示状态(超过 ");
                                        sb2.append(i);
                                        sb2.append(" 秒), 导致 ");
                                        sb2.append(id);
                                        sb2.append(" 展示失败.");
                                        sb.append(StringBuilderCache.release(sb2));
                                        String owner = registryInfo.getOwner();
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("如果当前页面实际上没有弹窗正在展示,请截图后联系弹窗 owner (");
                                        sb3.append(owner);
                                        sb3.append(") 或 PopView onCall.\n");
                                        sb.append(StringBuilderCache.release(sb3));
                                        sb.append("处于展示状态的弹窗任务类: ");
                                        sb.append(name);
                                        sb.append(" .\n展示失败弹窗的详细信息:\n");
                                        sb.append(registryInfo);
                                        PopViewManagerDelegate.LJIILLIIL(context, StringBuilderCache.release(sb), id, false);
                                        Trigger trigger2 = c19820912a4.LIZLLL;
                                        Intrinsics.checkNotNullParameter(trigger2, "trigger");
                                        copyOnWriteArraySet.add(trigger2);
                                        C19527511Li.LIZ(new ALambdaS183S0101000_39(c19820912a4, i, 10));
                                        return false;
                                    }
                                    return false;
                                }
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x015e  */
    /* JADX WARN: Type inference failed for: r9v5, types: [X.0UmZ, java.lang.Runnable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(X.C19820912a4 r25, X.C112J r26) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.popviewmanager.CPopViewManagerTask.LJIIJJI(X.12a4, X.112J):void");
    }

    public static void LJII(C112J c112j, InterfaceC19821612aB interfaceC19821612aB, Object obj) {
        try {
            PopViewManager.LIZ.getClass();
            List<InterfaceC856030XbK> list = PopViewManager.LIZIZ().LJIIL;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceC856030XbK) it.next()).LIZ(new C856010XbI(c112j, interfaceC19821612aB, obj));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.popviewmanager.CPopViewManagerTask", "notifyShowPopView", "java/lang/Throwable", ProfileManager.VERSION);
                        IExceptionHandlerKt.LIZIZ("onShowPopView", th, true);
                    }
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.popviewmanager.CPopViewManagerTask", "notifyShowPopView", "java/lang/Throwable", ProfileManager.VERSION);
            IExceptionHandlerKt.LIZIZ("notifyShowPopView", th2, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(X.C19820912a4 r8, X.C112J r9, kotlin.coroutines.Continuation<? super java.lang.Boolean> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.bytedance.ies.popviewmanager.CPopViewManagerTask$getAsyncResult$1
            if (r0 == 0) goto L9b
            r4 = r10
            com.bytedance.ies.popviewmanager.CPopViewManagerTask$getAsyncResult$1 r4 = (com.bytedance.ies.popviewmanager.CPopViewManagerTask$getAsyncResult$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L9b
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L72
            if (r0 != r2) goto La2
            java.lang.Object r9 = r4.L$2
            X.112J r9 = (X.C112J) r9
            java.lang.Object r8 = r4.L$1
            X.12a4 r8 = (X.C19820912a4) r8
            java.lang.Object r2 = r4.L$0
            com.bytedance.ies.popviewmanager.CPopViewManagerTask r2 = (com.bytedance.ies.popviewmanager.CPopViewManagerTask) r2
            kotlin.ResultKt.throwOnFailure(r1)
        L2e:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 != 0) goto L6d
            kotlin.jvm.internal.ALambdaS870S0100000_39 r1 = new kotlin.jvm.internal.ALambdaS870S0100000_39
            r0 = 394(0x18a, float:5.52E-43)
            r1.<init>(r8, r0)
            X.C19527511Li.LIZ(r1)
            com.bytedance.ies.popviewmanager.MobHelper r1 = com.bytedance.ies.popviewmanager.MobHelper.LIZ
            java.util.concurrent.CopyOnWriteArraySet<java.lang.String> r0 = r2.j
            r1.getClass()
            com.bytedance.ies.popviewmanager.MobHelper.LJIIIIZZ(r0, r8)
            boolean r0 = r2.f
            if (r0 == 0) goto L60
            android.content.Context r1 = r9.LIZ
            java.lang.String r0 = "该弹窗因 runAsyncTask() 超时未能成功展示。"
            X.C19527511Li.LIZIZ(r1, r0)
        L51:
            X.0XcG r0 = r8.LJI
            X.0XcF r0 = r0.getStateWrapper()
            r0.LIZJ()
            r0 = 0
        L5b:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L60:
            com.bytedance.ies.popviewmanager.PopViewManager r0 = com.bytedance.ies.popviewmanager.PopViewManager.LIZ
            r0.getClass()
            com.bytedance.ies.popviewmanager.PopViewManagerConfig r0 = com.bytedance.ies.popviewmanager.PopViewManager.LIZIZ()
            r0.getClass()
            goto L51
        L6d:
            boolean r0 = r1.booleanValue()
            goto L5b
        L72:
            kotlin.ResultKt.throwOnFailure(r1)
            X.0XcG r6 = r8.LJI
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.ies.popviewmanager.IAsyncTask"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r0)
            X.0LYw r6 = (X.InterfaceC549150LYw) r6
            long r0 = r6.getTimeout()
            com.bytedance.ies.popviewmanager.CPopViewManagerTask$getAsyncResult$result$1 r5 = new com.bytedance.ies.popviewmanager.CPopViewManagerTask$getAsyncResult$result$1
            r10 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            r4.L$0 = r7
            r4.L$1 = r8
            r4.L$2 = r9
            r4.L$3 = r6
            r4.label = r2
            java.lang.Object r1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r0, r5, r4)
            if (r1 != r3) goto L99
            return r3
        L99:
            r2 = r7
            goto L2e
        L9b:
            com.bytedance.ies.popviewmanager.CPopViewManagerTask$getAsyncResult$1 r4 = new com.bytedance.ies.popviewmanager.CPopViewManagerTask$getAsyncResult$1
            r4.<init>(r7, r10)
            goto L12
        La2:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.popviewmanager.CPopViewManagerTask.LJFF(X.12a4, X.112J, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LJI(String str, boolean z, ShowMobType type) {
        C502490JgS c502490JgSRemove;
        C19820912a4 c19820912a4 = this.k.get(str);
        if (c19820912a4 == null) {
            C19527511Li.LIZ(new ALambdaS105S1000000_7(str, 87));
            return;
        }
        long jLongValue = -1;
        if (z) {
            MobHelper.LIZ.getClass();
            Intrinsics.checkNotNullParameter(type, "type");
            String str2 = c19820912a4.LIZIZ;
            if (str2.length() != 0) {
                Boolean boolRemove = MobHelper.LJI.remove(str2);
                if (boolRemove != null && boolRemove.booleanValue()) {
                    PopViewManager.LIZ.getClass();
                    Function2<String, HashMap<String, String>, Unit> function2 = PopViewManager.LIZIZ().LJIILIIL;
                    if (function2 != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Long lRemove = MobHelper.LIZIZ.remove(str2);
                        if (lRemove != null) {
                            jLongValue = jCurrentTimeMillis - lRemove.longValue();
                        }
                        HashMap<String, String> map = new HashMap<>();
                        MobHelper.LIZIZ(c19820912a4, map, true, type);
                        map.put("duration", String.valueOf(jLongValue));
                        if (MobHelper.LJ && (c502490JgSRemove = MobHelper.LJII.remove(str2)) != null) {
                            QmiHandler.removeCallbacks2((Handler) MobHelper.LJFF.getValue(), c502490JgSRemove.LIZ);
                            Function2<String, HashMap<String, String>, Unit> function22 = PopViewManager.LIZIZ().LJIILIIL;
                            if (function22 != null) {
                                int i = C0UNU.LIZ[type.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        function22.invoke("popview_show", map);
                                    } else {
                                        map.put("type", ShowMobType.FAST_FAIL.getValue());
                                        function22.invoke("popview_show", map);
                                    }
                                } else {
                                    function22.invoke("popview_show", c502490JgSRemove.LIZIZ);
                                    function22.invoke("popview_show", map);
                                }
                            }
                        } else {
                            function2.invoke("popview_show", map);
                        }
                        PopViewMobRepoHelper.LIZ.getClass();
                        AbstractC792390Uvy abstractC792390Uvy = PopViewMobRepoHelper.LJ;
                        if (abstractC792390Uvy != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("show_");
                            sb.append(str2);
                            String key = StringBuilderCache.release(sb);
                            Intrinsics.checkNotNullParameter(key, "key");
                            ((C792380Uvx) abstractC792390Uvy).LIZ.erase(key);
                            return;
                        }
                        return;
                    }
                    return;
                }
                C19527511Li.LIZ(new ALambdaS131S1000000_38(str2, 0));
                return;
            }
            return;
        }
        MobHelper.LIZ.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        String str3 = c19820912a4.LIZIZ;
        if (str3.length() == 0) {
            return;
        }
        Boolean boolRemove2 = MobHelper.LJI.remove(str3);
        if (boolRemove2 != null && boolRemove2.booleanValue()) {
            PopViewManager.LIZ.getClass();
            Function2<String, HashMap<String, String>, Unit> function23 = PopViewManager.LIZIZ().LJIILIIL;
            if (function23 == null) {
                return;
            }
            Long lRemove2 = MobHelper.LIZIZ.remove(str3);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (lRemove2 != null) {
                jLongValue = jCurrentTimeMillis2 - lRemove2.longValue();
            }
            HashMap<String, String> map2 = new HashMap<>();
            MobHelper.LIZIZ(c19820912a4, map2, false, type);
            map2.put("duration", String.valueOf(jLongValue));
            function23.invoke("popview_show", map2);
            PopViewMobRepoHelper.LIZ.getClass();
            AbstractC792390Uvy abstractC792390Uvy2 = PopViewMobRepoHelper.LJ;
            if (abstractC792390Uvy2 == null) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("show_");
            sb2.append(str3);
            String key2 = StringBuilderCache.release(sb2);
            Intrinsics.checkNotNullParameter(key2, "key");
            ((C792380Uvx) abstractC792390Uvy2).LIZ.erase(key2);
            return;
        }
        C19527511Li.LIZ(new ALambdaS131S1000000_38(str3, 1));
    }

    @Override // kotlin.jvm.functions.Function4
    public final Unit invoke(String str, PopViewState popViewState, PopViewState popViewState2, Boolean bool) {
        C19820912a4 c19820912a4;
        String str2 = str;
        PopViewState fromState = popViewState;
        PopViewState toState = popViewState2;
        boolean zBooleanValue = bool.booleanValue();
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        C19527511Li.LIZ(new ALambdaS165S1200000_39(str2, fromState, toState, 19));
        if (str2 != null) {
            if (fromState == PopViewState.ON_PENDING) {
                this.l.decrementAndGet();
            }
            PopViewState popViewState3 = PopViewState.ON_SHOWED;
            if (fromState == popViewState3) {
                TriggerShowingPopViewMapWrapper triggerShowingPopViewMapWrapper = this.n;
                triggerShowingPopViewMapWrapper.getClass();
                triggerShowingPopViewMapWrapper.LIZ().remove(str2);
                Lazy lazy = PopViewShowingManager.LIZ;
                PopViewShowingManager.LIZIZ().remove(str2);
                ((ConcurrentHashMap) PopViewShowingManager.LIZIZ.getValue()).remove(str2);
                PopViewShowingManager.LJI();
                PopViewShowingManager.LJII = System.currentTimeMillis();
            }
            PopViewState popViewState4 = PopViewState.ON_DISMISSED;
            if (fromState == popViewState4) {
                this.p.remove(str2);
            }
            if (toState == popViewState3 && (c19820912a4 = this.k.get(str2)) != null) {
                TriggerShowingPopViewMapWrapper triggerShowingPopViewMapWrapper2 = this.n;
                boolean zLIZJ = LIZJ(c19820912a4.LJI);
                C112J popViewContext = this.a;
                triggerShowingPopViewMapWrapper2.getClass();
                Intrinsics.checkNotNullParameter(popViewContext, "popViewContext");
                triggerShowingPopViewMapWrapper2.LIZ().put(str2, c19820912a4);
                Lazy lazy2 = PopViewShowingManager.LIZ;
                PopViewShowingManager.LJFF(str2, new C856290Xbk(System.currentTimeMillis(), str2, c19820912a4.LIZ.getBarrierCondition(), zLIZJ, new WeakReference(popViewContext)));
            }
            if (toState == popViewState4) {
                C19820912a4 c19820912a42 = this.k.get(str2);
                if (c19820912a42 != null) {
                    this.p.put(str2, c19820912a42);
                }
                this.o.remove(str2);
                LJIIIIZZ();
            }
        }
        if (fromState == PopViewState.ON_SHOWED) {
            if (toState == PopViewState.ON_FAILED) {
                if (str2 != null) {
                    this.o.remove(str2);
                }
                LJIIIIZZ();
                LJI(str2, zBooleanValue, ShowMobType.FAIL);
                C19527511Li.LIZ(new ALambdaS132S1000000_39(str2, 11));
                if (this.f) {
                    C19527511Li.LIZIZ(this.a.LIZ, "该弹窗因 showPopView() 返回 null 未能成功展示。");
                }
            } else if (toState == PopViewState.ON_DISMISSED) {
                LJI(str2, zBooleanValue, ShowMobType.END);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, X.0XcE] */
    public final void LIZ(final C19820912a4 c19820912a4, long j, boolean z, Function0<Unit> function0, final Function0<Unit> function02) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this.i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new CPopViewManagerTask$addDelayJobForCustomTask$delayJob$1(j, objectRef, function0, z, c19820912a4, null), 2, null);
        jobLaunch$default.invokeOnCompletion(AFLambdaS397S0000000_39.get$arr$(183));
        objectRef.element = new Function4<String, PopViewState, PopViewState, Boolean, Unit>() { // from class: X.0XcE
            @Override // kotlin.jvm.functions.Function4
            public final Unit invoke(String str, PopViewState fromState, PopViewState toState, Boolean bool) {
                bool.booleanValue();
                Intrinsics.checkNotNullParameter(fromState, "fromState");
                Intrinsics.checkNotNullParameter(toState, "toState");
                if (fromState == PopViewState.ON_SHOWED && (toState == PopViewState.ON_FAILED || toState == PopViewState.ON_DISMISSED)) {
                    Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
                    Function4<String, PopViewState, PopViewState, Boolean, Unit> function4 = objectRef.element;
                    if (function4 != null) {
                        c19820912a4.LJI.getStateWrapper().LJFF(function4);
                    }
                    Function0<Unit> function03 = function02;
                    if (function03 != null) {
                        function03.invoke();
                    }
                }
                return Unit.INSTANCE;
            }
        };
        c19820912a4.LJI.getStateWrapper().LIZ((Function4) objectRef.element);
    }

    public CPopViewManagerTask(C112J context, Trigger trigger, SortedMap<Integer, List<C19820912a4>> sortedMap, long j, int i, boolean z) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(sortedMap, "sortedMap");
        this.a = context;
        this.b = trigger;
        this.c = sortedMap;
        this.d = j;
        this.e = i;
        this.f = z;
        this.g = new AtomicInteger(0);
        this.i = CoroutineScopeKt.CoroutineScope(JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(new C548450LWe(CoroutineExceptionHandler.Key)));
        this.j = new CopyOnWriteArraySet<>();
        this.f7597m = C19823012aP.LIZJ;
        this.q = new AtomicInteger(0);
        this.r = new TaskRunningMsgManager();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f7598t = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS870S0100000_39(this, 415));
        this.u = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS870S0100000_39(this, 384));
        this.k = new ConcurrentHashMap<>();
        Collection<List<C19820912a4>> collectionValues = sortedMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            List<C19820912a4> list = (List) it.next();
            Intrinsics.checkNotNull(list);
            for (C19820912a4 c19820912a4 : list) {
                this.k.put(c19820912a4.LIZIZ, c19820912a4);
            }
        }
        this.l = new AtomicInteger(this.k.size());
        this.n = new TriggerShowingPopViewMapWrapper();
        this.p = new ConcurrentHashMap<>();
        this.o = new ConcurrentHashMap<>();
        C19527511Li.LIZ(new Function0<String>() { // from class: com.bytedance.ies.popviewmanager.CPopViewManagerTask.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                CPopViewManagerTask cPopViewManagerTask = CPopViewManagerTask.this;
                SortedMap<Integer, List<C19820912a4>> sortedMap2 = cPopViewManagerTask.c;
                Trigger trigger2 = cPopViewManagerTask.b;
                Intrinsics.checkNotNullParameter(sortedMap2, "<this>");
                Intrinsics.checkNotNullParameter(trigger2, "trigger");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("\r\n========== Start PopView Task of ");
                sb.append(trigger2.getTag());
                sb.append(" ==========\r\n");
                Set<Map.Entry<Integer, List<C19820912a4>>> setEntrySet = sortedMap2.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                sb.append(CollectionsKt___CollectionsKt.joinToString$default(setEntrySet, "\r\n", null, null, 0, null, (LoggerKt$toLogString$1) new Function1<Map.Entry<Integer, List<? extends C19820912a4>>, CharSequence>() { // from class: com.bytedance.ies.popviewmanager.LoggerKt$toLogString$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ CharSequence invoke(Map.Entry<Integer, List<? extends C19820912a4>> entry) {
                        Map.Entry<Integer, List<? extends C19820912a4>> entries = entry;
                        Intrinsics.checkNotNullParameter(entries, "entries");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("===== Priority: ");
                        sb2.append(entries.getKey());
                        sb2.append(" ===== ");
                        List<? extends C19820912a4> value = entries.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                        sb2.append(CollectionsKt___CollectionsKt.joinToString$default(value, "\r\n", "\r\n", null, 0, null, (AnonymousClass1) new Function1<C19820912a4, CharSequence>() { // from class: com.bytedance.ies.popviewmanager.LoggerKt$toLogString$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ CharSequence invoke(C19820912a4 c19820912a42) {
                                C19820912a4 registry = c19820912a42;
                                Intrinsics.checkNotNullParameter(registry, "registry");
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("    ");
                                sb3.append(registry.LIZIZ);
                                sb3.append(", triggerType = ");
                                sb3.append(registry.LJ);
                                return StringBuilderCache.release(sb3);
                            }
                        }, 28, null));
                        return StringBuilderCache.release(sb2);
                    }
                }, 30, null));
                return StringBuilderCache.release(sb);
            }
        });
        Collection<List<C19820912a4>> collectionValues2 = this.c.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        Iterator<T> it2 = collectionValues2.iterator();
        while (it2.hasNext()) {
            AbstractC19823412aT abstractC19823412aT = null;
            for (C19820912a4 c19820912a42 : (List) it2.next()) {
                if (abstractC19823412aT == null) {
                    abstractC19823412aT = c19820912a42.LJ;
                } else {
                    int iLIZ = abstractC19823412aT.LIZ();
                    C19823312aS.LIZ.getClass();
                    if (iLIZ != 0 && c19820912a42.LJ.LIZ() != 0 && abstractC19823412aT.LIZ() != c19820912a42.LJ.LIZ()) {
                        PopViewManager.LIZ.getClass();
                        if (PopViewManager.LIZIZ().LIZ) {
                            throw new Exception("Registry with same Priority must have a condition with same Level.");
                        }
                    }
                }
            }
        }
        LinkedList linkedList = new LinkedList(this.c.values());
        Iterator it3 = linkedList.iterator();
        while (it3.hasNext()) {
            for (C19820912a4 c19820912a43 : (List) it3.next()) {
                AbstractC856610XcG task = c19820912a43.LIZ.getTask();
                c19820912a43.LJI = task;
                task.init$popview_release();
                c19820912a43.LJI.bindTaskIdToState$popview_release(c19820912a43.LIZIZ);
                c19820912a43.LJI.bindTriggerIdToState$popview_release(c19820912a43.LIZLLL.getTag());
                C856600XcF stateWrapper = c19820912a43.LJI.getStateWrapper();
                stateWrapper.getClass();
                stateWrapper.LIZLLL = this;
                C856600XcF stateWrapper2 = c19820912a43.LJI.getStateWrapper();
                stateWrapper2.getClass();
                stateWrapper2.LJI(PopViewState.ON_PENDING);
            }
        }
        this.h = linkedList;
    }
}
