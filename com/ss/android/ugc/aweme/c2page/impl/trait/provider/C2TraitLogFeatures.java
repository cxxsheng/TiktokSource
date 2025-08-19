package com.ss.android.ugc.aweme.c2page.impl.trait.provider;

import X.AbstractC8318036r;
import X.C03Q6;
import X.C03Q8;
import X.C03Q9;
import X.C03QA;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2TraitExp;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.LogLogicFeatures;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.operators.OperatorConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class C2TraitLogFeatures implements LogLogicFeatures {
    public static C2TraitLogFeatures LIZIZ() {
        return new C2TraitLogFeatures();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.LogLogicFeatures
    public final List<AbstractC8318036r> LIZ() {
        if (!C2TraitExp.LIZ()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC8318036r[]{new C03QA(), new C03Q6() { // from class: X.03R4
            public final String d = "video_play_finish";

            @Override // X.C03Q6
            public final int LJIIL() {
                return 1;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.d;
            }
        }, new C03Q6() { // from class: X.03R5
            public final String d = "like";

            @Override // X.C03Q6
            public final int LJIIL() {
                return 2;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.d;
            }
        }, new C03Q6() { // from class: X.03R7
            public final String d = "post_comment";

            @Override // X.C03Q6
            public final int LJIIL() {
                return 4;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.d;
            }
        }, new C03Q6() { // from class: X.03R3
            public final String d = "follow";

            @Override // X.C03Q6
            public final int LJIIL() {
                return 16;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.d;
            }
        }, new C03Q6() { // from class: X.03Qy
            public final String d = "enter_personal_detail";

            @Override // X.C03Q6
            public final int LJIIL() {
                return 32;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.d;
            }
        }, new C03Q6() { // from class: X.03Qq
            public final String d = "click_comment_button";

            @Override // X.C03Q6
            public final int LJIIL() {
                return 256;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.d;
            }
        }, new C03Q6() { // from class: X.03Qt
            public final String d = "click_more_button";

            @Override // X.C03Q6
            public final int LJIIL() {
                return 512;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.d;
            }
        }, new C03Q6() { // from class: X.03Qk
            public final String d = "enter_search";

            @Override // X.C03Q6
            public final boolean LJIIJJI(JSONObject jSONObject) {
                return false;
            }

            @Override // X.C03Q6
            public final int LJIIL() {
                return 1024;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.d;
            }
        }, new C03Q6() { // from class: X.03R6
            public final String d = "multi_photo_slide";

            @Override // X.C03Q6
            public final int LJIIL() {
                return 2048;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.d;
            }
        }, new C03Q6() { // from class: X.03Qh
            public final String d = "pinch_zoom";

            @Override // X.C03Q6
            public final int LJIIL() {
                return 4096;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.d;
            }

            @Override // X.C03Q6
            public final boolean LJIIJJI(JSONObject jSONObject) {
                String strOptString;
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("previous_page");
                } else {
                    strOptString = null;
                }
                return !Intrinsics.areEqual(strOptString, "graphic_minidetail");
            }
        }, new C03Q6() { // from class: X.03Qj
            public final String d = "dislike";

            @Override // X.C03Q6
            public final boolean LJIIJJI(JSONObject jSONObject) {
                return false;
            }

            @Override // X.C03Q6
            public final int LJIIL() {
                return 128;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.d;
            }
        }, new C03Q8<String>() { // from class: X.03Qf
            public final String c = "dislike";
            public final String d = "dislike_reason";

            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return this.d;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.c;
            }

            @Override // X.C03Q8
            public final Object LJIIJJI(long j, JSONObject jSONObject) {
                if (jSONObject != null) {
                    return jSONObject.optString("dislike_type");
                }
                return null;
            }
        }, new C03Q8<Long>() { // from class: X.03QO
            public final String c = "dislike";
            public final String d = "ts_dis";

            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return this.d;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.c;
            }

            @Override // X.C03Q8
            public final Object LJIIJJI(long j, JSONObject jSONObject) {
                return Long.valueOf(j);
            }
        }, new C03Q8<Integer>() { // from class: X.03Qc
            public final String c = "feed_client_click";
            public final String d = "clk_position";

            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return this.d;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.c;
            }

            @Override // X.C03Q8
            public final Object LJIIJJI(long j, JSONObject jSONObject) {
                if (jSONObject != null) {
                    return Integer.valueOf(jSONObject.optInt("client_rank") - 1);
                }
                return null;
            }
        }, new C03Q8<Long>() { // from class: X.03Qd
            public final String c = "feed_client_click";
            public final String d = "ts_clk";

            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return this.d;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.c;
            }

            @Override // X.C03Q8
            public final Object LJIIJJI(long j, JSONObject jSONObject) {
                return Long.valueOf(j);
            }
        }, new AbstractC8318036r() { // from class: X.03Q7
            public final String b = "play_time";
            public final C03P5 c = new C03P5();
            public final String d = "p_t_a";

            @Override // X.InterfaceC886503Rs
            public final InterfaceC885603Rj LJI() {
                return this.c;
            }

            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return this.d;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.b;
            }

            @Override // X.AbstractC886003Rn, X.InterfaceC886503Rs
            public final List<OperatorConfig> LJIIIIZZ() {
                return CollectionsKt__CollectionsJVMKt.listOf(new OperatorConfig("plus", null));
            }

            @Override // X.AbstractC8318036r
            public final void LJIIJ(long j, JSONObject jSONObject) {
                String strOptString;
                String strLIZ = C03QE.LIZ(jSONObject);
                if (strLIZ != null && C03QE.LIZIZ(strLIZ) && jSONObject != null && (strOptString = jSONObject.optString("group_id")) != null) {
                    C03P5 c03p5 = this.c;
                    c03p5.LIZIZ = strLIZ;
                    c03p5.LIZJ = strOptString;
                    if (jSONObject.optInt("item_rank") != 1) {
                        return;
                    }
                    final long jOptLong = jSONObject.optLong("duration");
                    SequenceWorkThread.LIZ(new Runnable() { // from class: X.03QF
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.a.LIZ(Long.valueOf(jOptLong));
                        }
                    });
                }
            }
        }, new C03Q6() { // from class: X.03R1
            public final String d = "favourite_video";

            @Override // X.C03Q6
            public final int LJIIL() {
                return 64;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.d;
            }
        }, new C03Q6() { // from class: X.03Qz
            public final String d = "share_video";

            @Override // X.C03Q6
            public final int LJIIL() {
                return 8;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.d;
            }
        }, new C03Q6() { // from class: X.03R0
            public final String d = "enter_tag_detail";

            @Override // X.C03Q6
            public final int LJIIL() {
                return 1024;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.d;
            }
        }, new C03Q8<Integer>() { // from class: X.03Qa
            public final String c = "dislike";
            public final String d = "dis_position";

            @Override // X.InterfaceC886503Rs
            public final String LJII() {
                return this.d;
            }

            @Override // X.AbstractC8318036r
            public final String LJIIIZ() {
                return this.c;
            }

            @Override // X.C03Q8
            public final Object LJIIJJI(long j, JSONObject jSONObject) {
                int i;
                if (jSONObject != null) {
                    int iOptInt = jSONObject.optInt("client_rank", -1);
                    if (iOptInt > 0) {
                        i = iOptInt - 1;
                    } else {
                        i = 0;
                    }
                    return Integer.valueOf(i);
                }
                return null;
            }
        }, new C03Q9()});
    }
}
