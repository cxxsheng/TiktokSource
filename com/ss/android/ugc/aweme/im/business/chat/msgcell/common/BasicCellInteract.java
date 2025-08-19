package com.ss.android.ugc.aweme.im.business.chat.msgcell.common;

import X.AbstractC1705730uNc;
import X.AbstractC1705740uNd;
import X.C05I4;
import X.C0MLT;
import X.C0MPV;
import X.C0MXR;
import X.C1702440uIJ;
import X.C1704110uL0;
import X.C1704980uMP;
import X.C1710800uVn;
import X.C1866710yZG;
import X.C581680Mkt;
import X.C632220OkD;
import X.InterfaceC1706810uPM;
import X.InterfaceC1710610uVU;
import X.InterfaceC1710700uVd;
import X.InterfaceC1710710uVe;
import android.content.Context;
import android.os.Handler;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.bullet.abmock.IMBulletScrollFpsOptimize;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic.ContainerFactory;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.DI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS178S0101000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public abstract class BasicCellInteract implements InterfaceC1706810uPM, DI {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final InjectionAware a;
    public final C0MXR<?> b;
    public final List<InterfaceC1710700uVd<?>> c;
    public final CopyOnWriteArrayList<C581680Mkt<C05I4>> d;
    public int e;
    public final ReadOnlyProperty f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final AtomicBoolean f10485m;
    public final AtomicBoolean n;
    public final AtomicBoolean o;
    public final Object p;

    public abstract C1704980uMP<C0MXR<? extends BaseContent>> LJIJ();

    public void LJJ() {
    }

    @Override // X.InterfaceC1706810uPM
    public final C0MXR<?> LJIIIIZZ() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.a;
    }

    public AbstractC1705740uNd LJIIJ() {
        return new C0MLT();
    }

    public AbstractC1705730uNc LJIIJJI() {
        return new C1704110uL0();
    }

    public final Context LJIILLIIL() {
        return (Context) this.g.getValue();
    }

    public final CellInteractionController LJIIZILJ() {
        return (CellInteractionController) this.f.getValue(this, q[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BasicCellInteract.class, "interactionController", "getInteractionController()Lcom/ss/android/ugc/aweme/im/business/chat/msgcell/common/CellInteractionController;", 0);
        Reflection.property1(propertyReference1Impl);
        q = new KProperty[]{propertyReference1Impl};
    }

    public final void onCreate() {
        if (!this.l) {
            Iterator<InterfaceC1710700uVd<?>> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().onCreate();
            }
            this.l = true;
        }
    }

    public final void onDestroy() {
        Iterator<InterfaceC1710700uVd<?>> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
    }

    @Override // X.InterfaceC1706810uPM
    public final int getType() {
        int i = this.e;
        if (i == -1) {
            Integer numLIZIZ = C1702440uIJ.LIZ.LIZIZ(this.b);
            if (numLIZIZ != null) {
                return numLIZIZ.intValue();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can't find type for ");
            sb.append(this.b);
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
        return i;
    }

    public final void LJIIL() {
        if (((ArrayList) this.c).size() != this.d.size() && !C1710800uVn.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("state and cell size not match, allCell = ");
            sb.append(((ArrayList) this.c).size());
            sb.append(", states size = ");
            sb.append(this.d.size());
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
    }

    public final void LJIILJJIL() {
        C0MPV.LIZ("Cell/fillStates", "", new ALambdaS865S0100000_34(this, 403));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("after fillStates, size is ");
        sb.append(this.d.size());
        sb.append(", interact = ");
        sb.append(this);
        sb.append(" thread=");
        sb.append(ThreadMethodProxy.currentThread().getName());
        IMLog.i("Cell/FindNotMatchCrash", StringBuilderCache.release(sb));
    }

    public final void LJIJJLI() {
        IMBulletScrollFpsOptimize.LIZ.getClass();
        if (IMBulletScrollFpsOptimize.LIZ()) {
            if (this.f10485m.compareAndSet(false, true)) {
                try {
                    C0MPV.LIZ("CellPerf/fillStates", "", new ALambdaS865S0100000_34(this, 405));
                    LJJ();
                } finally {
                    this.o.compareAndSet(false, true);
                }
            }
            while (!this.o.get()) {
            }
            return;
        }
        if (this.f10485m.compareAndSet(false, true)) {
            C0MPV.LIZ("CellPerf/fillStates", "", new ALambdaS865S0100000_34(this, 406));
            LJJ();
        }
        if (C1710800uVn.LIZ()) {
            while (!this.o.get()) {
            }
        }
    }

    public final void LJJI() {
        this.d.clear();
        CopyOnWriteArrayList<C581680Mkt<C05I4>> copyOnWriteArrayList = this.d;
        List<InterfaceC1710700uVd<?>> list = this.c;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            InterfaceC1710700uVd interfaceC1710700uVd = (InterfaceC1710700uVd) it.next();
            List<Long> list2 = ImDropMonitor.LIZ;
            arrayList.add(ImDropMonitor.LJ(ActionType.CELL_FILL_STATES, new ALambdaS865S0100000_34(interfaceC1710700uVd, (InterfaceC1710700uVd<?>) 410), new ALambdaS865S0100000_34(interfaceC1710700uVd, (InterfaceC1710700uVd<?>) 411)));
        }
        copyOnWriteArrayList.addAll(arrayList);
    }

    public final void LJIL() {
        IMBulletScrollFpsOptimize.LIZ.getClass();
        if (IMBulletScrollFpsOptimize.LIZ()) {
            if (this.f10485m.compareAndSet(false, true)) {
                try {
                    C0MPV.LIZ("CellPerf/fillStates", "", new ALambdaS865S0100000_34(this, 407));
                    LJJ();
                } finally {
                    this.o.compareAndSet(false, true);
                }
            }
            while (!this.o.get()) {
            }
            return;
        }
        try {
            if (this.f10485m.compareAndSet(false, true)) {
                C0MPV.LIZ("CellPerf/fillStates", "", new ALambdaS865S0100000_34(this, 408));
                LJJ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.BasicCellInteract", "initWithProtect", "java/lang/Exception", ProfileManager.VERSION);
            this.f10485m.set(false);
            this.o.set(false);
            String stackTraceString = Log.getStackTraceString(e);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_PROFILE_CELL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getClass());
            sb.append(" init error, \n ");
            sb.append(stackTraceString);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            C1866710yZG.LJFF("im_refresh", MapsKt__MapsKt.mutableMapOf(new Pair("cell_error_stack", stackTraceString)));
        }
    }

    public final void LJIILIIL() {
        if (this.n.compareAndSet(false, true)) {
            ((ArrayList) this.c).clear();
            ArrayList arrayList = new ArrayList();
            AbstractC1705740uNd abstractC1705740uNdLJIIJ = LJIIJ();
            abstractC1705740uNdLJIIJ.LIZ();
            List<InterfaceC1710700uVd<?>> listLIZIZ = abstractC1705740uNdLJIIJ.LIZIZ();
            ((ArrayList) this.c).addAll(listLIZIZ);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                Class<?> clazz = ((InterfaceC1710710uVe) it.next()).getHolderProvider();
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                arrayList2.add(new ALambdaS899S0100000_15(clazz, (Class<?>) 782));
            }
            arrayList.addAll(arrayList2);
            Iterator it2 = ((ArrayList) this.c).iterator();
            int iHashCode = -1;
            while (it2.hasNext()) {
                iHashCode += it2.next().getClass().hashCode();
            }
            this.e = iHashCode;
            int type = getType();
            C0MXR<?> c0mxr = this.b;
            Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx<*>");
            int iLJIIIIZZ = ((SplitDataEx) c0mxr).LJIIIIZZ();
            ConcurrentHashMap<Integer, Integer> concurrentHashMap = C632220OkD.LIZIZ;
            if (concurrentHashMap.get(Integer.valueOf(type)) == null) {
                concurrentHashMap.put(Integer.valueOf(type), Integer.valueOf(iLJIIIIZZ));
            }
            C632220OkD.LIZ.put(Integer.valueOf(type), arrayList);
            int type2 = getType();
            ArrayList arrayList3 = new ArrayList();
            AbstractC1705730uNc abstractC1705730uNcLJIIJJI = LJIIJJI();
            abstractC1705730uNcLJIIJJI.LIZ();
            List<InterfaceC1710610uVU<?>> listLIZIZ2 = abstractC1705730uNcLJIIJJI.LIZIZ();
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ2, 10));
            Iterator<T> it3 = listLIZIZ2.iterator();
            while (it3.hasNext()) {
                arrayList4.add(ContainerFactory.LIZIZ(((InterfaceC1710610uVU) it3.next()).getHolderProvider()));
            }
            arrayList3.addAll(arrayList4);
            ContainerFactory.LIZ.put(Integer.valueOf(type2), arrayList3);
            IMLog.i("Cell/FindNotMatchCrash", "createCells size = " + ((ArrayList) this.c).size() + ", interact = " + this + ", thread=" + ThreadMethodProxy.currentThread().getName());
        }
    }

    public final <T extends InterfaceC1710700uVd<?>> T LJIJI(Class<T> cellClass) {
        Object next;
        Intrinsics.checkNotNullParameter(cellClass, "cellClass");
        Iterator it = ((ArrayList) this.c).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.getClass() == cellClass) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC1710700uVd)) {
            return null;
        }
        return (T) next;
    }

    public final <T extends InterfaceC1710700uVd<?>> T LJIJJ(Class<T> cellClass) {
        Object next;
        Intrinsics.checkNotNullParameter(cellClass, "cellClass");
        Iterator it = ((ArrayList) this.c).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (cellClass.isAssignableFrom(next.getClass())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC1710700uVd)) {
            return null;
        }
        return (T) next;
    }

    public final void LJIILL(int i) {
        C0MPV.LIZ("Cell/fillStates", "", new ALambdaS178S0101000_34(this, i, 7));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("after fillStates, size is ");
        sb.append(this.d.size());
        sb.append(", interact = ");
        sb.append(this);
        sb.append(" thread=");
        sb.append(ThreadMethodProxy.currentThread().getName());
        IMLog.i("Cell/FindNotMatchCrash", StringBuilderCache.release(sb));
    }

    public final void LJJIFFI(int i) {
        this.d.clear();
        CopyOnWriteArrayList<C581680Mkt<C05I4>> copyOnWriteArrayList = this.d;
        List<InterfaceC1710700uVd<?>> list = this.c;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            InterfaceC1710700uVd interfaceC1710700uVd = (InterfaceC1710700uVd) it.next();
            List<Long> list2 = ImDropMonitor.LIZ;
            arrayList.add(ImDropMonitor.LJ(ActionType.CELL_FILL_STATES, new ALambdaS865S0100000_34(interfaceC1710700uVd, (InterfaceC1710700uVd<?>) 412), new ALambdaS178S0101000_34(interfaceC1710700uVd, (InterfaceC1710700uVd<?>) i, 10)));
        }
        copyOnWriteArrayList.addAll(arrayList);
    }

    public BasicCellInteract(InjectionAware injectionAware, C0MXR<?> splitData) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(splitData, "splitData");
        this.a = injectionAware;
        this.b = splitData;
        this.c = new ArrayList();
        this.d = new CopyOnWriteArrayList<>();
        this.e = -1;
        this.f = injectionAware.LJIIIZ(this, CellInteractionController.class, null);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 402));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 404));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 401));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 409));
        this.k = LazyKt__LazyJVMKt.lazy((BasicCellInteract$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "BasicCellInteract$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.f10485m = new AtomicBoolean(false);
        this.n = new AtomicBoolean(false);
        this.o = new AtomicBoolean(false);
        this.p = new Object();
    }
}
