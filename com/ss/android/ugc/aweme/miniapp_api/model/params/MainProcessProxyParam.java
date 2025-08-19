package com.ss.android.ugc.aweme.miniapp_api.model.params;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;

/* loaded from: classes30.dex */
public final class MainProcessProxyParam implements Serializable {
    public CutSameParam cutSameParam;

    public final CutSameParam getCutSameParam() {
        return this.cutSameParam;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MainProcessProxyParam(cutSameParam=");
        sb.append(this.cutSameParam);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setCutSameParam(CutSameParam cutSameParam) {
        this.cutSameParam = cutSameParam;
    }
}
