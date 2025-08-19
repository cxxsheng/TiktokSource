package com.bytedance.kmp.live.commonui.feed;

import X.C385640ExT;
import X.InterfaceC379810Eo4;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.kmp.live.commonui.feed.vm.FlexListViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes54.dex */
public final class FlexListDataCenter<P, R> {
    public FlexListViewModel<P, R> LIZ;
    public final List<InterfaceC379810Eo4<R>> LIZIZ = new ArrayList();
    public final Set<Function1<List<? extends R>, Unit>> LIZJ = new LinkedHashSet();

    public final void LIZIZ() {
        LIZLLL(new ALambdaS839S0100000_8(this, 86));
    }

    public final List<R> LIZJ() {
        StateFlow<C385640ExT<P, R>> stateFlow;
        C385640ExT<P, R> value;
        List<R> list;
        List<R> mutableList;
        FlexListViewModel<P, R> flexListViewModel = this.LIZ;
        if (flexListViewModel == null || (stateFlow = flexListViewModel.d) == null || (value = stateFlow.getValue()) == null || (list = value.LIZ) == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            return new ArrayList();
        }
        return mutableList;
    }

    public final void LIZ(List<? extends R> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LIZLLL(new ALambdaS533S0200000_8(this, data, 14));
    }

    public final void LJFF(List<? extends R> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        LIZLLL(new ALambdaS533S0200000_8(this, items, 15));
    }

    public final void LIZLLL(Function0<Unit> function0) {
        CoroutineScope viewModelScope;
        FlexListViewModel<P, R> flexListViewModel = this.LIZ;
        if (flexListViewModel == null || (viewModelScope = ViewModelKt.getViewModelScope(flexListViewModel)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(viewModelScope, null, null, new FlexListDataCenter$launchSafety$1(function0, null), 3, null);
    }

    public final void LJ(List<? extends R> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = new ArrayList();
        for (Object obj : data) {
            Iterator it = ((ArrayList) this.LIZIZ).iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((InterfaceC379810Eo4) it.next()).LIZ(obj, arrayList)) {
                        break;
                    }
                } else {
                    arrayList.add(obj);
                    break;
                }
            }
        }
        Iterator<Function1<List<? extends R>, Unit>> it2 = this.LIZJ.iterator();
        while (it2.hasNext()) {
            it2.next().invoke(arrayList);
        }
    }
}
