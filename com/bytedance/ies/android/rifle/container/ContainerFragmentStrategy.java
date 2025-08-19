package com.bytedance.ies.android.rifle.container;

import X.C1541660q6z;
import android.app.Activity;
import com.bytedance.ies.uikit.base.AbsFragment;

/* loaded from: classes26.dex */
public abstract class ContainerFragmentStrategy implements ILoadContainerStrategy {
    @Override // com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
    public abstract Activity getContext();

    public C1541660q6z getFragmentDelegate() {
        return null;
    }

    public AbsFragmentTransaction getFragmentTransactionParams() {
        return null;
    }

    public boolean needLoadAfterActivityCreated() {
        return true;
    }

    public abstract void replaceFragment(AbsFragment absFragment);

    @Override // com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
    public ContainerType getType() {
        return ContainerType.FRAGMENT;
    }
}
