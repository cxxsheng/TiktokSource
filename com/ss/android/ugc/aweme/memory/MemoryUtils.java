package com.ss.android.ugc.aweme.memory;

import X.C1899780zQb;
import X.C1899940zQr;
import X.C1899970zQu;
import X.C1900010zQy;
import X.C1901530zTQ;
import X.C1901540zTR;
import X.C1901600zTX;
import X.C978530bSi;
import X.InterfaceC1899980zQv;
import X.RunnableC1899950zQs;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.memory.MemoryUtils;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationIgnoreTag;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

@SingleCreationIgnoreTag
/* loaded from: classes32.dex */
public final class MemoryUtils {
    public static MemoryUtils LJIIL;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(560));
    public final C1899970zQu LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Class<?> LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public Field LJIIJ;
    public final C1900010zQy LJIIJJI;

    public final C1901530zTQ LIZJ() {
        return (C1901530zTQ) this.LIZ.getValue();
    }

    public MemoryUtils() {
        C1899970zQu c1899970zQu = C1899940zQr.LIZ;
        Intrinsics.checkNotNullExpressionValue(c1899970zQu, "get(...)");
        this.LIZIZ = c1899970zQu;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 350));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 348));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 349));
        Class<?> clsLIZIZ = C1901540zTR.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(clsLIZIZ, "getFragmentManagerClass(...)");
        this.LJFF = clsLIZIZ;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 346));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 347));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 351));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(561));
        this.LJIIJJI = new C1900010zQy();
        new AtomicInteger();
    }

    public final void LIZLLL(final AppCompatActivity appCompatActivity) {
        appCompatActivity.getSupportFragmentManager().registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0zR0
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentCreated(FragmentManager fm, Fragment f, Bundle bundle) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                this.a.LJIIJJI.LIZIZ(appCompatActivity, f);
            }
        }, true);
        if (appCompatActivity.isDestroyed()) {
            C978530bSi c978530bSi = C978530bSi.LIZ;
            RunnableC1899950zQs runnableC1899950zQs = new RunnableC1899950zQs(appCompatActivity);
            c978530bSi.getClass();
            C978530bSi.LIZIZ(runnableC1899950zQs, 1000L);
        } else {
            appCompatActivity.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0zQt
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    MemoryUtils memoryUtils = this.a;
                    AppCompatActivity appCompatActivity2 = appCompatActivity;
                    memoryUtils.getClass();
                    C978530bSi c978530bSi2 = C978530bSi.LIZ;
                    RunnableC1899950zQs runnableC1899950zQs2 = new RunnableC1899950zQs(appCompatActivity2);
                    c978530bSi2.getClass();
                    C978530bSi.LIZIZ(runnableC1899950zQs2, 1000L);
                }
            });
        }
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        LJ(appCompatActivity, supportFragmentManager);
    }

    public final void LJFF(ArrayList<WeakReference<Activity>> activities) {
        Intrinsics.checkNotNullParameter(activities, "activities");
        if (activities.isEmpty()) {
            return;
        }
        if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            LJI(activities);
            return;
        }
        C978530bSi c978530bSi = C978530bSi.LIZ;
        ALambdaS562S0200000_37 aLambdaS562S0200000_37 = new ALambdaS562S0200000_37(this, (MemoryUtils) activities, (ArrayList<WeakReference<Activity>>) 99);
        c978530bSi.getClass();
        C978530bSi.LIZJ(aLambdaS562S0200000_37);
    }

    public final void LJI(ArrayList<WeakReference<Activity>> arrayList) {
        Iterator<WeakReference<Activity>> it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            WeakReference<Activity> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Activity activity = next.get();
            if (activity instanceof AppCompatActivity) {
                LIZLLL((AppCompatActivity) activity);
            }
        }
    }

    public final void LIZIZ(final FragmentManager fragmentManager) throws SecurityException {
        Object next;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Field field = (Field) this.LJI.getValue();
        if (field != null) {
            C1901530zTQ c1901530zTQLIZJ = LIZJ();
            AFLambdaS363S0000000_10 aFLambdaS363S0000000_10 = AFLambdaS363S0000000_10.get$arr$(42);
            c1901530zTQLIZJ.getClass();
            C1901530zTQ.LIZJ(fragmentManager, field, aFLambdaS363S0000000_10);
        }
        if (this.LJII.getValue() != null) {
            C1901530zTQ c1901530zTQLIZJ2 = LIZJ();
            Field field2 = (Field) this.LJII.getValue();
            Intrinsics.checkNotNull(field2);
            ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(this, 373);
            c1901530zTQLIZJ2.getClass();
            C1901530zTQ.LIZJ(fragmentManager, field2, aLambdaS921S0100000_37);
        }
        final List<Fragment> fragments = fragmentManager.getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        if (fragments.size() == 0) {
            return;
        }
        if (this.LJIIJ == null) {
            C1901530zTQ c1901530zTQLIZJ3 = LIZJ();
            Class<?> ownerClazz = this.LJFF;
            Function1<Field, Boolean> function1 = new Function1<Field, Boolean>() { // from class: com.ss.android.ugc.aweme.memory.MemoryUtils$cleanFragmentManager$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Field field3) throws SecurityException {
                    boolean z;
                    Field it = field3;
                    Intrinsics.checkNotNullParameter(it, "it");
                    boolean z2 = false;
                    if (ArrayList.class.isAssignableFrom(it.getType())) {
                        it.setAccessible(true);
                        try {
                            ArrayList arrayList = (ArrayList) it.get(fragmentManager);
                            if (arrayList == null || arrayList.size() != fragments.size()) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (z) {
                                if (Intrinsics.areEqual(arrayList.get(0), fragments.get(0))) {
                                    z2 = true;
                                }
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem.MemoryUtils$cleanFragmentManager$3", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                    return Boolean.valueOf(z2);
                }
            };
            c1901530zTQLIZJ3.getClass();
            Intrinsics.checkNotNullParameter(ownerClazz, "ownerClazz");
            Iterator<T> it = c1901530zTQLIZJ3.LJ(ownerClazz).LIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((Boolean) function1.invoke(next)).booleanValue()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Field field3 = (Field) next;
            if (field3 != null) {
                field3.setAccessible(true);
            }
            this.LJIIJ = field3;
        }
        Field field4 = this.LJIIJ;
        if (field4 != null) {
            C1901530zTQ c1901530zTQLIZJ4 = LIZJ();
            AFLambdaS353S0000000_1 aFLambdaS353S0000000_1 = AFLambdaS353S0000000_1.get$arr$(338);
            c1901530zTQLIZJ4.getClass();
            C1901530zTQ.LIZJ(fragmentManager, field4, aFLambdaS353S0000000_1);
        }
    }

    public final void LJII(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        C1899970zQu c1899970zQu = C1899940zQr.LIZ;
        if (C1901600zTX.LJIIIZ()) {
            c1899970zQu.LIZ(Activity.class, new InterfaceC1899980zQv() { // from class: X.0zTL
                @Override // X.InterfaceC1899980zQv
                public final /* synthetic */ boolean isMainThread() {
                    return true;
                }

                @Override // X.InterfaceC1899980zQv
                public final void LIZ(Object obj) {
                    Activity p0 = (Activity) obj;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    MemoryUtils memoryUtils = this.LIZ;
                    memoryUtils.getClass();
                    if (C1901600zTX.LJIIIZ()) {
                        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(p0.getWindow());
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
                        ViewTreeObserver viewTreeObserver = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver();
                        Intrinsics.checkNotNull(viewTreeObserver);
                        memoryUtils.LIZ(List.class, viewTreeObserver);
                        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                        }
                    }
                }
            });
        }
        if (C1901600zTX.LIZLLL()) {
            c1899970zQu.LIZ(Fragment.class, new InterfaceC1899980zQv() { // from class: X.0zTN
                @Override // X.InterfaceC1899980zQv
                public final /* synthetic */ boolean isMainThread() {
                    return false;
                }

                @Override // X.InterfaceC1899980zQv
                public final void LIZ(Object obj) throws SecurityException {
                    Fragment p0 = (Fragment) obj;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    MemoryUtils memoryUtils = this.LIZ;
                    memoryUtils.getClass();
                    FragmentManager fragmentManagerLIZ = C1901540zTR.LIZ(p0);
                    if (fragmentManagerLIZ != null) {
                        memoryUtils.LIZIZ(fragmentManagerLIZ);
                    }
                }
            });
            c1899970zQu.LIZ(AppCompatActivity.class, new InterfaceC1899980zQv() { // from class: X.0zQx
                @Override // X.InterfaceC1899980zQv
                public final /* synthetic */ boolean isMainThread() {
                    return false;
                }

                @Override // X.InterfaceC1899980zQv
                public final void LIZ(Object obj) throws SecurityException {
                    List listEmptyList;
                    FragmentActivity p0 = (FragmentActivity) obj;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    MemoryUtils memoryUtils = this.LIZ;
                    memoryUtils.getClass();
                    C1900010zQy c1900010zQy = memoryUtils.LJIIJJI;
                    C1900020zQz c1900020zQzLIZ = c1900010zQy.LIZ(p0, false);
                    if (c1900020zQzLIZ != null) {
                        synchronized (c1900020zQzLIZ) {
                            if (c1900020zQzLIZ.LIZ.isEmpty()) {
                                listEmptyList = Collections.emptyList();
                            } else {
                                listEmptyList = new ArrayList(c1900020zQzLIZ.LIZ.keySet());
                                c1900020zQzLIZ.LIZ.clear();
                            }
                        }
                        c1900010zQy.LIZJ(c1900020zQzLIZ);
                    } else {
                        listEmptyList = Collections.emptyList();
                    }
                    Intrinsics.checkNotNullExpressionValue(listEmptyList, "getFragmentsAndRemove(...)");
                    Iterator it = listEmptyList.iterator();
                    while (it.hasNext()) {
                        C1899940zQr.LIZ.LIZJ(it.next());
                    }
                    FragmentManager supportFragmentManager = p0.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    memoryUtils.LIZIZ(supportFragmentManager);
                }
            });
        }
        if (C1901600zTX.LJFF()) {
            c1899970zQu.LIZ(LifecycleOwner.class, new InterfaceC1899980zQv() { // from class: X.0zTI
                @Override // X.InterfaceC1899980zQv
                public final /* synthetic */ boolean isMainThread() {
                    return false;
                }

                @Override // X.InterfaceC1899980zQv
                public final void LIZ(Object obj) {
                    Field field;
                    LifecycleOwner p0 = (LifecycleOwner) obj;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    MemoryUtils memoryUtils = this.LIZ;
                    memoryUtils.getClass();
                    Lifecycle lifecycle = p0.getLifecycle();
                    if ((lifecycle instanceof LifecycleRegistry) && (field = (Field) memoryUtils.LIZLLL.getValue()) != null) {
                        C1901530zTQ c1901530zTQLIZJ = memoryUtils.LIZJ();
                        ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(memoryUtils, 374);
                        c1901530zTQLIZJ.getClass();
                        C1901530zTQ.LIZJ(lifecycle, field, aLambdaS921S0100000_37);
                    }
                }
            });
        }
        if (C1901600zTX.LJIIIIZZ()) {
            final ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(this, 377);
            c1899970zQu.LIZ(ViewModel.class, new InterfaceC1899980zQv(aLambdaS921S0100000_37) { // from class: X.0zTV
                public final /* synthetic */ Function1 LIZ;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS921S0100000_37, "function");
                    this.LIZ = aLambdaS921S0100000_37;
                }

                @Override // X.InterfaceC1899980zQv
                public final /* synthetic */ void LIZ(Object obj) {
                    this.LIZ.invoke(obj);
                }

                @Override // X.InterfaceC1899980zQv
                public final /* synthetic */ boolean isMainThread() {
                    return false;
                }
            });
            c1899970zQu.LIZ(ViewModelStoreOwner.class, new InterfaceC1899980zQv() { // from class: X.0zTK
                @Override // X.InterfaceC1899980zQv
                public final /* synthetic */ boolean isMainThread() {
                    return false;
                }

                @Override // X.InterfaceC1899980zQv
                public final void LIZ(Object obj) {
                    ViewModelStoreOwner p0 = (ViewModelStoreOwner) obj;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    MemoryUtils memoryUtils = this.LIZ;
                    memoryUtils.getClass();
                    if (!(p0 instanceof Fragment)) {
                        ViewModelStore viewModelStore = p0.getViewModelStore();
                        Field field = (Field) memoryUtils.LJIIIIZZ.getValue();
                        if (field != null) {
                            C1901530zTQ c1901530zTQLIZJ = memoryUtils.LIZJ();
                            ALambdaS921S0100000_37 aLambdaS921S0100000_372 = new ALambdaS921S0100000_37(memoryUtils, 376);
                            c1901530zTQLIZJ.getClass();
                            C1901530zTQ.LIZJ(viewModelStore, field, aLambdaS921S0100000_372);
                        }
                        C1901620zTZ c1901620zTZ = (C1901620zTZ) memoryUtils.LJIIIZ.getValue();
                        if (c1901620zTZ != null) {
                            AtomicInteger atomicInteger = c1901620zTZ.LIZ.get();
                            if (atomicInteger == null) {
                                atomicInteger = new AtomicInteger();
                                c1901620zTZ.LIZ.set(atomicInteger);
                            }
                            atomicInteger.incrementAndGet();
                            try {
                                viewModelStore.clear();
                            } finally {
                                AtomicInteger atomicInteger2 = c1901620zTZ.LIZ.get();
                                if (atomicInteger2 != null) {
                                    atomicInteger2.decrementAndGet();
                                }
                            }
                        }
                    }
                }
            });
            c1899970zQu.LIZ(LiveData.class, new InterfaceC1899980zQv() { // from class: X.0zTJ
                @Override // X.InterfaceC1899980zQv
                public final /* synthetic */ boolean isMainThread() {
                    return false;
                }

                @Override // X.InterfaceC1899980zQv
                public final void LIZ(Object p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    MemoryUtils memoryUtils = this.LIZ;
                    memoryUtils.getClass();
                    Field field = (Field) memoryUtils.LJ.getValue();
                    if (field != null) {
                        C1901530zTQ c1901530zTQLIZJ = memoryUtils.LIZJ();
                        ALambdaS921S0100000_37 aLambdaS921S0100000_372 = new ALambdaS921S0100000_37(memoryUtils, 375);
                        c1901530zTQLIZJ.getClass();
                        C1901530zTQ.LIZJ(p0, field, aLambdaS921S0100000_372);
                    }
                }
            });
        }
        if (C1901600zTX.LJII()) {
            c1899970zQu.LIZ(View.class, new InterfaceC1899980zQv() { // from class: X.0zTO
                @Override // X.InterfaceC1899980zQv
                public final /* synthetic */ boolean isMainThread() {
                    return false;
                }

                @Override // X.InterfaceC1899980zQv
                public final void LIZ(Object p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    MemoryUtils memoryUtils = this.LIZ;
                    memoryUtils.getClass();
                    Field field = (Field) memoryUtils.LIZJ.getValue();
                    if (field != null) {
                        C1901530zTQ c1901530zTQLIZJ = memoryUtils.LIZJ();
                        AFLambdaS395S0000000_37 func = AFLambdaS395S0000000_37.get$arr$(74);
                        c1901530zTQLIZJ.getClass();
                        Intrinsics.checkNotNullParameter(func, "func");
                        try {
                            field.setAccessible(true);
                            field.set(p0, func.invoke(field.get(p0)));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem.cla7", "sefofie", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }
            });
            c1899970zQu.LIZ(Activity.class, new InterfaceC1899980zQv() { // from class: X.0zQw
                @Override // X.InterfaceC1899980zQv
                public final /* synthetic */ boolean isMainThread() {
                    return false;
                }

                @Override // X.InterfaceC1899980zQv
                public final void LIZ(Object obj) {
                    List listEmptyList;
                    Activity p0 = (Activity) obj;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    MemoryUtils memoryUtils = this.LIZ;
                    memoryUtils.getClass();
                    C1900010zQy c1900010zQy = memoryUtils.LJIIJJI;
                    C1900020zQz c1900020zQzLIZ = c1900010zQy.LIZ(p0, false);
                    if (c1900020zQzLIZ != null) {
                        synchronized (c1900020zQzLIZ) {
                            if (c1900020zQzLIZ.LIZIZ.isEmpty()) {
                                listEmptyList = Collections.emptyList();
                            } else {
                                listEmptyList = new ArrayList(c1900020zQzLIZ.LIZIZ.keySet());
                                c1900020zQzLIZ.LIZIZ.clear();
                            }
                        }
                        c1900010zQy.LIZJ(c1900020zQzLIZ);
                    } else {
                        listEmptyList = Collections.emptyList();
                    }
                    Intrinsics.checkNotNullExpressionValue(listEmptyList, "getViewsAndRemove(...)");
                    Iterator it = listEmptyList.iterator();
                    while (it.hasNext()) {
                        C1899940zQr.LIZ.LIZJ(it.next());
                    }
                }
            });
            c1899970zQu.LIZ(ViewGroup.class, new InterfaceC1899980zQv() { // from class: X.0zQn
                @Override // X.InterfaceC1899980zQv
                public final /* synthetic */ boolean isMainThread() {
                    return true;
                }

                @Override // X.InterfaceC1899980zQv
                public final void LIZ(Object obj) {
                    ViewGroup p0 = (ViewGroup) obj;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    MemoryUtils memoryUtils = this.LIZ;
                    memoryUtils.getClass();
                    if (!(p0 instanceof RecyclerView)) {
                        int childCount = p0.getChildCount();
                        for (int i = 0; i < childCount; i++) {
                            memoryUtils.LIZIZ.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(p0, i));
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(p0);
                    }
                }
            });
            c1899970zQu.LIZ(RecyclerView.class, new InterfaceC1899980zQv() { // from class: X.0zQh
                @Override // X.InterfaceC1899980zQv
                public final /* synthetic */ boolean isMainThread() {
                    return true;
                }

                @Override // X.InterfaceC1899980zQv
                public final void LIZ(Object obj) {
                    RecyclerView p0 = (RecyclerView) obj;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    this.LIZ.getClass();
                    p0.setAdapter(null);
                }
            });
        }
        c1899970zQu.LIZ(C1899780zQb.class, new InterfaceC1899980zQv() { // from class: X.0zQg
            @Override // X.InterfaceC1899980zQv
            public final /* synthetic */ boolean isMainThread() {
                return false;
            }

            @Override // X.InterfaceC1899980zQv
            public final void LIZ(Object obj) {
                C1899780zQb p0 = (C1899780zQb) obj;
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.LIZ.getClass();
                if (p0.size() > 0) {
                    Iterator it = p0.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    ArrayList arrayList = new ArrayList();
                    while (it.hasNext()) {
                        Object key = ((Map.Entry) it.next()).getKey();
                        if (key != null) {
                            arrayList.add(key);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        p0.LIZLLL(it2.next());
                    }
                }
            }
        });
        c1899970zQu.LIZ(List.class, new InterfaceC1899980zQv() { // from class: X.0zTT
            @Override // X.InterfaceC1899980zQv
            public final /* synthetic */ boolean isMainThread() {
                return false;
            }

            @Override // X.InterfaceC1899980zQv
            public final void LIZ(Object obj) {
                List p0 = (List) obj;
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.LIZ.getClass();
                p0.clear();
            }
        });
        c1899970zQu.LIZ(Map.class, new InterfaceC1899980zQv() { // from class: X.0zTS
            @Override // X.InterfaceC1899980zQv
            public final /* synthetic */ boolean isMainThread() {
                return false;
            }

            @Override // X.InterfaceC1899980zQv
            public final void LIZ(Object obj) {
                Map p0 = (Map) obj;
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.LIZ.getClass();
                p0.clear();
            }
        });
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0zTM
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (activity instanceof AppCompatActivity) {
                    this.a.LIZLLL((AppCompatActivity) activity);
                }
            }
        });
    }

    public final void LIZ(Class<?> fieldClazz, Object obj) {
        Intrinsics.checkNotNullParameter(fieldClazz, "fieldClazz");
        Intrinsics.checkNotNullParameter(obj, "obj");
        LIZJ().LIZIZ(obj, fieldClazz, new ALambdaS921S0100000_37(this, 372));
    }

    public final void LJ(AppCompatActivity appCompatActivity, FragmentManager fragmentManager) {
        List<Fragment> fragments = fragmentManager.getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            this.LJIIJJI.LIZIZ(appCompatActivity, fragment);
            if (fragment.getHost() != null) {
                FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                LJ(appCompatActivity, childFragmentManager);
            }
        }
    }
}
