package com.ss.android.ugc.aweme.aigc;

import X.C0GH6;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl$aigcSyncLoraGenerateImage$2$1", f = "AigcAbilityServiceImpl.kt", i = {0, 1, 1, 1, 1, 1, 1}, l = {243, 295}, m = "invokeSuspend", n = {"startTime", "response", "dir", "allUrls", "resultFileNames", "downloadFileNames", "downloadTime"}, s = {"J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0"})
/* loaded from: classes2.dex */
public final class AigcAbilityServiceImpl$aigcSyncLoraGenerateImage$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<C0GH6> $continuation;
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ String $deviceScore;
    public final /* synthetic */ Boolean $isUgcLora;
    public final /* synthetic */ String $lokiParamStr;
    public final /* synthetic */ String $modelId;
    public final /* synthetic */ Boolean $needGenerateSticker;
    public final /* synthetic */ LoraUgcPrompt $prompts;
    public final /* synthetic */ Function1<AiProfileTaskResponse, Unit> $responseCallback;
    public final /* synthetic */ String $stickerId;
    public final /* synthetic */ String $styleId;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public final /* synthetic */ AigcAbilityServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AigcAbilityServiceImpl$aigcSyncLoraGenerateImage$2$1(LoraUgcPrompt loraUgcPrompt, String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, String str5, Function1<? super AiProfileTaskResponse, Unit> function1, Continuation<? super C0GH6> continuation, AigcAbilityServiceImpl aigcAbilityServiceImpl, String str6, Continuation<? super AigcAbilityServiceImpl$aigcSyncLoraGenerateImage$2$1> continuation2) {
        super(2, continuation2);
        this.$prompts = loraUgcPrompt;
        this.$styleId = str;
        this.$stickerId = str2;
        this.$deviceScore = str3;
        this.$isUgcLora = bool;
        this.$needGenerateSticker = bool2;
        this.$lokiParamStr = str4;
        this.$modelId = str5;
        this.$responseCallback = function1;
        this.$continuation = continuation;
        this.this$0 = aigcAbilityServiceImpl;
        this.$creationId = str6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AigcAbilityServiceImpl$aigcSyncLoraGenerateImage$2$1(this.$prompts, this.$styleId, this.$stickerId, this.$deviceScore, this.$isUgcLora, this.$needGenerateSticker, this.$lokiParamStr, this.$modelId, this.$responseCallback, this.$continuation, this.this$0, this.$creationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0041  */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0GH6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v8, types: [java.lang.Integer, java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r25v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v12, types: [X.0GH6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v52, types: [X.0GH6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Iterable, java.lang.Object, java.util.Collection] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) {
        /*
            Method dump skipped, instructions count: 1147
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl$aigcSyncLoraGenerateImage$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
