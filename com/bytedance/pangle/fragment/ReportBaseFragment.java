package com.bytedance.pangle.fragment;

import android.app.Application;
import android.app.Fragment;
import android.content.Context;
import com.bytedance.pangle.Zeus;
import com.bytedance.timon.scenecontext.SceneContextTracker;

/* loaded from: classes3.dex */
public class ReportBaseFragment extends Fragment {
    public Application.ActivityLifecycleCallbacks callbacks = new c(this);

    @Override // android.app.Fragment
    public void onAttach(Context context) {
        boolean zPush = SceneContextTracker.push(this, "onAttach", "fragment");
        com_bytedance_pangle_fragment_ReportBaseFragment_fork_by_sceneContext_onAttach(context);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public void onDetach() {
        boolean zPush = SceneContextTracker.push(this, "onDetach", "fragment");
        com_bytedance_pangle_fragment_ReportBaseFragment_fork_by_sceneContext_onDetach();
        SceneContextTracker.pop(zPush);
    }

    public void com_bytedance_pangle_fragment_ReportBaseFragment_fork_by_sceneContext_onDetach() {
        super.onDetach();
        Zeus.getAppApplication().unregisterActivityLifecycleCallbacks(this.callbacks);
    }

    public void com_bytedance_pangle_fragment_ReportBaseFragment_fork_by_sceneContext_onAttach(Context context) {
        super.onAttach(context);
        Zeus.getAppApplication().registerActivityLifecycleCallbacks(this.callbacks);
    }
}
