package com.ss.android.ugc.aweme.rips;

import X.C1723530uqK;
import X.C1737900vDV;
import X.InterfaceC1723540uqL;
import X.InterfaceC1738350vEE;
import Y.AComparatorS85S0000000_34;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class BasicPriorityContainerLogic<state extends State> extends NestedRipsLogic<state> {
    public InterfaceC1723540uqL curShowPriority;
    public boolean inSwitch;
    public boolean isAllChildrenActive;
    public boolean isChecking;
    public final List<C1723530uqK> subPriority;

    public void onCurShowPriorityChange(InterfaceC1723540uqL interfaceC1723540uqL, InterfaceC1723540uqL interfaceC1723540uqL2) {
    }

    public boolean shouldCheckPriority() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsLogic
    public void onAllChildrenActive() {
        this.isAllChildrenActive = true;
        requestCheckPriority();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        checkUnReadyPriority();
        this.isAllChildrenActive = false;
        this.subPriority.clear();
    }

    public final void requestCheckPriority() {
        if (this.isChecking) {
            C1737900vDV.LIZIZ("inCheck ignore check");
        } else {
            if (!shouldCheckPriority()) {
                C1737900vDV.LIZIZ("blocked ignore check");
                return;
            }
            this.isChecking = true;
            checkPriority();
            this.isChecking = false;
        }
    }

    private final void checkPriority() {
        InterfaceC1723540uqL interfaceC1723540uqLFindFirstAvailablePriority = findFirstAvailablePriority();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("priority check result cur:");
        sb.append(this.curShowPriority);
        sb.append(" next:");
        sb.append(interfaceC1723540uqLFindFirstAvailablePriority);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(interfaceC1723540uqLFindFirstAvailablePriority, this.curShowPriority)) {
            InterfaceC1723540uqL interfaceC1723540uqL = this.curShowPriority;
            if (interfaceC1723540uqL != null) {
                interfaceC1723540uqL.performHide();
            }
            if (interfaceC1723540uqLFindFirstAvailablePriority != null) {
                interfaceC1723540uqLFindFirstAvailablePriority.performShow();
            }
            InterfaceC1723540uqL interfaceC1723540uqL2 = this.curShowPriority;
            this.curShowPriority = interfaceC1723540uqLFindFirstAvailablePriority;
            onCurShowPriorityChange(interfaceC1723540uqL2, interfaceC1723540uqLFindFirstAvailablePriority);
        }
    }

    private final void checkUnReadyPriority() {
        for (C1723530uqK c1723530uqK : this.subPriority) {
            if (c1723530uqK.LIZ.checkPriorityState() == -1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("priority check found unready ");
                sb.append(c1723530uqK);
                sb.append(", plz check");
                C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
            }
        }
    }

    private final InterfaceC1723540uqL findFirstAvailablePriority() {
        Iterator<T> it = this.subPriority.iterator();
        while (it.hasNext()) {
            InterfaceC1723540uqL interfaceC1723540uqL = ((C1723530uqK) it.next()).LIZ;
            int iCheckPriorityState = interfaceC1723540uqL.checkPriorityState();
            if (iCheckPriorityState == -1) {
                if (interfaceC1723540uqL.canBlockCheck()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("priority check result unready:");
                    sb.append(interfaceC1723540uqL);
                    sb.append(" skip left");
                    C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
                    return null;
                }
            } else if (iCheckPriorityState == 1 && (!this.inSwitch || Intrinsics.areEqual(interfaceC1723540uqL, this.curShowPriority) || interfaceC1723540uqL.canSwitchFrom(this.curShowPriority))) {
                this.inSwitch = true;
                return interfaceC1723540uqL;
            }
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicPriorityContainerLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.subPriority = new ArrayList();
    }

    public final <T extends InterfaceC1723540uqL> boolean requestCheckPriorityFromChild$rips_release(T t2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("priority check request from ");
        sb.append(t2);
        C1737900vDV.LIZIZ(StringBuilderCache.release(sb));
        requestCheckPriority();
        return Intrinsics.areEqual(t2, this.curShowPriority);
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsLogic
    public void onChildrenActive(InterfaceC1738350vEE logic, int i, DisplayTiming displayTiming) {
        Intrinsics.checkNotNullParameter(logic, "logic");
        Intrinsics.checkNotNullParameter(displayTiming, "displayTiming");
        if (logic instanceof InterfaceC1723540uqL) {
            InterfaceC1723540uqL interfaceC1723540uqL = (InterfaceC1723540uqL) logic;
            this.subPriority.add(new C1723530uqK(interfaceC1723540uqL, i));
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(this.subPriority, new AComparatorS85S0000000_34(4));
            this.subPriority.clear();
            this.subPriority.addAll(listSortedWith);
            interfaceC1723540uqL.bindPriorityHost(this);
            if (displayTiming == DisplayTiming.WithFirstFrame) {
                requestCheckPriority();
            }
        }
    }
}
