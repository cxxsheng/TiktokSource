package com.ss.android.ugc.gamora.editor.cutvideo;

import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.cutvideo.AdvancedEditComponent$updateAllVideoSceneTime$2$1", f = "AdvancedEditApiComponent.kt", i = {0, 1}, l = {454, 462, 483}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
/* loaded from: classes10.dex */
public final class AdvancedEditComponent$updateAllVideoSceneTime$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<Unit> $it;
    public final /* synthetic */ List<VideoSegment> $segment;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AdvancedEditComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AdvancedEditComponent$updateAllVideoSceneTime$2$1(AdvancedEditComponent advancedEditComponent, List<? extends VideoSegment> list, Continuation<? super Unit> continuation, Continuation<? super AdvancedEditComponent$updateAllVideoSceneTime$2$1> continuation2) {
        super(2, continuation2);
        this.this$0 = advancedEditComponent;
        this.$segment = list;
        this.$it = continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AdvancedEditComponent$updateAllVideoSceneTime$2$1 advancedEditComponent$updateAllVideoSceneTime$2$1 = new AdvancedEditComponent$updateAllVideoSceneTime$2$1(this.this$0, this.$segment, this.$it, continuation);
        advancedEditComponent$updateAllVideoSceneTime$2$1.L$0 = obj;
        return advancedEditComponent$updateAllVideoSceneTime$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0143 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.cutvideo.AdvancedEditComponent$updateAllVideoSceneTime$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
