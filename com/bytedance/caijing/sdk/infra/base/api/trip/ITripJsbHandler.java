package com.bytedance.caijing.sdk.infra.base.api.trip;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.api.container.dependency.depend.IBaseCtxDepend;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public interface ITripJsbHandler extends IBaseCtxDepend {
    void handleJsb(Context context, JSONObject jSONObject, Function1<? super JSONObject, Unit> function1);
}
