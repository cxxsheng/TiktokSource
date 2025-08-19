package com.ss.android.ugc.aweme.sticker.core;

import X.C0RQX;
import X.C1G59;
import X.C384080Eux;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.resize.EffectImageResizeUtilsKt;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent$animatePitayaImageToPreview$2$1", f = "RecordStickerLogicComponent.kt", i = {}, l = {2388, 2389}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class RecordStickerLogicComponent$animatePitayaImageToPreview$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C384080Eux $it;
    public final /* synthetic */ String $key;
    public final /* synthetic */ MediaData $mediaData;
    public final /* synthetic */ String $path;
    public final /* synthetic */ String $resizePath;
    public final /* synthetic */ Effect $sticker;
    public int label;
    public final /* synthetic */ RecordStickerLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordStickerLogicComponent$animatePitayaImageToPreview$2$1(String str, String str2, C384080Eux c384080Eux, MediaData mediaData, RecordStickerLogicComponent recordStickerLogicComponent, String str3, Effect effect, Continuation<? super RecordStickerLogicComponent$animatePitayaImageToPreview$2$1> continuation) {
        super(2, continuation);
        this.$path = str;
        this.$resizePath = str2;
        this.$it = c384080Eux;
        this.$mediaData = mediaData;
        this.this$0 = recordStickerLogicComponent;
        this.$key = str3;
        this.$sticker = effect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecordStickerLogicComponent$animatePitayaImageToPreview$2$1(this.$path, this.$resizePath, this.$it, this.$mediaData, this.this$0, this.$key, this.$sticker, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent$animatePitayaImageToPreview$2$1$1", f = "RecordStickerLogicComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent$animatePitayaImageToPreview$2$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $key;
        public final /* synthetic */ Pair<String, Boolean> $result;
        public final /* synthetic */ Effect $sticker;
        public int label;
        public final /* synthetic */ RecordStickerLogicComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(RecordStickerLogicComponent recordStickerLogicComponent, String str, Pair<String, Boolean> pair, Effect effect, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = recordStickerLogicComponent;
            this.$key = str;
            this.$result = pair;
            this.$sticker = effect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$key, this.$result, this.$sticker, continuation);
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
                int iAnimateImageToPreview = this.this$0.N0().animateImageToPreview(this.$key, this.$result.getFirst(), C0RQX.LJJIJLIJ(this.$sticker));
                ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("animateImageToPreview ret: ");
                sb.append(iAnimateImageToPreview);
                C1G59.LJIILJJIL(aIGCSyncEffect, "Effect", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objLIZLLL = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(objLIZLLL);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objLIZLLL);
        } else {
            ResultKt.throwOnFailure(objLIZLLL);
            String str = this.$path;
            String str2 = this.$resizePath;
            C384080Eux c384080Eux = this.$it;
            MediaData mediaData = this.$mediaData;
            int[] iArr = {mediaData.LJII, mediaData.LJIIIIZZ};
            this.label = 1;
            objLIZLLL = EffectImageResizeUtilsKt.LIZLLL(str, str2, c384080Eux, iArr, this);
            if (objLIZLLL == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$key, (Pair) objLIZLLL, this.$sticker, null);
        this.label = 2;
        if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
