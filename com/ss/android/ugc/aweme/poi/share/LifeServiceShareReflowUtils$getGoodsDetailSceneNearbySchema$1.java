package com.ss.android.ugc.aweme.poi.share;

import com.ss.android.ugc.aweme.poi.experiment.NearbyShareReflowExperiment;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes17.dex */
public /* synthetic */ class LifeServiceShareReflowUtils$getGoodsDetailSceneNearbySchema$1 extends FunctionReferenceImpl implements Function1<Map<String, String>, Unit> {
    public LifeServiceShareReflowUtils$getGoodsDetailSceneNearbySchema$1(Object obj) {
        super(1, obj, NearbyShareReflowExperiment.class, "goodsLifeExtraHandle", "goodsLifeExtraHandle(Ljava/util/Map;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Map<String, String> map) throws JSONException {
        invoke2(map);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Map<String, String> p0) throws JSONException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((NearbyShareReflowExperiment) this.receiver).LJFF(p0);
    }
}
