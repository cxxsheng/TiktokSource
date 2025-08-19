package com.ss.android.ugc.aweme.toolbar;

import X.C0RDW;
import X.C0RDX;
import X.C0RE3;
import X.C1339120kqJ;
import X.C1353740lDt;
import X.C1395000mIR;
import X.C1395010mIS;
import X.C1395050mIW;
import X.C1395270mIs;
import X.C1G59;
import X.C530450KkS;
import X.C694510R5y;
import X.InterfaceC1394960mIN;
import X.RunnableC1394900mIH;
import Y.AComparatorS810S0100000_29;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.toolbar.ToolbarManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS88S0210000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes24.dex */
public final class ToolbarManager implements InterfaceC1394960mIN {
    public final C0RE3 LIZ;
    public final C694510R5y<C1395050mIW> LIZIZ;
    public final C694510R5y LIZJ;
    public final List<AbsToolbarItemConfiguration> LIZLLL;
    public List<C1395010mIS> LJ;
    public List<C1395010mIS> LJFF;
    public List<? extends AbsToolbarItemConfiguration> LJI;
    public final List<C1395010mIS> LJII;
    public RunnableC1394900mIH LJIIIIZZ;
    public boolean LJIIIZ;

    @Override // X.InterfaceC1394960mIN
    public final List<AbsToolbarItemConfiguration> LJ() {
        return this.LJI;
    }

    @Override // X.InterfaceC1394960mIN
    public final C694510R5y LJFF() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1394960mIN
    public final List<C1395010mIS> LJII() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1394960mIN
    public final List<C1395010mIS> LJIIIIZZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC1394960mIN
    public final List<AbsToolbarItemConfiguration> getAllConfigs() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1394960mIN
    public final int getItemCount() {
        List<C1395010mIS> list = this.LJ;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // X.InterfaceC1394960mIN
    public final void LJIIJ(boolean z) {
        LJIIL(this.LIZLLL, z);
    }

    public ToolbarManager(C0RE3 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        C694510R5y<C1395050mIW> c694510R5y = new C694510R5y<>();
        this.LIZIZ = c694510R5y;
        this.LIZJ = c694510R5y;
        this.LIZLLL = new ArrayList();
        this.LJII = new ArrayList();
    }

    @Override // X.InterfaceC1394960mIN
    public final C1395010mIS LIZ(int i) {
        List<C1395010mIS> list = this.LJ;
        if (list != null) {
            if (i < 0) {
                return (C1395010mIS) CollectionsKt___CollectionsKt.first((List) list);
            }
            if (i >= list.size()) {
                return (C1395010mIS) CollectionsKt___CollectionsKt.last((List) list);
            }
            return list.get(i);
        }
        return null;
    }

    @Override // X.InterfaceC1394960mIN
    public final C1395010mIS LIZIZ(C0RDW id) {
        Intrinsics.checkNotNullParameter(id, "id");
        List<C1395010mIS> list = this.LJ;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((C1395010mIS) next).a, id)) {
                obj = next;
                break;
            }
        }
        return (C1395010mIS) obj;
    }

    @Override // X.InterfaceC1394960mIN
    public final int LJIIIZ(C0RDW id) {
        Intrinsics.checkNotNullParameter(id, "id");
        List<C1395010mIS> list = this.LJ;
        if (list != null) {
            Iterator<C1395010mIS> it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().a, id)) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    @Override // X.InterfaceC1394960mIN
    public final AbsToolbarItemConfiguration LIZJ(int i) {
        C0RDW c0rdw;
        C0RDW c0rdw2;
        C0RDW c0rdw3;
        C1395010mIS c1395010mISLIZ = LIZ(i);
        Object obj = null;
        if (c1395010mISLIZ != null) {
            c0rdw = c1395010mISLIZ.a;
        } else {
            c0rdw = null;
        }
        this.LIZ.LJI.getClass();
        if (Intrinsics.areEqual(c0rdw, ToolbarMoreConfig.x)) {
            return this.LIZ.LJI;
        }
        if (c1395010mISLIZ != null) {
            c0rdw2 = c1395010mISLIZ.a;
        } else {
            c0rdw2 = null;
        }
        this.LIZ.LJII.getClass();
        if (Intrinsics.areEqual(c0rdw2, C1353740lDt.q)) {
            return this.LIZ.LJII;
        }
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C0RDW c0rdwLJJIJIL = ((AbsToolbarItemConfiguration) next).LJJIJIL();
            if (c1395010mISLIZ != null) {
                c0rdw3 = c1395010mISLIZ.a;
            } else {
                c0rdw3 = null;
            }
            if (Intrinsics.areEqual(c0rdwLJJIJIL, c0rdw3)) {
                obj = next;
                break;
            }
        }
        return (AbsToolbarItemConfiguration) obj;
    }

    @Override // X.InterfaceC1394960mIN
    public final AbsToolbarItemConfiguration LJIIJJI(C0RDW id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ.LJI.getClass();
        if (Intrinsics.areEqual(id, ToolbarMoreConfig.x)) {
            return this.LIZ.LJI;
        }
        this.LIZ.LJII.getClass();
        if (Intrinsics.areEqual(id, C1353740lDt.q)) {
            return this.LIZ.LJII;
        }
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((AbsToolbarItemConfiguration) next).LJJIJIL(), id)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (AbsToolbarItemConfiguration) next;
    }

    @Override // X.InterfaceC1394960mIN
    public final void LIZLLL(AbsToolbarItemConfiguration item, boolean z) {
        Intrinsics.checkNotNullParameter(item, "item");
        ((ArrayList) this.LIZLLL).set(((ArrayList) this.LIZLLL).indexOf(item), item);
        LJIIL(this.LIZLLL, z);
    }

    @Override // X.InterfaceC1394960mIN
    public final void LJI(List<? extends AbsToolbarItemConfiguration> items, boolean z) {
        Intrinsics.checkNotNullParameter(items, "items");
        ((ArrayList) this.LIZLLL).addAll(items);
        if (z) {
            LJIIL(this.LIZLLL, true);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0mIH, java.lang.Object, java.lang.Runnable] */
    public final void LJIIL(final List<AbsToolbarItemConfiguration> src, boolean z) {
        Intrinsics.checkNotNullParameter(src, "src");
        if (this.LJIIIZ && z) {
            RunnableC1394900mIH runnableC1394900mIH = this.LJIIIIZZ;
            if (runnableC1394900mIH != null) {
                Intrinsics.checkNotNull(runnableC1394900mIH);
                Lazy lazy = C1395270mIs.LIZ;
                QmiHandler.removeCallbacks2(C1395270mIs.LIZ(), runnableC1394900mIH);
            }
            ?? r2 = new Runnable(this, src) { // from class: X.0mIH
                public CallbackRunnable _d_p;
                public final List<AbsToolbarItemConfiguration> a;
                public final boolean b;
                public final /* synthetic */ ToolbarManager c;

                @Override // java.lang.Runnable
                public final void run() {
                    ToolbarManager toolbarManager = this.c;
                    toolbarManager.LJIIIIZZ = null;
                    toolbarManager.LJIILIIL(this.a, this.b);
                }

                {
                    Intrinsics.checkNotNullParameter(src, "src");
                    this.c = this;
                    this.a = src;
                    this.b = true;
                }
            };
            this.LJIIIIZZ = r2;
            Intrinsics.checkNotNull(r2);
            C1395270mIs.LIZIZ(100L, r2);
            return;
        }
        this.LJIIIZ = true;
        LJIILIIL(src, z);
    }

    public final void LJIILIIL(List<AbsToolbarItemConfiguration> src, boolean z) {
        List<C1395010mIS> arrayList;
        boolean z2;
        Integer numValueOf;
        Integer numValueOf2;
        int iValueOf;
        int iNextIndex;
        Intrinsics.checkNotNullParameter(src, "src");
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            C1395270mIs.LIZJ(0L, new ALambdaS88S0210000_29(this, (ToolbarManager) src, (List<AbsToolbarItemConfiguration>) z, true));
            C1G59.LIZLLL(C530450KkS.LIZIZ, "zzddyy-ToolbarManager", "ToolbarManager called from non-ui thread");
            return;
        }
        List<C1395010mIS> list = this.LJ;
        if (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            arrayList = new ArrayList<>();
        }
        this.LJFF = arrayList;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it = src.iterator();
        while (true) {
            z2 = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            AbsToolbarItemConfiguration absToolbarItemConfiguration = (AbsToolbarItemConfiguration) next;
            if (absToolbarItemConfiguration.LJJJI() && (!C0RDX.LIZ() || this.LIZ.LJIILIIL.invoke(absToolbarItemConfiguration.LJJIJIL()).booleanValue())) {
                arrayList3.add(next);
            }
        }
        List<? extends AbsToolbarItemConfiguration> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList3, new AComparatorS810S0100000_29(this, 0));
        this.LJI = listSortedWith;
        for (AbsToolbarItemConfiguration absToolbarItemConfiguration2 : listSortedWith) {
            C0RE3 c0re3 = this.LIZ;
            arrayList2.add(C1395000mIR.LIZ(absToolbarItemConfiguration2, c0re3.LJIIIIZZ, c0re3.LJIIIZ));
        }
        this.LJ = arrayList2;
        CollectionsKt___CollectionsKt.toMutableList((Collection) this.LJII);
        ((ArrayList) this.LJII).clear();
        List<C1395010mIS> list2 = this.LJ;
        if (list2 != null) {
            int size = list2.size();
            boolean zBooleanValue = this.LIZ.LJIIL.invoke(Integer.valueOf(size)).booleanValue();
            int iIntValue = this.LIZ.LJIIJJI.invoke(Integer.valueOf(size), Boolean.valueOf(Intrinsics.areEqual(this.LIZ.LIZJ.getValue(), Boolean.TRUE))).intValue();
            ArrayList arrayList4 = new ArrayList();
            for (C1395010mIS c1395010mIS : list2) {
                if (arrayList4.size() != iIntValue) {
                    arrayList4.add(c1395010mIS);
                } else {
                    ((ArrayList) this.LJII).add(c1395010mIS);
                }
            }
            if (arrayList4.size() < iIntValue) {
                for (C1395010mIS c1395010mIS2 : list2) {
                    if (!arrayList4.contains(c1395010mIS2)) {
                        arrayList4.add(c1395010mIS2);
                        ((ArrayList) this.LJII).remove(c1395010mIS2);
                    }
                }
            }
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = new StringBuilder("Items not in more are: ");
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                arrayList5.add(((C1395010mIS) it2.next()).g);
            }
            sb.append(arrayList5);
            sb.append(", Items in more are: ");
            List<C1395010mIS> list3 = this.LJII;
            ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            Iterator it3 = ((ArrayList) list3).iterator();
            while (it3.hasNext()) {
                arrayList6.add(((C1395010mIS) it3.next()).g);
            }
            sb.append(arrayList6);
            C1G59.LIZLLL(c1339120kqJ, "zzddyy-ToolbarManager", sb.toString());
            this.LJ = arrayList4;
            if (zBooleanValue) {
                C0RE3 c0re32 = this.LIZ;
                C1395010mIS c1395010mISLIZ = C1395000mIR.LIZ(c0re32.LJI, c0re32.LJIIIIZZ, c0re32.LJIIIZ);
                List<C1395010mIS> list4 = this.LJ;
                if (list4 != null) {
                    list4.add(c1395010mISLIZ);
                }
            }
            C0RE3 c0re33 = this.LIZ;
            C1395010mIS c1395010mISLIZ2 = C1395000mIR.LIZ(c0re33.LJII, c0re33.LJIIIIZZ, c0re33.LJIIIZ);
            List<C1395010mIS> list5 = this.LJ;
            Integer numValueOf3 = null;
            if (list5 != null) {
                ListIterator<C1395010mIS> listIterator = list5.listIterator(list5.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        if (listIterator.previous().n == ToolbarSection.SECTION_PERMANENT) {
                            iNextIndex = listIterator.nextIndex();
                            break;
                        }
                    } else {
                        iNextIndex = -1;
                        break;
                    }
                }
                numValueOf = Integer.valueOf(iNextIndex);
            } else {
                numValueOf = null;
            }
            List<C1395010mIS> list6 = this.LJ;
            if (list6 != null) {
                Iterator<C1395010mIS> it4 = list6.iterator();
                int i = 0;
                while (true) {
                    if (it4.hasNext()) {
                        if (it4.next().n != ToolbarSection.SECTION_PERMANENT) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                numValueOf2 = Integer.valueOf(i);
            } else {
                numValueOf2 = null;
            }
            if (numValueOf != null && numValueOf2 != null && ((numValueOf == null || numValueOf.intValue() != -1) && (numValueOf2 == null || numValueOf2.intValue() != -1))) {
                List<C1395010mIS> list7 = this.LJ;
                if (list7 != null) {
                    list7.add(numValueOf.intValue() + 1, c1395010mISLIZ2);
                }
            } else {
                z2 = false;
            }
            this.LIZ.LIZIZ.setValue(Boolean.valueOf(z2));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ToolbarManager diff validSize:");
            sb2.append(size);
            sb2.append(" visibleCount:");
            sb2.append(iIntValue);
            sb2.append(" hasMore:");
            sb2.append(zBooleanValue);
            sb2.append(" realSize:");
            List<C1395010mIS> list8 = this.LJ;
            if (list8 != null) {
                numValueOf3 = Integer.valueOf(list8.size());
            }
            sb2.append(numValueOf3);
            StringBuilderCache.release(sb2);
            this.LIZ.LIZ.setValue(Boolean.valueOf(zBooleanValue));
            MutableLiveData<Integer> mutableLiveData = this.LIZ.LIZLLL;
            List<C1395010mIS> list9 = this.LJ;
            if (list9 != null) {
                iValueOf = Integer.valueOf(list9.size());
            } else {
                iValueOf = 0;
            }
            mutableLiveData.setValue(iValueOf);
            final List<C1395010mIS> list10 = this.LJFF;
            if (list10 != null && this.LJ != null) {
                Intrinsics.checkNotNull(list10);
                final List<C1395010mIS> newList = this.LJ;
                Intrinsics.checkNotNull(newList);
                final C694510R5y<C1395050mIW> configUpdate = this.LIZIZ;
                Intrinsics.checkNotNullParameter(newList, "newList");
                Intrinsics.checkNotNullParameter(configUpdate, "configUpdate");
                final ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list10, 10));
                Iterator<T> it5 = list10.iterator();
                while (it5.hasNext()) {
                    arrayList7.add(((C1395010mIS) it5.next()).a);
                }
                final ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(newList, 10));
                Iterator<T> it6 = newList.iterator();
                while (it6.hasNext()) {
                    arrayList8.add(((C1395010mIS) it6.next()).a);
                }
                DiffUtil.Callback callback = new DiffUtil.Callback() { // from class: X.0mIG
                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final int getNewListSize() {
                        List<C1395010mIS> list11 = newList;
                        if (list11 != null) {
                            return list11.size();
                        }
                        return 0;
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final int getOldListSize() {
                        List<C1395010mIS> list11 = list10;
                        if (list11 != null) {
                            return list11.size();
                        }
                        return 0;
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final boolean areContentsTheSame(int i2, int i3) {
                        C1395010mIS c1395010mIS3;
                        List<C1395010mIS> list11 = list10;
                        C1395010mIS c1395010mIS4 = null;
                        if (list11 != null) {
                            c1395010mIS3 = list11.get(i2);
                        } else {
                            c1395010mIS3 = null;
                        }
                        List<C1395010mIS> list12 = newList;
                        if (list12 != null) {
                            c1395010mIS4 = list12.get(i3);
                        }
                        return Intrinsics.areEqual(c1395010mIS3, c1395010mIS4);
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final boolean areItemsTheSame(int i2, int i3) {
                        C1395010mIS c1395010mIS3;
                        List<C1395010mIS> list11;
                        C1395010mIS c1395010mIS4;
                        List<C1395010mIS> list12 = list10;
                        if (list12 != null && (c1395010mIS3 = list12.get(i2)) != null && (list11 = newList) != null && (c1395010mIS4 = list11.get(i3)) != null) {
                            return Intrinsics.areEqual(c1395010mIS3.a, c1395010mIS4.a);
                        }
                        return false;
                    }
                };
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                ListUpdateCallback listUpdateCallback = new ListUpdateCallback() { // from class: X.0SPi
                    @Override // androidx.recyclerview.widget.ListUpdateCallback
                    public final void onInserted(int i2, int i3) {
                        C530450KkS c530450KkS = C530450KkS.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("InternalConfigUpdate TYPE_INSERT position:");
                        sb3.append(i2);
                        sb3.append(" count:");
                        sb3.append(i3);
                        C1G59.LJIILJJIL(c530450KkS, "zzddyy-ToolbarDiffNotifier", StringBuilderCache.release(sb3));
                        booleanRef.element = true;
                        configUpdate.LJI(new C1395050mIW(1, i2, i3, arrayList7, arrayList8));
                    }

                    @Override // androidx.recyclerview.widget.ListUpdateCallback
                    public final void onMoved(int i2, int i3) {
                        C530450KkS c530450KkS = C530450KkS.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("InternalConfigUpdate TYPE_MOVE fromPosition:");
                        sb3.append(i2);
                        sb3.append(" toPosition:");
                        sb3.append(i3);
                        C1G59.LJIILJJIL(c530450KkS, "zzddyy-ToolbarDiffNotifier", StringBuilderCache.release(sb3));
                        booleanRef.element = true;
                        configUpdate.LJI(new C1395050mIW(4, i2, i3, arrayList7, arrayList8));
                    }

                    @Override // androidx.recyclerview.widget.ListUpdateCallback
                    public final void onRemoved(int i2, int i3) {
                        C530450KkS c530450KkS = C530450KkS.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("InternalConfigUpdate TYPE_REMOVE position:");
                        sb3.append(i2);
                        sb3.append(" count:");
                        sb3.append(i3);
                        C1G59.LJIILJJIL(c530450KkS, "zzddyy-ToolbarDiffNotifier", StringBuilderCache.release(sb3));
                        booleanRef.element = true;
                        configUpdate.LJI(new C1395050mIW(3, i2, i3, arrayList7, arrayList8));
                    }

                    @Override // androidx.recyclerview.widget.ListUpdateCallback
                    public final void onChanged(int i2, int i3, Object obj) {
                        C530450KkS c530450KkS = C530450KkS.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("InternalConfigUpdate TYPE_CHANGE position:");
                        sb3.append(i2);
                        sb3.append(" count:");
                        sb3.append(i3);
                        C1G59.LJIILJJIL(c530450KkS, "zzddyy-ToolbarDiffNotifier", StringBuilderCache.release(sb3));
                        booleanRef.element = true;
                        configUpdate.LJI(new C1395050mIW(2, i2, i3, arrayList7, arrayList8));
                    }
                };
                DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(callback);
                Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
                diffResultCalculateDiff.dispatchUpdatesTo(listUpdateCallback);
                if (booleanRef.element) {
                    configUpdate.LJI(new C1395050mIW(5, 0, 0, arrayList7, arrayList8, Boolean.valueOf(z)));
                }
            }
        }
    }
}
