package com.ss.android.ugc.gamora.editor.nle;

import com.bytedance.ies.nle.BaseNLENetworkTTNetClient;
import com.ss.android.ugc.gamora.editor.nle.http.NLERequestApi;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class NLENetworkTTNetClient extends BaseNLENetworkTTNetClient {
    public final ConcurrentHashMap<String, NLERequestApi> LIZ = new ConcurrentHashMap<>();

    @Override // com.bytedance.ies.nle.BaseNLENetworkTTNetClient
    public final void LIZIZ(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ThreadsKt.thread$default(false, false, null, null, 0, new ALambdaS870S0100000_39((Function0) action, (Function0<Unit>) 532), 31, null);
    }
}
