package com.ss.android.ugc.aweme.campaign_impl.bridges.model;

import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CleanLocalStorageMethod extends XCoreBridgeMethod implements StatefulMethod {
    public final String a = "ug.cleanLocalStorage";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Observable.just("").subscribeOn(Schedulers.io()).map(new AFunctionS445S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(167), 6)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS485S0200000_12(this, callback, 40), 16), new AConsumerS99S0100000_12((Function1) new ALambdaS485S0200000_12(this, callback, 41), 16));
    }
}
