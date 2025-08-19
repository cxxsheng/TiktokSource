package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C416630GFe;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneDisplay;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$startQueryTaskStatus$1", f = "UnifyAIGCEditTaskLogicComponent.kt", i = {}, l = {1043, 1090}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class UnifyAIGCEditTaskLogicComponent$startQueryTaskStatus$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ UnifyAIGCLoadingSceneDisplay $display;
    public final /* synthetic */ Function1<C416630GFe, Unit> $queryCallback;
    public final /* synthetic */ String $taskId;
    public int label;
    public final /* synthetic */ UnifyAIGCEditTaskLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UnifyAIGCEditTaskLogicComponent$startQueryTaskStatus$1(UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, String str, Function1<? super C416630GFe, Unit> function1, UnifyAIGCLoadingSceneDisplay unifyAIGCLoadingSceneDisplay, Continuation<? super UnifyAIGCEditTaskLogicComponent$startQueryTaskStatus$1> continuation) {
        super(2, continuation);
        this.this$0 = unifyAIGCEditTaskLogicComponent;
        this.$taskId = str;
        this.$queryCallback = function1;
        this.$display = unifyAIGCLoadingSceneDisplay;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UnifyAIGCEditTaskLogicComponent$startQueryTaskStatus$1(this.this$0, this.$taskId, this.$queryCallback, this.$display, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Path cross not found for [B:106:0x02d6, B:95:0x029d], limit reached: 165 */
    /* JADX WARN: Path cross not found for [B:35:0x0122, B:84:0x0272], limit reached: 165 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x02d3 -> B:7:0x0018). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:157:0x0425 -> B:13:0x005c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 1102
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$startQueryTaskStatus$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
