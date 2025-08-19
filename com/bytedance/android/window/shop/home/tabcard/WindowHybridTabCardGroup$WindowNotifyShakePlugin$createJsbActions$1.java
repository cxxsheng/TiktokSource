package com.bytedance.android.window.shop.home.tabcard;

import com.bytedance.android.window.shop.home.tabcard.WindowHybridTabCardGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowHybridTabCardGroup$WindowNotifyShakePlugin$createJsbActions$1 extends FunctionReferenceImpl implements Function1<JSONObject, Unit> {
    public WindowHybridTabCardGroup$WindowNotifyShakePlugin$createJsbActions$1(Object obj) {
        super(1, obj, WindowHybridTabCardGroup.WindowNotifyShakePlugin.class, "onForwardEvent", "onForwardEvent(Lorg/json/JSONObject;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
        invoke2(jSONObject);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(JSONObject p0) throws JSONException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((WindowHybridTabCardGroup.WindowNotifyShakePlugin) this.receiver).onForwardEvent(p0);
    }
}
