package com.ss.android.ugc.aweme.playlet.pocket;

import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.pocket.SeriesPocketDialog$updateSeriesInfoToLynx$1$1$1", f = "SeriesPocketDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class SeriesPocketDialog$updateSeriesInfoToLynx$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AnnieXLynxView $annieXLynxView;
    public final /* synthetic */ SeriesStructV2 $seriesStructV2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesPocketDialog$updateSeriesInfoToLynx$1$1$1(SeriesStructV2 seriesStructV2, AnnieXLynxView annieXLynxView, Continuation<? super SeriesPocketDialog$updateSeriesInfoToLynx$1$1$1> continuation) {
        super(2, continuation);
        this.$seriesStructV2 = seriesStructV2;
        this.$annieXLynxView = annieXLynxView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SeriesPocketDialog$updateSeriesInfoToLynx$1$1$1(this.$seriesStructV2, this.$annieXLynxView, continuation);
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
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("series_info", new JSONObject(FormatExtensionKtKt.toJSONString(this.$seriesStructV2)));
            this.$annieXLynxView.updateData(linkedHashMap);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
