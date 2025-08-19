package com.ss.android.ugc.aweme.live;

import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes16.dex */
public /* synthetic */ class UnifyStrategyOuterService$checkFeatureService$1$1 extends FunctionReferenceImpl implements Function0<MiddlewareLiveLogger> {
    public static final UnifyStrategyOuterService$checkFeatureService$1$1 INSTANCE = new UnifyStrategyOuterService$checkFeatureService$1$1();

    public UnifyStrategyOuterService$checkFeatureService$1$1() {
        super(0, MiddlewareLiveLogger.class, "inst", "inst()Lcom/bytedance/android/livesdk/log/MiddlewareLiveLogger;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final MiddlewareLiveLogger invoke() {
        return MiddlewareLiveLogger.inst();
    }
}
