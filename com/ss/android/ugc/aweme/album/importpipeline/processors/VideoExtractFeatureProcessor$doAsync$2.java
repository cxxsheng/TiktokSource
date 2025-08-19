package com.ss.android.ugc.aweme.album.importpipeline.processors;

import X.C1879630yu6;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisManager;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.importpipeline.processors.VideoExtractFeatureProcessor$doAsync$2", f = "VideoExtractFeatureProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class VideoExtractFeatureProcessor$doAsync$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends Long, ? extends MaterialFeatureBean>>, Object> {
    public final /* synthetic */ C1879630yu6 $output;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoExtractFeatureProcessor$doAsync$2(C1879630yu6 c1879630yu6, Continuation<? super VideoExtractFeatureProcessor$doAsync$2> continuation) {
        super(2, continuation);
        this.$output = c1879630yu6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoExtractFeatureProcessor$doAsync$2(this.$output, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends Long, ? extends MaterialFeatureBean>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<Long, MaterialFeatureBean>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<Long, MaterialFeatureBean>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jLongValue;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String string = this.$output.LIZ.LIZ.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(StringsKt__StringsKt.substringAfterLast$default(string, "/", (String) null, 2, (Object) null));
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            FeatureAnalysisManager featureAnalysisManager = FeatureAnalysisManager.LIZ;
            String string2 = this.$output.LIZ.LIZ.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return TuplesKt.to(Boxing.boxLong(jLongValue), FeatureAnalysisManager.LJI(string2));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
