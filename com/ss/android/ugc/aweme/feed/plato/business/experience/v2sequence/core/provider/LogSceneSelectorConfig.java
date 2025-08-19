package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LogSceneSelectorConfig {
    public final Map<String, String> sceneTranslate;
    public final List<String> scenes;

    public final LogSceneSelectorConfig copy(List<String> scenes, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        return new LogSceneSelectorConfig(scenes, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LogSceneSelectorConfig)) {
            return false;
        }
        LogSceneSelectorConfig logSceneSelectorConfig = (LogSceneSelectorConfig) obj;
        return Intrinsics.areEqual(this.scenes, logSceneSelectorConfig.scenes) && Intrinsics.areEqual(this.sceneTranslate, logSceneSelectorConfig.sceneTranslate);
    }

    public int hashCode() {
        int iHashCode = this.scenes.hashCode() * 31;
        Map<String, String> map = this.sceneTranslate;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogSceneSelectorConfig(scenes=");
        sb.append(this.scenes);
        sb.append(", sceneTranslate=");
        sb.append(this.sceneTranslate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> getSceneTranslate() {
        return this.sceneTranslate;
    }

    public final List<String> getScenes() {
        return this.scenes;
    }

    public LogSceneSelectorConfig(List<String> scenes, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(scenes, "scenes");
        this.scenes = scenes;
        this.sceneTranslate = map;
    }
}
