package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.process;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SceneSelectConfig {
    public final List<String> absoluteScene;
    public final List<String> plusScene;
    public final List<String> reduceScene;

    public final SceneSelectConfig copy(List<String> list, List<String> list2, List<String> reduceScene) {
        Intrinsics.checkNotNullParameter(reduceScene, "reduceScene");
        return new SceneSelectConfig(list, list2, reduceScene);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SceneSelectConfig)) {
            return false;
        }
        SceneSelectConfig sceneSelectConfig = (SceneSelectConfig) obj;
        return Intrinsics.areEqual(this.absoluteScene, sceneSelectConfig.absoluteScene) && Intrinsics.areEqual(this.plusScene, sceneSelectConfig.plusScene) && Intrinsics.areEqual(this.reduceScene, sceneSelectConfig.reduceScene);
    }

    public int hashCode() {
        List<String> list = this.absoluteScene;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.plusScene;
        return ((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + this.reduceScene.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SceneSelectConfig(absoluteScene=");
        sb.append(this.absoluteScene);
        sb.append(", plusScene=");
        sb.append(this.plusScene);
        sb.append(", reduceScene=");
        sb.append(this.reduceScene);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getAbsoluteScene() {
        return this.absoluteScene;
    }

    public final List<String> getPlusScene() {
        return this.plusScene;
    }

    public final List<String> getReduceScene() {
        return this.reduceScene;
    }

    public SceneSelectConfig() {
        this(null, null, CollectionsKt__CollectionsKt.emptyList());
    }

    public SceneSelectConfig(List<String> list, List<String> list2, List<String> reduceScene) {
        Intrinsics.checkNotNullParameter(reduceScene, "reduceScene");
        this.absoluteScene = list;
        this.plusScene = list2;
        this.reduceScene = reduceScene;
    }
}
