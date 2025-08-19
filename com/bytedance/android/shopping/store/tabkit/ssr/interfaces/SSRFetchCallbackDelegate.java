package com.bytedance.android.shopping.store.tabkit.ssr.interfaces;

import com.bytedance.android.shopping.store.tabkit.ssr.SSRModel;
import com.bytedance.android.shopping.store.utils.CommonUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class SSRFetchCallbackDelegate implements ISSRFetchCallback {
    public final ISSRFetchCallback LIZ;
    public final Map<String, Long> LIZIZ;
    public final AtomicBoolean LIZJ;

    @Override // com.bytedance.android.shopping.store.tabkit.ssr.interfaces.ISSRFetchCallback
    public final void onFailed(SSRModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (this.LIZJ.getAndSet(true)) {
            return;
        }
        TransmitHandler transmitHandler = CommonUtils.LIZ;
        CommonUtils.LIZIZ(new ALambdaS539S0200000_14(this, model, 120));
    }

    @Override // com.bytedance.android.shopping.store.tabkit.ssr.interfaces.ISSRFetchCallback
    public final void onSSRHydrate(SSRModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (this.LIZJ.getAndSet(true)) {
            return;
        }
        TransmitHandler transmitHandler = CommonUtils.LIZ;
        CommonUtils.LIZIZ(new ALambdaS539S0200000_14(this, model, BuildConfig.VERSION_CODE));
    }

    @Override // com.bytedance.android.shopping.store.tabkit.ssr.interfaces.ISSRFetchCallback
    public final void onSSRRender(SSRModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        TransmitHandler transmitHandler = CommonUtils.LIZ;
        CommonUtils.LIZIZ(new ALambdaS539S0200000_14(this, model, 122));
    }

    public SSRFetchCallbackDelegate(ISSRFetchCallback cb, Map<String, Long> timing) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        Intrinsics.checkNotNullParameter(timing, "timing");
        this.LIZ = cb;
        this.LIZIZ = timing;
        this.LIZJ = new AtomicBoolean(false);
    }
}
