package com.ss.android.ugc.aweme.commercialize.feed.loki;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public /* synthetic */ class LokiComponent$feedComponentLifecycle$1$onRenderSuccess$2 extends FunctionReferenceImpl implements Function1<JSONObject, Unit> {
    public LokiComponent$feedComponentLifecycle$1$onRenderSuccess$2(Object obj) {
        super(1, obj, LokiComponent.class, "appendComponentTraceMsg", "appendComponentTraceMsg(Lorg/json/JSONObject;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
        invoke2(jSONObject);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(JSONObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((LokiComponent) this.receiver).LJJLIIIJJIZ(p0);
    }
}
