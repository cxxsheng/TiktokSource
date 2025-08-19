package com.ss.android.ugc.aweme.social.infini;

import X.C0GU1;
import X.C0LEA;
import X.C1G59;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.services.composer.edit.InfoStickerConfigCompat;
import com.ss.android.ugc.aweme.services.composer.edit.LyricStickerConfigCompat;
import com.ss.ugc.aweme.sticker.InfoStickerConfig;
import com.ss.ugc.aweme.sticker.LyricStickerConfig;
import com.ss.ugc.aweme.sticker.StickersConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.infini.InfiniEditComposerSourceParser$prepareStickersSource$1", f = "InfiniEditComposerSourceParser.kt", i = {}, l = {383}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniEditComposerSourceParser$prepareStickersSource$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<Unit> $continuation;
    public final /* synthetic */ C0GU1 $effectPlatform;
    public final /* synthetic */ StickersConfig $stickersConfigCompat;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniEditComposerSourceParser$prepareStickersSource$1(StickersConfig stickersConfig, CancellableContinuation<? super Unit> cancellableContinuation, C0GU1 c0gu1, Continuation<? super InfiniEditComposerSourceParser$prepareStickersSource$1> continuation) {
        super(2, continuation);
        this.$stickersConfigCompat = stickersConfig;
        this.$continuation = cancellableContinuation;
        this.$effectPlatform = c0gu1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InfiniEditComposerSourceParser$prepareStickersSource$1 infiniEditComposerSourceParser$prepareStickersSource$1 = new InfiniEditComposerSourceParser$prepareStickersSource$1(this.$stickersConfigCompat, this.$continuation, this.$effectPlatform, continuation);
        infiniEditComposerSourceParser$prepareStickersSource$1.L$0 = obj;
        return infiniEditComposerSourceParser$prepareStickersSource$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LyricStickerConfigCompat lyricStickerConfigCompat;
        InfoStickerConfigCompat infoStickerConfigCompat;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            ArrayList arrayList = new ArrayList();
            StickersConfig stickersConfig = this.$stickersConfigCompat;
            List<InfoStickerConfig> infoSticker = stickersConfig.getInfoSticker();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(infoSticker, 10));
            Iterator<T> it = infoSticker.iterator();
            while (it.hasNext()) {
                arrayList2.add(C0LEA.LJIILJJIL((InfoStickerConfig) it.next()));
            }
            stickersConfig.setInfoSticker(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2));
            List<InfoStickerConfig> infoSticker2 = this.$stickersConfigCompat.getInfoSticker();
            C0GU1 c0gu1 = this.$effectPlatform;
            for (InfoStickerConfig infoStickerConfig : infoSticker2) {
                if ((infoStickerConfig instanceof InfoStickerConfigCompat) && (infoStickerConfigCompat = (InfoStickerConfigCompat) infoStickerConfig) != null) {
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new InfiniEditComposerSourceParser$prepareStickersSource$1$2$1$1(c0gu1, infoStickerConfigCompat, null), 3, null));
                }
            }
            StickersConfig stickersConfig2 = this.$stickersConfigCompat;
            List<LyricStickerConfig> lyricSticker = stickersConfig2.getLyricSticker();
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(lyricSticker, 10));
            Iterator<T> it2 = lyricSticker.iterator();
            while (it2.hasNext()) {
                arrayList3.add(C0LEA.LJIILLIIL((LyricStickerConfig) it2.next()));
            }
            stickersConfig2.setLyricSticker(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3));
            List<LyricStickerConfig> lyricSticker2 = this.$stickersConfigCompat.getLyricSticker();
            C0GU1 c0gu12 = this.$effectPlatform;
            for (LyricStickerConfig lyricStickerConfig : lyricSticker2) {
                if ((lyricStickerConfig instanceof LyricStickerConfigCompat) && (lyricStickerConfigCompat = (LyricStickerConfigCompat) lyricStickerConfig) != null) {
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new InfiniEditComposerSourceParser$prepareStickersSource$1$4$1$1(c0gu12, lyricStickerConfigCompat, lyricStickerConfig, null), 3, null));
                }
            }
            this.label = 1;
            if (AwaitKt.awaitAll(arrayList, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C1G59.LIZJ(ToolsLogBusiness.ComposerScheme.LIZIZ, "EditComposerCompat -> prepareStickerSource: end");
        CancellableContinuation<Unit> cancellableContinuation = this.$continuation;
        Unit unit = Unit.INSTANCE;
        Result.m1866constructorimpl(unit);
        cancellableContinuation.resumeWith(unit);
        return unit;
    }
}
