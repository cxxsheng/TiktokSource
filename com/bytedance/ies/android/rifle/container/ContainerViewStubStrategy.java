package com.bytedance.ies.android.rifle.container;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewStub;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class ContainerViewStubStrategy implements ILoadContainerStrategy {
    public ViewGroup.LayoutParams adjustLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return null;
    }

    public abstract ViewStub getViewStub();

    public boolean needAutoReleaseWhenDetached() {
        return true;
    }

    public boolean useCache() {
        return true;
    }

    @Override // com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
    public ContainerType getType() {
        return ContainerType.VIEW_BY_STUB_INFLATE;
    }

    @Override // com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
    public Context getContext() {
        Context context = getViewStub().getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "getViewStub().context");
        return context;
    }
}
