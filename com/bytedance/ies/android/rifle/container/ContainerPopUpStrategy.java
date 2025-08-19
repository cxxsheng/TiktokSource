package com.bytedance.ies.android.rifle.container;

import android.view.ViewGroup;

/* loaded from: classes26.dex */
public abstract class ContainerPopUpStrategy implements ILoadContainerStrategy {
    public ViewGroup getContainerView() {
        return null;
    }

    @Override // com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
    public ContainerType getType() {
        return ContainerType.POPUP;
    }
}
