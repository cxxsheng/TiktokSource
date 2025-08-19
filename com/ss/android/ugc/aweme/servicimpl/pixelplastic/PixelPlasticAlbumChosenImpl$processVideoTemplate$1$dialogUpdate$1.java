package com.ss.android.ugc.aweme.servicimpl.pixelplastic;

import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticAlbumChosenImpl$processVideoTemplate$1$dialogUpdate$1", f = "PixelPlasticAlbumChosenImpl.kt", i = {0}, l = {387}, m = "invokeSuspend", n = {"delayTime"}, s = {"J$0"})
/* loaded from: classes19.dex */
public final class PixelPlasticAlbumChosenImpl$processVideoTemplate$1$dialogUpdate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<PixelRequireMaterial> $pixelRequireList;
    public final /* synthetic */ List<MediaModel> $selectMediaModel;
    public int I$0;
    public int I$1;
    public long J$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ PixelPlasticAlbumChosenImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PixelPlasticAlbumChosenImpl$processVideoTemplate$1$dialogUpdate$1(PixelPlasticAlbumChosenImpl pixelPlasticAlbumChosenImpl, List<PixelRequireMaterial> list, List<? extends MediaModel> list2, Continuation<? super PixelPlasticAlbumChosenImpl$processVideoTemplate$1$dialogUpdate$1> continuation) {
        super(2, continuation);
        this.this$0 = pixelPlasticAlbumChosenImpl;
        this.$pixelRequireList = list;
        this.$selectMediaModel = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PixelPlasticAlbumChosenImpl$processVideoTemplate$1$dialogUpdate$1(this.this$0, this.$pixelRequireList, this.$selectMediaModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0061 -> B:6:0x0018). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r5 = 1
            if (r0 == 0) goto L1f
            if (r0 != r5) goto L64
            int r9 = r10.I$1
            int r8 = r10.I$0
            long r2 = r10.J$0
            java.lang.Object r7 = r10.L$0
            com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticAlbumChosenImpl r7 = (com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticAlbumChosenImpl) r7
            kotlin.ResultKt.throwOnFailure(r11)
        L18:
            int r9 = r9 + 1
            if (r9 < r8) goto L47
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1f:
            kotlin.ResultKt.throwOnFailure(r11)
            com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticAlbumChosenImpl r2 = r10.this$0
            java.util.List<com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial> r1 = r10.$pixelRequireList
            java.util.List<com.ss.android.ugc.aweme.mediachoose.helper.MediaModel> r0 = r10.$selectMediaModel
            r2.getClass()
            long r2 = com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticAlbumChosenImpl.LJFF(r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "PixelPlasticAlbumChosenImpl delay time "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C545170LJo.LIZ(r0)
            com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticAlbumChosenImpl r7 = r10.this$0
            r8 = 100
            r9 = 0
        L47:
            kotlin.jvm.internal.ALambdaS856S0100000_25 r4 = new kotlin.jvm.internal.ALambdaS856S0100000_25
            r0 = 314(0x13a, float:4.4E-43)
            r4.<init>(r7, r0)
            r0 = 0
            com.ss.android.ugc.aweme.utils.ThreadExtensionKt.LIZLLL(r0, r4)
            r10.L$0 = r7
            r10.J$0 = r2
            r10.I$0 = r8
            r10.I$1 = r9
            r10.label = r5
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r2, r10)
            if (r0 != r6) goto L18
            return r6
        L64:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticAlbumChosenImpl$processVideoTemplate$1$dialogUpdate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
