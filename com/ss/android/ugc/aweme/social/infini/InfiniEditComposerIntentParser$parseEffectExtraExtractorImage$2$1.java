package com.ss.android.ugc.aweme.social.infini;

import X.C1898770zOy;
import X.C2268221DjV;
import X.C427920GjT;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorEffect;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.infini.InfiniEditComposerIntentParser$parseEffectExtraExtractorImage$2$1", f = "InfiniEditComposerIntentParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniEditComposerIntentParser$parseEffectExtraExtractorImage$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CancellableContinuation<Unit> $continuation;
    public int label;
    public final /* synthetic */ InfiniEditComposerIntentParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InfiniEditComposerIntentParser$parseEffectExtraExtractorImage$2$1(InfiniEditComposerIntentParser infiniEditComposerIntentParser, CancellableContinuation<? super Unit> cancellableContinuation, Continuation<? super InfiniEditComposerIntentParser$parseEffectExtraExtractorImage$2$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniEditComposerIntentParser;
        this.$continuation = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniEditComposerIntentParser$parseEffectExtraExtractorImage$2$1(this.this$0, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String effectExtraExtractorImage;
        FeatureConfig featureConfig;
        PageEditor pageEditor;
        FeatureEditor feature;
        FeatureEditorEffect effect;
        PageEditor pageEditor2;
        FeatureEditor feature2;
        FeatureEditorEffect effect2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            FeatureConfig featureConfig2 = this.this$0.LIZIZ.getFeatureConfig();
            if (featureConfig2 != null && (pageEditor2 = featureConfig2.getPageEditor()) != null && (feature2 = pageEditor2.getFeature()) != null && (effect2 = feature2.getEffect()) != null) {
                effectExtraExtractorImage = effect2.getEffectExtraExtractorImage();
            } else {
                effectExtraExtractorImage = null;
            }
            Intrinsics.checkNotNull(effectExtraExtractorImage);
            File fileLIZ = C1898770zOy.LIZ(effectExtraExtractorImage, false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C427920GjT.LIZ(C2268221DjV.LIZ().LJLL().LJ(this.this$0.LJI).LIZ));
            sb.append(DraftResourceType.INFINI_PREVIEW.getNameSpace());
            String strRelease = StringBuilderCache.release(sb);
            FileUtils.ensureDirExists(C1898770zOy.LIZ(strRelease, false));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(File.separator);
            sb2.append(fileLIZ.getName());
            String strRelease2 = StringBuilderCache.release(sb2);
            FileUtils.LJFF(effectExtraExtractorImage, strRelease2);
            if (FileUtils.LIZJ(strRelease2) && (featureConfig = this.this$0.LIZIZ.getFeatureConfig()) != null && (pageEditor = featureConfig.getPageEditor()) != null && (feature = pageEditor.getFeature()) != null && (effect = feature.getEffect()) != null) {
                effect.setEffectExtraExtractorImage(strRelease2);
            }
            CancellableContinuation<Unit> cancellableContinuation = this.$continuation;
            Unit unit = Unit.INSTANCE;
            Result.m1866constructorimpl(unit);
            cancellableContinuation.resumeWith(unit);
            return unit;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
