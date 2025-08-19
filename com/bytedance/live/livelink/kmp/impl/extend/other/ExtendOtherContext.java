package com.bytedance.live.livelink.kmp.impl.extend.other;

import X.C0P3X;
import X.C0P4R;
import com.bytedance.live.livelink.kmp.api.base.interceptor.InterceptModule;
import com.bytedance.live.livelink.kmp.impl.extend.ExtendContext;
import com.bytedance.live.livelink.kmp.impl.extend.InterceptorCallExtendKt;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ExtendOtherContext implements C0P4R {
    public final ExtendContext LIZ;
    public final CompositeDisposable LIZIZ;

    @Override // X.C0P4R
    public final ExtendContext LIZJ() {
        return this.LIZ;
    }

    public final void LIZ() {
        DisposableKt.bind(InterceptorCallExtendKt.LIZ(this, InterceptModule.SEI_MANAGER, new C0P3X("process_sei_to_biz"), new ALambdaS899S0100000_15(this, 777)), this.LIZIZ);
    }

    public ExtendOtherContext(ExtendContext extendContext) {
        Intrinsics.checkNotNullParameter(extendContext, "extendContext");
        this.LIZ = extendContext;
        this.LIZIZ = new CompositeDisposable();
    }
}
