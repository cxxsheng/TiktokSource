package com.ss.android.ugc.common.component.fragment;

import X.InterfaceC1403770mWa;
import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.common.component.ComponentProvidor;

/* loaded from: classes24.dex */
public abstract class ComponentFragment extends AbsFragment implements ComponentProvidor<InterfaceC1403770mWa> {
    public SparseArray<InterfaceC1403770mWa> mComponents;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/common/component/fragment/ComponentFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ComponentFragment";
    }

    public abstract SparseArray<InterfaceC1403770mWa> registerComponents();

    @Override // com.ss.android.ugc.common.component.ComponentProvidor
    public SparseArray<InterfaceC1403770mWa> getComponents() {
        return this.mComponents;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        if (this.mComponents != null) {
            for (int i = 0; i < this.mComponents.size(); i++) {
                this.mComponents.valueAt(i).onDestroy();
            }
        }
        super.onDestroy();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.mComponents != null) {
            for (int i = 0; i < this.mComponents.size(); i++) {
                this.mComponents.valueAt(i).onPause();
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.mComponents != null) {
            for (int i = 0; i < this.mComponents.size(); i++) {
                this.mComponents.valueAt(i).onResume();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (this.mComponents != null) {
            for (int i = 0; i < this.mComponents.size(); i++) {
                this.mComponents.valueAt(i).onStart();
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (this.mComponents != null) {
            for (int i = 0; i < this.mComponents.size(); i++) {
                this.mComponents.valueAt(i).onStop();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        if (this.mComponents != null) {
            for (int i = 0; i < this.mComponents.size(); i++) {
                this.mComponents.valueAt(i).onDetach();
            }
            this.mComponents.clear();
            this.mComponents = null;
        }
        super.onDetach();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.android.ugc.common.component.ComponentProvidor
    public InterfaceC1403770mWa getComponent(int i) {
        return this.mComponents.get(i);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.mComponents != null) {
            for (int i = 0; i < this.mComponents.size(); i++) {
                this.mComponents.valueAt(i).onConfigurationChanged(configuration);
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.mComponents != null) {
            for (int i = 0; i < this.mComponents.size(); i++) {
                this.mComponents.valueAt(i).onCreate(bundle);
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (this.mComponents != null) {
            for (int i = 0; i < this.mComponents.size(); i++) {
                this.mComponents.valueAt(i).onSaveInstanceState(bundle);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        if (this.mComponents != null) {
            for (int i = 0; i < this.mComponents.size(); i++) {
                this.mComponents.valueAt(i).onViewStateRestored(bundle);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        this.mComponents = registerComponents();
        for (int i = 0; i < this.mComponents.size(); i++) {
            this.mComponents.valueAt(i).onAttach(activity, this);
        }
        super.onAttach(activity);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }
}
