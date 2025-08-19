package com.ss.android.ugc.aweme.rips;

import X.InterfaceC1723540uqL;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class NestedPriorityLogic<state extends State> extends NestedRipsLogic<state> implements InterfaceC1723540uqL {
    public BasicPriorityContainerLogic<?> host;
    public int priorityState;

    public static /* synthetic */ void getPriorityState$annotations() {
    }

    @Override // X.InterfaceC1723540uqL
    public boolean canBlockCheck() {
        return true;
    }

    @Override // X.InterfaceC1723540uqL
    public boolean canSwitchFrom(InterfaceC1723540uqL interfaceC1723540uqL) {
        return true;
    }

    public abstract void performHide();

    public abstract void performShow();

    @Override // X.InterfaceC1723540uqL
    public final int checkPriorityState() {
        return this.priorityState;
    }

    public boolean requestToHide() {
        this.priorityState = 0;
        return requestCheckPriority();
    }

    public boolean requestToShow() {
        this.priorityState = 1;
        return requestCheckPriority();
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
    public NestedPriorityLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.priorityState = -1;
    }
}
