package com.bytedance.android.livesdk.revenue.service.room;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.revenue.room.RevRoomContextImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public /* synthetic */ class RevRoomServiceImpl$roomContext$3 extends FunctionReferenceImpl implements Function1<RoomContext, RevRoomContextImpl> {
    public static final RevRoomServiceImpl$roomContext$3 INSTANCE = new RevRoomServiceImpl$roomContext$3();

    public RevRoomServiceImpl$roomContext$3() {
        super(1, RevRoomContextImpl.class, "<init>", "<init>(Lcom/bytedance/android/livesdk/chatroom/RoomContext;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final RevRoomContextImpl invoke(RoomContext p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return new RevRoomContextImpl(p0);
    }
}
