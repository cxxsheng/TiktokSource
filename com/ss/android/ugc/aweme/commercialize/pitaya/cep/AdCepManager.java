package com.ss.android.ugc.aweme.commercialize.pitaya.cep;

import com.bytedance.pitaya.api.PTYCepCallback;
import com.bytedance.pitaya.api.PTYCepFunction;
import com.bytedance.pitaya.api.PitayaCep;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class AdCepManager {
    public static final ConcurrentHashMap<String, ConcurrentHashMap<String, PTYCepCallback>> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, PTYCepFunction> LIZIZ = new ConcurrentHashMap<>();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(592));

    public final void onCustomEvent(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        PitayaCep pitayaCep = (PitayaCep) LIZJ.getValue();
        if (pitayaCep != null) {
            pitayaCep.onEvent(eventName, params);
        }
    }
}
