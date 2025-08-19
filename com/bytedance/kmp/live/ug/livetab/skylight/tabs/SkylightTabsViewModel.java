package com.bytedance.kmp.live.ug.livetab.skylight.tabs;

import X.AbstractC384490Evc;
import X.C370440EXn;
import X.C384140Ev3;
import X.C384470Eva;
import X.C384600Evn;
import X.C384610Evo;
import X.InterfaceC384620Evp;
import X.InterfaceC384630Evq;
import Y.AObserverS240S0100000_8;
import androidx.compose.foundation.lazy.LazyListState;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.model.KMPTabUIInfo;
import com.bytedance.kmp.live.ug.livetab.skylight.util.KMPLiveTabMobHelper;
import com.bytedance.kmp.live.util.LiveALog;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes54.dex */
public final class SkylightTabsViewModel extends AbstractC384490Evc {
    public boolean LIZIZ;
    public boolean LIZJ;
    public final AObserverS240S0100000_8 LIZLLL;
    public boolean LJ;
    public final C384470Eva LJFF;
    public final C384600Evn LJI;

    @Override // X.AbstractC384500Evd
    public final String LIZ() {
        return "SkylightTabsViewModel";
    }

    @Override // X.AbstractC384490Evc
    public final void LIZJ() {
        this.LJFF.LJ.removeObserver(this.LIZLLL);
    }

    public final Pair<Integer, String> LJI() {
        C384600Evn c384600Evn = this.LJI;
        int i = c384600Evn.LIZIZ;
        ArrayList<KMPTabUIInfo> value = c384600Evn.LIZ.getValue();
        if (value.size() <= i) {
            value = null;
        }
        ArrayList<KMPTabUIInfo> arrayList = value;
        if (arrayList != null) {
            return new Pair<>(Integer.valueOf(arrayList.get(i).LIZ), arrayList.get(i).LIZIZ);
        }
        return new Pair(-1, "");
    }

    public final void LJII() {
        if (this.LIZIZ && this.LJFF.LJ.getValue() == null) {
            this.LIZJ = true;
            return;
        }
        if (Intrinsics.areEqual(this.LJFF.LJ.getValue(), Boolean.FALSE)) {
            LJIIJ(this.LJI.LIZJ, MultiTabScene.REVISIT_MULTI_TAB.getScene());
        }
        InterfaceC384630Evq interfaceC384630Evq = (InterfaceC384630Evq) C384140Ev3.LIZIZ.LIZ(Reflection.getOrCreateKotlinClass(InterfaceC384630Evq.class));
        if (Intrinsics.areEqual(this.LJFF.LJ.getValue(), Boolean.TRUE) && interfaceC384630Evq != null && interfaceC384630Evq.LJ()) {
            LJIIJ(this.LJI.LIZLLL, MultiTabScene.TOP_BAR.getScene());
        }
    }

    @Override // X.AbstractC384490Evc
    public final void LJ(boolean z) {
        if (z) {
            if (this.LJ) {
                this.LJ = false;
            } else {
                LJII();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkylightTabsViewModel(C384470Eva context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = true;
        AObserverS240S0100000_8 aObserverS240S0100000_8 = new AObserverS240S0100000_8(this, 5);
        this.LIZLLL = aObserverS240S0100000_8;
        this.LJ = true;
        this.LJI = new C384600Evn();
        this.LJFF = context;
        context.LJ.observeForever(aObserverS240S0100000_8);
    }

    public final void LJIIIZ(KMPTabUIInfo tab) {
        Object next;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Iterator<T> it = this.LJI.LIZ.getValue().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((KMPTabUIInfo) next).LIZJ == this.LJI.LIZIZ) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        KMPTabUIInfo kMPTabUIInfo = (KMPTabUIInfo) next;
        this.LJI.LIZIZ = tab.LIZJ;
        MutableStateFlow<Boolean> mutableStateFlow = tab.LJFF;
        Boolean bool = Boolean.TRUE;
        mutableStateFlow.setValue(bool);
        if (kMPTabUIInfo != null && kMPTabUIInfo.LIZJ != tab.LIZJ) {
            kMPTabUIInfo.LJFF.setValue(Boolean.FALSE);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("log tab click name is ");
        sb.append(tab.LIZIZ);
        LiveALog.LIZJ("KmpTitleView", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(this.LJFF.LJ.getValue(), bool)) {
            KMPLiveTabMobHelper.LJFF(tab, MultiTabScene.TOP_BAR.getScene());
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new SkylightTabsViewModel$onClickTab$1(this, tab, null), 3, null);
        } else {
            KMPLiveTabMobHelper.LJFF(tab, MultiTabScene.REVISIT_MULTI_TAB.getScene());
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new SkylightTabsViewModel$onClickTab$2(this, tab, null), 3, null);
        }
    }

    public final void LJIIIIZZ(MultiTabScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        int i = C384610Evo.LIZ[scene.ordinal()];
        if (i != 1) {
            if (i == 2 && Intrinsics.areEqual(this.LJFF.LJ.getValue(), Boolean.TRUE)) {
                List<InterfaceC384620Evp> listLIZ = this.LJI.LIZLLL.LJIIIIZZ().LIZ();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                Iterator<T> it = listLIZ.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((InterfaceC384620Evp) it.next()).getIndex()));
                }
                Iterator it2 = CollectionsKt___CollectionsKt.subtract(arrayList, this.LJI.LJFF).iterator();
                while (it2.hasNext()) {
                    KMPTabUIInfo kMPTabUIInfo = (KMPTabUIInfo) CollectionsKt___CollectionsKt.getOrNull(this.LJI.LIZ.getValue(), ((Number) it2.next()).intValue());
                    if (kMPTabUIInfo != null) {
                        KMPLiveTabMobHelper.LJIIIIZZ(kMPTabUIInfo, scene.getScene());
                    }
                }
                C384600Evn c384600Evn = this.LJI;
                c384600Evn.getClass();
                c384600Evn.LJFF = arrayList;
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(this.LJFF.LJ.getValue(), Boolean.FALSE)) {
            List<InterfaceC384620Evp> listLIZ2 = this.LJI.LIZJ.LJIIIIZZ().LIZ();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ2, 10));
            Iterator<T> it3 = listLIZ2.iterator();
            while (it3.hasNext()) {
                arrayList2.add(Integer.valueOf(((InterfaceC384620Evp) it3.next()).getIndex()));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("multitab new List: ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, null, 63, null));
            sb.append(" --- old list: ");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.LJI.LJ, null, null, null, 0, null, null, 63, null));
            C370440EXn.LIZ("logDiffShow", StringBuilderCache.release(sb));
            Iterator it4 = CollectionsKt___CollectionsKt.subtract(arrayList2, this.LJI.LJ).iterator();
            while (it4.hasNext()) {
                KMPTabUIInfo kMPTabUIInfo2 = (KMPTabUIInfo) CollectionsKt___CollectionsKt.getOrNull(this.LJI.LIZ.getValue(), ((Number) it4.next()).intValue());
                if (kMPTabUIInfo2 != null) {
                    KMPLiveTabMobHelper.LJIIIIZZ(kMPTabUIInfo2, scene.getScene());
                }
            }
            C384600Evn c384600Evn2 = this.LJI;
            c384600Evn2.getClass();
            c384600Evn2.LJ = arrayList2;
        }
    }

    public final void LJIIJ(LazyListState lazyListState, String str) {
        Iterator<T> it = lazyListState.LJIIIIZZ().LIZ().iterator();
        while (it.hasNext()) {
            KMPTabUIInfo kMPTabUIInfo = this.LJI.LIZ.getValue().get(((InterfaceC384620Evp) it.next()).getIndex());
            Intrinsics.checkNotNullExpressionValue(kMPTabUIInfo, "uiState.tabList.value.get(it.index)");
            KMPLiveTabMobHelper.LJIIIIZZ(kMPTabUIInfo, str);
        }
    }

    public final void LJIIJJI(int i, ArrayList tabList) {
        int i2;
        Object next;
        Object next2;
        MutableStateFlow<Boolean> mutableStateFlow;
        MutableStateFlow<Boolean> mutableStateFlow2;
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        Iterator it = tabList.iterator();
        while (true) {
            i2 = 0;
            if (it.hasNext()) {
                next = it.next();
                if (((KMPTabUIInfo) next).LIZ == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        KMPTabUIInfo kMPTabUIInfo = (KMPTabUIInfo) next;
        if (kMPTabUIInfo != null && kMPTabUIInfo.LIZJ == this.LJI.LIZIZ) {
            return;
        }
        Iterator it2 = tabList.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (((KMPTabUIInfo) next2).LIZJ == this.LJI.LIZIZ) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        KMPTabUIInfo kMPTabUIInfo2 = (KMPTabUIInfo) next2;
        if (kMPTabUIInfo2 != null && (mutableStateFlow2 = kMPTabUIInfo2.LJFF) != null) {
            mutableStateFlow2.setValue(Boolean.FALSE);
        }
        if (kMPTabUIInfo != null && (mutableStateFlow = kMPTabUIInfo.LJFF) != null) {
            mutableStateFlow.setValue(Boolean.TRUE);
        }
        C384600Evn c384600Evn = this.LJI;
        if (kMPTabUIInfo != null) {
            i2 = kMPTabUIInfo.LIZJ;
        }
        c384600Evn.LIZIZ = i2;
    }
}
