package com.ss.android.ugc.aweme.album.extra;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.extra.PixelPlasticVideoImageMixedAdapter$mapPortraitSlotsToModel$1", f = "PixelPlasticVideoImageMixedAdapter.kt", i = {}, l = {243, 250, 251}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PixelPlasticVideoImageMixedAdapter$mapPortraitSlotsToModel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AiPortraitModelStruct $aiPortraitModel;
    public int label;
    public final /* synthetic */ PixelPlasticVideoImageMixedAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixelPlasticVideoImageMixedAdapter$mapPortraitSlotsToModel$1(AiPortraitModelStruct aiPortraitModelStruct, PixelPlasticVideoImageMixedAdapter pixelPlasticVideoImageMixedAdapter, Continuation<? super PixelPlasticVideoImageMixedAdapter$mapPortraitSlotsToModel$1> continuation) {
        super(2, continuation);
        this.$aiPortraitModel = aiPortraitModelStruct;
        this.this$0 = pixelPlasticVideoImageMixedAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PixelPlasticVideoImageMixedAdapter$mapPortraitSlotsToModel$1(this.$aiPortraitModel, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.album.extra.PixelPlasticVideoImageMixedAdapter$mapPortraitSlotsToModel$1$1", f = "PixelPlasticVideoImageMixedAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.album.extra.PixelPlasticVideoImageMixedAdapter$mapPortraitSlotsToModel$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<MyMediaModel> $newList;
        public int label;
        public final /* synthetic */ PixelPlasticVideoImageMixedAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PixelPlasticVideoImageMixedAdapter pixelPlasticVideoImageMixedAdapter, List<MyMediaModel> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = pixelPlasticVideoImageMixedAdapter;
            this.$newList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$newList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PixelPlasticVideoImageMixedAdapter pixelPlasticVideoImageMixedAdapter = this.this$0;
                List<MyMediaModel> list = this.$newList;
                pixelPlasticVideoImageMixedAdapter.e.clear();
                pixelPlasticVideoImageMixedAdapter.e.addAll(list);
                pixelPlasticVideoImageMixedAdapter.i = pixelPlasticVideoImageMixedAdapter.LLLLLLJ();
                pixelPlasticVideoImageMixedAdapter.notifyDataSetChanged();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0066 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 3
            r3 = 2
            r2 = 1
            if (r0 == 0) goto L17
            if (r0 == r2) goto L27
            if (r0 == r3) goto L4d
            if (r0 != r4) goto L67
            kotlin.ResultKt.throwOnFailure(r7)
        L14:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L17:
            kotlin.ResultKt.throwOnFailure(r7)
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader r1 = com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader.LIZ
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r0 = r6.$aiPortraitModel
            r6.label = r2
            java.lang.Object r7 = r1.LJIIJJI(r0, r6)
            if (r7 != r5) goto L2a
            return r5
        L27:
            kotlin.ResultKt.throwOnFailure(r7)
        L2a:
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto L30
            java.lang.String r7 = ""
        L30:
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 == 0) goto L40
            X.0ybm r1 = X.C1868270ybm.LIZJ
            java.lang.String r0 = "mapPortraitSlotsToModel path is blank"
            r1.LJIIJ(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L40:
            com.ss.android.ugc.aweme.album.extra.PixelPlasticVideoImageMixedAdapter r1 = r6.this$0
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct r0 = r6.$aiPortraitModel
            r6.label = r3
            java.lang.Object r7 = r1.LLLZ(r0, r7, r6)
            if (r7 != r5) goto L50
            return r5
        L4d:
            kotlin.ResultKt.throwOnFailure(r7)
        L50:
            java.util.List r7 = (java.util.List) r7
            kotlinx.coroutines.MainCoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.album.extra.PixelPlasticVideoImageMixedAdapter$mapPortraitSlotsToModel$1$1 r2 = new com.ss.android.ugc.aweme.album.extra.PixelPlasticVideoImageMixedAdapter$mapPortraitSlotsToModel$1$1
            com.ss.android.ugc.aweme.album.extra.PixelPlasticVideoImageMixedAdapter r1 = r6.this$0
            r0 = 0
            r2.<init>(r1, r7, r0)
            r6.label = r4
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r2, r6)
            if (r0 != r5) goto L14
            return r5
        L67:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.extra.PixelPlasticVideoImageMixedAdapter$mapPortraitSlotsToModel$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
