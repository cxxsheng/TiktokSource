package com.ss.android.ugc.aweme.im.business.chat.msgcell.common;

import X.C05I4;
import X.C0MPV;
import X.C1711330uWe;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C559630LqQ;
import X.C581680Mkt;
import X.InterfaceC1710670uVa;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.jvm.internal.ALambdaS123S0201000_34;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class AbsCellUI<S extends C05I4> implements InterfaceC1710670uVa<S> {
    public int bindStateCount;
    public View cacheView;
    public boolean checkCreate;
    public boolean checkViewCreated;
    public boolean hasMobErrorCount;
    public View itemView;
    public InterfaceC581950MlK mHolderContext;
    public View mMyView;
    public S mState;
    public int stubViewId = -1;
    public int addType = -1;

    public abstract int getContainerId();

    @Override // X.InterfaceC1710670uVa
    public ViewGroup.LayoutParams getLayoutParams() {
        return null;
    }

    @Override // X.InterfaceC1710750uVi
    public boolean isContentCell() {
        return false;
    }

    public void onAfterBind(S state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
    }

    @Override // X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
    }

    public void onBeforeBind(S state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
    }

    public abstract void onBindState(S s, int i, List<? extends Object> list);

    public abstract View onCreateView(Context context, ViewGroup viewGroup);

    @Override // X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
    }

    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
    }

    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
    }

    public final void cellRecycled() {
        unBind();
    }

    public final int getAddType() {
        return this.addType;
    }

    public final S getMState() {
        return this.mState;
    }

    @Override // X.InterfaceC1710620uVV
    public final void onRecycled() {
        unBind();
    }

    public final View getCellView() {
        return getMMyView();
    }

    @Override // X.InterfaceC1710670uVa
    public String getCellType() {
        return getClass().getSimpleName();
    }

    public final View getItemView() {
        View view = this.itemView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itemView");
        return null;
    }

    public final InterfaceC581950MlK getMHolderContext() {
        InterfaceC581950MlK interfaceC581950MlK = this.mHolderContext;
        if (interfaceC581950MlK != null) {
            return interfaceC581950MlK;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mHolderContext");
        return null;
    }

    public final View getMMyView() {
        View view = this.mMyView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mMyView");
        return null;
    }

    @Override // X.InterfaceC1710670uVa
    public final int getStubOrContainerId() {
        int i = this.stubViewId;
        if (i == -1) {
            return getContainerId();
        }
        return i;
    }

    private final BaseImComponent getBaseChatComponent() {
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return C1711330uWe.LIZ(context);
    }

    public void unBind() {
        this.bindStateCount = 0;
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_PROFILE_CELL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unBind ");
        sb.append(this);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1710750uVi
    public final void setAddType(int i) {
        this.addType = i;
    }

    public final void setMState(S s) {
        this.mState = s;
    }

    public final void setItemView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.itemView = view;
    }

    public final void setMHolderContext(InterfaceC581950MlK interfaceC581950MlK) {
        Intrinsics.checkNotNullParameter(interfaceC581950MlK, "<set-?>");
        this.mHolderContext = interfaceC581950MlK;
    }

    public final void setMMyView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.mMyView = view;
    }

    public final <T extends View> T bindView(int i) {
        T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), i);
        if (t2 == null) {
            return null;
        }
        return t2;
    }

    public final void cellReuse(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        onViewReuse(itemView);
    }

    @Override // X.InterfaceC1710750uVi
    public final void initContext(InterfaceC581950MlK holderContext) {
        Intrinsics.checkNotNullParameter(holderContext, "holderContext");
        setMHolderContext(holderContext);
    }

    @Override // X.InterfaceC1710670uVa
    public final void logOnceWhenAttachToWindow(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        logOnlyOnceWhenAttachToWindow(message);
    }

    public void onViewReuse(View newItemView) {
        Intrinsics.checkNotNullParameter(newItemView, "newItemView");
        setItemView(newItemView);
    }

    @Override // X.InterfaceC1710670uVa
    public final void setClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        onSetClickListener(parent);
    }

    public final <T extends BaseImComponent> T getComponent(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        BaseImComponent baseChatComponent = getBaseChatComponent();
        if (baseChatComponent != null) {
            return (T) baseChatComponent.LJIILJJIL(clazz);
        }
        return null;
    }

    public void onViewStubInflated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.stubViewId = getMMyView().getId();
        setMMyView(view);
    }

    public void logOnlyOnceWhenAttachToWindow(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (PlatformAbility.LIZIZ.getPerfOpt().LJJIII()) {
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(message.getMsgType(), "im_vh_type");
        c1849320y7D.LJIL(1, "is_split");
        C1866710yZG.LJFF("im_view_holder_show", c1849320y7D.builder());
    }

    @Override // X.InterfaceC1710670uVa
    public final void viewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.checkViewCreated) {
            C559630LqQ.LJFF("multi viewCreated", true, false, false, 12);
        } else {
            this.checkViewCreated = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parent = ");
        sb.append(parent);
        C0MPV.LIZ("CellPerf/viewCreated", StringBuilderCache.release(sb), new ALambdaS559S0200000_34((AbsCellUI) this, parent, (ViewGroup) 37));
    }

    @Override // X.InterfaceC1710750uVi
    public final void preloadView(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.checkCreate) {
            return;
        }
        this.cacheView = onCreateView(context, parent);
    }

    @Override // X.InterfaceC1710670uVa
    public final View createView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (this.checkCreate) {
            return getMMyView();
        }
        this.checkCreate = true;
        View viewOnCreateView = this.cacheView;
        if (viewOnCreateView == null) {
            viewOnCreateView = onCreateView(context, itemView);
        }
        setMMyView(viewOnCreateView);
        setItemView(itemView);
        return getMMyView();
    }

    @Override // X.InterfaceC1710670uVa
    public final void afterBind(C581680Mkt<C05I4> state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position = ");
        sb.append(i);
        C0MPV.LIZ("CellPerf/afterBind", StringBuilderCache.release(sb), new ALambdaS123S0201000_34((AbsCellUI) this, i, (int) payloads, (List<? extends Object>) 7));
    }

    @Override // X.InterfaceC1710670uVa
    public final void beforeBind(C581680Mkt<C05I4> state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (!this.checkViewCreated) {
            C559630LqQ.LJFF("viewCreated check error", true, false, false, 12);
        }
        S s = state.LIZ;
        Intrinsics.checkNotNull(s, "null cannot be cast to non-null type S of com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI");
        this.mState = s;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position = ");
        sb.append(i);
        C0MPV.LIZ("CellPerf/bindState", StringBuilderCache.release(sb), new ALambdaS123S0201000_34((AbsCellUI) this, i, (int) payloads, (List<? extends Object>) 9));
    }

    @Override // X.InterfaceC1710670uVa
    public final void bindState(C581680Mkt<C05I4> state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position = ");
        sb.append(i);
        C0MPV.LIZ("CellPerf/bindState", StringBuilderCache.release(sb), new ALambdaS123S0201000_34((AbsCellUI) this, i, (int) payloads, (List<? extends Object>) 11));
    }
}
