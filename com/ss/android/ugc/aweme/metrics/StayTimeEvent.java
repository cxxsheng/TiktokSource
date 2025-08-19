package com.ss.android.ugc.aweme.metrics;

import X.C142S;
import X.C16EO;
import X.C1972707hK;
import X.C8398039t;
import X.InterfaceC1992507kW;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes33.dex */
public class StayTimeEvent extends CommonMetricsEvent<StayTimeEvent> {
    public String LJJJJZ;
    public String LJJJJZI;
    public Aweme LJJJLIIL;
    public String LJJJLL;
    public String LJJJLZIJ;
    public String LJJJZ;
    public String LJJL;
    public String LJJLI;
    public String LJJLIIIIJ;
    public String LJJLIIIJ;
    public String LJJLIIIJILLIZJL;
    public String LJJLIIIJJI;
    public String LJJLIIIJJIZ;
    public String LJJLIIIJL;
    public Map<String, String> LJJLIIIJLJLI;
    public int LJJLIIIJLLLLLLLZ;
    public String LJJLIIJ;

    public StayTimeEvent() {
        super("stay_time");
        this.LJII = true;
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() throws JSONException {
        LJII();
        String str = this.LJJJJZ;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("duration", str, c8398039t);
        LJ("enter_from", this.LIZJ, c8398039t);
        LJ("author_id", C16EO.LIZJ(this.LJJJLIIL), c8398039t);
        LJ("city_info", C16EO.LJI(), c8398039t);
        LJ("page_uid", this.LJJL, c8398039t);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJJLIIIJLLLLLLLZ);
        sb.append("");
        LIZLLL("rank_num", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(this.LJJLIIJ)) {
            LIZLLL("enter_way", this.LJJLIIJ);
        }
        if (!TextUtils.isEmpty(this.LJJJLZIJ)) {
            LJ("previous_page", this.LJJJLZIJ, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJJZ)) {
            LJ("room_id", this.LJJJZ, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJJJZI)) {
            LJ("page_type", this.LJJJJZI, c8398039t);
        }
        if (TextUtils.equals(this.LJJJLZIJ, "homepage_hot") || TextUtils.equals(this.LJJJLZIJ, "homepage_follow")) {
            int i = !TextUtils.equals(this.LJJJLZIJ, "homepage_hot") ? 1 : 0;
            LJ("feeds_group_id", this.LJJJLL, c8398039t);
            LJI("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIIZI(i, this.LJJJLL)));
        }
        if (C16EO.LJJIZ(this.LIZJ)) {
            LIZLLL("notice_type", C142S.LIZ);
            LIZLLL("show_cnt", String.valueOf(C142S.LIZJ));
            LIZLLL("yellow_dot_logid", C142S.LJ);
        }
        TextUtils.equals("challenge", this.LIZJ);
        if (!TextUtils.isEmpty(this.LJJLI)) {
            LIZLLL("tab_name", this.LJJLI);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIIJ)) {
            LIZLLL("tab_type", this.LJJLIIIIJ);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJ)) {
            LIZLLL("activity_id", this.LJJLIIIJ);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJILLIZJL)) {
            LIZLLL("previous_enter_from", this.LJJLIIIJILLIZJL);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJJI)) {
            LIZLLL("previous_enter_method", this.LJJLIIIJJI);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJJIZ)) {
            LIZLLL("from_group_id", this.LJJLIIIJJIZ);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJL)) {
            LIZLLL("relation_tag", this.LJJLIIIJL);
        }
        Map<String, String> map = this.LJJLIIIJLJLI;
        if (map != null && !map.isEmpty()) {
            for (String str2 : map.keySet()) {
                LIZLLL(str2, map.get(str2));
            }
        }
    }

    public final void LJJJJIZL(Aweme aweme) {
        LJIJJLI(aweme);
        this.LJJJLIIL = aweme;
        this.LJJIIJZLJL = C16EO.LIZIZ(aweme);
    }
}
