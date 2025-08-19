package com.bytedance.kmp.aweme;

import X.C0GH9;
import X.C419220GPd;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AICreationQueueTaskResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.aweme.AwemeCreationAggregateApiApi$awemeV1AiGenerationQuery$2", f = "aweme_creation_aggregate_api_serviceKt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes50.dex */
public final class AwemeCreationAggregateApiApi$awemeV1AiGenerationQuery$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AICreationQueueTaskResponse>, Object> {
    public final /* synthetic */ C0GH9 $config;
    public final /* synthetic */ C419220GPd $req;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeCreationAggregateApiApi$awemeV1AiGenerationQuery$2(C419220GPd c419220GPd, C0GH9 c0gh9, Continuation<? super AwemeCreationAggregateApiApi$awemeV1AiGenerationQuery$2> continuation) {
        super(2, continuation);
        this.$req = c419220GPd;
        this.$config = c0gh9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AwemeCreationAggregateApiApi$awemeV1AiGenerationQuery$2(this.$req, this.$config, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AICreationQueueTaskResponse> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:4|(10:222|5|219|6|(2:229|8)|9|(7:11|(5:14|(1:16)(1:17)|(3:231|19|235)(1:234)|233|12)|232|20|(5:23|(1:25)(1:26)|(3:237|28|240)(1:239)|238|21)|236|29)|32|33|(1:224))|(4:209|35|(7:227|37|(1:39)|40|(5:43|(1:45)(1:46)|(3:253|48|256)(1:255)|254|41)|252|49)(2:50|(6:52|53|225|54|(4:56|(5:59|60|(1:244)(2:64|242)|65|57)|241|83)(3:66|(3:68|(2:70|(4:72|(1:74)(2:76|(1:78)(1:79))|75|250)(2:80|251))(2:81|249)|82)|248)|84)(2:89|(1:91)(1:92)))|(1:200)(1:201))(3:215|95|(1:97)(2:98|(2:100|(1:102))(2:103|(4:105|(5:108|109|(1:260)(2:113|258)|114|106)|257|115)(3:116|(4:118|119|(2:121|(4:123|(1:125)(2:127|(1:129)(1:130))|126|263)(2:131|264))(2:132|262)|133)|261))))|138|207|139|(7:211|142|213|143|246|245|140)|205|148|204|149|(1:151)(1:152)|221|153|(1:155)(3:156|(1:158)|(1:160)(2:161|(1:163)(4:164|165|(1:(2:168|(2:170|176)(1:171))(1:172))(2:173|(2:175|176)(1:177))|(0)(0))))|198|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0791, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0792, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.b.km.aw.AwemeCreationAggregateApiApi$awemeV1AiGenerationQuery$2", "invokeSuspend", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        X.C2360891HNc.LIZ(r28.LJ() + ", derialize response err: " + r2 + ", stack = " + kotlin.ExceptionsKt__ExceptionsKt.stackTraceToString(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x07c1, code lost:
    
        r2 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x07c3, code lost:
    
        r2 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x07c5, code lost:
    
        r2 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x07c6, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:200:0x083f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0840 A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v13, types: [kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v4, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2121
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.aweme.AwemeCreationAggregateApiApi$awemeV1AiGenerationQuery$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
