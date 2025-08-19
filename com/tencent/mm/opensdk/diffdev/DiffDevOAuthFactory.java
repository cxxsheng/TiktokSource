package com.tencent.mm.opensdk.diffdev;

import com.bytedance.memoryx.StringBuilderCache;
import com.tencent.mm.opensdk.diffdev.a.a;
import com.tencent.mm.opensdk.utils.Log;

/* loaded from: classes48.dex */
public class DiffDevOAuthFactory {
    public static IDiffDevOAuth v1Instance;

    public static IDiffDevOAuth getDiffDevOAuth() {
        return getDiffDevOAuth(1);
    }

    public static IDiffDevOAuth getDiffDevOAuth(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDiffDevOAuth, version = ");
        sb.append(i);
        Log.v("MicroMsg.SDK.DiffDevOAuthFactory", StringBuilderCache.release(sb));
        if (i > 1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getDiffDevOAuth fail, unsupported version = ");
            sb2.append(i);
            Log.e("MicroMsg.SDK.DiffDevOAuthFactory", StringBuilderCache.release(sb2));
            return null;
        }
        if (i != 1) {
            return null;
        }
        if (v1Instance == null) {
            v1Instance = new a();
        }
        return v1Instance;
    }
}
