package com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.event;

import X.C995100btR;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.PopupDataStruct;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.event.ShowSuccessHandler$handle$1$1", f = "EvenHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class ShowSuccessHandler$handle$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ PopupDataStruct $config;
    public final /* synthetic */ C995100btR $model;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowSuccessHandler$handle$1$1(C995100btR c995100btR, PopupDataStruct popupDataStruct, Continuation<? super ShowSuccessHandler$handle$1$1> continuation) {
        super(2, continuation);
        this.$model = c995100btR;
        this.$config = popupDataStruct;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShowSuccessHandler$handle$1$1(this.$model, this.$config, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a7 A[PHI: r6
      0x00a7: PHI (r6v3 com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo) = 
      (r6v1 com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo)
      (r6v2 com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo)
      (r6v5 com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo)
     binds: [B:39:0x00a6, B:13:0x0033, B:15:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            if (r0 != 0) goto La9
            kotlin.ResultKt.throwOnFailure(r8)
            X.0btR r0 = r7.$model
            java.lang.String r1 = r0.LJ()
            java.lang.String r0 = "banner"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r5 = 0
            if (r0 == 0) goto L99
            com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.PopupDataStruct r0 = r7.$config
            com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonDataStruct r0 = r0.getCommonData()
            if (r0 == 0) goto L27
            com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo r6 = r0.getBottomFrequencyInfo()
            if (r6 != 0) goto L35
        L27:
            com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.PopupDataStruct r0 = r7.$config
            com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonDataStruct r0 = r0.getCommonData()
            if (r0 == 0) goto La6
            com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo r6 = r0.getFrequencyInfo()
        L33:
            if (r6 == 0) goto La7
        L35:
            java.util.List r2 = r6.getActions()
            if (r2 == 0) goto La7
            java.lang.String r0 = "EXPOSE"
            java.lang.String r1 = r0.toLowerCase()
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r2.contains(r1)
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
        L4e:
            r0 = 0
            boolean r0 = X.C547560LSt.LIZLLL(r1, r0)
            if (r0 == 0) goto L94
            com.ss.android.ugc.aweme.nearby.ImpressionData r4 = new com.ss.android.ugc.aweme.nearby.ImpressionData
            com.ss.android.ugc.aweme.nearby.ImpressionData$Type r3 = com.ss.android.ugc.aweme.nearby.ImpressionData.Type.EXPOSE
            if (r6 == 0) goto L97
            java.lang.String r0 = r6.getObjectType()
        L5f:
            java.lang.String r2 = X.C547560LSt.LJFF(r0)
            if (r6 == 0) goto L69
            java.lang.String r5 = r6.getObjectIndex()
        L69:
            java.lang.String r1 = ""
            if (r5 != 0) goto L6e
            r5 = r1
        L6e:
            if (r6 == 0) goto L77
            java.lang.String r0 = r6.getObjectSvrData()
            if (r0 == 0) goto L77
            r1 = r0
        L77:
            r4.<init>(r3, r2, r5, r1)
            r0 = 8
            X.0bbn r3 = X.C984150bbm.LIZ(r4, r0)
            com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.MsgUploadManager r2 = com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.MsgUploadManager.LIZ
            android.app.Application r1 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
            java.lang.String r0 = "getApplication(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            org.json.JSONObject r0 = r3.LIZ
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
            r2.LIZIZ(r1, r0)
        L94:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L97:
            r0 = r5
            goto L5f
        L99:
            com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.PopupDataStruct r0 = r7.$config
            com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonDataStruct r0 = r0.getCommonData()
            if (r0 == 0) goto La6
            com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo r6 = r0.getFrequencyInfo()
            goto L33
        La6:
            r6 = r5
        La7:
            r1 = r5
            goto L4e
        La9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.event.ShowSuccessHandler$handle$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
