package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate;

import X.InterfaceC528970Ki4;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.AssetMediaType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.check.MediaCheckHelper;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.vesdk.VEUtils;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateRepo$checkValid$valid$1", f = "ILAAlbumAggregateRepo.kt", i = {}, l = {537}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class ILAAlbumAggregateRepo$checkValid$valid$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ MyMediaModel $mediaModel;
    public final /* synthetic */ Asset $this_checkValid;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILAAlbumAggregateRepo$checkValid$valid$1(Asset asset, MyMediaModel myMediaModel, Continuation<? super ILAAlbumAggregateRepo$checkValid$valid$1> continuation) {
        super(2, continuation);
        this.$this_checkValid = asset;
        this.$mediaModel = myMediaModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ILAAlbumAggregateRepo$checkValid$valid$1(this.$this_checkValid, this.$mediaModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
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
            final Asset asset = this.$this_checkValid;
            MyMediaModel myMediaModel = this.$mediaModel;
            this.L$0 = asset;
            this.L$1 = myMediaModel;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            InterfaceC528970Ki4 interfaceC528970Ki4 = new InterfaceC528970Ki4() { // from class: X.0QYh
                @Override // X.InterfaceC528970Ki4
                public final void onFailure() {
                    C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[ILAAlbumAggregateRepo:checkValid] path:");
                    sb.append(asset.getSource_());
                    sb.append(" is not valid.");
                    c1776240wDL.LJIIJ(StringBuilderCache.release(sb));
                    if (cancellableContinuationImpl.isActive()) {
                        CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                        Boolean bool = Boolean.FALSE;
                        Result.m1866constructorimpl(bool);
                        cancellableContinuation.resumeWith(bool);
                    }
                }

                @Override // X.InterfaceC528970Ki4
                public final void LIZ(VEUtils.VEVideoFileInfo vEVideoFileInfo) {
                    if (cancellableContinuationImpl.isActive()) {
                        CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                        Boolean bool = Boolean.TRUE;
                        Result.m1866constructorimpl(bool);
                        cancellableContinuation.resumeWith(bool);
                    }
                }
            };
            if (asset.getMedia_type_() == AssetMediaType.kAssetTypeVideo) {
                ILAAlbumAggregateRepo.LIZ.getClass();
                ((MediaCheckHelper) ILAAlbumAggregateRepo.LJIIJJI.getValue()).LJFF(myMediaModel, interfaceC528970Ki4, null, null, null, false, false);
            } else {
                ILAAlbumAggregateRepo.LIZ.getClass();
                ((MediaCheckHelper) ILAAlbumAggregateRepo.LJIIJJI.getValue()).LIZJ(myMediaModel, interfaceC528970Ki4, false);
            }
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Boxing.boxBoolean(((Boolean) obj).booleanValue());
    }
}
