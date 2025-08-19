package com.bytedance.android.window.shop.eventcard;

import X.C610230Npq;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final /* synthetic */ class WindowPageCardBridge$makeJsBridgeMap$1 extends FunctionReferenceImpl implements Function1<Map<String, ? extends Object>, Map<String, ? extends Object>> {
    public WindowPageCardBridge$makeJsBridgeMap$1(Object obj) {
        super(1, obj, C610230Npq.class, "handleDirectJsbEvent", "handleDirectJsbEvent(Ljava/util/Map;)Ljava/util/Map;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Map<String, Object> invoke(Map<String, ? extends Object> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((C610230Npq) this.receiver).LIZ(p0);
    }
}
