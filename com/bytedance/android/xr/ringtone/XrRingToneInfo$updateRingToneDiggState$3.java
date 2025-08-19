package com.bytedance.android.xr.ringtone;

import X.C1723450uqC;
import X.C408060FsX;
import X.C533380KpB;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.ringtone.net.IXrRingToneApi;
import com.bytedance.android.xr.ringtone.net.data.response.XrRingToneBaseResponse;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.xr.ringtone.XrRingToneInfo$updateRingToneDiggState$3", f = "XrRingToneInfo.kt", i = {0}, l = {145}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes31.dex */
public final class XrRingToneInfo$updateRingToneDiggState$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $digg;
    public /* synthetic */ Object L$0;
    public boolean Z$0;
    public int label;
    public final /* synthetic */ XrRingToneInfo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrRingToneInfo$updateRingToneDiggState$3(XrRingToneInfo xrRingToneInfo, boolean z, Continuation<? super XrRingToneInfo$updateRingToneDiggState$3> continuation) {
        super(2, continuation);
        this.this$0 = xrRingToneInfo;
        this.$digg = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XrRingToneInfo$updateRingToneDiggState$3 xrRingToneInfo$updateRingToneDiggState$3 = new XrRingToneInfo$updateRingToneDiggState$3(this.this$0, this.$digg, continuation);
        xrRingToneInfo$updateRingToneDiggState$3.L$0 = obj;
        return xrRingToneInfo$updateRingToneDiggState$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object objDiggRingTone = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                z = this.Z$0;
                ResultKt.throwOnFailure(objDiggRingTone);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objDiggRingTone);
            Object obj2 = this.L$0;
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.this$0.a.LJI.getConversationId());
            String strLIZ = this.this$0.LIZ();
            String value = this.this$0.a.LJIJJ().getValue();
            boolean z2 = this.$digg;
            if (conversationLJII == null) {
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                XrRtcLogger.LIZ.LJFF("XrRingToneManager", "digg failed!cause conversation is null", null);
                return Unit.INSTANCE;
            }
            C408060FsX c408060FsX = new C408060FsX(z2 ? 1 : 0, ConversationExtKt.LJIJ(conversationLJII), value, conversationLJII.getConversationId(), Long.valueOf(conversationLJII.getConversationShortId()), Integer.valueOf(conversationLJII.getConversationType()), strLIZ);
            z = this.$digg;
            IXrRingToneApi iXrRingToneApi = C533380KpB.LIZ;
            this.L$0 = obj2;
            this.Z$0 = z;
            this.label = 1;
            objDiggRingTone = iXrRingToneApi.diggRingTone(c408060FsX, this);
            if (objDiggRingTone == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRingToneDiggState, digg = ");
        sb.append(z);
        sb.append(" result = ");
        sb.append(((XrRingToneBaseResponse) objDiggRingTone).isSuccess());
        xrRtcLogger2.LJI("XrRingToneManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}
