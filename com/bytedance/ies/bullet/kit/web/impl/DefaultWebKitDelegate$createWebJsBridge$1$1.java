package com.bytedance.ies.bullet.kit.web.impl;

import X.C1517160pTT;
import Y.ACallableS29S1200000_31;
import bolts.Task;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final /* synthetic */ class DefaultWebKitDelegate$createWebJsBridge$1$1 extends FunctionReferenceImpl implements Function2<String, C1517160pTT, Unit> {
    public DefaultWebKitDelegate$createWebJsBridge$1$1(Object obj) {
        super(2, obj, DefaultWebKitDelegate.class, "onPerfDataReady", "onPerfDataReady(Ljava/lang/String;Lcom/bytedance/ies/bullet/core/kit/bridge/BridgePerfData;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, C1517160pTT c1517160pTT) {
        invoke2(str, c1517160pTT);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, C1517160pTT p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        DefaultWebKitDelegate defaultWebKitDelegate = (DefaultWebKitDelegate) this.receiver;
        defaultWebKitDelegate.getClass();
        Task.callInBackground(new ACallableS29S1200000_31(defaultWebKitDelegate, p0, p1, 3));
    }
}
