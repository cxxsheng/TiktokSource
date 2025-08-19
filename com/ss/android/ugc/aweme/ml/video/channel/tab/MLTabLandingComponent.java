package com.ss.android.ugc.aweme.ml.video.channel.tab;

import X.C1013700cNR;
import X.C1067410dm4;
import X.C14EF;
import X.C14EO;
import X.InterfaceC1659530tB6;
import Y.AObjectS182S0100000_46;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLUGFeatureExp;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MLTabLandingComponent extends AbsFeedComponent {
    public final C1013700cNR j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MLTabLandingComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        C1067410dm4.LIZIZ.LIZLLL(this.j);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        C1067410dm4.LIZIZ.LIZJ(this.j);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0cNR] */
    public MLTabLandingComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = new C14EF() { // from class: X.0cNR
            @Override // X.C14EF
            public final String LIZ() {
                return "homepage_mediumvideo";
            }

            @Override // X.C14EF
            public final Map<String, String> LIZJ(String schema) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                return new LinkedHashMap();
            }

            @Override // X.C14EF
            public final Map<String, String> LIZIZ(String schema) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (MLUGFeatureExp.LIZ()) {
                    linkedHashMap.put("ug_jx_data_feature", "");
                }
                return linkedHashMap;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        C14EO c14eoLJI;
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP != null && (c14eoLJI = C1067410dm4.LIZIZ.LJI()) != null) {
            c14eoLJI.c.observe(fragmentP, new AObjectS182S0100000_46(this, 178));
            c14eoLJI.e.observe(fragmentP, new AObjectS182S0100000_46(this, 179));
        }
    }
}
