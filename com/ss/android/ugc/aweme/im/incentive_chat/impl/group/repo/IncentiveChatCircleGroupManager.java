package com.ss.android.ugc.aweme.im.incentive_chat.impl.group.repo;

import X.AbstractC1855080yGV;
import X.C1723450uqC;
import X.C1737530vCu;
import X.C1750190vXK;
import X.C1855100yGX;
import X.C1855160yGd;
import X.C1855490yHA;
import X.C1855500yHB;
import X.C1855520yHD;
import X.C1855540yHF;
import X.C1855560yHH;
import X.C1855610yHM;
import X.C20433414qf;
import X.InterfaceC1094950eUU;
import X.InterfaceC1754700veb;
import X.InterfaceC1855470yH8;
import X.InterfaceC785870UlS;
import Y.AComparatorS72S0000000_19;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.redpackincentive.IncentiveIconLogical2$observer$1;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.im.incentive_chat.api.group.DataUpdateSource;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.group.datasource.NetCircleGroupDataDataSource;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.group.repo.IncentiveChatCircleGroupManager;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IncentiveChatCircleGroupManager implements InterfaceC1754700veb {
    public static final C1855100yGX LJII = new AbstractC1855080yGV<IncentiveChatCircleGroupManager>() { // from class: X.0yGX
        @Override // X.AbstractC1855080yGV
        public final IncentiveChatCircleGroupManager LIZ() {
            return new IncentiveChatCircleGroupManager();
        }
    };
    public final ConcurrentHashMap<String, ConcurrentHashSet<InterfaceC1094950eUU>> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashSet<InterfaceC1094950eUU> LIZIZ = new ConcurrentHashSet<>();
    public final List<InterfaceC785870UlS> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC785870UlS[]{C1855500yHB.LIZ, NetCircleGroupDataDataSource.LIZ});
    public final ConcurrentHashSet<String> LIZLLL;
    public final ConcurrentHashSet<String> LJ;
    public final AtomicBoolean LJFF;
    public final C1855490yHA LJI;

    public final void LJIIIIZZ() {
        ThreadExtensionKt.LIZ(new ALambdaS867S0100000_36(this, 389));
    }

    @Override // X.InterfaceC1754700veb
    public final void LIZIZ() {
        C1855560yHH.LIZ("subscribe");
        C1855500yHB c1855500yHB = C1855500yHB.LIZ;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        C1855520yHD c1855520yHD = C1855500yHB.LJ;
        c20433414qfLIZ.LJJI(c1855520yHD);
        C1723450uqC.LIZ().LIZ(c1855520yHD);
        C1855490yHA listener = this.LJI;
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList<InterfaceC1855470yH8> copyOnWriteArrayList = C1855500yHB.LIZIZ;
        if (!copyOnWriteArrayList.contains(listener)) {
            copyOnWriteArrayList.add(listener);
        }
        NetCircleGroupDataDataSource netCircleGroupDataDataSource = NetCircleGroupDataDataSource.LIZ;
        C1855490yHA listener2 = this.LJI;
        netCircleGroupDataDataSource.getClass();
        Intrinsics.checkNotNullParameter(listener2, "listener");
        CopyOnWriteArrayList<InterfaceC1855470yH8> copyOnWriteArrayList2 = NetCircleGroupDataDataSource.LIZIZ;
        if (!copyOnWriteArrayList2.contains(listener2)) {
            copyOnWriteArrayList2.add(listener2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0yHA] */
    public IncentiveChatCircleGroupManager() {
        IMKevaConfig.Companion.getClass();
        ConcurrentHashSet<String> incentiveChatCircleGroupSet = C1750190vXK.LIZ().getIncentiveChatCircleGroupSet();
        this.LIZLLL = incentiveChatCircleGroupSet == null ? new ConcurrentHashSet<>() : incentiveChatCircleGroupSet;
        this.LJ = new ConcurrentHashSet<>();
        this.LJFF = new AtomicBoolean(false);
        this.LJI = new InterfaceC1855470yH8() { // from class: X.0yHA
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1855470yH8
            public final void LIZ(Map<String, Boolean> conversationIds, DataUpdateSource source) {
                Intrinsics.checkNotNullParameter(conversationIds, "conversationIds");
                Intrinsics.checkNotNullParameter(source, "source");
                IncentiveChatCircleGroupManager incentiveChatCircleGroupManager = this.LIZ;
                incentiveChatCircleGroupManager.getClass();
                boolean z = false;
                for (Map.Entry entry : ((HashMap) conversationIds).entrySet()) {
                    if (Intrinsics.areEqual(entry.getValue(), Boolean.FALSE)) {
                        incentiveChatCircleGroupManager.LJ.add(entry.getKey());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("update groupOff Set, set: ");
                        sb.append(C1855560yHH.LJI(incentiveChatCircleGroupManager.LJ));
                        C1855560yHH.LIZ(StringBuilderCache.release(sb));
                        if (incentiveChatCircleGroupManager.LIZLLL.contains(entry.getKey())) {
                            incentiveChatCircleGroupManager.LIZLLL.remove(entry.getKey());
                            z = true;
                        }
                    }
                    if (Intrinsics.areEqual(entry.getValue(), Boolean.TRUE) && !incentiveChatCircleGroupManager.LIZLLL.contains(entry.getKey()) && !incentiveChatCircleGroupManager.LJ.contains(entry.getKey())) {
                        incentiveChatCircleGroupManager.LIZLLL.add(entry.getKey());
                        z = true;
                    }
                }
                if (z) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("update selectGroupCache, source: ");
                    sb2.append(source.name());
                    sb2.append(",  group_on set: ");
                    sb2.append(C1855560yHH.LJI(incentiveChatCircleGroupManager.LIZLLL));
                    C1855560yHH.LIZ(StringBuilderCache.release(sb2));
                    IMKevaConfig.Companion.getClass();
                    C1750190vXK.LIZ().setIncentiveChatCircleGroupSet(incentiveChatCircleGroupManager.LIZLLL);
                    incentiveChatCircleGroupManager.LJIIIIZZ();
                    incentiveChatCircleGroupManager.LJIIJ(source);
                }
            }
        };
    }

    @Override // X.InterfaceC1754700veb
    public final void LIZ() {
        Disposable disposable;
        C1855560yHH.LIZ("unSubscribe");
        C1855560yHH.LIZ("clearAllCircleGroup");
        this.LIZLLL.clear();
        this.LJ.clear();
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().setIncentiveChatCircleGroupSet(null);
        C1750190vXK.LIZ().setIncentiveChatLocalCircleGroupTimestamp(0L);
        C1750190vXK.LIZ().setIncentiveChatUploadCircleGroupTimestamp(0L);
        C1750190vXK.LIZ().setIncentiveChatNetCircleGroupTimestamp(0L);
        Disposable disposable2 = C1855500yHB.LIZLLL;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = C1855500yHB.LIZLLL) != null) {
            disposable.dispose();
        }
        C1723450uqC.LIZ().LJJI(C1855500yHB.LJ);
        C1855490yHA listener = this.LJI;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1855500yHB.LIZIZ.remove(listener);
        NetCircleGroupDataDataSource netCircleGroupDataDataSource = NetCircleGroupDataDataSource.LIZ;
        C1855490yHA listener2 = this.LJI;
        netCircleGroupDataDataSource.getClass();
        Intrinsics.checkNotNullParameter(listener2, "listener");
        NetCircleGroupDataDataSource.LIZIZ.remove(listener2);
    }

    @Override // X.InterfaceC1754700veb
    public final boolean LJFF() {
        boolean z = true;
        if (!(!((ArrayList) C1855560yHH.LIZIZ(C1723450uqC.LIZ().LJFF())).isEmpty()) && !(!this.LIZLLL.isEmpty())) {
            z = false;
        }
        try {
            C1855560yHH.LIZ("hasCircleGroup: " + z);
            Result.m1866constructorimpl(Unit.INSTANCE);
            return z;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.im.gr.rep3.inc11", "hacirgr", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return z;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List LJIIIZ(ConcurrentHashSet concurrentHashSet) {
        try {
            if (concurrentHashSet instanceof Collection) {
                int size = concurrentHashSet.size();
                if (size != 0) {
                    if (size != 1) {
                        return CollectionsKt___CollectionsKt.toMutableList((Collection) concurrentHashSet);
                    }
                    if (concurrentHashSet instanceof List) {
                        return CollectionsKt__CollectionsJVMKt.listOf(((List) concurrentHashSet).get(0));
                    }
                    Iterator it = concurrentHashSet.iterator();
                    if (it.hasNext()) {
                        return CollectionsKt__CollectionsJVMKt.listOf(it.next());
                    }
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return CollectionsKt___CollectionsKt.toMutableList((Iterable) concurrentHashSet);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.im.gr.rep3.inc11", "safeToList", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // X.InterfaceC1754700veb
    public final void LIZJ(boolean z) {
        List listLJIIIZ;
        boolean z2 = C1855610yHM.LIZ;
        if (!z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initData return, enable: ");
            sb.append(z2);
            C1855560yHH.LIZ(StringBuilderCache.release(sb));
            return;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getAccount().isLogin()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initData return, isLogin: ");
            sb2.append(platformAbility.getAccount().isLogin());
            C1855560yHH.LIZ(StringBuilderCache.release(sb2));
            return;
        }
        if (!z) {
            ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(this, 388);
            IMKevaConfig.Companion.getClass();
            ConcurrentHashSet<String> incentiveChatCircleGroupSet = C1750190vXK.LIZ().getIncentiveChatCircleGroupSet();
            if (incentiveChatCircleGroupSet != null && (listLJIIIZ = LJIIIZ(incentiveChatCircleGroupSet)) != null) {
                C1855560yHH.LIZLLL(-1, "cleanCacheData", listLJIIIZ, new ALambdaS509S0200000_36(this, (IncentiveChatCircleGroupManager) aLambdaS867S0100000_36, (Function0<Unit>) 34), false);
                return;
            } else {
                aLambdaS867S0100000_36.invoke();
                return;
            }
        }
        C1855560yHH.LIZ("initData, force: true");
        LJII(true);
    }

    public final void LJII(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("internalInitData, force: ");
        sb.append(z);
        sb.append(", current selectGroupCache: ");
        sb.append(C1855560yHH.LJI(this.LIZLLL));
        C1855560yHH.LIZ(StringBuilderCache.release(sb));
        for (InterfaceC785870UlS interfaceC785870UlS : CollectionsKt___CollectionsKt.sortedWith(this.LIZJ, new AComparatorS72S0000000_19(42))) {
            if (interfaceC785870UlS.LIZ(z)) {
                interfaceC785870UlS.LJJIIJZLJL();
            }
        }
    }

    public final void LJIIJ(DataUpdateSource dataUpdateSource) {
        boolean z;
        int i;
        if (C1855610yHM.LJI && this.LJFF.get()) {
            IMKevaConfig.Companion.getClass();
            if (C1750190vXK.LIZ().getIncentiveChatUploadCircleGroupTimestamp() <= C1737530vCu.LIZIZ() - (C1855610yHM.LJFF * 3600000)) {
                List<InterfaceC785870UlS> list = this.LIZJ;
                if ((list instanceof Collection) && list.isEmpty()) {
                    z = false;
                } else {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (((InterfaceC785870UlS) it.next()).Q0()) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                }
                if (dataUpdateSource != null && (i = C1855540yHF.LIZ[dataUpdateSource.ordinal()]) != -1) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3 && i != 4) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (!C1855610yHM.LJII || z) {
                                return;
                            }
                        } else if (!C1855610yHM.LJIIIIZZ) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                Set<String> stringSet = C1855160yGd.LIZ().LIZ.getStringSet("net_group_list", new HashSet());
                if (stringSet == null) {
                    stringSet = new LinkedHashSet<>();
                }
                LJI(-1, "tryUploadCircleGroup", new ALambdaS509S0200000_36((Set) stringSet, (Set<String>) dataUpdateSource, (DataUpdateSource) 35), false);
            }
        }
    }

    @Override // X.InterfaceC1754700veb
    public final void LJ(String conversationId, IncentiveIconLogical2$observer$1 listener) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ConcurrentHashSet<InterfaceC1094950eUU> concurrentHashSet = this.LIZ.get(conversationId);
        if (concurrentHashSet != null) {
            concurrentHashSet.remove(listener);
        }
    }

    @Override // X.InterfaceC1754700veb
    public final void LIZLLL(String conversationId, IncentiveIconLogical2$observer$1 listener) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZ.get(conversationId) == null) {
            this.LIZ.put(conversationId, new ConcurrentHashSet<>());
        }
        ConcurrentHashSet<InterfaceC1094950eUU> concurrentHashSet = this.LIZ.get(conversationId);
        if (concurrentHashSet != null) {
            concurrentHashSet.add(listener);
        }
        LJIIIIZZ();
    }

    @Override // X.InterfaceC1754700veb
    public final void LJI(int i, String str, Function1 callBack, boolean z) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        C1855560yHH.LIZLLL(i, str, LJIIIZ(this.LIZLLL), callBack, z);
    }
}
