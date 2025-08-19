package com.bytedance.classroom.classroom_base.router;

import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.classroom.classroom_base.router.model.abs.AbsClassroomRouterParam;
import com.bytedance.classroom.classroom_base.tools.utils.ActivityConfigChangeListener;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import java.io.Serializable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class AbsContainerFragment<R extends AbsClassroomRouterParam> extends Fragment implements SceneInterface {
    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/classroom/classroom_base/router/AbsContainerFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AbsContainerFragment";
    }

    public final R uV() {
        Serializable serializable;
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("router_param_instance");
        } else {
            serializable = null;
        }
        if (!(serializable instanceof AbsClassroomRouterParam)) {
            return null;
        }
        return (R) serializable;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        ActivityConfigChangeListener.INSTANCE.getClass();
        Iterator<ActivityConfigChangeListener.OnConfigChangedListener> it = ActivityConfigChangeListener.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onConfigChange(newConfig);
        }
    }
}
