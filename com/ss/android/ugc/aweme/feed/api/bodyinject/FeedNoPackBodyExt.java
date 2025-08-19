package com.ss.android.ugc.aweme.feed.api.bodyinject;

import X.C0M5B;
import X.C1241690iJA;
import X.C1293250jeK;
import X.C1293260jeL;
import X.C787702vg;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.experiment.AweLowMauFirstFeedConfig;
import com.ss.android.ugc.aweme.experiment.FeedConfig;
import com.ss.android.ugc.aweme.experiment.LowMauFirstFeedAb;
import com.ss.android.ugc.aweme.lego.Lego;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FeedNoPackBodyExt implements FeedApiBodyExt {
    public static FeedNoPackBodyExt LJJIIJ() {
        return new FeedNoPackBodyExt();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.api.bodyinject.FeedApiBodyExt
    public final void LJJI(JsonObject json, C1293260jeL recommendApiParam, C1293250jeK feedParams) {
        Integer num;
        FeedConfig feedConfig;
        String noPack;
        String strLIZ;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(recommendApiParam, "recommendApiParam");
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        Lazy lazy = LowMauFirstFeedAb.LIZIZ;
        if (((AweLowMauFirstFeedConfig) lazy.getValue()).getEnable() && (num = recommendApiParam.LJI) != null && num.intValue() == 0 && !Lego.INSTANCE.isBootFinish() && (feedConfig = ((AweLowMauFirstFeedConfig) lazy.getValue()).getFeedConfig()) != null && (noPack = feedConfig.getNoPack()) != null) {
            C0M5B c0m5b = recommendApiParam.LJIIIZ;
            if (c0m5b == null || (strLIZ = ((C1241690iJA) c0m5b).LIZ()) == null || strLIZ.length() == 0) {
                json.addProperty("no_pack", noPack);
            }
        }
    }
}
