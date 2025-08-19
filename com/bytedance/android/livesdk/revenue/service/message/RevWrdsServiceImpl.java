package com.bytedance.android.livesdk.revenue.service.message;

import X.AbstractC1628250sMe;
import X.C1579260r5d;
import X.C1580640r7r;
import X.C1628260sMf;
import X.C1628280sMh;
import X.C1934807bD;
import X.C1936407bT;
import X.InterfaceC1628320sMl;
import X.InterfaceC1936107bQ;
import com.bytedance.android.live.revenue.core.util.AsyncService;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes27.dex */
public final class RevWrdsServiceImpl extends AsyncService implements InterfaceC1628320sMl {
    public static final C1936407bT<C1580640r7r> f = new C1936407bT<>(Reflection.getOrCreateKotlinClass(C1580640r7r.class));
    public final InterfaceC1936107bQ d;
    public WRDSManager e;

    @Override // com.bytedance.android.live.revenue.core.util.AsyncService, X.C07VH
    public final void onStop() {
        super.onStop();
        this.e = null;
    }

    public RevWrdsServiceImpl(InterfaceC1936107bQ inst) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.d = inst;
    }

    @Override // X.InterfaceC1628320sMl
    public final <T extends AbstractC1628250sMe> T hH0(final Function0<? extends T> factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        WRDSManager wRDSManager = this.e;
        Intrinsics.checkNotNull(wRDSManager);
        C1580640r7r c1580640r7rLIZ = C1579260r5d.LIZ(wRDSManager, new Function0<C1580640r7r>() { // from class: com.bytedance.android.livesdk.revenue.service.message.RevWrdsServiceImpl$createRoomDataSyncModel$modelAdapter$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C1580640r7r invoke() {
                RevWrdsServiceImpl revWrdsServiceImpl = this.this$0;
                AbstractC1628250sMe abstractC1628250sMe = (AbstractC1628250sMe) factory.invoke();
                revWrdsServiceImpl.getClass();
                C1934807bD c1934807bD = abstractC1628250sMe.LIZ;
                C1936407bT<C1580640r7r> key = RevWrdsServiceImpl.f;
                c1934807bD.getClass();
                Intrinsics.checkNotNullParameter(key, "key");
                Object obj = c1934807bD.LIZ.get(key);
                if (obj == null) {
                    obj = null;
                }
                C1580640r7r c1628280sMh = (C1580640r7r) obj;
                if (c1628280sMh == null) {
                    c1628280sMh = new C1628280sMh(abstractC1628250sMe);
                    C1934807bD c1934807bD2 = abstractC1628250sMe.LIZ;
                    c1934807bD2.getClass();
                    c1934807bD2.LIZ.put(key, c1628280sMh);
                    Iterator it = ((LinkedHashMap) abstractC1628250sMe.LIZIZ).values().iterator();
                    while (it.hasNext()) {
                        ((C1628260sMf) it.next()).LIZ();
                    }
                }
                return c1628280sMh;
            }
        });
        Intrinsics.checkNotNull(c1580640r7rLIZ, "null cannot be cast to non-null type com.bytedance.android.livesdk.revenue.message.RevRoomDataSyncModelAdapter");
        T t2 = (T) ((C1628280sMh) c1580640r7rLIZ).c;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.bytedance.android.livesdk.revenue.service.message.RevWrdsServiceImpl.createRoomDataSyncModel");
        return t2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    @Override // com.bytedance.android.live.revenue.core.util.AsyncService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.bytedance.android.livesdk.revenue.service.message.RevWrdsServiceImpl$onStartAsync$1
            if (r0 == 0) goto L57
            r5 = r7
            com.bytedance.android.livesdk.revenue.service.message.RevWrdsServiceImpl$onStartAsync$1 r5 = (com.bytedance.android.livesdk.revenue.service.message.RevWrdsServiceImpl$onStartAsync$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L57
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 1
            if (r0 == 0) goto L3f
            if (r0 != r2) goto L5d
            java.lang.Object r2 = r5.L$0
            com.bytedance.android.livesdk.revenue.service.message.RevWrdsServiceImpl r2 = (com.bytedance.android.livesdk.revenue.service.message.RevWrdsServiceImpl) r2
            kotlin.ResultKt.throwOnFailure(r4)
        L26:
            com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext r4 = (com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext) r4
            X.04Zt r0 = r4.getRoom()
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            long r0 = r0.getRoomId()
            com.ss.ugc.live.sdk.message.wrsc.WRDSManager r0 = X.C1461740o25.LJFF(r0, r4)
            r2.e = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3f:
            kotlin.ResultKt.throwOnFailure(r4)
            X.07bQ r0 = r6.d
            X.07bR r1 = r0.LIZ()
            X.07bT<com.bytedance.android.livesdk.chatroom.RoomContext> r0 = X.C1936007bP.LIZ
            r5.L$0 = r6
            r5.label = r2
            java.lang.Object r4 = r1.LIZ(r0, r5)
            if (r4 != r3) goto L55
            return r3
        L55:
            r2 = r6
            goto L26
        L57:
            com.bytedance.android.livesdk.revenue.service.message.RevWrdsServiceImpl$onStartAsync$1 r5 = new com.bytedance.android.livesdk.revenue.service.message.RevWrdsServiceImpl$onStartAsync$1
            r5.<init>(r6, r7)
            goto L12
        L5d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.revenue.service.message.RevWrdsServiceImpl.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
