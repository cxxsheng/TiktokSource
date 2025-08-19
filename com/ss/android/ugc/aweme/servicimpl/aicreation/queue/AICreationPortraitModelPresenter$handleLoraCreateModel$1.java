package com.ss.android.ugc.aweme.servicimpl.aicreation.queue;

import X.C1776250wDM;
import X.C1G59;
import X.C417470GIk;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationPortraitModelPresenter$handleLoraCreateModel$1", f = "AICreationPortraitModelPresenter.kt", i = {0, 1, 1, 1, 2, 2, 3, 3, 3, 4, 4, 4}, l = {135, 163, 164, 194, CameraPositionSearchWaitTime.DEFAULT}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "effect", "willUpload", "$this$launch", "effect", "$this$launch", "effect", "startTime", "$this$launch", "effect", "startTime"}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "J$0", "L$0", "L$1", "J$0"})
/* loaded from: classes2.dex */
public final class AICreationPortraitModelPresenter$handleLoraCreateModel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IAIGCLoraService.Business $businessScene;
    public final /* synthetic */ List<String> $cameraPhotoUris;
    public final /* synthetic */ ArrayList<AICreationLoraImageCheckResult> $checkResult;
    public final /* synthetic */ boolean $createModelOnly;
    public final /* synthetic */ boolean $deleteOldModel;
    public final /* synthetic */ Float $deviceScore;
    public final /* synthetic */ Effect $effect;
    public final /* synthetic */ Boolean $isUgcLora;
    public final /* synthetic */ boolean $needGenerateLora;
    public final /* synthetic */ Boolean $needGenerateSticker;
    public final /* synthetic */ String $oldModelId;
    public final /* synthetic */ LoraUgcPrompt $prompts;
    public final /* synthetic */ String $stickerId;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ C417470GIk this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationPortraitModelPresenter$handleLoraCreateModel$1(boolean z, String str, Effect effect, C417470GIk c417470GIk, ArrayList<AICreationLoraImageCheckResult> arrayList, List<String> list, Float f, Boolean bool, LoraUgcPrompt loraUgcPrompt, Boolean bool2, boolean z2, boolean z3, IAIGCLoraService.Business business, String str2, Continuation<? super AICreationPortraitModelPresenter$handleLoraCreateModel$1> continuation) {
        super(2, continuation);
        this.$createModelOnly = z;
        this.$stickerId = str;
        this.$effect = effect;
        this.this$0 = c417470GIk;
        this.$checkResult = arrayList;
        this.$cameraPhotoUris = list;
        this.$deviceScore = f;
        this.$isUgcLora = bool;
        this.$prompts = loraUgcPrompt;
        this.$needGenerateSticker = bool2;
        this.$needGenerateLora = z2;
        this.$deleteOldModel = z3;
        this.$businessScene = business;
        this.$oldModelId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AICreationPortraitModelPresenter$handleLoraCreateModel$1 aICreationPortraitModelPresenter$handleLoraCreateModel$1 = new AICreationPortraitModelPresenter$handleLoraCreateModel$1(this.$createModelOnly, this.$stickerId, this.$effect, this.this$0, this.$checkResult, this.$cameraPhotoUris, this.$deviceScore, this.$isUgcLora, this.$prompts, this.$needGenerateSticker, this.$needGenerateLora, this.$deleteOldModel, this.$businessScene, this.$oldModelId, continuation);
        aICreationPortraitModelPresenter$handleLoraCreateModel$1.L$0 = obj;
        return aICreationPortraitModelPresenter$handleLoraCreateModel$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationPortraitModelPresenter$handleLoraCreateModel$1$1", f = "AICreationPortraitModelPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationPortraitModelPresenter$handleLoraCreateModel$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ C417470GIk this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C417470GIk c417470GIk, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.this$0 = c417470GIk;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Function2<AiProfileTaskResponse, Throwable, Unit> function2 = this.this$0.LIZIZ;
                if (function2 != null) {
                    function2.invoke(null, null);
                }
                C1G59.LJII(C1776250wDM.LIZIZ, "ai_creation_async", "lora queue failed, sticker Id is null");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x024b A[LOOP:4: B:101:0x0245->B:103:0x024b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x027a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0399 A[LOOP:1: B:155:0x0393->B:157:0x0399, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x022c  */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1199
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationPortraitModelPresenter$handleLoraCreateModel$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
