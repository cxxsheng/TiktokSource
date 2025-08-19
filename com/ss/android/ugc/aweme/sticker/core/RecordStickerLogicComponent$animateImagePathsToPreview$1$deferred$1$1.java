package com.ss.android.ugc.aweme.sticker.core;

import X.C384080Eux;
import X.C418540GMn;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.resize.EffectImageResizeUtilsKt;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.File;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent$animateImagePathsToPreview$1$deferred$1$1", f = "RecordStickerLogicComponent.kt", i = {}, l = {2536}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class RecordStickerLogicComponent$animateImagePathsToPreview$1$deferred$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends Boolean>>, Object> {
    public final /* synthetic */ MediaData $media;
    public final /* synthetic */ Effect $sticker;
    public int label;
    public final /* synthetic */ RecordStickerLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordStickerLogicComponent$animateImagePathsToPreview$1$deferred$1$1(RecordStickerLogicComponent recordStickerLogicComponent, MediaData mediaData, Effect effect, Continuation<? super RecordStickerLogicComponent$animateImagePathsToPreview$1$deferred$1$1> continuation) {
        super(2, continuation);
        this.this$0 = recordStickerLogicComponent;
        this.$media = mediaData;
        this.$sticker = effect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecordStickerLogicComponent$animateImagePathsToPreview$1$deferred$1$1(this.this$0, this.$media, this.$sticker, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends String, ? extends Boolean>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<String, Boolean>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<String, Boolean>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List listSplit$default;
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
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.this$0.H1);
            sb.append("tray");
            String str = File.separator;
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            File file = new File(strRelease);
            if (!file.exists()) {
                file.mkdirs();
            }
            String str2 = this.$media.LIZ;
            String str3 = null;
            if (str2 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{str}, false, 0, 6, (Object) null)) != null && (!listSplit$default.isEmpty())) {
                str3 = (String) CollectionsKt___CollectionsKt.last(listSplit$default);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("PixelLoopResize");
            sb2.append(str3);
            sb2.append(".png");
            String strRelease2 = StringBuilderCache.release(sb2);
            String str4 = this.$media.LIZ;
            C384080Eux c384080EuxLJJII = C418540GMn.LJJII(this.$sticker);
            MediaData mediaData = this.$media;
            int[] iArr = {mediaData.LJII, mediaData.LJIIIIZZ};
            this.label = 1;
            obj = EffectImageResizeUtilsKt.LIZLLL(str4, strRelease2, c384080EuxLJJII, iArr, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
