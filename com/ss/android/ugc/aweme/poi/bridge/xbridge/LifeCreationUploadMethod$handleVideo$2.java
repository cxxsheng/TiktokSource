package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.C0KOX;
import X.InterfaceC520680KNj;
import com.ss.android.ugc.aweme.poi.utils.CommentCompileUtils;
import com.ss.android.ugc.aweme.poi.utils.CommentUploadUtils;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationUploadMethod$handleVideo$2", f = "LifeCreationUploadMethod.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class LifeCreationUploadMethod$handleVideo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0KOX>, Object> {
    public final /* synthetic */ InterfaceC520680KNj $instance;
    public int label;
    public final /* synthetic */ LifeCreationUploadMethod this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeCreationUploadMethod$handleVideo$2(LifeCreationUploadMethod lifeCreationUploadMethod, InterfaceC520680KNj interfaceC520680KNj, Continuation<? super LifeCreationUploadMethod$handleVideo$2> continuation) {
        super(2, continuation);
        this.this$0 = lifeCreationUploadMethod;
        this.$instance = interfaceC520680KNj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeCreationUploadMethod$handleVideo$2(this.this$0, this.$instance, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0KOX> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            LifeCreationUploadMethod lifeCreationUploadMethod = this.this$0;
            final InterfaceC520680KNj interfaceC520680KNj = this.$instance;
            final String str = lifeCreationUploadMethod.d;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            CommentCompileUtils.LIZ(interfaceC520680KNj.getAssetId(), interfaceC520680KNj.getUrl(), str, null, new IAVProcessService.ICommentCompileListener() { // from class: X.0KNZ
                public int LIZ = -1;

                @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.ICommentCompileListener
                public final void onGetFileInfo(IAVProcessService.VideoInfo videoInfo) {
                    IAVProcessService.ICommentCompileListener.DefaultImpls.onGetFileInfo(this, videoInfo);
                }

                @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.ICommentCompileListener
                public final void onCompileProgress(float f) {
                    int i2 = (int) (f * 100);
                    if (i2 == this.LIZ) {
                        return;
                    }
                    this.LIZ = i2;
                    CommentUploadUtils.LJIILIIL(this.LIZ, "poiCreationFileCompressProgress", interfaceC520680KNj.getAssetId(), str, MapsKt__MapsKt.emptyMap());
                }

                @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.ICommentCompileListener
                public final void onCompileResult(boolean z, int i2, String str2, String str3, int i3, float f) {
                    C0KOX c0kox = new C0KOX(z, i2, str2, str3, i3, f);
                    CancellableContinuation<C0KOX> cancellableContinuation = cancellableContinuationImpl;
                    Result.m1866constructorimpl(c0kox);
                    cancellableContinuation.resumeWith(c0kox);
                }
            });
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
