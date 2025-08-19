package com.bytedance.ies.uikit.base;

/* loaded from: classes22.dex */
public abstract class AbsTabFragment extends AbsFragment implements ITabFragment {
    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/ies/uikit/base/AbsTabFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AbsTabFragment";
    }

    public String getTabName() {
        return null;
    }

    @Override // com.bytedance.ies.uikit.base.ITabFragment
    public void onTabSelected() {
    }

    @Override // com.bytedance.ies.uikit.base.ITabFragment
    public void onTabUnSelected() {
    }
}
