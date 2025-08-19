package com.bytedance.bdp.appbase.base.launchcache.meta;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GameExtra {
    public static final /* synthetic */ int LIZJ = 0;
    public final int LIZ;
    public final String LIZIZ;

    public final String getDeveloperInfo() {
        return this.LIZIZ;
    }

    public final int getInteractType() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameExtra(interactType=");
        sb.append(this.LIZ);
        sb.append(", developerInfo='");
        sb.append(this.LIZIZ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public GameExtra(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = json.optInt("interact_type", 1);
        this.LIZIZ = json.optString("developer", "");
    }
}
