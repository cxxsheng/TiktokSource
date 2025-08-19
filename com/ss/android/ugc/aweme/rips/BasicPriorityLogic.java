package com.ss.android.ugc.aweme.rips;

import X.InterfaceC1723540uqL;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class BasicPriorityLogic<state extends State> extends BasicRipsLogic<state> implements InterfaceC1723540uqL {
    public BasicPriorityContainerLogic<?> host;

    public boolean canBlockCheck() {
        return true;
    }

    public boolean canSwitchFrom(InterfaceC1723540uqL interfaceC1723540uqL) {
        return true;
    }

    public abstract int checkPriorityState();

    public abstract void performHide();

    public abstract void performShow();

    public boolean requestToHide() {
        return false;
    }

    public boolean requestToShow() {
        return false;
    }

    public String getPriorityTag() {
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "this.javaClass.name");
        return name;
    }

    public boolean requestCheckPriority() {
        BasicPriorityContainerLogic<?> basicPriorityContainerLogic = this.host;
        if (basicPriorityContainerLogic != null) {
            return basicPriorityContainerLogic.requestCheckPriorityFromChild$rips_release(this);
        }
        return false;
    }

    @Override // X.InterfaceC1723540uqL
    public void bindPriorityHost(BasicPriorityContainerLogic<?> host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.host = host;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicPriorityLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }
}
