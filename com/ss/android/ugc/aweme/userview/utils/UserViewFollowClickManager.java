package com.ss.android.ugc.aweme.userview.utils;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS922S0100000_38;

/* loaded from: classes33.dex */
public final class UserViewFollowClickManager {
    public static final Map<LifecycleOwner, FollowClickRecorder> LIZ = new LinkedHashMap();

    public static FollowClickRecorder LIZ(LifecycleOwner lifecycleOwner) {
        Map<LifecycleOwner, FollowClickRecorder> map = LIZ;
        FollowClickRecorder followClickRecorder = (FollowClickRecorder) ((LinkedHashMap) map).get(lifecycleOwner);
        if (followClickRecorder != null) {
            return followClickRecorder;
        }
        if (lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED) && lifecycleOwner.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            FollowClickRecorder followClickRecorder2 = new FollowClickRecorder(lifecycleOwner, new ALambdaS922S0100000_38(lifecycleOwner, 984));
            map.put(lifecycleOwner, followClickRecorder2);
            return followClickRecorder2;
        }
        return null;
    }
}
