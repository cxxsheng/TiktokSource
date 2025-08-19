package com.ss.android.ugc.aweme.album.als.livephoto;

import X.C099G;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.als.livephoto.DowngradeAlbumLivePhotoApi$initLivePhotoBlock$2$2", f = "DowngradeAlbumLivePhotoApi.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class DowngradeAlbumLivePhotoApi$initLivePhotoBlock$2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ DowngradeAlbumLivePhotoApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DowngradeAlbumLivePhotoApi$initLivePhotoBlock$2$2(DowngradeAlbumLivePhotoApi downgradeAlbumLivePhotoApi, Continuation<? super DowngradeAlbumLivePhotoApi$initLivePhotoBlock$2$2> continuation) {
        super(2, continuation);
        this.this$0 = downgradeAlbumLivePhotoApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DowngradeAlbumLivePhotoApi$initLivePhotoBlock$2$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            DowngradeAlbumLivePhotoApi downgradeAlbumLivePhotoApi = this.this$0;
            MutableSharedFlow<List<C099G>> mutableSharedFlow = ((ChooseMediaViewModel) downgradeAlbumLivePhotoApi.b.getValue(downgradeAlbumLivePhotoApi, DowngradeAlbumLivePhotoApi.h[0])).f;
            FlowCollector<? super List<C099G>> flowCollector = AnonymousClass1.a;
            this.label = 1;
            if (mutableSharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }

    /* renamed from: com.ss.android.ugc.aweme.album.als.livephoto.DowngradeAlbumLivePhotoApi$initLivePhotoBlock$2$2$1, reason: invalid class name */
    public static final class AnonymousClass1<T> implements FlowCollector {
        public static final AnonymousClass1<T> a = new AnonymousClass1<>();

        /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.util.List<? extends X.C099G> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.ss.android.ugc.aweme.album.als.livephoto.DowngradeAlbumLivePhotoApi$initLivePhotoBlock$2$2$1$emit$1
                if (r0 == 0) goto L23
                r4 = r7
                com.ss.android.ugc.aweme.album.als.livephoto.DowngradeAlbumLivePhotoApi$initLivePhotoBlock$2$2$1$emit$1 r4 = (com.ss.android.ugc.aweme.album.als.livephoto.DowngradeAlbumLivePhotoApi$initLivePhotoBlock$2$2$1$emit$1) r4
                int r2 = r4.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L23
                int r2 = r2 - r1
                r4.label = r2
            L12:
                java.lang.Object r3 = r4.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r0 = 1
                if (r1 == 0) goto L31
                if (r1 != r0) goto L29
                kotlin.ResultKt.throwOnFailure(r3)
                goto L3f
            L23:
                com.ss.android.ugc.aweme.album.als.livephoto.DowngradeAlbumLivePhotoApi$initLivePhotoBlock$2$2$1$emit$1 r4 = new com.ss.android.ugc.aweme.album.als.livephoto.DowngradeAlbumLivePhotoApi$initLivePhotoBlock$2$2$1$emit$1
                r4.<init>(r5, r7)
                goto L12
            L29:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L31:
                kotlin.ResultKt.throwOnFailure(r3)
                r4.label = r0
                r0 = 2000(0x7d0, double:9.88E-321)
                java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r4)
                if (r0 != r2) goto L3f
                return r2
            L3f:
                com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoRepo.LIZIZ()     // Catch: java.lang.Throwable -> L48
                kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L48
                kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L48
                goto L5b
            L48:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.al.als.liv219.DowngradeAlbumLivePhotoApi$initLivePhotoBlock$2$2$1"
                java.lang.String r2 = "emit"
                java.lang.String r1 = "java/lang/Throwable"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
                kotlin.Result.m1866constructorimpl(r0)
            L5b:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.album.als.livephoto.DowngradeAlbumLivePhotoApi$initLivePhotoBlock$2$2.AnonymousClass1.emit(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
