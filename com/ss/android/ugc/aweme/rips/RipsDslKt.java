package com.ss.android.ugc.aweme.rips;

import X.C02XI;
import X.C0MRO;
import X.C1710810uVo;
import X.C1711150uWM;
import X.C1711320uWd;
import X.C1737900vDV;
import X.C19527011Ld;
import X.C1E61;
import X.C1E62;
import X.C1E65;
import X.C2279821E5h;
import X.C2279871E5m;
import X.C2279881E5n;
import X.C2279911E5q;
import X.C2279931E5s;
import X.C2279951E5u;
import X.C2279971E5w;
import X.C2280001E5z;
import X.InterfaceC1721500un3;
import X.InterfaceC1728110uxi;
import X.InterfaceC1737870vDS;
import X.InterfaceC1738350vEE;
import X.InterfaceC1866910yZa;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.SystemClock;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.RipsOptExperiment;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.rips.InflateUIException;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.rips2.RipsCore;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class RipsDslKt {
    public static final <T> T pop(List<T> pop) {
        Intrinsics.checkNotNullParameter(pop, "$this$pop");
        return (T) CollectionsKt__MutableCollectionsKt.removeLastOrNull(pop);
    }

    public static final void findExposeApi(Class<?> cls, List<Class<?>> list) {
        Class<?>[] allInterfaces = cls.getInterfaces();
        Intrinsics.checkNotNullExpressionValue(allInterfaces, "allInterfaces");
        findExposeApiWithInterface(list, allInterfaces);
    }

    public static final void push(Object obj, List push) {
        Intrinsics.checkNotNullParameter(push, "$this$push");
        push.add(obj);
    }

    public static final void scopedData(RipsUI<?, ?> scopedData, Function1<? super InterfaceC1866910yZa, Unit> init) {
        Intrinsics.checkNotNullParameter(scopedData, "$this$scopedData");
        Intrinsics.checkNotNullParameter(init, "init");
        init.invoke(scopedData.getRipsContext().LJI());
    }

    public static final void findExposeApiWithInterface(List list, Class[] clsArr) {
        for (Class cls : clsArr) {
            if (cls.isInterface() && (!Intrinsics.areEqual(cls, ExposeApi.class))) {
                if (ExposeApi.class.isAssignableFrom(cls)) {
                    list.add(cls);
                }
                Class<?>[] interfaces = cls.getInterfaces();
                Intrinsics.checkNotNullExpressionValue(interfaces, "it.interfaces");
                findExposeApiWithInterface(list, interfaces);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final InjectionAware closestInjectionAware(Context closestInjectionAware, RipsScene scene) {
        Intrinsics.checkNotNullParameter(closestInjectionAware, "$this$closestInjectionAware");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (closestInjectionAware instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) closestInjectionAware).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
            List<Fragment> fragments = supportFragmentManager.getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "supportFragmentManager.fragments");
            int size = fragments.size();
            while (true) {
                size--;
                if (size >= 0) {
                    Fragment fragment = fragments.get(size);
                    Intrinsics.checkNotNullExpressionValue(fragment, "fragment");
                    if (fragment.isAdded() && fragment.isVisible()) {
                        if (fragment instanceof InterfaceC1721500un3) {
                            InterfaceC1721500un3 interfaceC1721500un3 = (InterfaceC1721500un3) fragment;
                            if (interfaceC1721500un3.getScene() == scene) {
                                return interfaceC1721500un3.getRipsContext().LJI();
                            }
                        }
                        InjectionAware injectionAwareFindIRipsJoinInFragment = findIRipsJoinInFragment(fragment, scene);
                        if (injectionAwareFindIRipsJoinInFragment != null) {
                            return injectionAwareFindIRipsJoinInFragment;
                        }
                    }
                } else {
                    if (closestInjectionAware instanceof InterfaceC1721500un3) {
                        InterfaceC1721500un3 interfaceC1721500un32 = (InterfaceC1721500un3) closestInjectionAware;
                        if (interfaceC1721500un32.getScene() == scene) {
                            return interfaceC1721500un32.getRipsContext().LJI();
                        }
                        return null;
                    }
                    return null;
                }
            }
        } else {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final InjectionAware findIRipsJoinInFragment(Fragment fragment, RipsScene ripsScene) {
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "fragment.childFragmentManager");
        List<Fragment> fragments = childFragmentManager.getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "fragment.childFragmentManager.fragments");
        int size = fragments.size();
        while (true) {
            size--;
            if (size >= 0) {
                Fragment child = fragments.get(size);
                Intrinsics.checkNotNullExpressionValue(child, "child");
                if (child.isAdded() && child.isVisible()) {
                    if (child instanceof InterfaceC1721500un3) {
                        InterfaceC1721500un3 interfaceC1721500un3 = (InterfaceC1721500un3) child;
                        if (interfaceC1721500un3.getScene() == ripsScene) {
                            return interfaceC1721500un3.getRipsContext().LJI();
                        }
                    }
                    InjectionAware injectionAwareFindIRipsJoinInFragment = findIRipsJoinInFragment(child, ripsScene);
                    if (injectionAwareFindIRipsJoinInFragment != null) {
                        return injectionAwareFindIRipsJoinInFragment;
                    }
                }
            } else {
                return null;
            }
        }
    }

    public static final void exposeApi(C2279951E5u exposeApi, Object target) {
        Intrinsics.checkNotNullParameter(exposeApi, "$this$exposeApi");
        Intrinsics.checkNotNullParameter(target, "target");
        ArrayList arrayList = new ArrayList();
        for (Class<?> superclass = target.getClass(); superclass != null && superclass != RipsUI.class && superclass != NestedRipsUI.class && superclass != RootUI.class && superclass != RipsServiceLogic.class && superclass != Object.class; superclass = superclass.getSuperclass()) {
            findExposeApi(superclass, arrayList);
        }
        if (!arrayList.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RipsContainer expose ");
            sb.append(target);
            sb.append(" with ");
            sb.append(arrayList);
            C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
            int i = 0;
            if (arrayList.size() == 1) {
                Object obj = arrayList.get(0);
                if (obj != null) {
                    exposeApi.LIZLLL((Class) obj, target, null);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<com.ss.android.ugc.aweme.rips.ExposeApi>");
            }
            Object obj2 = arrayList.get(0);
            if (obj2 != null) {
                C2280001E5z c2280001E5zLIZLLL = exposeApi.LIZLLL((Class) obj2, target, null);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Class cls = (Class) next;
                    if (i > 0) {
                        c2280001E5zLIZLLL.LIZ(cls);
                    }
                    i = i2;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.Class<com.ss.android.ugc.aweme.rips.ExposeApi>");
        }
    }

    public static final <T> T getRipsService(Context getRipsService, Class<T> clazz, RipsScene scene) {
        Intrinsics.checkNotNullParameter(getRipsService, "$this$getRipsService");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(scene, "scene");
        InjectionAware injectionAwareClosestInjectionAware = closestInjectionAware(getRipsService, scene);
        if (injectionAwareClosestInjectionAware == null) {
            return null;
        }
        return (T) injectionAwareClosestInjectionAware.LJ(clazz, null);
    }

    public static final void scopedData(Fragment scopedData, LifecycleOwner lifecycleOwner, Function1<? super InterfaceC1866910yZa, Unit> init) {
        Object obj;
        C2279821E5h c2279821E5h;
        Intrinsics.checkNotNullParameter(scopedData, "$this$scopedData");
        Intrinsics.checkNotNullParameter(init, "init");
        InterfaceC1728110uxi interfaceC1728110uxi = null;
        if (!(scopedData instanceof InterfaceC1721500un3)) {
            obj = null;
        } else {
            obj = scopedData;
        }
        InterfaceC1721500un3 interfaceC1721500un3 = (InterfaceC1721500un3) obj;
        if (interfaceC1721500un3 != null) {
            InterfaceC1728110uxi ripsContext = interfaceC1721500un3.getRipsContext();
            if (!(ripsContext instanceof C2279871E5m)) {
                ripsContext = null;
            }
            C2279871E5m c2279871E5m = (C2279871E5m) ripsContext;
            if (c2279871E5m != null) {
                c2279871E5m.LJIIJ(scopedData, lifecycleOwner);
            }
            InterfaceC1728110uxi ripsContext2 = interfaceC1721500un3.getRipsContext();
            if (ripsContext2 instanceof C2279871E5m) {
                interfaceC1728110uxi = ripsContext2;
            }
            C2279871E5m c2279871E5m2 = (C2279871E5m) interfaceC1728110uxi;
            if (c2279871E5m2 != null && (c2279821E5h = c2279871E5m2.LIZ.LIZLLL) != null) {
                init.invoke(c2279821E5h);
            }
        }
    }

    public static final void attach(Fragment attach, LifecycleOwner lifecycleOwner, Function0<Unit> block) {
        Object obj;
        Context contextThemeWrapper;
        Object next;
        List<C2279971E5w> listMinus;
        List<Object> listEmptyList;
        List<C1E62> listEmptyList2;
        Object c2279971E5w;
        Configuration configuration;
        C1711320uWd c1711320uWd;
        Object objLIZ;
        C2279821E5h c2279821E5h;
        Intrinsics.checkNotNullParameter(attach, "$this$attach");
        Intrinsics.checkNotNullParameter(block, "block");
        if (!(attach instanceof InterfaceC1721500un3)) {
            obj = null;
        } else {
            obj = attach;
        }
        InterfaceC1721500un3 interfaceC1721500un3 = (InterfaceC1721500un3) obj;
        if (interfaceC1721500un3 != null) {
            InterfaceC1728110uxi ripsContext = interfaceC1721500un3.getRipsContext();
            if (!(ripsContext instanceof C2279871E5m)) {
                ripsContext = null;
            }
            C2279871E5m c2279871E5m = (C2279871E5m) ripsContext;
            if (c2279871E5m != null) {
                c2279871E5m.LJIIJ(attach, lifecycleOwner);
            }
            InterfaceC1728110uxi ripsContext2 = interfaceC1721500un3.getRipsContext();
            if (!(ripsContext2 instanceof C2279871E5m)) {
                ripsContext2 = null;
            }
            C2279871E5m c2279871E5m2 = (C2279871E5m) ripsContext2;
            if (c2279871E5m2 != null && (c2279821E5h = c2279871E5m2.LIZ.LIZLLL) != null) {
                c2279821E5h.LJFF(attach);
            }
            InterfaceC1728110uxi ripsContext3 = interfaceC1721500un3.getRipsContext();
            if (!(ripsContext3 instanceof C2279871E5m)) {
                ripsContext3 = null;
            }
            C2279871E5m c2279871E5m3 = (C2279871E5m) ripsContext3;
            if (c2279871E5m3 != null) {
                RipsCore ripsCore = c2279871E5m3.LIZ;
                C1E65 c1e65 = new C1E65() { // from class: X.1E68
                    @Override // X.C1E65
                    public final void LIZ() {
                    }

                    @Override // X.C1E65
                    public final void LIZIZ() {
                    }
                };
                ripsCore.getClass();
                if (ripsCore.LJIIJ != null) {
                    InterfaceC1737870vDS.LIZ.log("ripsVM", "taskManger has already init");
                } else {
                    ripsCore.LJ = c1e65;
                }
            }
            block.invoke();
            InterfaceC1728110uxi ripsContext4 = interfaceC1721500un3.getRipsContext();
            if (!(ripsContext4 instanceof C2279871E5m)) {
                ripsContext4 = null;
            }
            final C2279871E5m c2279871E5m4 = (C2279871E5m) ripsContext4;
            if (c2279871E5m4 != null) {
                View view = attach.getView();
                Intrinsics.checkNotNull(view);
                Intrinsics.checkNotNullExpressionValue(view, "view!!");
                RipsCore ripsCore2 = c2279871E5m4.LIZ;
                synchronized (ripsCore2) {
                    Context context = (Context) ripsCore2.LIZLLL.get(Context.class, null);
                    ripsCore2.LJ.LIZIZ();
                    int i = 0;
                    do {
                        try {
                            Resources resources = context.getResources();
                            Intrinsics.checkNotNullExpressionValue(resources, "activityContext.resources");
                            configuration = new Configuration(resources.getConfiguration());
                            c1711320uWd = C1710810uVo.LIZ;
                            objLIZ = c1711320uWd.LIZ(configuration);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rips2.RipsCore", "initInflateContext", "java/lang/Exception", ProfileManager.VERSION);
                            contextThemeWrapper = context;
                        }
                        if (objLIZ != null) {
                            int iIntValue = ((Integer) objLIZ).intValue();
                            int i2 = ripsCore2.LJIIIZ;
                            ripsCore2.LJIIIZ = i2 + 1;
                            c1711320uWd.LIZIZ(configuration, Integer.valueOf(iIntValue + i2));
                            Context contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(context, configuration);
                            Object objLIZ2 = C1710810uVo.LIZIZ.LIZ(context, new Object[0]);
                            if (objLIZ2 != null) {
                                contextThemeWrapper = new ContextThemeWrapper(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext, ((Integer) objLIZ2).intValue());
                                push(contextThemeWrapper, ripsCore2.LJII);
                                i++;
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                        }
                    } while (i < 3);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("initInflateContext end with ");
                    sb.append(((ArrayList) ripsCore2.LJII).size());
                    C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
                }
                final List listReversed = CollectionsKt___CollectionsKt.reversed(c2279871E5m4.LJ);
                LifecycleOwner lifecycleOwner2 = c2279871E5m4.LIZJ;
                if (lifecycleOwner2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLifecycleOwner");
                }
                lifecycleOwner2.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.1E5x
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner3, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_RESUME) {
                            resume();
                            return;
                        }
                        if (event == Lifecycle.Event.ON_PAUSE) {
                            pause();
                        } else if (event == Lifecycle.Event.ON_STOP) {
                            stop();
                        } else if (event == Lifecycle.Event.ON_DESTROY) {
                            destroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void destroy() {
                        c2279871E5m4.LIZ.LJIILIIL = true;
                        Iterator it = listReversed.iterator();
                        while (it.hasNext()) {
                            ((C1E66) it.next()).pageDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                    public final void pause() {
                        Iterator it = listReversed.iterator();
                        while (it.hasNext()) {
                            ((C1E66) it.next()).pagePause();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                    public final void resume() {
                        Iterator<C1E66> it = c2279871E5m4.LJ.iterator();
                        while (it.hasNext()) {
                            it.next().pageResume();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
                    public final void stop() {
                        Iterator it = listReversed.iterator();
                        while (it.hasNext()) {
                            ((C1E66) it.next()).pageStop();
                        }
                    }
                });
                RipsCore ripsCore3 = c2279871E5m4.LIZ;
                List<C2279881E5n> nodes = c2279871E5m4.LIZIZ;
                ripsCore3.getClass();
                Intrinsics.checkNotNullParameter(nodes, "nodes");
                long jCurrentTimeMillis = System.currentTimeMillis();
                ripsCore3.LIZIZ = new FrameLayout((Context) ripsCore3.LIZLLL.get(Context.class, null));
                ripsCore3.LIZ = view;
                TimonTransmit.android_view_View_post(view, new C1E61(ripsCore3));
                List<C2279971E5w> list = ripsCore3.LJIIJJI;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(nodes, 10));
                Iterator it = ((ArrayList) nodes).iterator();
                while (it.hasNext()) {
                    C2279881E5n c2279881E5n = (C2279881E5n) it.next();
                    if (c2279881E5n.LIZ instanceof RootUI) {
                        c2279971E5w = new C2279931E5s(c2279881E5n, ripsCore3);
                    } else {
                        c2279971E5w = new C2279971E5w(c2279881E5n, ripsCore3);
                    }
                    arrayList.add(c2279971E5w);
                }
                ((ArrayList) list).addAll(arrayList);
                if (ripsCore3.LJIIJ == null) {
                    ripsCore3.LJ.LIZIZ();
                    ripsCore3.LJ.LIZ();
                    ripsCore3.LJIIJ = new TaskManager(3, false, ripsCore3.LJIILJJIL);
                }
                ripsCore3.LJIILJJIL.LJ(System.currentTimeMillis() - jCurrentTimeMillis, "rips_init_task_manager_duration");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Iterator it2 = ((ArrayList) ripsCore3.LJIIJJI).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (next instanceof C2279931E5s) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (!(next instanceof C2279931E5s)) {
                    next = null;
                }
                C2279931E5s c2279931E5s = (C2279931E5s) next;
                List<C2279971E5w> list2 = ripsCore3.LJIIJJI;
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = ((ArrayList) list2).iterator();
                while (it3.hasNext()) {
                    final C2279971E5w c2279971E5w2 = (C2279971E5w) it3.next();
                    final FrameLayout parentView = ripsCore3.LIZIZ;
                    if (parentView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("fakeParent");
                    }
                    c2279971E5w2.getClass();
                    Intrinsics.checkNotNullParameter(parentView, "parentView");
                    final RipsUI<?, ?> ripsUI = c2279971E5w2.LIZLLL.LIZ;
                    c2279971E5w2.LJ.LIZLLL.LJFF(ripsUI);
                    if (ripsUI.getDisplayTiming() != DisplayTiming.Lazy) {
                        arrayList2.add(new C0MRO(ripsUI, parentView) { // from class: X.1E5r
                            public final boolean LIZ;
                            public final TaskPriority LIZIZ;
                            public final /* synthetic */ RipsUI LIZLLL;
                            public final /* synthetic */ ViewGroup LJ;

                            @Override // X.C0MRO
                            public final boolean LIZ() {
                                return this.LIZ;
                            }

                            @Override // X.C0MRO
                            public final TaskPriority getTaskPriority() {
                                return this.LIZIZ;
                            }

                            public final String toString() {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("ViewTask-");
                                sb2.append(this.LIZLLL.getClass().getName());
                                return StringBuilderCache.release(sb2);
                            }

                            @Override // X.C0MRO
                            public final String run() {
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                View view2 = (View) this.LIZJ.LJ.LIZLLL.LIZJ(View.class, String.valueOf(this.LIZLLL.layoutResource()));
                                if (view2 != null) {
                                    if (!Intrinsics.areEqual(view2.getContext(), this.LJ.getContext())) {
                                        Field field = C02XI.LIZ;
                                        Activity activity = (Activity) this.LIZJ.LJ.LIZLLL.get(FragmentActivity.class, null);
                                        Intrinsics.checkNotNullParameter(activity, "activity");
                                        C02XI.LIZIZ(activity, view2);
                                    }
                                    this.LIZJ.LIZ = view2;
                                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                    String taskName = this.LIZLLL.getClass().getSimpleName();
                                    C19527011Ld c19527011Ld = this.LIZJ.LJ.LJIILJJIL;
                                    Intrinsics.checkNotNullExpressionValue(taskName, "taskName");
                                    c19527011Ld.LIZJ(jElapsedRealtime2, "rips_exec_ui_task_detail", taskName);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("TaskName:");
                                    sb2.append(taskName);
                                    sb2.append(", Time = ");
                                    sb2.append(jElapsedRealtime2);
                                    return StringBuilderCache.release(sb2);
                                }
                                this.LIZJ.LIZ = this.LIZLLL.onCreateView(this.LJ);
                                if (this.LJ.getChildCount() == 0) {
                                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                    String taskName2 = this.LIZLLL.getClass().getSimpleName();
                                    C19527011Ld c19527011Ld2 = this.LIZJ.LJ.LJIILJJIL;
                                    Intrinsics.checkNotNullExpressionValue(taskName2, "taskName");
                                    c19527011Ld2.LIZJ(jElapsedRealtime3, "rips_exec_ui_task_detail", taskName2);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("TaskName:");
                                    sb3.append(taskName2);
                                    sb3.append(", Time = ");
                                    sb3.append(jElapsedRealtime3);
                                    return StringBuilderCache.release(sb3);
                                }
                                throw new InflateUIException();
                            }

                            {
                                this.LIZLLL = ripsUI;
                                this.LJ = parentView;
                                this.LIZ = ripsUI.getUiMustRunOnMain();
                                this.LIZIZ = ripsUI.getUiPriority();
                            }
                        });
                    }
                }
                if (c2279931E5s != null) {
                    listMinus = CollectionsKt___CollectionsKt.minus(ripsCore3.LJIIJJI, c2279931E5s);
                } else {
                    listMinus = ripsCore3.LJIIJJI;
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listMinus, 10));
                for (C2279971E5w c2279971E5w3 : listMinus) {
                    c2279971E5w3.getClass();
                    arrayList3.add(new C2279911E5q(c2279971E5w3, ripsCore3, c2279971E5w3.LIZLLL.LIZ));
                }
                if (c2279931E5s != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    RipsCore ripsCore4 = c2279931E5s.LJ;
                    Intrinsics.checkNotNullParameter(ripsCore4, "ripsCore");
                    new C2279911E5q(c2279931E5s, ripsCore4, c2279931E5s.LIZLLL.LIZ).run();
                    InterfaceC1738350vEE interfaceC1738350vEE = c2279931E5s.LIZIZ;
                    if (interfaceC1738350vEE != null && (interfaceC1738350vEE instanceof RootLogic)) {
                        interfaceC1738350vEE.onCreate();
                        listEmptyList2 = ((RootLogic) interfaceC1738350vEE).getServiceLogics$rips_release();
                        HashMap map = new HashMap();
                        for (C1E62 c1e62 : listEmptyList2) {
                            for (Class<? extends RipsServiceLogic> superclass = c1e62.LIZ; superclass != null && superclass != RipsServiceLogic.class; superclass = superclass.getSuperclass()) {
                                map.put(superclass, c1e62.LIZIZ);
                            }
                        }
                        c2279931E5s.LIZLLL.LIZ.getRipsContext().LJI().LIZLLL(HashMap.class, map, "service_logic_register");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ripsPerf, RootLogic use Time = ");
                        sb2.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                        C1737900vDV.LIZIZ(StringBuilderCache.release(sb2));
                    } else {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    listEmptyList = c2279931E5s.LIZLLL(listEmptyList2);
                } else {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                ripsCore3.LJIILJJIL.LJ(System.currentTimeMillis() - jCurrentTimeMillis2, "rips_build_task_duration");
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                TaskManager taskManager = ripsCore3.LJIIJ;
                if (taskManager != null) {
                    taskManager.LIZ(CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList3), (Iterable) listEmptyList));
                }
                if (((Boolean) RipsOptExperiment.LIZ.getValue()).booleanValue()) {
                    TaskManager taskManager2 = ripsCore3.LJIIJ;
                    if (taskManager2 != null) {
                        taskManager2.LJ();
                    }
                } else {
                    TaskManager taskManager3 = ripsCore3.LJIIJ;
                    if (taskManager3 != null) {
                        taskManager3.LIZLLL();
                    }
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ripsPerf, total blockMainTime, cost time = ");
                sb3.append(SystemClock.elapsedRealtime() - jCurrentTimeMillis3);
                C1737900vDV.LIZIZ(StringBuilderCache.release(sb3));
                ripsCore3.LJIILJJIL.LJ(System.currentTimeMillis() - jCurrentTimeMillis3, "rips_process_task_duration");
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                if (c2279931E5s != null) {
                    ((ArrayList) c2279931E5s.LJIIIIZZ).addAll(c2279931E5s.LJFF);
                    ((ArrayList) c2279931E5s.LJIIIIZZ).addAll(c2279931E5s.LJI);
                    Iterator it4 = ((ArrayList) c2279931E5s.LJIIIIZZ).iterator();
                    while (it4.hasNext()) {
                        c2279931E5s.LJ.LIZLLL.LIZIZ((RipsServiceLogic) it4.next());
                    }
                }
                Iterator it5 = ((ArrayList) ripsCore3.LJIIJJI).iterator();
                while (it5.hasNext()) {
                    C2279971E5w c2279971E5w4 = (C2279971E5w) it5.next();
                    RipsUI<?, ?> ripsUI2 = c2279971E5w4.LIZLLL.LIZ;
                    InterfaceC1738350vEE logic = c2279971E5w4.LIZ();
                    ripsUI2.bindLogic$rips_release(logic);
                    C2279821E5h c2279821E5h2 = c2279971E5w4.LJ.LIZLLL;
                    if ((c2279821E5h2 instanceof C2279821E5h) && c2279821E5h2 != null) {
                        Intrinsics.checkNotNullParameter(logic, "logic");
                        String strLJIIJJI = c2279821E5h2.LJIIJJI(ripsUI2);
                        String strPut = c2279821E5h2.LIZJ.put(logic, strLJIIJJI);
                        if (strPut != null && (true ^ Intrinsics.areEqual(strPut, strLJIIJJI))) {
                            throw new DuplicateLogicScopeException(ripsUI2);
                        }
                    }
                    c2279971E5w4.LJ.LIZLLL.LJFF(logic);
                }
                ripsCore3.LJIILJJIL.LJ(System.currentTimeMillis() - jCurrentTimeMillis4, "rips_dispatch_logic_bind_duration");
                long jCurrentTimeMillis5 = System.currentTimeMillis();
                Iterator it6 = ((ArrayList) ripsCore3.LJIIJJI).iterator();
                while (it6.hasNext()) {
                    C2279971E5w c2279971E5w5 = (C2279971E5w) it6.next();
                    if (c2279971E5w5.LIZLLL.LIZ.getDisplayTiming() == DisplayTiming.WithFirstFrame) {
                        c2279971E5w5.LIZLLL.LIZ.onAttach();
                    }
                }
                ripsCore3.LJIILJJIL.LJ(System.currentTimeMillis() - jCurrentTimeMillis5, "rips_dispatch_first_frame_attach_duration");
                long jCurrentTimeMillis6 = System.currentTimeMillis();
                Activity activity = (Activity) ripsCore3.LIZLLL.get(FragmentActivity.class, null);
                Iterator it7 = ((ArrayList) ripsCore3.LJIIJJI).iterator();
                while (it7.hasNext()) {
                    C2279971E5w c2279971E5w6 = (C2279971E5w) it7.next();
                    if (c2279971E5w6.LIZLLL.LIZ.getDisplayTiming() != DisplayTiming.Lazy) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        Field field = C02XI.LIZ;
                        View view2 = c2279971E5w6.LIZIZ();
                        Intrinsics.checkNotNullParameter(view2, "view");
                        C02XI.LIZIZ(activity, view2);
                    }
                }
                ripsCore3.LJIILJJIL.LJ(System.currentTimeMillis() - jCurrentTimeMillis6, "rips_dispatch_view_context_replace_duration");
                long jCurrentTimeMillis7 = System.currentTimeMillis();
                if (c2279931E5s != null) {
                    ((LifecycleOwner) c2279931E5s.LJ.LIZLLL.get(LifecycleOwner.class, null)).getLifecycle().addObserver(new C1711150uWM(c2279931E5s.LJIIIIZZ));
                }
                ripsCore3.LJIILJJIL.LJ(System.currentTimeMillis() - jCurrentTimeMillis7, "rips_dispatch_logic_lifecycle_duration");
                long jCurrentTimeMillis8 = System.currentTimeMillis();
                Iterator it8 = ((ArrayList) ripsCore3.LJIIJJI).iterator();
                while (it8.hasNext()) {
                    C2279971E5w c2279971E5w7 = (C2279971E5w) it8.next();
                    if (c2279971E5w7.LIZLLL.LIZ.getDisplayTiming() != DisplayTiming.Lazy) {
                        c2279971E5w7.LIZLLL.LIZLLL.LIZ(c2279971E5w7.LIZIZ(), c2279971E5w7.LIZLLL.LIZ);
                        c2279971E5w7.LIZJ = true;
                    }
                }
                ripsCore3.LJIILJJIL.LJ(System.currentTimeMillis() - jCurrentTimeMillis8, "rips_dispatch_no_lazy_view_install_duration");
                long jCurrentTimeMillis9 = System.currentTimeMillis();
                Iterator it9 = ((ArrayList) ripsCore3.LJIIJJI).iterator();
                while (it9.hasNext()) {
                    C2279971E5w c2279971E5w8 = (C2279971E5w) it9.next();
                    if (c2279971E5w8.LIZLLL.LIZ.getDisplayTiming() == DisplayTiming.WithFirstFrame) {
                        C2279881E5n c2279881E5n2 = c2279971E5w8.LIZLLL;
                        c2279881E5n2.LIZLLL.LIZIZ(c2279881E5n2.LIZ);
                    }
                }
                ripsCore3.LJIILJJIL.LJ(System.currentTimeMillis() - jCurrentTimeMillis9, "rips_dispatch_view_active_first_frame_duration");
                long jCurrentTimeMillis10 = System.currentTimeMillis();
                if (c2279931E5s != null) {
                    Iterator it10 = ((ArrayList) c2279931E5s.LJIIIIZZ).iterator();
                    while (it10.hasNext()) {
                        RipsServiceLogic ripsServiceLogic = (RipsServiceLogic) it10.next();
                        C19527011Ld c19527011Ld = c2279931E5s.LJ.LJIILJJIL;
                        String simpleName = ripsServiceLogic.getClass().getSimpleName();
                        Intrinsics.checkNotNullExpressionValue(simpleName, "it::class.java.simpleName");
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        if (ripsServiceLogic.needFirstFrameOpt()) {
                            ripsServiceLogic.onCreateOpt();
                        } else {
                            ripsServiceLogic.onCreate();
                        }
                        c19527011Ld.LIZJ(SystemClock.elapsedRealtime() - jElapsedRealtime2, "rips_active_service_logic_detail", simpleName);
                    }
                }
                ripsCore3.LJIILJJIL.LJ(System.currentTimeMillis() - jCurrentTimeMillis10, "rips_dispatch_service_logic_on_create_duration");
                long jCurrentTimeMillis11 = System.currentTimeMillis();
                Iterator it11 = ((ArrayList) ripsCore3.LJIIJJI).iterator();
                while (it11.hasNext()) {
                    C2279971E5w c2279971E5w9 = (C2279971E5w) it11.next();
                    if (c2279971E5w9.LIZLLL.LIZ.getDisplayTiming() == DisplayTiming.WithFirstFrame) {
                        c2279971E5w9.LIZLLL.LIZ.activeLogic$rips_release();
                    }
                }
                ripsCore3.LJIILJJIL.LJ(System.currentTimeMillis() - jCurrentTimeMillis11, "rips_dispatch_logic_active_first_frame_duration");
                System.currentTimeMillis();
            }
        }
    }

    public static final <T> T getRipsValue(Context getRipsValue, Class<T> clazz, String str, RipsScene scene) {
        Intrinsics.checkNotNullParameter(getRipsValue, "$this$getRipsValue");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(scene, "scene");
        InjectionAware injectionAwareClosestInjectionAware = closestInjectionAware(getRipsValue, scene);
        if (injectionAwareClosestInjectionAware != null) {
            return (T) injectionAwareClosestInjectionAware.LIZ(clazz, str);
        }
        return null;
    }

    public static final <T> T getRipsService(Context getRipsService, Class<T> clazz, String str, RipsScene scene) {
        Intrinsics.checkNotNullParameter(getRipsService, "$this$getRipsService");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(scene, "scene");
        InjectionAware injectionAwareClosestInjectionAware = closestInjectionAware(getRipsService, scene);
        if (injectionAwareClosestInjectionAware != null) {
            return (T) injectionAwareClosestInjectionAware.LJ(clazz, str);
        }
        return null;
    }
}
