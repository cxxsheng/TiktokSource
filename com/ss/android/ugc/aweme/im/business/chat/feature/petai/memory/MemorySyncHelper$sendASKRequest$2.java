package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import X.C529780KjN;
import X.C539460Kyz;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.pb.SyncTargetDevice;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$sendASKRequest$2", f = "MemorySyncHelper.kt", i = {0}, l = {775}, m = "invokeSuspend", n = {"sendTime"}, s = {"J$0"})
/* loaded from: classes5.dex */
public final class MemorySyncHelper$sendASKRequest$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Conversation $conversation;
    public final /* synthetic */ String $groupId;
    public final /* synthetic */ C529780KjN $requestData;
    public final /* synthetic */ long $seqNum;
    public final /* synthetic */ String $syncEncryptKey;
    public final /* synthetic */ List<SyncTargetDevice> $targetDevices;
    public long J$0;
    public int label;
    public final /* synthetic */ MemorySyncHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemorySyncHelper$sendASKRequest$2(MemorySyncHelper memorySyncHelper, Conversation conversation, String str, long j, List<SyncTargetDevice> list, String str2, C529780KjN c529780KjN, Continuation<? super MemorySyncHelper$sendASKRequest$2> continuation) {
        super(2, continuation);
        this.this$0 = memorySyncHelper;
        this.$conversation = conversation;
        this.$groupId = str;
        this.$seqNum = j;
        this.$targetDevices = list;
        this.$syncEncryptKey = str2;
        this.$requestData = c529780KjN;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemorySyncHelper$sendASKRequest$2(this.this$0, this.$conversation, this.$groupId, this.$seqNum, this.$targetDevices, this.$syncEncryptKey, this.$requestData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jLIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                jLIZ = this.J$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            jLIZ = C539460Kyz.LIZ();
            MemorySyncHelper memorySyncHelper = this.this$0;
            Conversation conversation = this.$conversation;
            SyncCMD syncCMD = SyncCMD.ASK;
            String str = this.$groupId;
            long j = this.$seqNum;
            List<SyncTargetDevice> list = this.$targetDevices;
            String str2 = this.$syncEncryptKey;
            String json = GsonProtectorUtils.toJson(memorySyncHelper.LIZIZ.LIZJ(), this.$requestData);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            this.J$0 = jLIZ;
            this.label = 1;
            if (memorySyncHelper.LIZIZ(conversation, syncCMD, str, j, list, str2, null, json, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MemorySyncHelper memorySyncHelper2 = this.this$0;
        String str3 = this.$groupId;
        memorySyncHelper2.getClass();
        MemorySyncHelper.LJIIJJI(jLIZ, "send_ask", str3);
        return Unit.INSTANCE;
    }
}
