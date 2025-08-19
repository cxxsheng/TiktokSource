package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitRootComponent$fetchLoraWallData$1", f = "AIProfilePortraitRootComponent.kt", i = {0, 1}, l = {CameraPositionSearchWaitTime.DEFAULT, 230}, m = "invokeSuspend", n = {"start$iv", "start$iv"}, s = {"J$0", "J$0"})
/* loaded from: classes2.dex */
public final class AIProfilePortraitRootComponent$fetchLoraWallData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $defaultPortraitModelId;
    public long J$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ AIProfilePortraitRootComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIProfilePortraitRootComponent$fetchLoraWallData$1(AIProfilePortraitRootComponent aIProfilePortraitRootComponent, List<String> list, Continuation<? super AIProfilePortraitRootComponent$fetchLoraWallData$1> continuation) {
        super(2, continuation);
        this.this$0 = aIProfilePortraitRootComponent;
        this.$defaultPortraitModelId = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIProfilePortraitRootComponent$fetchLoraWallData$1(this.this$0, this.$defaultPortraitModelId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x026b, code lost:
    
        if (r4 != null) goto L174;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0286 A[LOOP:10: B:112:0x0280->B:114:0x0286, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0230  */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitRootComponent, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 818
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitRootComponent$fetchLoraWallData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
