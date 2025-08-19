package com.tt.miniapp.view.webcore.webclient;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BaseBundleInfo {
    public final BaseBundleModel baseBundle;
    public final Lazy baseBundlePath$delegate;
    public final Lazy pathFrameUrlPrefix$delegate;

    public final String getBaseBundlePath() {
        return (String) this.baseBundlePath$delegate.getValue();
    }

    public final String getPathFrameUrlPrefix() {
        return (String) this.pathFrameUrlPrefix$delegate.getValue();
    }

    public final String getPageFrameUrl(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getPathFrameUrlPrefix());
        sb.append('#');
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public BaseBundleInfo(BaseBundleModel baseBundle) {
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        this.baseBundle = baseBundle;
        this.baseBundlePath$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 688));
        this.pathFrameUrlPrefix$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 689));
    }
}
