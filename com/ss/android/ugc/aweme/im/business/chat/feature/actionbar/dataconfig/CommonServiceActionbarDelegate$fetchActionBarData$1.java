package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig;

import X.C1720320ul9;
import X.C1724180urN;
import X.C1729860v0X;
import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel.ConfType;
import com.ss.android.ugc.aweme.im.sdk.resource.GetActionBarInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.resource.GetActionBarRequest;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.concurrent.ExecutionException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.CommonServiceActionbarDelegate$fetchActionBarData$1", f = "CommonServiceActionbarDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class CommonServiceActionbarDelegate$fetchActionBarData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ GetActionBarRequest $request;
    public final /* synthetic */ SessionInfo $sessionInfo;
    public int label;
    public final /* synthetic */ C1724180urN this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonServiceActionbarDelegate$fetchActionBarData$1(C1724180urN c1724180urN, GetActionBarRequest getActionBarRequest, SessionInfo sessionInfo, Continuation<? super CommonServiceActionbarDelegate$fetchActionBarData$1> continuation) {
        super(2, continuation);
        this.this$0 = c1724180urN;
        this.$request = getActionBarRequest;
        this.$sessionInfo = sessionInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonServiceActionbarDelegate$fetchActionBarData$1(this.this$0, this.$request, this.$sessionInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ExecutionException, InterruptedException {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.LIZLLL = true;
            try {
                GetActionBarInfoResponse getActionBarInfoResponse = ChatRoomApiUtil.LIZ.getActionBarCustomData(this.$request).get();
                this.this$0.LIZLLL = false;
                this.this$0.LIZ = getActionBarInfoResponse;
                EventBusWrapper.post(new C1720320ul9("key_refresh_actionbar", null, true, false, null, false, 58));
                GetActionBarInfoResponse getActionBarInfoResponse2 = this.this$0.LIZ;
                String conversationId = this.$sessionInfo.getConversationId();
                if (getActionBarInfoResponse2 != null) {
                    getActionBarInfoResponse2.setLastUpdateTime(Long.valueOf(System.currentTimeMillis()));
                }
                C1729860v0X.LJIIIIZZ(getActionBarInfoResponse2, conversationId, ConfType.SERVICE_ACB.getType());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("service acb fetch resp: ");
                sb.append(this.this$0.LIZ);
                IMLog.i(StringBuilderCache.release(sb));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.act2.dat7.CommonServiceActionbarDelegate$fetchActionBarData$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 12);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
