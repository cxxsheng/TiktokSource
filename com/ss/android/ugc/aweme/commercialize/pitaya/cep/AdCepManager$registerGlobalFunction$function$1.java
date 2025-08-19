package com.ss.android.ugc.aweme.commercialize.pitaya.cep;

import com.bytedance.pitaya.api.PTYCepFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes.dex */
public final class AdCepManager$registerGlobalFunction$function$1 implements PTYCepFunction {
    public final /* synthetic */ Function1<JSONArray, Object> $handler;

    /* JADX WARN: Multi-variable type inference failed */
    public AdCepManager$registerGlobalFunction$function$1(Function1<? super JSONArray, ? extends Object> function1) {
        this.$handler = function1;
    }

    @Override // com.bytedance.pitaya.api.PTYCepFunction
    public Object apply(JSONArray params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return this.$handler.invoke(params);
    }
}
