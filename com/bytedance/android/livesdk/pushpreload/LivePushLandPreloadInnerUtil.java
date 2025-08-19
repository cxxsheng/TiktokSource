package com.bytedance.android.livesdk.pushpreload;

import X.C1407900mdF;
import X.C1713006gX;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LivePushLandPreloadInnerUtil {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final C1407900mdF LIZ(String userId, String secUid) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        C1407900mdF c1407900mdF = new C1407900mdF();
        C1713006gX.LIZLLL().getClass();
        ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).fetchUserRoom(userId, secUid).map(new AFunctionS463S0100000_30((Function1) AFLambdaS355S0000000_3.get$arr$(505), 48)).blockingSubscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(c1407900mdF, 1161), 549), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(c1407900mdF, 1162), 549));
        return c1407900mdF;
    }
}
