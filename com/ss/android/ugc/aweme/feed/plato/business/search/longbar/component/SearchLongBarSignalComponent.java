package com.ss.android.ugc.aweme.feed.plato.business.search.longbar.component;

import X.C03O0;
import X.InterfaceC1659530tB6;
import Y.ACallableS101S0200000_1;
import bolts.Task;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class SearchLongBarSignalComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "SearchLongBarSignalComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLongBarSignalComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Task.callInBackground(new ACallableS101S0200000_1(list, this, 0));
    }

    public static int LJJZ(JSONObject jSONObject) {
        Keva keva = C03O0.LIZ;
        int iOptInt = jSONObject.optInt("max_show_cnt", 1);
        Keva keva2 = C03O0.LIZ;
        keva2.storeInt("max_show_cnt", iOptInt);
        C03O0.LIZJ = iOptInt;
        if (jSONObject.optInt("ghit", -1) == 1) {
            int iOptInt2 = jSONObject.optInt("switch_aweme_cnt", 10);
            keva2.storeInt("switch_aweme_cnt", iOptInt2);
            C03O0.LIZLLL = iOptInt2;
            return 3;
        }
        if (jSONObject.optInt("hit", -1) == 1) {
            if (jSONObject.optInt("is_warm", -1) != 1) {
                return 1;
            }
            return 2;
        }
        return 0;
    }
}
