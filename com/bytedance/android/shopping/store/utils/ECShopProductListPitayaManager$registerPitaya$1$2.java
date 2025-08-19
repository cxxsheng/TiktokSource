package com.bytedance.android.shopping.store.utils;

import com.bytedance.pitaya.api.PTYMessageHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ECShopProductListPitayaManager$registerPitaya$1$2 implements PTYMessageHandler {
    public final /* synthetic */ Function1<JSONObject, Unit> $handler;

    /* JADX WARN: Multi-variable type inference failed */
    public ECShopProductListPitayaManager$registerPitaya$1$2(Function1<? super JSONObject, Unit> function1) {
        this.$handler = function1;
    }

    @Override // com.bytedance.pitaya.api.PTYMessageHandler
    public JSONObject onMessage(JSONObject message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.$handler.invoke(message);
        return new JSONObject();
    }
}
