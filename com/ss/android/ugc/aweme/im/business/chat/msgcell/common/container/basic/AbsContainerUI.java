package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.basic;

import X.InterfaceC1710680uVb;
import X.InterfaceC581890MlE;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.List;
import kotlin.jvm.internal.ALambdaS123S0201000_34;
import kotlin.jvm.internal.ALambdaS153S0400000_34;
import kotlin.jvm.internal.ALambdaS178S0101000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class AbsContainerUI implements InterfaceC1710680uVb {
    public int addType = -1;
    public View cacheView;
    public boolean checkCreate;
    public InterfaceC581950MlK holderContext;
    public InterfaceC581890MlE interact;
    public View mContainerView;

    @Override // X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
    }

    public void onBeforeBind(InterfaceC581890MlE state, int i) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    public abstract void onBindState(InterfaceC581890MlE interfaceC581890MlE, int i);

    public abstract View onCreateView(Context context, ViewGroup viewGroup);

    @Override // X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
    }

    public void onViewCreated(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
    }

    public void onViewReuse(View newItemView) {
        Intrinsics.checkNotNullParameter(newItemView, "newItemView");
    }

    public void unBind() {
    }

    public final void cellRecycled() {
        unBind();
    }

    public int getAddType() {
        return this.addType;
    }

    public final InterfaceC581890MlE getInteract() {
        return this.interact;
    }

    public final View getMContainerView() {
        return this.mContainerView;
    }

    @Override // X.InterfaceC1710620uVV
    public final void onRecycled() {
        unBind();
    }

    public final String getContainerName() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final InterfaceC581950MlK getHolderContext() {
        InterfaceC581950MlK interfaceC581950MlK = this.holderContext;
        if (interfaceC581950MlK != null) {
            return interfaceC581950MlK;
        }
        Intrinsics.throwUninitializedPropertyAccessException("holderContext");
        return null;
    }

    @Override // X.InterfaceC1710690uVc
    public void setAddType(int i) {
        this.addType = i;
    }

    public final void setInteract(InterfaceC581890MlE interfaceC581890MlE) {
        this.interact = interfaceC581890MlE;
    }

    public final void setMContainerView(View view) {
        this.mContainerView = view;
    }

    public final void setHolderContext(InterfaceC581950MlK interfaceC581950MlK) {
        Intrinsics.checkNotNullParameter(interfaceC581950MlK, "<set-?>");
        this.holderContext = interfaceC581950MlK;
    }

    public final void cellReuse(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        onViewReuse(itemView);
    }

    @Override // X.InterfaceC1710680uVb
    public final void beforeBind(InterfaceC581890MlE state, int i) {
        Intrinsics.checkNotNullParameter(state, "state");
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJFF(ActionType.BEFORE_BIND_CELL_STATE, new ALambdaS123S0201000_34(this, state, i, 18), new ALambdaS865S0100000_34(this, 435));
    }

    @Override // X.InterfaceC1710680uVb
    public final void bindState(InterfaceC581890MlE state, int i) {
        Intrinsics.checkNotNullParameter(state, "state");
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJFF(ActionType.BIND_CELL_STATE, new ALambdaS123S0201000_34(this, state, i, 19), new ALambdaS178S0101000_34(this, i, 14));
    }

    @Override // X.InterfaceC1710680uVb
    public final void preloadView(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.checkCreate) {
            return;
        }
        this.cacheView = onCreateView(context, parent);
    }

    @Override // X.InterfaceC1710680uVb
    public final void viewCreated(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        long jCurrentTimeMillis = System.currentTimeMillis();
        onViewCreated(context, parent);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parent = ");
        sb.append(parent);
        sb.append(", time = ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        IMLog.LIZIZ("CellPerf/viewCreated", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1710680uVb
    public final View createView(Context context, ViewGroup parent, InterfaceC581950MlK holderContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(holderContext, "holderContext");
        List<Long> list = ImDropMonitor.LIZ;
        return (View) ImDropMonitor.LJ(ActionType.CREATE_CELL_VIEW, new ALambdaS153S0400000_34(this, holderContext, context, parent, 3), new ALambdaS865S0100000_34(this, 436));
    }
}
