package com.ss.android.ugc.aweme.rips;

import X.InterfaceC1728110uxi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import com.ss.android.ugc.aweme.rips.State;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class NestedRipsUI<logic extends NestedRipsLogic<state>, state extends State> extends RipsUI<logic, state> {
    public final List<RipsUI<?, ?>> children;
    public final List<RipsUI<?, ?>> childrenToConsume;

    public void onAllChildrenActive() {
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final List<RipsUI<?, ?>> getChildren() {
        return this.children;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void afterLogicCreate() {
        super.afterLogicCreate();
        this.childrenToConsume.addAll(this.children);
    }

    public final void attach(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke();
    }

    public LifecycleOwner provideLifeCycleOwner$rips_release(RipsUI<?, ?> ui) {
        LifecycleOwner lifecycleOwnerProvideLifeCycleOwner$rips_release;
        Intrinsics.checkNotNullParameter(ui, "ui");
        NestedRipsUI<?, ?> parent = getParent();
        if (parent != null && (lifecycleOwnerProvideLifeCycleOwner$rips_release = parent.provideLifeCycleOwner$rips_release(this)) != null) {
            return lifecycleOwnerProvideLifeCycleOwner$rips_release;
        }
        return getRipsContext().getLifecycleOwner();
    }

    public void onChildActive(RipsUI<?, ?> child) {
        Intrinsics.checkNotNullParameter(child, "child");
        this.childrenToConsume.remove(child);
        getLogic().onChildrenActive(child.getLogic$rips_release(), this.children.indexOf(child), child.getDisplayTiming());
        if (this.childrenToConsume.isEmpty()) {
            onAllChildrenActive();
            getLogic().onAllChildrenActive();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void linkToParent(RipsUI<?, ?> ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.children.add(ui);
        ui.setParent(this);
        ui.setParentClazz(getClass());
        if (getDisplayTiming().compareTo(ui.getDisplayTiming()) <= 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parent's display time greater than child, parent is ");
        sb.append(getParent());
        sb.append(", child is ");
        sb.append(ui);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public final /* synthetic */ <S extends State, L extends BasicRipsLogic<S>, T extends RipsUI<L, S>> void bind(T ui, int i) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        linkToParent(ui);
        InterfaceC1728110uxi ripsContext = getRipsContext();
        Intrinsics.reifiedOperationMarker(4, "T");
        Intrinsics.reifiedOperationMarker(4, "L");
        Intrinsics.reifiedOperationMarker(4, "S");
        ripsContext.bindInternal(ui, i, RipsUI.class, BasicRipsLogic.class, State.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedRipsUI(InterfaceC1728110uxi ripsContext, boolean z, boolean z2, TaskPriority logicPriority, TaskPriority uiPriority, DisplayTiming displayTiming) {
        super(ripsContext, z, z2, logicPriority, uiPriority, displayTiming, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(logicPriority, "logicPriority");
        Intrinsics.checkNotNullParameter(uiPriority, "uiPriority");
        Intrinsics.checkNotNullParameter(displayTiming, "displayTiming");
        this.children = new ArrayList();
        this.childrenToConsume = new ArrayList();
    }
}
