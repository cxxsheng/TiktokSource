package com.ss.ugc.android.cachalot.common.async.core;

import X.C0Z4P;
import X.C1EKV;
import X.C2291491Efw;
import X.C2295431EmI;
import X.C2295441EmJ;
import X.C2295481EmN;
import X.C704002iB;
import X.C895330Yxc;
import X.InterfaceC2289571Ecq;
import X.InterfaceC2295451EmK;
import X.InterfaceC2295461EmL;
import X.InterfaceC2295471EmM;
import X.InterfaceC2295641Emd;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.NestedScrollingChild;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.cachalot.api.TaskInfo;
import com.ss.ugc.android.cachalot.common.abtest.experiment.AsyncFixAB;
import com.ss.ugc.android.cachalot.common.abtest.experiment.SearchAsyncRenderOpt;
import com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy;
import com.ss.ugc.android.cachalot.core.async.IPreloadResultListener;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS271S0300000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class AsyncCacheExtension<T> extends RecyclerView.ViewCacheExtension implements InterfaceC2289571Ecq {
    public final RecyclerView LIZ;
    public final InterfaceC2295471EmM<T> LIZIZ;
    public final Function0<Boolean> LIZJ;
    public IAsyncPrefetchStrategy LIZLLL;
    public final Function2<Integer, Future<C2295481EmN<RecyclerView.ViewHolder>>, Unit> LJ;
    public final String LJFF;
    public final Map<T, C2295431EmI<T>> LJI;
    public InterfaceC2295451EmK LJII;
    public IPreloadResultListener LJIIIIZZ;
    public final C2295441EmJ LJIIIZ;
    public RecyclerView.Recycler LJIIJ;

    public final C2295431EmI<T> LIZJ(int i) {
        T tLJFF = this.LIZIZ.LJFF(i);
        if (tLJFF != null) {
            return this.LJI.get(tLJFF);
        }
        return null;
    }

    public final void LIZIZ(Collection<Integer> preloadPositions) {
        Intrinsics.checkNotNullParameter(preloadPositions, "preloadPositions");
        Integer num = (Integer) CollectionsKt___CollectionsKt.minOrNull((Iterable) preloadPositions);
        Integer num2 = (Integer) CollectionsKt___CollectionsKt.maxOrNull((Iterable) preloadPositions);
        if (num != null && num2 != null) {
            ALambdaS271S0300000_49 aLambdaS271S0300000_49 = new ALambdaS271S0300000_49((AsyncCacheExtension) this, num, num2, (Integer) 49);
            Map<T, C2295431EmI<T>> cachedViewHolder = this.LJI;
            Intrinsics.checkNotNullExpressionValue(cachedViewHolder, "cachedViewHolder");
            aLambdaS271S0300000_49.invoke(cachedViewHolder);
        }
    }

    @Override // X.InterfaceC2289571Ecq
    public final boolean LIZ(int i) {
        Future<C2295481EmN<RecyclerView.ViewHolder>> future;
        Future<C2295481EmN<RecyclerView.ViewHolder>> future2;
        C2295431EmI<T> c2295431EmILIZJ = LIZJ(i);
        C2295431EmI<T> c2295431EmIRemove = null;
        if (c2295431EmILIZJ != null) {
            InterfaceC2295471EmM<T> interfaceC2295471EmM = this.LIZIZ;
            if (interfaceC2295471EmM.LJLLL(c2295431EmILIZJ.LIZJ, interfaceC2295471EmM.LJFF(i))) {
                Future<C2295481EmN<RecyclerView.ViewHolder>> future3 = c2295431EmILIZJ.LJI;
                if ((future3 == null || !future3.isCancelled()) && ((future = c2295431EmILIZJ.LJI) == null || !future.isDone() || ((future2 = c2295431EmILIZJ.LJI) != null && future2.get(0L, TimeUnit.MILLISECONDS) != null))) {
                    return true;
                }
                T tLJFF = this.LIZIZ.LJFF(i);
                if (tLJFF != null) {
                    c2295431EmIRemove = this.LJI.remove(tLJFF);
                }
                LIZLLL(c2295431EmIRemove, true);
                return false;
            }
        }
        if (this.LJIIJ == null) {
            try {
                this.LJIIJ = C2291491Efw.LIZJ(this.LIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.asy.co.asy1", "gscr4orhidorcacholfopos", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        RecyclerView.Recycler recycler = this.LJIIJ;
        if (recycler == null || C2291491Efw.LIZLLL(i, recycler) == null) {
            return false;
        }
        return true;
    }

    public final void LIZLLL(C2295431EmI<T> c2295431EmI, boolean z) {
        RecyclerView.ViewHolder viewHolder;
        RecyclerView.Adapter adapter;
        IPreloadResultListener iPreloadResultListener;
        if (c2295431EmI != null && (viewHolder = c2295431EmI.LJFF) != null) {
            TaskInfo taskInfo = c2295431EmI.LJ;
            if (taskInfo != null && (iPreloadResultListener = this.LJIIIIZZ) != null) {
                iPreloadResultListener.onCacheRecycled(taskInfo);
            }
            Map<Integer, Boolean> map = C895330Yxc.LIZ;
            ((ConcurrentHashMap) C895330Yxc.LIZ).remove(Integer.valueOf(viewHolder.itemView.hashCode()));
            try {
                boolean z2 = AsyncFixAB.LIZIZ;
                if (z2 && c2295431EmI.LJIIIIZZ.get() && (adapter = this.LIZ.getAdapter()) != null) {
                    adapter.onViewRecycled(viewHolder);
                }
                if (z) {
                    if (((Boolean) SearchAsyncRenderOpt.LIZ.getValue()).booleanValue()) {
                        if (c2295431EmI.LJIIIZ.get()) {
                            this.LIZ.getRecycledViewPool().putRecycledView(viewHolder);
                        }
                    } else if (z2 && (!c2295431EmI.LJIIIIZZ.get() || c2295431EmI.LJIIIZ.get())) {
                        this.LIZ.getRecycledViewPool().putRecycledView(viewHolder);
                    } else {
                        this.LIZ.getRecycledViewPool().putRecycledView(viewHolder);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.asy.co.asy1", "rec14ca", "java/lang/Exception", ProfileManager.VERSION);
                C0Z4P.LJFF(e);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ViewCacheExtension
    public final View getViewForPositionAndType(RecyclerView.Recycler recycler, int i, int i2) throws IllegalAccessException, IllegalArgumentException {
        C2295431EmI<Object> c2295431EmIRemove;
        TaskInfo taskInfo;
        long jTimeout;
        String strValueOf;
        InterfaceC2295461EmL interfaceC2295461EmL;
        Boolean boolValueOf;
        String strValueOf2;
        InterfaceC2295461EmL interfaceC2295461EmL2;
        String strValueOf3;
        InterfaceC2295461EmL interfaceC2295461EmL3;
        RecyclerView.LayoutParams layoutParamsLIZIZ;
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        String str;
        String string;
        String strValueOf4;
        InterfaceC2295461EmL interfaceC2295461EmL4;
        T tLJFF;
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        T tLJFF2 = this.LIZIZ.LJFF(i);
        if (tLJFF2 != null) {
            c2295431EmIRemove = this.LJI.remove(tLJFF2);
        } else {
            c2295431EmIRemove = null;
        }
        if (c2295431EmIRemove == null && !this.LJIIIZ.LIZ.isEmpty() && (tLJFF = this.LIZIZ.LJFF(i)) != null) {
            C2295441EmJ c2295441EmJ = this.LJIIIZ;
            c2295441EmJ.getClass();
            c2295431EmIRemove = c2295441EmJ.LIZ.remove(tLJFF);
            if (c2295431EmIRemove != null) {
                c2295431EmIRemove.LIZ = i;
                RecyclerView.ViewHolder viewHolder = c2295431EmIRemove.LJFF;
                if (viewHolder != null) {
                    C2291491Efw.LJFF(i, viewHolder);
                }
            } else {
                c2295431EmIRemove = null;
            }
        }
        if (!(c2295431EmIRemove instanceof C2295431EmI)) {
            c2295431EmIRemove = null;
        }
        if (c2295431EmIRemove == null) {
            return null;
        }
        if (!c2295431EmIRemove.LJIIJJI.get()) {
            Map<Integer, Boolean> map = C895330Yxc.LIZ;
            RecyclerView recyclerView = this.LIZ;
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            taskInfo = (TaskInfo) C895330Yxc.LIZ(recyclerView).get(Integer.valueOf(i));
        } else {
            taskInfo = c2295431EmIRemove.LJ;
        }
        if (c2295431EmIRemove.LIZIZ != i2) {
            if (taskInfo != null) {
                taskInfo.LJIIIZ = "[CacheExt] ViewType mismatch";
            }
            return null;
        }
        T tLJFF3 = this.LIZIZ.LJFF(i);
        if (!this.LIZIZ.LJLLL(c2295431EmIRemove.LIZJ, tLJFF3)) {
            if (taskInfo != null) {
                taskInfo.LJIIIZ = "[CacheExt] dirty data";
            }
            return null;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        Future<C2295481EmN<RecyclerView.ViewHolder>> future = c2295431EmIRemove.LJI;
        if (future == null) {
            if (taskInfo != null) {
                taskInfo.LJIIIZ = "[CacheExt] future == null";
            }
            return null;
        }
        Long l = c2295431EmIRemove.LIZLLL;
        if (l != null) {
            jTimeout = l.longValue();
        } else {
            jTimeout = this.LIZLLL.timeout();
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        try {
            try {
                if (!c2295431EmIRemove.LJII.get()) {
                    if (taskInfo != null) {
                        taskInfo.LJIIIZ = "[CacheExt] !cache.isTaskStarted";
                    }
                    future.cancel(true);
                    this.LJ.invoke(Integer.valueOf(System.identityHashCode(tLJFF3)), future);
                    Object adapter = this.LIZ.getAdapter();
                    if (!(adapter instanceof C1EKV) || !(tLJFF3 instanceof FeedStructModel) || (strValueOf4 = ((C1EKV) adapter).LJJ((FeedStructModel) tLJFF3)) == null) {
                        strValueOf4 = String.valueOf(i2);
                    }
                    InterfaceC2295451EmK interfaceC2295451EmK = this.LJII;
                    if (interfaceC2295451EmK != null) {
                        interfaceC2295451EmK.LIZ(jUptimeMillis2, SystemClock.uptimeMillis() - jUptimeMillis2, strValueOf4);
                    }
                    NestedScrollingChild nestedScrollingChild = this.LIZ;
                    if (nestedScrollingChild instanceof InterfaceC2295461EmL) {
                        interfaceC2295461EmL4 = (InterfaceC2295461EmL) nestedScrollingChild;
                    } else {
                        interfaceC2295461EmL4 = null;
                    }
                    if (interfaceC2295461EmL4 != null) {
                        interfaceC2295461EmL4.LJIIIZ(SystemClock.uptimeMillis() - jUptimeMillis2);
                        return null;
                    }
                    return null;
                }
                C2295481EmN<RecyclerView.ViewHolder> c2295481EmN = future.get(jTimeout, TimeUnit.MILLISECONDS);
                Intrinsics.checkNotNullExpressionValue(c2295481EmN, "get(...)");
                C2295481EmN<RecyclerView.ViewHolder> c2295481EmN2 = c2295481EmN;
                this.LJ.invoke(Integer.valueOf(System.identityHashCode(tLJFF3)), future);
                Object adapter2 = this.LIZ.getAdapter();
                if (!(adapter2 instanceof C1EKV) || !(tLJFF3 instanceof FeedStructModel) || (strValueOf3 = ((C1EKV) adapter2).LJJ((FeedStructModel) tLJFF3)) == null) {
                    strValueOf3 = String.valueOf(i2);
                }
                InterfaceC2295451EmK interfaceC2295451EmK2 = this.LJII;
                if (interfaceC2295451EmK2 != null) {
                    interfaceC2295451EmK2.LIZ(jUptimeMillis2, SystemClock.uptimeMillis() - jUptimeMillis2, strValueOf3);
                }
                NestedScrollingChild nestedScrollingChild2 = this.LIZ;
                if (nestedScrollingChild2 instanceof InterfaceC2295461EmL) {
                    interfaceC2295461EmL3 = (InterfaceC2295461EmL) nestedScrollingChild2;
                } else {
                    interfaceC2295461EmL3 = null;
                }
                if (interfaceC2295461EmL3 != null) {
                    interfaceC2295461EmL3.LJIIIZ(SystemClock.uptimeMillis() - jUptimeMillis2);
                }
                int i3 = c2295481EmN2.LIZIZ;
                if (i3 != 0) {
                    if (i3 == 1) {
                        if (taskInfo != null) {
                            Exception exc = c2295481EmN2.LIZJ;
                            if (exc == null || (string = exc.getMessage()) == null) {
                                Exception exc2 = c2295481EmN2.LIZJ;
                                if (exc2 != null) {
                                    string = exc2.toString();
                                } else {
                                    string = null;
                                }
                            }
                            taskInfo.LJIIIIZZ = string;
                        }
                        Exception exc3 = c2295481EmN2.LIZJ;
                        if (!(exc3 instanceof TimeoutException)) {
                            C0Z4P.LJFF(exc3);
                            return null;
                        }
                        return null;
                    }
                    return null;
                }
                try {
                    RecyclerView.ViewHolder viewHolder2 = c2295431EmIRemove.LJFF;
                    if (viewHolder2 == null) {
                        if (taskInfo != null) {
                            str = taskInfo.LJIIIZ;
                        } else {
                            str = null;
                        }
                        if (str == null && taskInfo != null) {
                            taskInfo.LJIIIZ = "[CacheExt] ViewHolder is null";
                            return null;
                        }
                        return null;
                    }
                    View itemView = viewHolder2.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
                    if (layoutParams == null) {
                        RecyclerView recyclerView2 = this.LIZ;
                        Intrinsics.checkNotNullParameter(recyclerView2, "<this>");
                        if (C2291491Efw.LJFF == null) {
                            C2291491Efw.LJFF = C704002iB.LIZIZ(recyclerView2, "generateDefaultLayoutParams", new Class[0]);
                        }
                        Method method = C2291491Efw.LJFF;
                        if (method != null) {
                            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, recyclerView2, new Object[0]);
                        } else {
                            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
                        }
                        if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof RecyclerView.LayoutParams) {
                            layoutParamsLIZIZ = (RecyclerView.LayoutParams) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                        } else {
                            layoutParamsLIZIZ = null;
                        }
                        Intrinsics.checkNotNull(layoutParamsLIZIZ, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, layoutParamsLIZIZ);
                    } else if (!C2291491Efw.LIZ(this.LIZ, layoutParams)) {
                        layoutParamsLIZIZ = C2291491Efw.LIZIZ(this.LIZ, layoutParams);
                        Intrinsics.checkNotNull(layoutParamsLIZIZ, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, layoutParamsLIZIZ);
                    } else {
                        layoutParamsLIZIZ = (RecyclerView.LayoutParams) layoutParams;
                    }
                    Intrinsics.checkNotNullParameter(layoutParamsLIZIZ, "<this>");
                    if (C2291491Efw.LIZJ == null) {
                        C2291491Efw.LIZJ = C704002iB.LIZ(layoutParamsLIZIZ, "mViewHolder");
                    }
                    Field field = C2291491Efw.LIZJ;
                    if (field != null) {
                        field.set(layoutParamsLIZIZ, viewHolder2);
                    }
                    Map<Integer, Boolean> map2 = C895330Yxc.LIZ;
                    Set<Integer> set = C895330Yxc.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(viewHolder2.itemView.hashCode());
                    sb.append('@');
                    sb.append(viewHolder2.getPosition());
                    set.add(Integer.valueOf(StringBuilderCache.release(sb).hashCode()));
                    if (taskInfo != null) {
                        taskInfo.LJIIL = Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis);
                        return itemView;
                    }
                    return itemView;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.asy.co.asy1", "gvfoposandty", "java/lang/Exception", ProfileManager.VERSION);
                    if (taskInfo == null) {
                        return null;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[CacheExt] exception when success: ");
                    sb2.append(e.getMessage());
                    taskInfo.LJIIIIZZ = StringBuilderCache.release(sb2);
                    return null;
                }
            } catch (Throwable th) {
                this.LJ.invoke(Integer.valueOf(System.identityHashCode(tLJFF3)), future);
                Object adapter3 = this.LIZ.getAdapter();
                if (!(adapter3 instanceof C1EKV) || !(tLJFF3 instanceof FeedStructModel) || (strValueOf2 = ((C1EKV) adapter3).LJJ((FeedStructModel) tLJFF3)) == null) {
                    strValueOf2 = String.valueOf(i2);
                }
                InterfaceC2295451EmK interfaceC2295451EmK3 = this.LJII;
                if (interfaceC2295451EmK3 != null) {
                    interfaceC2295451EmK3.LIZ(jUptimeMillis2, SystemClock.uptimeMillis() - jUptimeMillis2, strValueOf2);
                }
                NestedScrollingChild nestedScrollingChild3 = this.LIZ;
                if (nestedScrollingChild3 instanceof InterfaceC2295461EmL) {
                    interfaceC2295461EmL2 = (InterfaceC2295461EmL) nestedScrollingChild3;
                } else {
                    interfaceC2295461EmL2 = null;
                }
                if (interfaceC2295461EmL2 != null) {
                    interfaceC2295461EmL2.LJIIIZ(SystemClock.uptimeMillis() - jUptimeMillis2);
                }
                throw th;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.u.a.cac.com.asy.co.asy1", "gvfoposandty", "java/lang/Exception", ProfileManager.VERSION);
            try {
                future.cancel(true);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.u.a.cac.com.asy.co.asy1", "gvfoposandty", "java/lang/Exception", ProfileManager.VERSION);
            }
            Iterator<T> it = this.LJI.values().iterator();
            while (it.hasNext()) {
                C2295431EmI c2295431EmI = (C2295431EmI) it.next();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("AsyncCacheExtension getViewForPositionAndType: ");
                sb3.append(c2295431EmI.LIZ);
                sb3.append(' ');
                Future<C2295481EmN<RecyclerView.ViewHolder>> future2 = c2295431EmI.LJI;
                if (future2 != null) {
                    boolValueOf = Boolean.valueOf(future2.isDone());
                } else {
                    boolValueOf = null;
                }
                sb3.append(boolValueOf);
                StringBuilderCache.release(sb3);
            }
            if (taskInfo != null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("timeout: ");
                sb4.append(jTimeout);
                taskInfo.LJIIIZ = StringBuilderCache.release(sb4);
            }
            this.LJ.invoke(Integer.valueOf(System.identityHashCode(tLJFF3)), future);
            Object adapter4 = this.LIZ.getAdapter();
            if (!(adapter4 instanceof C1EKV) || !(tLJFF3 instanceof FeedStructModel) || (strValueOf = ((C1EKV) adapter4).LJJ((FeedStructModel) tLJFF3)) == null) {
                strValueOf = String.valueOf(i2);
            }
            InterfaceC2295451EmK interfaceC2295451EmK4 = this.LJII;
            if (interfaceC2295451EmK4 != null) {
                interfaceC2295451EmK4.LIZ(jUptimeMillis2, SystemClock.uptimeMillis() - jUptimeMillis2, strValueOf);
            }
            NestedScrollingChild nestedScrollingChild4 = this.LIZ;
            if (nestedScrollingChild4 instanceof InterfaceC2295461EmL) {
                interfaceC2295461EmL = (InterfaceC2295461EmL) nestedScrollingChild4;
            } else {
                interfaceC2295461EmL = null;
            }
            if (interfaceC2295461EmL != null) {
                interfaceC2295461EmL.LJIIIZ(SystemClock.uptimeMillis() - jUptimeMillis2);
                return null;
            }
            return null;
        }
    }

    public AsyncCacheExtension(RecyclerView recyclerView, InterfaceC2295641Emd dataManager, Function0 isViewValid, IAsyncPrefetchStrategy preloadStrategy, Function2 releaseFuture) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(isViewValid, "isViewValid");
        Intrinsics.checkNotNullParameter(preloadStrategy, "preloadStrategy");
        Intrinsics.checkNotNullParameter(releaseFuture, "releaseFuture");
        this.LIZ = recyclerView;
        this.LIZIZ = dataManager;
        this.LIZJ = isViewValid;
        this.LIZLLL = preloadStrategy;
        this.LJ = releaseFuture;
        this.LJFF = "AsyncCacheExtension";
        this.LJI = Collections.synchronizedMap(new IdentityHashMap());
        this.LJIIIZ = new C2295441EmJ(recyclerView);
    }
}
