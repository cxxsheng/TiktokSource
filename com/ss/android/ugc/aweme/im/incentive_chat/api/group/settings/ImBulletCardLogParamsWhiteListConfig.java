package com.ss.android.ugc.aweme.im.incentive_chat.api.group.settings;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ImBulletCardLogParamsWhiteListConfig {

    @SerializedName("whitelist")
    public final List<Integer> whitelist;

    public final ImBulletCardLogParamsWhiteListConfig copy(List<Integer> list) {
        return new ImBulletCardLogParamsWhiteListConfig(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ImBulletCardLogParamsWhiteListConfig) && Intrinsics.areEqual(this.whitelist, ((ImBulletCardLogParamsWhiteListConfig) obj).whitelist);
    }

    public int hashCode() {
        List<Integer> list = this.whitelist;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImBulletCardLogParamsWhiteListConfig(whitelist=");
        sb.append(this.whitelist);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> getWhitelist() {
        return this.whitelist;
    }

    public ImBulletCardLogParamsWhiteListConfig() {
        this(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{110161, 110191, 110192}));
    }

    public ImBulletCardLogParamsWhiteListConfig(List<Integer> list) {
        this.whitelist = list;
    }
}
