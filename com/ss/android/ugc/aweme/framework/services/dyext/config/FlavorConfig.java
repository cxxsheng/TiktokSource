package com.ss.android.ugc.aweme.framework.services.dyext.config;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;

@Deprecated(level = DeprecationLevel.WARNING, message = "Flavor已经废弃不能使用，请使用AwemePaas接口来区分不同端", replaceWith = @ReplaceWith(expression = "AwemePaasTargetUtils", imports = {}))
/* loaded from: classes21.dex */
public final class FlavorConfig {
    public static final FlavorConfig INSTANCE = new FlavorConfig();
    public static int flavor = -1;
    public static boolean tmpIgnore;

    public final int getFlavor() {
        return flavor;
    }

    public final boolean isDouyinLite() {
        if (flavor == 1) {
            return true;
        }
        return false;
    }

    public final void reset() {
        tmpIgnore = true;
        setFlavor(-1);
        tmpIgnore = false;
    }

    public final void ensureFlavorSet() {
        int i = flavor;
        if (i >= 0 && i < 2) {
            return;
        }
        "flavor is not set.".toString();
        throw new IllegalArgumentException("flavor is not set.");
    }

    public final void setFlavor(int i) {
        boolean z = tmpIgnore;
        if (z || (i >= 0 && i < 2)) {
            if (flavor == -1 || z) {
                flavor = i;
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("wrong flavor, value: ");
        sb.append(i);
        sb.append(". ");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }
}
