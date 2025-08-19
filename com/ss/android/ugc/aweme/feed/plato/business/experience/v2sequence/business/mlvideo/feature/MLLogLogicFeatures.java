package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.mlvideo.feature;

import X.AbstractC8318036r;
import X.C036V;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.LogLogicFeatures;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class MLLogLogicFeatures implements LogLogicFeatures {
    public static MLLogLogicFeatures LIZIZ() {
        return new MLLogLogicFeatures();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.LogLogicFeatures
    public final List<AbstractC8318036r> LIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C036V[]{new C036V() { // from class: X.036X
            public final String d = "mv_play_ts";
            public final C03QH e;

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return "video_play";
            }

            @Override // X.InterfaceC886503Rs
            public final InterfaceC885603Rj LJI() {
                return this.e;
            }

            @Override // X.C036V, X.InterfaceC886503Rs
            public final String LJII() {
                return this.d;
            }

            @Override // X.C036V
            public final C03QH LJIIJJI() {
                return this.e;
            }

            {
                C03QH c03qh = new C03QH(".");
                this.e = c03qh;
                C036Z mlFeatureProvider = C036Z.c;
                Intrinsics.checkNotNullParameter(mlFeatureProvider, "mlFeatureProvider");
                mlFeatureProvider.getClass();
                mlFeatureProvider.b = c03qh;
                ((ArrayList) this.b).add(mlFeatureProvider);
                C036W c036w = new C036W() { // from class: X.036Y
                    @Override // X.InterfaceC886503Rs
                    public final String LJII() {
                        return "v_t";
                    }

                    @Override // X.C036W
                    public void onEvent(JSONObject params, long j) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        String strOptString = params.optString("item_duration");
                        if (strOptString == null) {
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strOptString);
                        sb.append("000");
                        this.a.LIZ(StringBuilderCache.release(sb));
                    }
                };
                c036w.b = c03qh;
                ((ArrayList) this.b).add(c036w);
            }
        }, new C036V() { // from class: X.036a
            public final C03QH d = new C03QH(".");

            @Override // X.C036V, X.InterfaceC886503Rs
            public final String LJII() {
                return "ml_finish_ts";
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return "video_play_finish";
            }

            @Override // X.InterfaceC886503Rs
            public final InterfaceC885603Rj LJI() {
                return this.d;
            }

            @Override // X.C036V
            public final C03QH LJIIJJI() {
                return this.d;
            }
        }});
    }
}
