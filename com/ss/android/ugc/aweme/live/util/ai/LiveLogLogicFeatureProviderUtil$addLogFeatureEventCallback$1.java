package com.ss.android.ugc.aweme.live.util.ai;

import X.InterfaceC952880anL;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public /* synthetic */ class LiveLogLogicFeatureProviderUtil$addLogFeatureEventCallback$1 extends FunctionReferenceImpl implements Function2<JSONObject, Long, Unit> {
    public LiveLogLogicFeatureProviderUtil$addLogFeatureEventCallback$1(Object obj) {
        super(2, obj, InterfaceC952880anL.class, "onLogEvent", "onLogEvent(Lorg/json/JSONObject;J)V", 0);
    }

    public final void invoke(JSONObject jSONObject, long j) {
        ((InterfaceC952880anL) this.receiver).onLogEvent(jSONObject, j);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject, Long l) {
        invoke(jSONObject, l.longValue());
        return Unit.INSTANCE;
    }
}
