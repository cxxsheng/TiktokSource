package com.ss.android.ugc.aweme.im.business.chat.msgcell.common;

import X.C0MPV;
import X.C1710800uVn;
import X.C1710880uVv;
import X.C1728090uxg;
import X.C1753790vd8;
import X.C19527011Ld;
import X.C2253208lT;
import X.C304350Bpe;
import X.C558860LpB;
import X.C582180Mlh;
import X.InterfaceC1713540uaD;
import X.InterfaceC1713580uaH;
import X.InterfaceC1713600uaJ;
import X.InterfaceC1720030ukg;
import android.content.Context;
import android.os.Looper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.bullet.abmock.IMBulletScrollFpsOptimize;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterFirstFrameHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.MsgResolveOpt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.DI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS123S0201000_34;
import kotlin.jvm.internal.ALambdaS19S0202000_34;
import kotlin.jvm.internal.ALambdaS20S0102000_34;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class CellAdapterController implements AdapterController<Message>, CellInteractionController, DI {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final InterfaceC1713600uaJ a;
    public final Context b;
    public final SessionInfo c;
    public final boolean d;
    public final ReadOnlyProperty e;
    public final ReadOnlyProperty f;
    public MsgResolveOpt g;
    public final TransmitHandler h;
    public final List<CellInteractWrapper> i;
    public final Map<Message, CellInteractWrapper> j;
    public final List<CellInteract> k;
    public final CellComposeAdapter l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10486m;
    public boolean n;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final RecyclerView.Adapter<?> getAdapter() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final C304350Bpe LIZIZ() {
        return this.l.h;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final Map<String, InterfaceC1720030ukg> getCellShowMap() {
        return this.l.i.LIZ;
    }

    public final ListLogicApi LJJ() {
        return (ListLogicApi) this.e.getValue(this, o[0]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteractionController, X.C0MXW
    public final int getCount() {
        return ((ArrayList) this.k).size();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final boolean isEmpty() {
        return ((ArrayList) this.k).isEmpty();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final void clear() {
        if (this.d) {
            ((ArrayList) this.k).clear();
        } else {
            ((ArrayList) this.i).clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final void onResume() {
        CellComposeAdapter cellComposeAdapter = this.l;
        RecyclerView recyclerView = cellComposeAdapter.a;
        if (recyclerView != null) {
            C2253208lT.LIZ(recyclerView, new ALambdaS918S0100000_34(cellComposeAdapter, 531));
        }
    }

    public final class CellInteractWrapper {
        public final Message LIZ;
        public CellInteract LIZIZ;
        public boolean LIZJ;
        public final /* synthetic */ CellAdapterController LIZLLL;

        public final void LIZ() {
            if (this.LIZIZ != null) {
                return;
            }
            C0MPV.LIZ("CellPerf/createInteractIfNeed", "", new ALambdaS559S0200000_34(this, this.LIZLLL, 38));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create interact = ");
            sb.append(this.LIZIZ);
            sb.append(", thread=");
            sb.append(ThreadMethodProxy.currentThread().getName());
            IMLog.i("Cell/FindNotMatchCrash", StringBuilderCache.release(sb));
        }

        public final void LIZIZ(boolean z) {
            CellInteract cellInteract = this.LIZIZ;
            if (cellInteract != null) {
                cellInteract.LJIILIIL();
            }
            if (z) {
                if (C1710800uVn.LIZ()) {
                    CellInteract cellInteract2 = this.LIZIZ;
                    if (cellInteract2 != null) {
                        cellInteract2.LJIL();
                    }
                } else {
                    CellInteract cellInteract3 = this.LIZIZ;
                    if (cellInteract3 != null) {
                        cellInteract3.LJIJJLI();
                    }
                }
                CellInteract cellInteract4 = this.LIZIZ;
                if (cellInteract4 != null) {
                    cellInteract4.LJIIL();
                }
            }
        }

        public CellInteractWrapper(CellAdapterController cellAdapterController, Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.LIZLLL = cellAdapterController;
            this.LIZ = msg;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CellAdapterController.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CellAdapterController.class, "listApi", "getListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final void onDestroy() {
        CellComposeAdapter cellComposeAdapter = this.l;
        cellComposeAdapter.getClass();
        C1753790vd8.LJ(cellComposeAdapter.a, "msg_list");
        ((LinkedHashMap) cellComposeAdapter.i.LIZ).clear();
        cellComposeAdapter.d.clear();
        Iterator it = ((ArrayList) this.k).iterator();
        while (it.hasNext()) {
            ((BasicCellInteract) it.next()).onDestroy();
        }
        ((ArrayList) this.k).clear();
        ((LinkedHashMap) this.j).clear();
        ((ArrayList) this.i).clear();
        this.n = true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final void onHidden(boolean z) {
        this.l.onHidden(z);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final void LJ(InterfaceC1713580uaH callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        CellComposeAdapter cellComposeAdapter = this.l;
        cellComposeAdapter.getClass();
        cellComposeAdapter.f.add(callback);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final void LJFF(RecyclerView.AdapterDataObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.l.unregisterAdapterDataObserver(observer);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final void LJIILIIL(C582180Mlh cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        CellComposeAdapter cellComposeAdapter = this.l;
        cellComposeAdapter.getClass();
        cellComposeAdapter.e = cb;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final void LJIILJJIL(RecyclerView.AdapterDataObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.l.registerAdapterDataObserver(observer);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final int switchPositionInAdapter(int i) {
        return (((ArrayList) this.k).size() - 1) - i;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final int LIZJ(int i) {
        Collection collection;
        if (this.d) {
            collection = this.k;
        } else {
            collection = this.i;
        }
        return (((ArrayList) collection).size() - 1) - i;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final boolean LJIJ(Object obj) {
        Message t2 = (Message) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        if (this.d) {
            return false;
        }
        return ((ArrayList) this.i).add(LJIL(t2));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final Message LJII(int i) {
        int iSwitchPositionInAdapter = switchPositionInAdapter(i);
        if (iSwitchPositionInAdapter >= 0 && iSwitchPositionInAdapter < ((ArrayList) this.k).size()) {
            return ((BasicCellInteract) ((ArrayList) this.k).get(iSwitchPositionInAdapter)).b.LIZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final void LJIIL(List<? extends Message> ts) {
        Intrinsics.checkNotNullParameter(ts, "ts");
        if (!this.d) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = ((ArrayList) this.i).iterator();
            while (it.hasNext()) {
                CellInteractWrapper cellInteractWrapper = (CellInteractWrapper) it.next();
                Message message = cellInteractWrapper.LIZ;
                if (((ArrayList) ts).contains(message)) {
                    linkedHashSet.add(cellInteractWrapper);
                    this.j.remove(message);
                }
            }
            ((ArrayList) this.i).removeAll(linkedHashSet);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final int LJIJI(AdapterController.TypeEnum typeEnum) {
        Intrinsics.checkNotNullParameter(typeEnum, "typeEnum");
        if (this.d) {
            return ((ArrayList) this.k).size();
        }
        if (typeEnum == AdapterController.TypeEnum.IN_MEMORY) {
            return ((ArrayList) this.i).size();
        }
        return ((ArrayList) this.k).size();
    }

    public final CellInteractWrapper LJIL(Message message) {
        CellInteractWrapper cellInteractWrapper = (CellInteractWrapper) ((LinkedHashMap) this.j).get(message);
        if (cellInteractWrapper != null) {
            IMLog2.LJIIJ(IMModuleTag.REFRESH, "use old cache", null);
            return cellInteractWrapper;
        }
        CellInteractWrapper cellInteractWrapper2 = new CellInteractWrapper(this, message);
        IMLog2.LJIIJ(IMModuleTag.REFRESH, "use new cache", null);
        this.j.put(message, cellInteractWrapper2);
        return cellInteractWrapper2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteractionController, X.C0MXW
    public final CellInteract visit(int i) {
        if (i >= 0 && i < ((ArrayList) this.k).size()) {
            return (CellInteract) ((ArrayList) this.k).get((((ArrayList) r1).size() - 1) - i);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final List<Message> LJIILLIIL(AdapterController.TypeEnum typeEnum) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(typeEnum, "typeEnum");
        if (this.d) {
            List<CellInteract> list = this.k;
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<CellInteract> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().b.LIZ);
            }
        } else if (typeEnum == AdapterController.TypeEnum.IN_MEMORY) {
            List<CellInteractWrapper> list2 = this.i;
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<CellInteractWrapper> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next().LIZ);
            }
        } else {
            List<CellInteract> list3 = this.k;
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            Iterator<CellInteract> it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList.add(it3.next().b.LIZ);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final boolean contains(Message t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        if (this.d) {
            List<CellInteract> list = this.k;
            if ((list instanceof Collection) && ((ArrayList) list).isEmpty()) {
                return false;
            }
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((BasicCellInteract) it.next()).b.LIZ, t2)) {
                    return true;
                }
            }
            return false;
        }
        Iterator it2 = ((ArrayList) this.i).iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (Intrinsics.areEqual(((CellInteractWrapper) next).LIZ, t2)) {
                if (next == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final void LJIIIZ(int i, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.l.notifyItemChanged(i, null);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final void LJIIJJI(int i, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.l.notifyItemChanged(i);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final void LJIJJLI(int i, Message t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        if (!this.d) {
            ((ArrayList) this.i).set(i, new CellInteractWrapper(this, t2));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final void LIZLLL(Function1 runnable, boolean z) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        CellComposeAdapter cellComposeAdapter = this.l;
        cellComposeAdapter.getClass();
        AdapterFirstFrameHelper adapterFirstFrameHelper = cellComposeAdapter.j;
        adapterFirstFrameHelper.getClass();
        Long l = adapterFirstFrameHelper.LJ;
        if (l != null && z) {
            Intrinsics.checkNotNull(l);
            runnable.invoke(l);
        } else {
            ((List) adapterFirstFrameHelper.LJFF.getValue()).add(runnable);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final void LJIIJ(int i, List<? extends Message> ts) {
        Intrinsics.checkNotNullParameter(ts, "ts");
        if (!this.d) {
            List<CellInteractWrapper> list = this.i;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(ts, 10));
            Iterator<T> it = ts.iterator();
            while (it.hasNext()) {
                arrayList.add(LJIL((Message) it.next()));
            }
            ((ArrayList) list).addAll(i, arrayList);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final Message LJIILL(int i, AdapterController.TypeEnum typeEnum) {
        Intrinsics.checkNotNullParameter(typeEnum, "typeEnum");
        if (this.d) {
            return ((BasicCellInteract) ((ArrayList) this.k).get(i)).b.LIZ;
        }
        if (typeEnum == AdapterController.TypeEnum.IN_MEMORY) {
            return ((CellInteractWrapper) ((ArrayList) this.i).get(i)).LIZ;
        }
        return ((BasicCellInteract) ((ArrayList) this.k).get(i)).b.LIZ;
    }

    public final void LJJIIJZLJL(CellInteract cellInteract, Object obj) {
        int iIndexOf = ((ArrayList) this.k).indexOf(cellInteract);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("index is ");
        sb.append(iIndexOf);
        sb.append(", payload is ");
        sb.append(obj);
        IMLog.i("CellPerf/RefreshOne", StringBuilderCache.release(sb));
        if (iIndexOf >= 0) {
            this.l.notifyItemChanged((((ArrayList) this.k).size() - 1) - iIndexOf, obj);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final int LJIJJ(Message t2, AdapterController.TypeEnum typeEnum) {
        Intrinsics.checkNotNullParameter(t2, "t");
        Intrinsics.checkNotNullParameter(typeEnum, "typeEnum");
        int i = 0;
        if (this.d) {
            Iterator it = ((ArrayList) this.k).iterator();
            while (it.hasNext()) {
                if (!Intrinsics.areEqual(((BasicCellInteract) it.next()).b.LIZ, t2)) {
                    i++;
                } else {
                    return i;
                }
            }
        } else if (typeEnum == AdapterController.TypeEnum.IN_MEMORY) {
            Iterator it2 = ((ArrayList) this.i).iterator();
            while (it2.hasNext()) {
                if (!Intrinsics.areEqual(((CellInteractWrapper) it2.next()).LIZ, t2)) {
                    i++;
                } else {
                    return i;
                }
            }
        } else {
            Iterator it3 = ((ArrayList) this.k).iterator();
            while (it3.hasNext()) {
                if (!Intrinsics.areEqual(((BasicCellInteract) it3.next()).b.LIZ, t2)) {
                    i++;
                } else {
                    return i;
                }
            }
        }
        return -1;
    }

    public final void LJJIIJ(String str, Function0<Unit> function0) {
        boolean z;
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.i);
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : mutableList) {
            if (((CellInteractWrapper) obj).LIZIZ == null) {
                arrayList.add(obj);
            }
        }
        copyOnWriteArrayList.addAll(arrayList);
        if (this.f10486m) {
            C1728090uxg.LIZIZ = copyOnWriteArrayList.size();
        }
        IMBulletScrollFpsOptimize.LIZ.getClass();
        if (IMBulletScrollFpsOptimize.LIZ()) {
            if (!this.f10486m && !C1710880uVv.LIZIZ()) {
                z = true;
            } else {
                z = false;
            }
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                CellInteractWrapper cellInteractWrapper = (CellInteractWrapper) it.next();
                cellInteractWrapper.LIZ();
                cellInteractWrapper.LIZIZ(z);
                CellInteract cellInteract = cellInteractWrapper.LIZIZ;
                if (cellInteract != null) {
                    cellInteract.onCreate();
                }
                if (!cellInteractWrapper.LIZJ && this.f10486m) {
                    C1728090uxg.LIZ++;
                }
            }
            NoticeSessionUtilsKt.LIZJ("CellAdapterController_delay_init", new ALambdaS865S0100000_34(copyOnWriteArrayList, (CopyOnWriteArrayList<CellInteractWrapper>) 413), true);
        } else {
            Iterator it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                CellInteractWrapper cellInteractWrapper2 = (CellInteractWrapper) it2.next();
                cellInteractWrapper2.LIZ();
                cellInteractWrapper2.LIZIZ(!C1710880uVv.LIZIZ());
                CellInteract cellInteract2 = cellInteractWrapper2.LIZIZ;
                if (cellInteract2 != null) {
                    cellInteract2.onCreate();
                }
                if (!cellInteractWrapper2.LIZJ && this.f10486m) {
                    C1728090uxg.LIZ++;
                }
            }
        }
        List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) this.k);
        ((ArrayList) this.k).clear();
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = mutableList.iterator();
        while (it3.hasNext()) {
            CellInteract cellInteract3 = ((CellInteractWrapper) it3.next()).LIZIZ;
            if (cellInteract3 != null) {
                arrayList2.add(cellInteract3);
            }
        }
        if (arrayList2.size() == mutableList.size()) {
            ((ArrayList) this.k).addAll(arrayList2);
            mutableList2.removeAll(this.k);
            Iterator it4 = mutableList2.iterator();
            while (it4.hasNext()) {
                ((BasicCellInteract) it4.next()).onDestroy();
            }
            function0.invoke();
            IMLog2.LJIIJ(IMModuleTag.REFRESH, "updateUIList from=" + str, null);
            this.f10486m = false;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interact create state failed, finalList size = ");
        sb.append(arrayList2.size());
        sb.append(", currentAllList size = ");
        sb.append(mutableList.size());
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final void LJIIIIZZ(int i, int i2, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (this.d) {
            IMLog2.LIZJ(IMModuleTag.REFRESH, "调用 notifyItemRangeRemoved");
            this.l.notifyItemRangeRemoved(i, i2);
        } else {
            LJJIIJ("notifyItemRangeRemoved", new ALambdaS20S0102000_34(this, i, i2, 0));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteractionController
    public final void requestRefresh(final CellInteract interact, final Object obj, boolean z) {
        Intrinsics.checkNotNullParameter(interact, "interact");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && z) {
            LJJIIJZLJL(interact, obj);
        } else {
            this.h.post(new Runnable() { // from class: X.0uaI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJIIJZLJL(interact, obj);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final void LIZ(String from, int i, Function0 function0) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (this.d) {
            IMModuleTag iMModuleTag = IMModuleTag.REFRESH;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("调用 notifyDataSetChanged， from = ");
            sb.append(from);
            sb.append(", list = ");
            sb.append(((ArrayList) this.k).size());
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            this.l.LLLLL();
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("notifyDataSetChangedCanTrace ");
        sb2.append(from);
        LJJIIJ(StringBuilderCache.release(sb2), new ALambdaS123S0201000_34(i, (int) this, (CellAdapterController) function0, (Function0<Unit>) 12));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final void LJI(int i, int i2, Boolean bool, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (this.d) {
            IMLog2.LIZJ(IMModuleTag.REFRESH, "调用 notifyItemRangeInserted");
            this.l.LLLLLILLIL(i, i2);
        } else {
            LJJIIJ("notifyItemRangeInserted", new ALambdaS19S0202000_34(bool, this, i, i2, 4));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController
    public final void LJIIZILJ(int i, int i2, Boolean bool, String from) {
        ListLogicApi listLogicApiLJJ;
        Intrinsics.checkNotNullParameter(from, "from");
        if (this.d) {
            IMLog2.LIZJ(IMModuleTag.REFRESH, "调用 notifyItemRangeChanged");
            List<Long> list = ImDropMonitor.LIZ;
            ImDropMonitor.LJI("250");
            this.l.notifyItemRangeChanged(i, i2);
            if (bool != null && (listLogicApiLJJ = LJJ()) != null) {
                listLogicApiLJJ.scrollToBottomWhenInserted(bool.booleanValue());
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(from, "edit")) {
            int iLIZJ = LIZJ(i);
            for (CellInteractWrapper cellInteractWrapper : ((ArrayList) this.i).subList(iLIZJ, iLIZJ + i2)) {
                ((ArrayList) this.i).set(((ArrayList) this.i).indexOf(cellInteractWrapper), new CellInteractWrapper(this, cellInteractWrapper.LIZ));
            }
        }
        LJJIIJ("notifyItemRangeChanged", new ALambdaS19S0202000_34(this, i, i2, bool, 2));
    }

    public final void LJJIIZ(String str, List<CellInteract> list, List<CellInteract> list2, Function0<Unit> function0) {
        IMModuleTag iMModuleTag = IMModuleTag.REFRESH;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateUI, from = ");
        sb.append(str);
        sb.append(", needUpdateList = ");
        sb.append(list.size());
        sb.append(", currentAllList = ");
        sb.append(list2.size());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!this.n) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((BasicCellInteract) it.next()).onCreate();
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.k);
            ((ArrayList) this.k).clear();
            ((ArrayList) this.k).addAll(list2);
            mutableList.removeAll(this.k);
            Iterator it2 = mutableList.iterator();
            while (it2.hasNext()) {
                ((BasicCellInteract) it2.next()).onDestroy();
            }
            function0.invoke();
        }
    }

    public final void LJJIII(int i, int i2, String from, List<CellInteract> needUpdateList, List<CellInteract> currentAllList) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(needUpdateList, "needUpdateList");
        Intrinsics.checkNotNullParameter(currentAllList, "currentAllList");
        LJJIIZ(from, needUpdateList, currentAllList, new ALambdaS20S0102000_34(this, i, i2, 1));
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0uaG] */
    public CellAdapterController(InterfaceC1713600uaJ injection, Context mContext, SessionInfo sessionInfo, C19527011Ld c19527011Ld, boolean z) {
        Intrinsics.checkNotNullParameter(injection, "injection");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.a = injection;
        this.b = mContext;
        this.c = sessionInfo;
        this.d = z;
        this.e = injection.LJI(this, ListLogicApi.class, null);
        this.f = injection.LJI(this, ListApi.class, null);
        IMLog iMLog = IMLog.LIZ;
        injection.LJFF(this);
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "CellAdapterController_<init>_handler");
        this.h = transmitHandler;
        this.i = new ArrayList();
        this.j = new LinkedHashMap();
        this.k = new ArrayList();
        this.l = new CellComposeAdapter(injection, new InterfaceC1713540uaD() { // from class: X.0uaG
            @Override // X.InterfaceC1713540uaD
            public final List<InterfaceC1706810uPM> getAdapterData() {
                return this.LIZ.k;
            }
        }, c19527011Ld);
        this.f10486m = true;
    }

    public final void LJJI(String from, int i, List<CellInteract> needUpdateList, List<CellInteract> currentAllList, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(needUpdateList, "needUpdateList");
        Intrinsics.checkNotNullParameter(currentAllList, "currentAllList");
        IMModuleTag iMModuleTag = IMModuleTag.REFRESH;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyDataSetChanged, from: ");
        sb.append(from);
        sb.append(", loadOldSize: ");
        sb.append(i);
        sb.append(", currentAllList = ");
        sb.append(currentAllList.size());
        sb.append(", list = ");
        sb.append(((ArrayList) this.k).size());
        sb.append(", ");
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        LJJIIZ(from, needUpdateList, currentAllList, new ALambdaS123S0201000_34(i, (int) this, (CellAdapterController) function0, (Function0<Unit>) 13));
    }

    public final void LJJIFFI(int i, int i2, String from, List<CellInteract> needUpdateList, List<CellInteract> currentAllList, Boolean bool) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(needUpdateList, "needUpdateList");
        Intrinsics.checkNotNullParameter(currentAllList, "currentAllList");
        LJJIIZ(from, needUpdateList, currentAllList, new ALambdaS19S0202000_34(this, i, i2, bool, 3));
    }

    public final void LJJII(int i, int i2, String from, List<CellInteract> needUpdateList, List<CellInteract> currentAllList, Boolean bool) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(needUpdateList, "needUpdateList");
        Intrinsics.checkNotNullParameter(currentAllList, "currentAllList");
        LJJIIZ(from, needUpdateList, currentAllList, new ALambdaS19S0202000_34(bool, this, i, i2, 5));
    }
}
