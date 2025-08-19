package com.ss.android.ugc.aweme.feed.api;

import X.C1251120iYN;
import X.C1251150iYQ;
import X.C1269920j2h;
import X.C1293250jeK;
import X.C1293260jeL;
import X.C787702vg;
import X.C997103oM;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.experiment.ColdBootLightLocateOptAB;
import com.ss.android.ugc.aweme.feed.api.bodyinject.FeedApiBodyExt;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.route_monitor.ComponentType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FeedStationBodyExt implements FeedApiBodyExt {
    public static FeedStationBodyExt LJJIIJ() {
        return new FeedStationBodyExt();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.api.bodyinject.FeedApiBodyExt
    public final void LJJI(JsonObject json, C1293260jeL recommendApiParam, C1293250jeK feedParams) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(recommendApiParam, "recommendApiParam");
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        ComponentType componentType = null;
        if (((Boolean) ColdBootLightLocateOptAB.LIZ.getValue()).booleanValue() && C1269920j2h.LIZIZ(recommendApiParam.LJI)) {
            C1251120iYN c1251120iYN = C1251150iYQ.LIZLLL;
            if (c1251120iYN != null) {
                componentType = c1251120iYN.LJIIIIZZ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("launchComponentType == ComponentType.ACTIVITY:");
            ComponentType componentType2 = ComponentType.ACTIVITY;
            if (componentType == componentType2) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            StringBuilderCache.release(sb);
            SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
            long j = C997103oM.LIZ.LJIIIIZZ;
            String strLIZLLL = C1269920j2h.LIZLLL(ColdBootLightLocateOptAB.LIZ());
            if (componentType == componentType2) {
                z2 = true;
            } else {
                z2 = false;
            }
            String lightLocationInfoBeforeInit = companion.getLightLocationInfoBeforeInit(j, strLIZLLL, z2, 0, 0);
            if (lightLocationInfoBeforeInit != null && lightLocationInfoBeforeInit.length() > 0) {
                C1269920j2h.LIZJ = true;
                json.addProperty("bd_light_bi_wi_info", lightLocationInfoBeforeInit);
            }
        }
    }
}
