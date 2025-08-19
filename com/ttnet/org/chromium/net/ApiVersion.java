package com.ttnet.org.chromium.net;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes49.dex */
public class ApiVersion {
    public static int getApiLevel() {
        return 3;
    }

    public static String getCronetVersion() {
        return "107.0.5273.2";
    }

    public static String getLastChange() {
        return "0936b3ee166642a55581850bf9f3e88d42999800";
    }

    public static int getMaximumAvailableApiLevel() {
        return 16;
    }

    public static String getCronetVersionWithLastChange() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("107.0.5273.2@");
        sb.append("0936b3ee");
        return StringBuilderCache.release(sb);
    }
}
