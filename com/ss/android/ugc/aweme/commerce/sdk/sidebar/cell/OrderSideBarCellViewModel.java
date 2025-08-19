package com.ss.android.ugc.aweme.commerce.sdk.sidebar.cell;

import X.C2185791AZq;
import X.InterfaceC2185761AZn;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;

/* loaded from: classes42.dex */
public final class OrderSideBarCellViewModel extends JediViewModel<OrderSideBarCellState> {
    public final InterfaceC2185761AZn a = new C2185791AZq();

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new OrderSideBarCellState(false, null, null);
    }
}
