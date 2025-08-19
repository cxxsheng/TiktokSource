package com.ss.android.ugc.aweme.memories.serviceimpl;

import X.C703540Rbx;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.AssetMediaType;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateRepo;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideoConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.serviceimpl.MemoriesThemeVideoServiceImpl$getAssetValidInfo$assetValid$1$jobs$1$1$1", f = "MemoriesThemeVideoServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class MemoriesThemeVideoServiceImpl$getAssetValidInfo$assetValid$1$jobs$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C703540Rbx>, Object> {
    public final /* synthetic */ Asset $asset;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesThemeVideoServiceImpl$getAssetValidInfo$assetValid$1$jobs$1$1$1(Asset asset, Continuation<? super MemoriesThemeVideoServiceImpl$getAssetValidInfo$assetValid$1$jobs$1$1$1> continuation) {
        super(2, continuation);
        this.$asset = asset;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoriesThemeVideoServiceImpl$getAssetValidInfo$assetValid$1$jobs$1$1$1(this.$asset, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C703540Rbx> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            boolean z2 = false;
            if (this.$asset.getMedia_type_() != AssetMediaType.kAssetTypeVideo || (this.$asset.getDuration_ms_() >= PastMemoryThemeVideoConfig.LIZ().LJIJ() && this.$asset.getDuration_ms_() <= PastMemoryThemeVideoConfig.LIZ().LJIIZILJ())) {
                z = true;
            } else {
                z = false;
            }
            Asset asset = this.$asset;
            if (z) {
                ILAAlbumAggregateRepo.LIZ.getClass();
                if (ILAAlbumAggregateRepo.LIZ(asset)) {
                    z2 = true;
                }
            }
            return new C703540Rbx(asset, z2);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
