package com.bytedance.ies.ugc.aweme.photos.ab;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Config {

    @SerializedName("support_scene")
    public final List<String> scenes;

    public final Config copy(List<String> list) {
        return new Config(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Config) && Intrinsics.areEqual(this.scenes, ((Config) obj).scenes);
    }

    public int hashCode() {
        List<String> list = this.scenes;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(scenes=");
        sb.append(this.scenes);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getScenes() {
        return this.scenes;
    }

    public Config() {
        this(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "general_search", "homepage_fresh", "others_homepage", "homepage_familiar", "homepage_follow", "message", "personal_homepage_notification_page", "personal_homepage"}));
    }

    public Config(List<String> list) {
        this.scenes = list;
    }
}
