package com.bytedance.android.livesdk.revenue.service.message;

import X.C1480110oVi;
import X.C1602980rht;
import X.C2572909vw;
import X.C926180a6H;
import X.InterfaceC1628180sMX;
import X.InterfaceC1628390sMs;
import X.InterfaceC1628430sMw;
import X.InterfaceC1638720sdX;
import X.InterfaceC1935207bH;
import com.bytedance.android.live.revenue.core.util.AsyncService;
import com.bytedance.android.livesdk.message.model.RoomMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes27.dex */
public final class RevMessageManagerServiceImpl extends AsyncService implements InterfaceC1628390sMs {
    public final InterfaceC1935207bH d;
    public C1602980rht e;
    public C926180a6H f;

    @Override // X.InterfaceC1628390sMs
    public final InterfaceC1628430sMw D61() {
        return this.f;
    }

    @Override // X.InterfaceC1628390sMs
    public final InterfaceC1628180sMX LJIIL() {
        return this.e;
    }

    @Override // com.bytedance.android.live.revenue.core.util.AsyncService, X.C07VH
    public final void onStop() {
        super.onStop();
        this.e = null;
    }

    @Override // X.InterfaceC1628390sMs
    public final void wi(String str) {
        C1480110oVi.LIZLLL("WebcastLuckyBoxMessage");
    }

    public RevMessageManagerServiceImpl(InterfaceC1935207bH inst) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.d = inst;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0a6H] */
    @Override // com.bytedance.android.live.revenue.core.util.AsyncService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.bytedance.android.livesdk.revenue.service.message.RevMessageManagerServiceImpl$onStartAsync$1
            if (r0 == 0) goto L9d
            r6 = r9
            com.bytedance.android.livesdk.revenue.service.message.RevMessageManagerServiceImpl$onStartAsync$1 r6 = (com.bytedance.android.livesdk.revenue.service.message.RevMessageManagerServiceImpl$onStartAsync$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L9d
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r7 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 3
            r3 = 2
            r2 = 1
            if (r0 == 0) goto L5b
            if (r0 == r2) goto L53
            if (r0 == r3) goto L47
            if (r0 != r4) goto La4
            java.lang.Object r2 = r6.L$1
            com.ss.ugc.live.sdk.message.interfaces.IMessageManager r2 = (com.ss.ugc.live.sdk.message.interfaces.IMessageManager) r2
            java.lang.Object r1 = r6.L$0
            com.bytedance.android.livesdk.revenue.service.message.RevMessageManagerServiceImpl r1 = (com.bytedance.android.livesdk.revenue.service.message.RevMessageManagerServiceImpl) r1
            kotlin.ResultKt.throwOnFailure(r7)
        L30:
            com.ss.ugc.live.sdk.message.wrsc.WRDSManager r7 = (com.ss.ugc.live.sdk.message.wrsc.WRDSManager) r7
            if (r2 == 0) goto L3b
            X.0rht r0 = new X.0rht
            r0.<init>(r2)
            r1.e = r0
        L3b:
            if (r7 == 0) goto L44
            X.0a6H r0 = new X.0a6H
            r0.<init>(r7)
            r1.f = r0
        L44:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L47:
            java.lang.Object r0 = r6.L$1
            com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext r0 = (com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext) r0
            java.lang.Object r1 = r6.L$0
            com.bytedance.android.livesdk.revenue.service.message.RevMessageManagerServiceImpl r1 = (com.bytedance.android.livesdk.revenue.service.message.RevMessageManagerServiceImpl) r1
            kotlin.ResultKt.throwOnFailure(r7)
            goto L87
        L53:
            java.lang.Object r1 = r6.L$0
            com.bytedance.android.livesdk.revenue.service.message.RevMessageManagerServiceImpl r1 = (com.bytedance.android.livesdk.revenue.service.message.RevMessageManagerServiceImpl) r1
            kotlin.ResultKt.throwOnFailure(r7)
            goto L72
        L5b:
            kotlin.ResultKt.throwOnFailure(r7)
            X.07bH r0 = r8.d
            X.07bR r1 = r0.LIZ()
            X.07bT<com.bytedance.android.livesdk.chatroom.RoomContext> r0 = X.C1936007bP.LIZ
            r6.L$0 = r8
            r6.label = r2
            java.lang.Object r7 = r1.LIZ(r0, r6)
            if (r7 != r5) goto L71
            return r5
        L71:
            r1 = r8
        L72:
            com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext r7 = (com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext) r7
            X.06ep r0 = r7.LJIIL()
            r6.L$0 = r1
            r6.L$1 = r7
            r6.label = r3
            java.lang.Object r2 = X.C1634640sWx.LIZ(r0, r6)
            if (r2 != r5) goto L85
            return r5
        L85:
            r0 = r7
            r7 = r2
        L87:
            com.ss.ugc.live.sdk.message.interfaces.IMessageManager r7 = (com.ss.ugc.live.sdk.message.interfaces.IMessageManager) r7
            X.06ep r0 = r0.tn1()
            r6.L$0 = r1
            r6.L$1 = r7
            r6.label = r4
            java.lang.Object r0 = X.C1634640sWx.LIZ(r0, r6)
            if (r0 != r5) goto L9a
            return r5
        L9a:
            r2 = r7
            r7 = r0
            goto L30
        L9d:
            com.bytedance.android.livesdk.revenue.service.message.RevMessageManagerServiceImpl$onStartAsync$1 r6 = new com.bytedance.android.livesdk.revenue.service.message.RevMessageManagerServiceImpl$onStartAsync$1
            r6.<init>(r8, r9)
            goto L12
        La4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.revenue.service.message.RevMessageManagerServiceImpl.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.InterfaceC1628390sMs
    public final InterfaceC1638720sdX ps(String str, String str2) {
        long jLongValue;
        if (this.e != null) {
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            RoomMessage roomMessageLIZJ = C2572909vw.LIZJ(jLongValue, str2);
            Intrinsics.checkNotNullExpressionValue(roomMessageLIZJ, "getRoomMessage(...)");
            return roomMessageLIZJ;
        }
        return null;
    }
}
