package com.bytedance.ies.ugc.aweme.cube.api.config;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class CubeConfig {
    public final Activity activity;
    public CubeInitConfig cubeInitConfig;
    public LynxInitConfig lynxInitConfig;
    public LynxLoadConfig lynxLoadConfig;
    public final String scene;

    public final CubeConfig copy(Activity activity, String scene, CubeInitConfig cubeInitConfig, LynxInitConfig lynxInitConfig, LynxLoadConfig lynxLoadConfig) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(cubeInitConfig, "cubeInitConfig");
        Intrinsics.checkNotNullParameter(lynxInitConfig, "lynxInitConfig");
        Intrinsics.checkNotNullParameter(lynxLoadConfig, "lynxLoadConfig");
        return new CubeConfig(activity, scene, cubeInitConfig, lynxInitConfig, lynxLoadConfig);
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final CubeInitConfig getCubeInitConfig() {
        return this.cubeInitConfig;
    }

    public final LynxInitConfig getLynxInitConfig() {
        return this.lynxInitConfig;
    }

    public final LynxLoadConfig getLynxLoadConfig() {
        return this.lynxLoadConfig;
    }

    public final String getScene() {
        return this.scene;
    }

    public int hashCode() {
        return (((((((this.activity.hashCode() * 31) + this.scene.hashCode()) * 31) + this.cubeInitConfig.hashCode()) * 31) + this.lynxInitConfig.hashCode()) * 31) + this.lynxLoadConfig.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CubeConfig(activity=");
        sb.append(this.activity);
        sb.append(", cubeInitConfig=");
        sb.append(this.cubeInitConfig);
        sb.append(", lynxInitConfig=");
        sb.append(this.lynxInitConfig);
        sb.append(", lynxLoadConfig=");
        sb.append(this.lynxLoadConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setCubeInitConfig(CubeInitConfig cubeInitConfig) {
        Intrinsics.checkNotNullParameter(cubeInitConfig, "<set-?>");
        this.cubeInitConfig = cubeInitConfig;
    }

    public final void setLynxInitConfig(LynxInitConfig lynxInitConfig) {
        Intrinsics.checkNotNullParameter(lynxInitConfig, "<set-?>");
        this.lynxInitConfig = lynxInitConfig;
    }

    public final void setLynxLoadConfig(LynxLoadConfig lynxLoadConfig) {
        Intrinsics.checkNotNullParameter(lynxLoadConfig, "<set-?>");
        this.lynxLoadConfig = lynxLoadConfig;
    }

    public final List<String> different(CubeConfig cubeConfig) {
        ArrayList arrayList = new ArrayList();
        if (cubeConfig == null) {
            arrayList.add("CubeConfig");
            return arrayList;
        }
        if (!Intrinsics.areEqual(this.activity, cubeConfig.activity)) {
            arrayList.add("CubeConfig.activity");
        }
        if (!Intrinsics.areEqual(this.scene, cubeConfig.scene)) {
            arrayList.add("CubeConfig.scene");
        }
        arrayList.addAll(this.cubeInitConfig.different(cubeConfig.cubeInitConfig));
        arrayList.addAll(this.lynxInitConfig.different(cubeConfig.lynxInitConfig));
        return arrayList;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(CubeConfig.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig");
        CubeConfig cubeConfig = (CubeConfig) obj;
        if (Intrinsics.areEqual(this.activity, cubeConfig.activity) && Intrinsics.areEqual(this.scene, cubeConfig.scene) && Intrinsics.areEqual(this.cubeInitConfig, cubeConfig.cubeInitConfig) && Intrinsics.areEqual(this.lynxInitConfig, cubeConfig.lynxInitConfig) && Intrinsics.areEqual(this.lynxLoadConfig, cubeConfig.lynxLoadConfig)) {
            return true;
        }
        return false;
    }

    public CubeConfig(Activity activity, String scene, CubeInitConfig cubeInitConfig, LynxInitConfig lynxInitConfig, LynxLoadConfig lynxLoadConfig) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(cubeInitConfig, "cubeInitConfig");
        Intrinsics.checkNotNullParameter(lynxInitConfig, "lynxInitConfig");
        Intrinsics.checkNotNullParameter(lynxLoadConfig, "lynxLoadConfig");
        this.activity = activity;
        this.scene = scene;
        this.cubeInitConfig = cubeInitConfig;
        this.lynxInitConfig = lynxInitConfig;
        this.lynxLoadConfig = lynxLoadConfig;
    }
}
