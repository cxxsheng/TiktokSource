package com.ss.android.ugc.aweme.rank.impl.recommend;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.rank.impl.common.RankSimpleModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class AwemeRankSimpleModel extends RankSimpleModel<Aweme> {
    public final Aweme LJ;
    public final Lazy LJFF;

    @Override // com.ss.android.ugc.aweme.rank.impl.common.RankSimpleModel
    public final JSONObject LJ() {
        return (JSONObject) this.LJFF.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rank.impl.common.RankSimpleModel, X.C13GT
    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObjectLIZ = super.LIZ();
        jSONObjectLIZ.put("feed_fetch_count", this.LJ.getFeedFetchCount());
        jSONObjectLIZ.put("aweme_position", this.LJ.awemePosition);
        jSONObjectLIZ.put("origin_aweme_position", this.LJ.originAwemePosition);
        return jSONObjectLIZ;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AwemeRankSimpleModel(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid = aweme.getAid();
        super(aid == null ? "" : aid, aweme);
        this.LJ = aweme;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 241));
    }
}
