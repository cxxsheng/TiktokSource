package com.ss.android.ugc.aweme.base.ui.anchor;

import X.C1007470cDO;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* loaded from: classes17.dex */
public final /* synthetic */ class OtherAnchor$appendAnchorParam$1$1 extends AdaptedFunctionReference implements Function2<String, String, Unit> {
    public OtherAnchor$appendAnchorParam$1$1(Object obj) {
        super(2, obj, C1007470cDO.class, "appendParam", "appendParam(Ljava/lang/String;Ljava/lang/String;)Lcom/ss/android/ugc/aweme/commercialize/event/EventMapBuilder;", 8);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str, String str2) {
        ((C1007470cDO) this.receiver).LIZLLL(str, str2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
        invoke2(str, str2);
        return Unit.INSTANCE;
    }
}
