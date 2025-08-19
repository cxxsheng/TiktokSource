package com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.parser;

import X.C993410bqi;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final /* synthetic */ class DslParser$parseAllAttributes$parserMap$1 extends FunctionReferenceImpl implements Function2<AbsElement<?>, JSONObject, Unit> {
    public static final DslParser$parseAllAttributes$parserMap$1 INSTANCE = new DslParser$parseAllAttributes$parserMap$1();

    public DslParser$parseAllAttributes$parserMap$1() {
        super(2, C993410bqi.class, "parseLayoutAttrs", "parseLayoutAttrs(Lcom/ss/android/ugc/aweme/basicmodule/shark/api/model/AbsElement;Lorg/json/JSONObject;)V", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(AbsElement<?> absElement, JSONObject jSONObject) {
        invoke2(absElement, jSONObject);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbsElement<?> p0, JSONObject p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        p0.LJIJJLI(new ALambdaS496S0200000_23(p1, (JSONObject) p0, (AbsElement<?>) 32));
    }
}
