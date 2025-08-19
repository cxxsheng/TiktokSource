package com.ss.android.ugc.aweme.c2page.impl.trait.provider;

import X.AbstractC8318036r;
import X.AbstractC881603Pv;
import X.AbstractC881803Px;
import X.AbstractC882003Pz;
import X.C03Q2;
import X.C03Q4;
import X.C03QV;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.LogLogicFeatures;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.operators.OperatorConfig;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.search.abtest.experiment.C2SearchTraitSequenceExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class C2SearchMiddlePageTraitLogFeatures implements LogLogicFeatures {
    public static C2SearchMiddlePageTraitLogFeatures LIZIZ() {
        return new C2SearchMiddlePageTraitLogFeatures();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.LogLogicFeatures
    public final List<AbstractC8318036r> LIZ() {
        Integer numLIZ;
        Lazy lazy = C2SearchTraitSequenceExp.LIZIZ;
        Integer numLIZIZ = ((C03QV) lazy.getValue()).LIZIZ();
        if ((numLIZIZ != null && numLIZIZ.intValue() == 1) || ((numLIZ = ((C03QV) lazy.getValue()).LIZ()) != null && numLIZ.intValue() == 1)) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC8318036r[]{new AbstractC881603Pv() { // from class: X.03Qx
                public final String d = "video_play_finish";

                @Override // X.AbstractC881603Pv
                public final int LJIIL() {
                    return 1;
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return this.d;
                }
            }, new AbstractC881603Pv() { // from class: X.03Qw
                public final String d = "like";

                @Override // X.AbstractC881603Pv
                public final int LJIIL() {
                    return 2;
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return this.d;
                }
            }, new AbstractC881603Pv() { // from class: X.03Qp
                public final String d = "post_comment";

                @Override // X.AbstractC881603Pv
                public final int LJIIL() {
                    return 4;
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return this.d;
                }
            }, new AbstractC881603Pv() { // from class: X.03Qs
                public final String d = "share_video";

                @Override // X.AbstractC881603Pv
                public final int LJIIL() {
                    return 8;
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return this.d;
                }
            }, new AbstractC881603Pv() { // from class: X.03Qv
                public final String d = "follow";

                @Override // X.AbstractC881603Pv
                public final int LJIIL() {
                    return 16;
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return this.d;
                }
            }, new AbstractC881603Pv() { // from class: X.03Qo
                public final String d = "enter_personal_detail";

                @Override // X.AbstractC881603Pv
                public final int LJIIL() {
                    return 32;
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return this.d;
                }
            }, new AbstractC881603Pv() { // from class: X.03Qu
                public final String d = "favourite_video";

                @Override // X.AbstractC881603Pv
                public final int LJIIL() {
                    return 64;
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return this.d;
                }
            }, new AbstractC881603Pv() { // from class: X.03Qm
                public final String d = "dislike";

                @Override // X.AbstractC881603Pv
                public final int LJIIL() {
                    return 128;
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return this.d;
                }
            }, new AbstractC881603Pv() { // from class: X.03R8
                public final String d = "click_comment_button";

                @Override // X.AbstractC881603Pv
                public final int LJIIL() {
                    return 256;
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return this.d;
                }
            }, new AbstractC881603Pv() { // from class: X.03Ql
                public final String d = "click_more_button";

                @Override // X.AbstractC881603Pv
                public final int LJIIL() {
                    return 512;
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return this.d;
                }
            }, new AbstractC881603Pv() { // from class: X.03Qr
                public final String d = "enter_tag_detail";

                @Override // X.AbstractC881603Pv
                public final int LJIIL() {
                    return 1024;
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return this.d;
                }
            }, new AbstractC881603Pv() { // from class: X.03R2
                public final String d = "multi_photo_slide";

                @Override // X.AbstractC881603Pv
                public final int LJIIL() {
                    return 2048;
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return this.d;
                }
            }, new AbstractC881603Pv() { // from class: X.03Qg
                public final String d = "pinch_zoom";

                @Override // X.AbstractC881603Pv
                public final int LJIIL() {
                    return 4096;
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return this.d;
                }

                @Override // X.AbstractC881603Pv
                public final boolean LJIIJJI(JSONObject jSONObject) {
                    String strOptString;
                    if (jSONObject != null) {
                        strOptString = jSONObject.optString("previous_page");
                    } else {
                        strOptString = null;
                    }
                    return !Intrinsics.areEqual(strOptString, "graphic_minidetail");
                }
            }, new C03Q4(), new C03Q2(), new AbstractC881603Pv() { // from class: X.03Qn
                public final String d = "enter_graphic_detail";

                @Override // X.AbstractC881603Pv
                public final int LJIIL() {
                    return LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return this.d;
                }
            }, new AbstractC882003Pz<Long>() { // from class: X.03Q1
                @Override // X.InterfaceC886503Rs
                public final String LJII() {
                    return "prev_t";
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return "middle_page_client_stay_time";
                }

                @Override // X.AbstractC882003Pz
                public final Object LJIIJJI(long j, JSONObject jSONObject) {
                    long jOptLong;
                    if (jSONObject != null) {
                        jOptLong = jSONObject.optLong("duration");
                    } else {
                        jOptLong = 0;
                    }
                    return Long.valueOf(jOptLong);
                }
            }, new AbstractC882003Pz<Integer>() { // from class: X.03QW
                @Override // X.InterfaceC886503Rs
                public final String LJII() {
                    return "show_position";
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return "middle_page_content_show";
                }

                @Override // X.AbstractC882003Pz
                public final Object LJIIJJI(long j, JSONObject jSONObject) {
                    int iOptInt;
                    if (jSONObject != null) {
                        iOptInt = jSONObject.optInt("client_rank");
                    } else {
                        iOptInt = 0;
                    }
                    return Integer.valueOf(iOptInt);
                }
            }, new AbstractC882003Pz<Long>() { // from class: X.03Qb
                @Override // X.InterfaceC886503Rs
                public final String LJII() {
                    return "ts_clk";
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return "middle_page_content_click";
                }

                @Override // X.AbstractC882003Pz
                public final Object LJIIJJI(long j, JSONObject jSONObject) {
                    return Long.valueOf(j);
                }
            }, new AbstractC881803Px<String>() { // from class: X.03QU
                @Override // X.InterfaceC886503Rs
                public final String LJII() {
                    return "biz";
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return "middle_page_content_show";
                }

                @Override // X.AbstractC881803Px
                public final /* bridge */ /* synthetic */ Object LJIIJJI(long j, JSONObject jSONObject) {
                    return "search_middle_page";
                }
            }, new AbstractC882003Pz<Integer>() { // from class: X.03QY
                @Override // X.InterfaceC886503Rs
                public final String LJII() {
                    return "clk_position";
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return "middle_page_content_click";
                }

                @Override // X.AbstractC882003Pz
                public final Object LJIIJJI(long j, JSONObject jSONObject) {
                    int iOptInt;
                    if (jSONObject != null) {
                        iOptInt = jSONObject.optInt("client_rank");
                    } else {
                        iOptInt = 0;
                    }
                    return Integer.valueOf(iOptInt);
                }
            }, new AbstractC882003Pz<Long>() { // from class: X.03QP
                @Override // X.InterfaceC886503Rs
                public final String LJII() {
                    return "ts_dis";
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return "dislike";
                }

                @Override // X.AbstractC882003Pz
                public final Object LJIIJJI(long j, JSONObject jSONObject) {
                    return Long.valueOf(j);
                }
            }, new AbstractC882003Pz<Integer>() { // from class: X.03QX
                @Override // X.InterfaceC886503Rs
                public final String LJII() {
                    return "dis_position";
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return "dislike";
                }

                @Override // X.AbstractC882003Pz
                public final Object LJIIJJI(long j, JSONObject jSONObject) {
                    if (jSONObject != null) {
                        return Integer.valueOf(jSONObject.optInt("client_rank", 0));
                    }
                    return null;
                }
            }, new AbstractC882003Pz<String>() { // from class: X.03Qe
                @Override // X.InterfaceC886503Rs
                public final String LJII() {
                    return "dislike_reason";
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return "dislike";
                }

                @Override // X.AbstractC882003Pz
                public final Object LJIIJJI(long j, JSONObject jSONObject) {
                    String strOptString;
                    if (jSONObject == null || (strOptString = jSONObject.optString("dislike_type")) == null) {
                        return "";
                    }
                    return strOptString;
                }
            }, new AbstractC8318036r() { // from class: X.03P8
                public final C879303Oy b = new C879303Oy();
                public final String c = "p_t_a";

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return "play_time";
                }

                @Override // X.InterfaceC886503Rs
                public final InterfaceC885603Rj LJI() {
                    return this.b;
                }

                @Override // X.InterfaceC886503Rs
                public final String LJII() {
                    return this.c;
                }

                @Override // X.AbstractC886003Rn, X.InterfaceC886503Rs
                public final List<OperatorConfig> LJIIIIZZ() {
                    return CollectionsKt__CollectionsJVMKt.listOf(new OperatorConfig("plus", null));
                }

                @Override // X.AbstractC8318036r
                public final void LJIIJ(long j, JSONObject jSONObject) {
                    String strOptString;
                    String strOptString2;
                    if (jSONObject == null || (strOptString = jSONObject.optString("enter_from")) == null || !TextUtils.equals(strOptString, "search_middle_page") || (strOptString2 = jSONObject.optString("group_id")) == null) {
                        return;
                    }
                    C879303Oy c879303Oy = this.b;
                    c879303Oy.LIZIZ = strOptString;
                    c879303Oy.LIZJ = strOptString2;
                    if (jSONObject.optInt("is_outer", -1) != 1) {
                        return;
                    }
                    final long jOptLong = jSONObject.optLong("duration");
                    SequenceWorkThread.LIZ(new Runnable() { // from class: X.03P9
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.a.LIZ(Long.valueOf(jOptLong));
                        }
                    });
                }
            }, new AbstractC881803Px<Long>() { // from class: X.03QQ
                @Override // X.InterfaceC886503Rs
                public final String LJII() {
                    return "v_t";
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return "middle_page_content_show";
                }

                @Override // X.AbstractC881803Px
                public final Object LJIIJJI(long j, JSONObject jSONObject) {
                    long jOptLong;
                    int iOptInt;
                    if (jSONObject != null) {
                        jOptLong = jSONObject.optLong("duration");
                        iOptInt = jSONObject.optInt("pic_cnt");
                    } else {
                        jOptLong = 0;
                        iOptInt = 0;
                    }
                    if (jOptLong > 0) {
                        return Long.valueOf(jOptLong);
                    }
                    return Long.valueOf(iOptInt * 1000);
                }
            }, new AbstractC881803Px<Integer>() { // from class: X.03QR
                @Override // X.InterfaceC886503Rs
                public final String LJII() {
                    return "type";
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return "middle_page_content_show";
                }

                @Override // X.AbstractC881803Px
                public final Object LJIIJJI(long j, JSONObject jSONObject) {
                    int iOptInt;
                    if (jSONObject != null) {
                        iOptInt = jSONObject.optInt("aweme_type");
                    } else {
                        iOptInt = 0;
                    }
                    return Integer.valueOf(iOptInt);
                }
            }, new AbstractC881803Px<String>() { // from class: X.03QS
                @Override // X.InterfaceC886503Rs
                public final String LJII() {
                    return "aid";
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return "middle_page_content_show";
                }

                @Override // X.AbstractC881803Px
                public final Object LJIIJJI(long j, JSONObject jSONObject) {
                    String strOptString;
                    if (jSONObject == null || (strOptString = jSONObject.optString("author_id")) == null) {
                        return "";
                    }
                    return strOptString;
                }
            }, new AbstractC881803Px<String>() { // from class: X.03QT
                @Override // X.InterfaceC886503Rs
                public final String LJII() {
                    return "mid";
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return "middle_page_content_show";
                }

                @Override // X.AbstractC881803Px
                public final Object LJIIJJI(long j, JSONObject jSONObject) {
                    String strOptString;
                    if (jSONObject == null || (strOptString = jSONObject.optString("music_id")) == null) {
                        return "";
                    }
                    return strOptString;
                }
            }, new AbstractC882003Pz<Long>() { // from class: X.03QZ
                @Override // X.InterfaceC886503Rs
                public final String LJII() {
                    return "ts_show";
                }

                @Override // X.AbstractC8318036r
                public final String LJIIIZ() {
                    return "middle_page_content_show";
                }

                @Override // X.AbstractC882003Pz
                public final Object LJIIJJI(long j, JSONObject jSONObject) {
                    return Long.valueOf(j);
                }
            }});
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
