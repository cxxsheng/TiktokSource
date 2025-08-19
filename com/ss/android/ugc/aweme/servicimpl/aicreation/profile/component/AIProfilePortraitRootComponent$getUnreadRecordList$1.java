package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component;

import X.C0GP8;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitRootComponent$getUnreadRecordList$1", f = "AIProfilePortraitRootComponent.kt", i = {}, l = {579, 605, 627}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIProfilePortraitRootComponent$getUnreadRecordList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $queryConfig;
    public final /* synthetic */ C0GP8 $recordKevaService;
    public int label;
    public final /* synthetic */ AIProfilePortraitRootComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIProfilePortraitRootComponent$getUnreadRecordList$1(C0GP8 c0gp8, AIProfilePortraitRootComponent aIProfilePortraitRootComponent, long j, Continuation<? super AIProfilePortraitRootComponent$getUnreadRecordList$1> continuation) {
        super(2, continuation);
        this.$recordKevaService = c0gp8;
        this.this$0 = aIProfilePortraitRootComponent;
        this.$queryConfig = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIProfilePortraitRootComponent$getUnreadRecordList$1(this.$recordKevaService, this.this$0, this.$queryConfig, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Path cross not found for [B:23:0x0049, B:32:0x008e], limit reached: 63 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0029 A[Catch: Exception -> 0x0172, TryCatch #0 {Exception -> 0x0172, blocks: (B:11:0x0020, B:12:0x0023, B:14:0x0029, B:16:0x0031, B:17:0x0036, B:21:0x0045, B:23:0x0049, B:25:0x004f, B:27:0x005f, B:29:0x0065, B:30:0x0069, B:52:0x0164, B:31:0x0089, B:32:0x008e, B:36:0x009c, B:37:0x00a0, B:38:0x00ac, B:40:0x00b4, B:41:0x00b9, B:42:0x00d4, B:44:0x00da, B:45:0x00fb, B:47:0x011b, B:50:0x0142, B:51:0x0161, B:20:0x0042), top: B:61:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ac A[Catch: Exception -> 0x0172, TryCatch #0 {Exception -> 0x0172, blocks: (B:11:0x0020, B:12:0x0023, B:14:0x0029, B:16:0x0031, B:17:0x0036, B:21:0x0045, B:23:0x0049, B:25:0x004f, B:27:0x005f, B:29:0x0065, B:30:0x0069, B:52:0x0164, B:31:0x0089, B:32:0x008e, B:36:0x009c, B:37:0x00a0, B:38:0x00ac, B:40:0x00b4, B:41:0x00b9, B:42:0x00d4, B:44:0x00da, B:45:0x00fb, B:47:0x011b, B:50:0x0142, B:51:0x0161, B:20:0x0042), top: B:61:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x016e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x016c -> B:12:0x0023). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitRootComponent$getUnreadRecordList$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
