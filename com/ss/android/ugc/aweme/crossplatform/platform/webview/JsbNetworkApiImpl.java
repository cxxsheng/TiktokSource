package com.ss.android.ugc.aweme.crossplatform.platform.webview;

import Y.AConsumerS92S0100000_4;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class JsbNetworkApiImpl {
    public final void LIZ(JSONObject params, Function3<? super HashMap<String, String>, ? super Boolean, ? super JSONObject, Unit> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Observable.just("").subscribeOn(Schedulers.io()).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS477S0200000_4(params, (JSONObject) callback, (Function3<? super HashMap<String, String>, ? super Boolean, ? super JSONObject, Unit>) 15), 12));
    }
}
