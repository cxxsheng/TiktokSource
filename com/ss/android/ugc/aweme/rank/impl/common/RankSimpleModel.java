package com.ss.android.ugc.aweme.rank.impl.common;

import X.C13GT;
import com.bytedance.dolphin_api.rerank.model.FeedStatus;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public abstract class RankSimpleModel<T> implements C13GT {
    public final String LIZ;
    public final T LIZIZ;
    public FeedStatus LIZJ;
    public final Lazy LIZLLL;

    public abstract JSONObject LJ();

    @Override // X.C13GT
    public final int LIZIZ() {
        return this.LIZJ.getStatus();
    }

    @Override // X.C13GT
    public final JSONObject LIZJ() {
        return LJ();
    }

    @Override // X.C13GT
    public final JSONObject LIZLLL() {
        return LJ();
    }

    @Override // X.C13GT
    public JSONObject LIZ() {
        return (JSONObject) this.LIZLLL.getValue();
    }

    public RankSimpleModel(String id, T t2) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        this.LIZIZ = t2;
        this.LIZJ = FeedStatus.NOT_SHOW;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, ReportExperiment.MASK_REPORT));
    }
}
