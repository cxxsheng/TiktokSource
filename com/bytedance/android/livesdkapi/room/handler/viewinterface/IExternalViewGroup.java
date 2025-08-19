package com.bytedance.android.livesdkapi.room.handler.viewinterface;

import X.InterfaceC1447650nfM;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes46.dex */
public interface IExternalViewGroup {
    void add(InterfaceC1447650nfM interfaceC1447650nfM);

    void addListener(Function3<? super IExternalViewGroup, ? super InterfaceC1447650nfM, ? super ExternalViewGroupAction, Unit> function3);

    InterfaceC1447650nfM childAt(int i);

    int childCount();

    void remove(InterfaceC1447650nfM interfaceC1447650nfM);

    void removeListener(Function3<? super IExternalViewGroup, ? super InterfaceC1447650nfM, ? super ExternalViewGroupAction, Unit> function3);
}
