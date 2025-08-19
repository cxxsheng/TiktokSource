package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SceneStoreConfig {
    public final int priority;
    public final Set<String> rankFeature;
    public final List<String> scenes;
    public final int size;

    public final SceneStoreConfig copy(List<String> scenes, int i, Set<String> set, int i2) {
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        return new SceneStoreConfig(scenes, i, set, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SceneStoreConfig)) {
            return false;
        }
        SceneStoreConfig sceneStoreConfig = (SceneStoreConfig) obj;
        return Intrinsics.areEqual(this.scenes, sceneStoreConfig.scenes) && this.size == sceneStoreConfig.size && Intrinsics.areEqual(this.rankFeature, sceneStoreConfig.rankFeature) && this.priority == sceneStoreConfig.priority;
    }

    public int hashCode() {
        int iHashCode = ((this.scenes.hashCode() * 31) + this.size) * 31;
        Set<String> set = this.rankFeature;
        return ((iHashCode + (set == null ? 0 : set.hashCode())) * 31) + this.priority;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SceneStoreConfig(scenes=");
        sb.append(this.scenes);
        sb.append(", size=");
        sb.append(this.size);
        sb.append(", rankFeature=");
        sb.append(this.rankFeature);
        sb.append(", priority=");
        sb.append(this.priority);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getPriority() {
        return this.priority;
    }

    public final Set<String> getRankFeature() {
        return this.rankFeature;
    }

    public final List<String> getScenes() {
        return this.scenes;
    }

    public final int getSize() {
        return this.size;
    }

    public SceneStoreConfig(List<String> scenes, int i, Set<String> set, int i2) {
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        this.scenes = scenes;
        this.size = i;
        this.rankFeature = set;
        this.priority = i2;
    }
}
