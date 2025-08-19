package com.ss.android.ugc.aweme.tools.infini.effect.control;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.control.PixelTemplateApplyTaskV2$detectFace$2$1", f = "PixelTemplateApplyTaskV2.kt", i = {0, 0}, l = {248}, m = "invokeSuspend", n = {"images", "index$iv"}, s = {"L$0", "I$0"})
/* loaded from: classes2.dex */
public final class PixelTemplateApplyTaskV2$detectFace$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Continuation<Boolean> $continuation;
    public final /* synthetic */ NLEModel $nleModel;
    public final /* synthetic */ List<PixelRequireMaterial> $templateSlots;
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ PixelTemplateApplyTaskV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PixelTemplateApplyTaskV2$detectFace$2$1(NLEModel nLEModel, List<PixelRequireMaterial> list, Continuation<? super Boolean> continuation, PixelTemplateApplyTaskV2 pixelTemplateApplyTaskV2, Continuation<? super PixelTemplateApplyTaskV2$detectFace$2$1> continuation2) {
        super(2, continuation2);
        this.$nleModel = nLEModel;
        this.$templateSlots = list;
        this.$continuation = continuation;
        this.this$0 = pixelTemplateApplyTaskV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PixelTemplateApplyTaskV2$detectFace$2$1(this.$nleModel, this.$templateSlots, this.$continuation, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00a0 -> B:37:0x00d3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00a9 -> B:37:0x00d3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00b1 -> B:37:0x00d3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00ce -> B:6:0x0021). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            r9 = 0
            r8 = 1
            if (r0 == 0) goto L36
            if (r0 != r8) goto Ld5
            int r7 = r12.I$0
            java.lang.Object r6 = r12.L$3
            java.util.Iterator r6 = (java.util.Iterator) r6
            java.lang.Object r5 = r12.L$2
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            java.lang.Object r4 = r12.L$1
            com.ss.android.ugc.aweme.tools.infini.effect.control.PixelTemplateApplyTaskV2 r4 = (com.ss.android.ugc.aweme.tools.infini.effect.control.PixelTemplateApplyTaskV2) r4
            java.lang.Object r3 = r12.L$0
            java.util.List r3 = (java.util.List) r3
            kotlin.ResultKt.throwOnFailure(r13)
        L21:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r0 = r13.booleanValue()
            if (r0 != 0) goto Ld3
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)
            kotlin.Result.m1866constructorimpl(r0)
            r5.resumeWith(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L36:
            kotlin.ResultKt.throwOnFailure(r13)
            com.bytedance.ies.nle.editor_jni.NLEModel r0 = r12.$nleModel
            java.util.ArrayList r1 = r0.LJJLIIIJL()
            java.lang.String r0 = "getTracks(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r1, r9)
            com.bytedance.ies.nle.editor_jni.NLETrack r0 = (com.bytedance.ies.nle.editor_jni.NLETrack) r0
            if (r0 == 0) goto L7d
            java.util.ArrayList r1 = r0.LJJLIIIJLLLLLLLZ()
            if (r1 == 0) goto L7d
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r3.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L61:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L7e
            java.lang.Object r0 = r1.next()
            com.bytedance.ies.nle.editor_jni.NLETrackSlot r0 = (com.bytedance.ies.nle.editor_jni.NLETrackSlot) r0
            com.bytedance.ies.nle.editor_jni.NLESegment r0 = r0.LJJLIIIJILLIZJL()
            com.bytedance.ies.nle.editor_jni.NLEResourceNode r0 = r0.getResource()
            java.lang.String r0 = r0.LJ()
            r3.add(r0)
            goto L61
        L7d:
            r3 = 0
        L7e:
            java.util.List<com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial> r0 = r12.$templateSlots
            com.ss.android.ugc.aweme.tools.infini.effect.control.PixelTemplateApplyTaskV2 r4 = r12.this$0
            kotlin.coroutines.Continuation<java.lang.Boolean> r5 = r12.$continuation
            java.util.Iterator r6 = r0.iterator()
            r1 = 0
        L89:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Ldd
            java.lang.Object r11 = r6.next()
            int r7 = r1 + 1
            if (r1 >= 0) goto L9a
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L9a:
            com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial r11 = (com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial) r11
            boolean r0 = r11.isAigc()
            if (r0 == 0) goto Ld3
            if (r3 == 0) goto Ld1
            int r0 = r3.size()
        La8:
            int r1 = r1 % r0
            if (r3 == 0) goto Ld3
            java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r3, r1)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto Ld3
            com.ss.android.ugc.aweme.tools.infini.effect.control.AIGCTask r1 = new com.ss.android.ugc.aweme.tools.infini.effect.control.AIGCTask
            androidx.lifecycle.LifecycleOwner r0 = r4.LIZ
            r1.<init>(r0)
            com.ss.ugc.aweme.pixelplastic.AigcSlotParams r0 = r11.getAigc()
            r12.L$0 = r3
            r12.L$1 = r4
            r12.L$2 = r5
            r12.L$3 = r6
            r12.I$0 = r7
            r12.label = r8
            java.lang.Object r13 = r1.LIZLLL(r0, r2, r9, r12)
            if (r13 != r10) goto L21
            return r10
        Ld1:
            r0 = 1
            goto La8
        Ld3:
            r1 = r7
            goto L89
        Ld5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Ldd:
            kotlin.coroutines.Continuation<java.lang.Boolean> r1 = r12.$continuation
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
            kotlin.Result.m1866constructorimpl(r0)
            r1.resumeWith(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.control.PixelTemplateApplyTaskV2$detectFace$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
