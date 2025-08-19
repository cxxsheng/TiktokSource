package com.ss.android.ugc.aweme.tools.infini.effect.ai.task.wave;

import X.C0GFD;
import X.C0GHA;
import X.C0R93;
import X.C2268221DjV;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.task.wave.AIGCDownloadStaticCoverTask$run$1", f = "AIGCDownloadStaticCoverTask.kt", i = {0}, l = {50}, m = "invokeSuspend", n = {"errorMsg"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class AIGCDownloadStaticCoverTask$run$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0GFD $config;
    public final /* synthetic */ String $downloadDir;
    public final /* synthetic */ String $fileName;
    public final /* synthetic */ C0R93 $nodeCallback;
    public final /* synthetic */ AICreationTaskInfo $taskInfo;
    public Object L$0;
    public int label;
    public final /* synthetic */ AIGCDownloadStaticCoverTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCDownloadStaticCoverTask$run$1(C0GFD c0gfd, AIGCDownloadStaticCoverTask aIGCDownloadStaticCoverTask, String str, String str2, AICreationTaskInfo aICreationTaskInfo, C0R93 c0r93, Continuation<? super AIGCDownloadStaticCoverTask$run$1> continuation) {
        super(2, continuation);
        this.$config = c0gfd;
        this.this$0 = aIGCDownloadStaticCoverTask;
        this.$fileName = str;
        this.$downloadDir = str2;
        this.$taskInfo = aICreationTaskInfo;
        this.$nodeCallback = c0r93;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCDownloadStaticCoverTask$run$1(this.$config, this.this$0, this.$fileName, this.$downloadDir, this.$taskInfo, this.$nodeCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            objectRef = new Ref.ObjectRef();
            C0GHA c0ghaLIZIZ = C2268221DjV.LIZ().LJJJI().LIZIZ();
            C0GFD c0gfd = this.$config;
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(this.this$0.b.LIZ);
            List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(this.$fileName);
            String str = this.$downloadDir;
            AFLambdaS305S0000000_9.get$arr$(772);
            new ALambdaS885S0100000_1(objectRef, (Ref.ObjectRef<Effect>) 286);
            this.L$0 = objectRef;
            this.label = 1;
            obj = c0ghaLIZIZ.LJIIJJI(c0gfd, listListOf, listListOf2, str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (((Boolean) ((List) obj).get(0)).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.$downloadDir);
            sb.append(this.$fileName);
            String strRelease = StringBuilderCache.release(sb);
            this.$taskInfo.setAiLoraStaticCoverPath(strRelease);
            AIGCDownloadStaticCoverTask aIGCDownloadStaticCoverTask = this.this$0;
            C0R93 c0r93 = this.$nodeCallback;
            aIGCDownloadStaticCoverTask.c.LIZ.invoke(0, strRelease, null);
            c0r93.LIZIZ(null, false);
        } else {
            AIGCDownloadStaticCoverTask aIGCDownloadStaticCoverTask2 = this.this$0;
            C0R93 c0r932 = this.$nodeCallback;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.this$0.d);
            sb2.append(" download static cover failed: ");
            sb2.append((String) objectRef.element);
            Throwable th = new Throwable(StringBuilderCache.release(sb2));
            aIGCDownloadStaticCoverTask2.getClass();
            c0r932.LIZJ(-1, th);
        }
        return Unit.INSTANCE;
    }
}
