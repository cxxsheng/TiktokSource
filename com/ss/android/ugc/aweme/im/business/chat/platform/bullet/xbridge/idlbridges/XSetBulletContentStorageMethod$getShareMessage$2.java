package com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges;

import X.AbstractC574950Ma2;
import X.C0MPJ;
import X.C21411918k6;
import X.C553401yz;
import X.InterfaceC21296818Fv;
import com.bytedance.im.core.model.ShareMergeMsgDbModel;
import com.ss.android.ugc.aweme.im.bullet.bean.ShareMergeContext;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges.XSetBulletContentStorageMethod$getShareMessage$2", f = "XSetBulletContentStorageMethod.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class XSetBulletContentStorageMethod$getShareMessage$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ShareMergeMsgDbModel>, Object> {
    public final /* synthetic */ InterfaceC21296818Fv $params;
    public final /* synthetic */ ShareMergeContext $shareMergeContext;
    public int label;
    public final /* synthetic */ C21411918k6 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XSetBulletContentStorageMethod$getShareMessage$2(ShareMergeContext shareMergeContext, C21411918k6 c21411918k6, InterfaceC21296818Fv interfaceC21296818Fv, Continuation<? super XSetBulletContentStorageMethod$getShareMessage$2> continuation) {
        super(2, continuation);
        this.$shareMergeContext = shareMergeContext;
        this.this$0 = c21411918k6;
        this.$params = interfaceC21296818Fv;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XSetBulletContentStorageMethod$getShareMessage$2(this.$shareMergeContext, this.this$0, this.$params, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ShareMergeMsgDbModel> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Long originShareMergeMsgId;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$shareMergeContext.getOriginShareMergeMsgId() != null && ((originShareMergeMsgId = this.$shareMergeContext.getOriginShareMergeMsgId()) == null || originShareMergeMsgId.longValue() != 0)) {
                z = true;
            } else {
                z = false;
            }
            AbstractC574950Ma2 abstractC574950Ma2LIZIZ = C0MPJ.LIZIZ(z);
            String shareMergeConversationId = this.$shareMergeContext.getShareMergeConversationId();
            if (shareMergeConversationId == null) {
                shareMergeConversationId = "";
            }
            ShareMergeMsgDbModel shareMergeMsgDbModel = (ShareMergeMsgDbModel) CollectionsKt___CollectionsKt.firstOrNull(abstractC574950Ma2LIZIZ.LIZIZ(this.$shareMergeContext.getOriginShareMergeMsgId(), shareMergeConversationId, CollectionsKt__CollectionsJVMKt.listOf(Boxing.boxLong(this.$shareMergeContext.getMsgId()))));
            if (shareMergeMsgDbModel == null || shareMergeMsgDbModel.getMsg() == null) {
                IMLog.LIZJ("XSetBulletContentStorageMethod: getShareMessage failed");
                C553401yz.LIZ(1, this.this$0.a, System.currentTimeMillis() - this.this$0.d, String.valueOf(this.$params.toJSON()), "cannot find share message", null);
            }
            return shareMergeMsgDbModel;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
