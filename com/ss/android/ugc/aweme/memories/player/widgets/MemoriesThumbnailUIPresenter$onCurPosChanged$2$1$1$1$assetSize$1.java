package com.ss.android.ugc.aweme.memories.player.widgets;

import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesThemeVideoService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.player.widgets.MemoriesThumbnailUIPresenter$onCurPosChanged$2$1$1$1$assetSize$1", f = "MemoriesThumbnailUIModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MemoriesThumbnailUIPresenter$onCurPosChanged$2$1$1$1$assetSize$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    public final /* synthetic */ MemoriesThemeVideoServerInfo $it;
    public final /* synthetic */ IMemoriesThemeVideoService $themeVideoService;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesThumbnailUIPresenter$onCurPosChanged$2$1$1$1$assetSize$1(IMemoriesThemeVideoService iMemoriesThemeVideoService, MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo, Continuation<? super MemoriesThumbnailUIPresenter$onCurPosChanged$2$1$1$1$assetSize$1> continuation) {
        super(2, continuation);
        this.$themeVideoService = iMemoriesThemeVideoService;
        this.$it = memoriesThemeVideoServerInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoriesThumbnailUIPresenter$onCurPosChanged$2$1$1$1$assetSize$1(this.$themeVideoService, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxInt(this.$themeVideoService.getAssetValidInfoSize(this.$it));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
