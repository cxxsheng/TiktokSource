package com.ss.android.ugc.aweme.commerce.sdk.mall.preload;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import m.l.lynx.svs.impl.LynxServiceImpl;

/* loaded from: classes7.dex */
public final /* synthetic */ class MixedMallPreloadUtil$startPreloadWithConfig$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    public MixedMallPreloadUtil$startPreloadWithConfig$1(Object obj) {
        super(0, obj, MixedMallPreloadUtil.class, "checkLynxIsInit", "checkLynxIsInit()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        this.receiver.getClass();
        return Boolean.valueOf(LynxServiceImpl.LIZLLL().LIZ());
    }
}
