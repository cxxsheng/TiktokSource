package com.bytedance.android.xr.business.manager;

import X.C1823820xS5;
import com.bytedance.android.xr.business.ab.XrNewFrameDelayTimeExp;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.bytedance.android.xr.business.manager.XrFrameMonitorV2$tryRecordStateByDelay1S$1", f = "XrFrameMonitorV2.kt", i = {}, l = {590}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class XrFrameMonitorV2$tryRecordStateByDelay1S$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ XrRoomInfo $roomInfo;
    public int label;
    public final /* synthetic */ C1823820xS5 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrFrameMonitorV2$tryRecordStateByDelay1S$1(C1823820xS5 c1823820xS5, XrRoomInfo xrRoomInfo, Continuation<? super XrFrameMonitorV2$tryRecordStateByDelay1S$1> continuation) {
        super(2, continuation);
        this.this$0 = c1823820xS5;
        this.$roomInfo = xrRoomInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XrFrameMonitorV2$tryRecordStateByDelay1S$1(this.this$0, this.$roomInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ?? EmptyList;
        Object obj2;
        Object next;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z5 = true;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            long jLongValue = ((Number) XrNewFrameDelayTimeExp.LIZ.getValue()).longValue();
            this.label = 1;
            if (DelayKt.delay(jLongValue, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C1823820xS5 c1823820xS5 = this.this$0;
        XrRoomInfo xrRoomInfo = this.$roomInfo;
        try {
            c1823820xS5.c.lock();
            List<ServerRoomParticipant> listLJIILLIIL = xrRoomInfo.LJIILLIIL(Boxing.boxLong(XrUserManager.LIZJ()));
            if (listLJIILLIIL != null) {
                EmptyList = new ArrayList();
                for (ServerRoomParticipant serverRoomParticipant : listLJIILLIIL) {
                    ServerRoomParticipant serverRoomParticipant2 = serverRoomParticipant;
                    if (!serverRoomParticipant2.isHost() && !serverRoomParticipant2.isOnTheCall() && !serverRoomParticipant2.isAccepted()) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    if (z4) {
                        EmptyList.add(serverRoomParticipant);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Iterator it = EmptyList.iterator();
            while (true) {
                obj2 = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (!((ServerRoomParticipant) next).isMicOff()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next != null) {
                z = true;
            } else {
                z = false;
            }
            c1823820xS5.j = z;
            Iterator it2 = EmptyList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (!((ServerRoomParticipant) next2).isCameraOff()) {
                    obj2 = next2;
                    break;
                }
            }
            if (obj2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            c1823820xS5.k = z2;
            c1823820xS5.f = z2;
            c1823820xS5.g = c1823820xS5.j;
            if (!c1823820xS5.G.isEmpty()) {
                z3 = true;
            } else {
                z3 = false;
            }
            c1823820xS5.K = z3;
            if (c1823820xS5.H.isEmpty()) {
                z5 = false;
            }
            c1823820xS5.L = z5;
            c1823820xS5.c.unlock();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            c1823820xS5.c.unlock();
            throw th;
        }
    }
}
