package com.bytedance.ies.ugc.aweme.category.component.fragment;

import X.C1068520dnr;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.Lifecycle;
import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.ies.uikit.base.AbsFragment;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public abstract class ChainLifecycleFragment extends AbsFragment implements ChainLifecycleOwner {
    public final Lazy c = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C1068520dnr.class), new ALambdaS855S0100000_24(new ALambdaS855S0100000_24((Fragment) this, 8), 9), null);

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/category/component/fragment/ChainLifecycleFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ChainLifecycleFragment";
    }

    @Override // com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner
    public final ChainLifecycleOwner.Scope kL() {
        return ChainLifecycleOwner.Scope.FRAGMENT;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    public ChainLifecycleOwner SR() {
        KeyEventDispatcher.Component activity = getActivity();
        if (activity instanceof ChainLifecycleOwner) {
            return (ChainLifecycleOwner) activity;
        }
        return null;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        uV().Yk1(Lifecycle.Event.ON_DESTROY);
        super.onDestroy();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onPause() {
        uV().Yk1(Lifecycle.Event.ON_PAUSE);
        super.onPause();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        uV().Yk1(Lifecycle.Event.ON_RESUME);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        uV().Yk1(Lifecycle.Event.ON_START);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        uV().Yk1(Lifecycle.Event.ON_STOP);
        super.onStop();
    }

    public final C1068520dnr uV() {
        return (C1068520dnr) this.c.getValue();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        uV().Yk1(Lifecycle.Event.ON_CREATE);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
    }
}
