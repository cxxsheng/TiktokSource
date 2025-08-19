package com.ss.android.ugc.aweme.album.ilasdk;

import X.C1776240wDL;
import X.C1783510wP4;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public /* synthetic */ class ILASDKLoggerImpl$logMap$2$2 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    public ILASDKLoggerImpl$logMap$2$2(Object obj) {
        super(2, obj, C1776240wDL.class, "i", "i(Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
        invoke2(str, str2);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, String str) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((C1783510wP4) this.receiver).LJIIJJI(p0, str);
    }
}
