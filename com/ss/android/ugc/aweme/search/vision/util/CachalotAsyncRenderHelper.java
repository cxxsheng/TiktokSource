package com.ss.android.ugc.aweme.search.vision.util;

import X.C0Z77;
import X.C0Z7B;
import X.C2295541EmT;
import X.C2295561EmV;
import X.C894710Ywc;
import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.settings.PhotoSearchLynxCardAsyncRenderAB;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import kotlin.jvm.internal.AFLambdaS482S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class CachalotAsyncRenderHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(CachalotContext cachalotContext, final String containerId) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        if (!PhotoSearchLynxCardAsyncRenderAB.INSTANCE.enable()) {
            return;
        }
        cachalotContext.LJIIJ = new C0Z77() { // from class: com.ss.android.ugc.aweme.search.vision.util.CachalotAsyncRenderHelper$initLynxAsyncRender$1
            @Override // X.C0Z77
            public final C0Z7B VS() {
                return null;
            }

            @Override // X.C0Z77
            public final void WG(DmtStatusView dmtStatusView) {
            }

            @Override // X.C0Z77
            public final int tQ() {
                return 0;
            }

            @Override // X.C0Z77
            public final int vL() {
                return 1;
            }

            @Override // X.C0Z77
            public final CachalotAsyncConfig<FeedStructModel> Xg() {
                return new CachalotAsyncConfig<>(new C2295561EmV(AFLambdaS482S0000000_21.get$arr$(13), new C894710Ywc() { // from class: X.0YrE
                    @Override // X.C894710Ywc, com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy
                    public final long timeout() {
                        return 60L;
                    }

                    @Override // X.C894710Ywc
                    public final int LJII() {
                        Integer numMaxPreloadCount = PhotoSearchLynxCardAsyncRenderAB.INSTANCE.maxPreloadCount();
                        if (numMaxPreloadCount != null) {
                            return numMaxPreloadCount.intValue();
                        }
                        return 2;
                    }
                }, new C2295541EmT(containerId), false, false, 50), false, null, false, 0.0f, 0.0f, false, false, false, false, 2045);
            }

            @Override // X.C0Z77
            public final int eu(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                return -1;
            }
        };
    }
}
