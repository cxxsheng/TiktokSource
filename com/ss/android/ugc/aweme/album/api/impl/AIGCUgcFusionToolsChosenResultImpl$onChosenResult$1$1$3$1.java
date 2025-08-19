package com.ss.android.ugc.aweme.album.api.impl;

import X.C418480GMh;
import com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationRetryContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.api.impl.AIGCUgcFusionToolsChosenResultImpl$onChosenResult$1$1$3$1", f = "AIGCUgcFusionToolsChosenResultImpl.kt", i = {0, 0}, l = {184}, m = "invokeSuspend", n = {"resizeImageLocalPath1080P", MiPushMessage.KEY_EXTRA}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsChosenResultImpl$onChosenResult$1$1$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $absolutePath;
    public final /* synthetic */ String $aigcGenerateResourceType;
    public final /* synthetic */ Effect $effect;
    public final /* synthetic */ AIGCUgcFusionToolsData $fusionToolsData;
    public final /* synthetic */ AICreationRetryContext $loraRetryContext;
    public final /* synthetic */ MediaModel $mediaModel;
    public final /* synthetic */ ShortVideoContext $shortVideoContext;
    public final /* synthetic */ List<AICreationCheckResult> $validResult;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ C418480GMh this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsChosenResultImpl$onChosenResult$1$1$3$1(String str, List<AICreationCheckResult> list, C418480GMh c418480GMh, ShortVideoContext shortVideoContext, Effect effect, MediaModel mediaModel, String str2, AICreationRetryContext aICreationRetryContext, AIGCUgcFusionToolsData aIGCUgcFusionToolsData, Continuation<? super AIGCUgcFusionToolsChosenResultImpl$onChosenResult$1$1$3$1> continuation) {
        super(2, continuation);
        this.$absolutePath = str;
        this.$validResult = list;
        this.this$0 = c418480GMh;
        this.$shortVideoContext = shortVideoContext;
        this.$effect = effect;
        this.$mediaModel = mediaModel;
        this.$aigcGenerateResourceType = str2;
        this.$loraRetryContext = aICreationRetryContext;
        this.$fusionToolsData = aIGCUgcFusionToolsData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCUgcFusionToolsChosenResultImpl$onChosenResult$1$1$3$1(this.$absolutePath, this.$validResult, this.this$0, this.$shortVideoContext, this.$effect, this.$mediaModel, this.$aigcGenerateResourceType, this.$loraRetryContext, this.$fusionToolsData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034 A[PHI: r1 r3 r5
      0x0034: PHI (r1v8 java.lang.String) = (r1v7 java.lang.String), (r1v20 java.lang.String) binds: [B:11:0x0032, B:9:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r3v3 java.lang.String) = (r3v2 java.lang.String), (r3v4 java.lang.String) binds: [B:11:0x0032, B:9:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x0034: PHI (r5v3 java.lang.String) = (r5v2 java.lang.String), (r5v6 java.lang.String) binds: [B:11:0x0032, B:9:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r56) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.api.impl.AIGCUgcFusionToolsChosenResultImpl$onChosenResult$1$1$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
