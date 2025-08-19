package com.bytedance.android.livesdk.player;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public /* synthetic */ class LivePlayerClient$isSameStream$isSameStream$isSameStreamByLiveRequestWhenPrepareError$1 extends FunctionReferenceImpl implements Function1<String, JSONObject> {
    public LivePlayerClient$isSameStream$isSameStream$isSameStreamByLiveRequestWhenPrepareError$1(Object obj) {
        super(1, obj, LivePlayerClient.class, "getStreamDataObject", "getStreamDataObject(Ljava/lang/String;)Lorg/json/JSONObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JSONObject invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((LivePlayerClient) this.receiver).getStreamDataObject(p0);
    }
}
