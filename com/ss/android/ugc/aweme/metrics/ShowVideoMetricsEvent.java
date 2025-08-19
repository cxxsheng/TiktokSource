package com.ss.android.ugc.aweme.metrics;

import X.AbstractC20793016Ib;
import X.C16EO;
import X.C1972707hK;
import X.C1992407kV;
import X.C8398039t;
import X.InterfaceC1992507kW;
import Y.AObjectS318S0100000_27;
import android.text.TextUtils;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;

/* loaded from: classes38.dex */
public final class ShowVideoMetricsEvent extends AbstractC20793016Ib {
    public final String LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public String LJJ;
    public String LJJI;
    public String LJJIFFI;
    public Long LJJII;
    public String LJJIII;
    public String LJJIIJ;
    public String LJJIIJZLJL;
    public String LJJIIZ;
    public String LJJIIZI;
    public String LJJIJ;
    public String LJJIJIIJI;
    public String LJJIJIIJIL;
    public String LJJIJIL;
    public Aweme LJJIJL;
    public String LJJIJLIJ;
    public String LJJIL;
    public String LJJIZ;
    public String LJJJ;
    public int LJJJI;
    public String LJJJIL;
    public String LJJJJ;
    public String LJJJJI;
    public String LJJJJIZL;
    public int LJJJJJ;
    public String LJJJJJL;
    public String LJJJJL;
    public String LJJJJLI;
    public boolean LJJJJLL;
    public String LJJJJZ;
    public String LJJJJZI;

    public ShowVideoMetricsEvent() {
        super("client_show");
        this.LJIJJ = "0";
        this.LJJJJJ = -1;
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() throws JSONException {
        LJII();
        if (!TextUtils.isEmpty(this.LJIJJLI)) {
            LIZLLL("content_type", this.LJIJJLI);
        }
        if (!TextUtils.isEmpty(this.LJJIIZI)) {
            LJ("rank_index", this.LJJIIZI, InterfaceC1992507kW.LIZ);
        }
        if (!TextUtils.isEmpty(this.LJJIJ)) {
            LJ("circle_name", this.LJJIJ, InterfaceC1992507kW.LIZ);
        }
        if (!TextUtils.isEmpty(this.LJJIJIIJI)) {
            LJ("fresh_tag", this.LJJIJIIJI, InterfaceC1992507kW.LIZ);
        }
        if (!TextUtils.isEmpty(this.LJJJIL)) {
            LJ(Scene.SCENE_SERVICE, this.LJJJIL, InterfaceC1992507kW.LIZ);
        }
        if (!TextUtils.isEmpty(this.LJJIJIIJIL)) {
            LJ("banner_id", this.LJJIJIIJIL, InterfaceC1992507kW.LIZ);
        }
        if (!TextUtils.isEmpty(this.LJJIJIL)) {
            LJ("previous_page", this.LJJIJIL, InterfaceC1992507kW.LIZ);
        }
        String str = this.LIZJ;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("enter_from", str, c8398039t);
        String str2 = this.LJIL;
        C1992407kV c1992407kV = InterfaceC1992507kW.LIZIZ;
        LJ("group_id", str2, c1992407kV);
        LJ("author_id", this.LJJ, c1992407kV);
        if (!TextUtils.isEmpty(this.LJJJ)) {
            LJ("topic_name", this.LJJJ, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJIZ)) {
            LJ("tab_name", this.LJJIZ, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJJJJL)) {
            LIZLLL("merchant_user_id", this.LJJJJJL);
        } else {
            LIZLLL("merchant_user_id", "");
        }
        if (!TextUtils.isEmpty(this.LJJJJL)) {
            LIZLLL("to_user_id", this.LJJJJL);
        } else {
            LIZLLL("to_user_id", "");
        }
        if (!TextUtils.isEmpty(this.LJJI)) {
            LIZLLL("repost_from_group_id", this.LJJI);
        }
        if (!TextUtils.isEmpty(this.LJJIFFI)) {
            LIZLLL("repost_from_user_id", this.LJJIFFI);
        }
        if (TextUtils.equals(this.LIZJ, "sticker_profile_detail")) {
            LJ("tab_name", "effect", c8398039t);
        }
        LJ("request_id", this.LJJIIJZLJL, c1992407kV);
        LJ(MiPushMessage.KEY_CONTENT, this.LJJIII, c8398039t);
        if ("prop_page".equals(this.LIZJ)) {
            LJ("prop_id", null, c1992407kV);
            LJ("log_pb", C1972707hK.LIZ.LIZIZ(this.LJJIIJZLJL), c1992407kV);
        } else {
            LJ("music_id", String.valueOf(this.LJJII), c1992407kV);
            if ("homepage_fresh".equals(this.LIZJ) || "categorized_city_poi".equalsIgnoreCase(this.LIZJ)) {
                LIZJ(this.LJJIIJZLJL);
            }
            AwemePaasTargetUtilsKt.call(new AObjectS318S0100000_27(this, 12));
        }
        LJ("display", this.LJJIIJ, c8398039t);
        LJ("distance_km", this.LJJIIZ, c8398039t);
        LIZLLL("is_local", this.LJJJJI);
        LIZLLL("city_code", this.LJJJJ);
        if (!TextUtils.isEmpty(this.LJJIL)) {
            LJ("page_type", this.LJJIL, c8398039t);
        }
        LJ("rank_index", this.LJJIJLIJ, c1992407kV);
        LIZLLL("is_fresh_favorite", String.valueOf(this.LJJJI));
        Aweme aweme = this.LJJIJL;
        if (aweme != null) {
            LIZLLL("aweme_type", String.valueOf(aweme.getAwemeType()));
        }
        LIZLLL("background_mode_on", this.LJIJJ);
        if (!TextUtils.isEmpty(this.LJJJJIZL) && TextUtils.equals(this.LIZJ, "homepage_fresh")) {
            LIZLLL("is_insert", this.LJJJJIZL);
        }
        int i = this.LJJJJJ;
        if (i > 0) {
            LIZLLL("fresh_relation_tag", String.valueOf(i));
        }
        if (this.LJJIJL != null && (TextUtils.equals(this.LIZJ, "homepage_fresh") || TextUtils.equals(this.LIZJ, "homepage_hot"))) {
            LIZLLL("insert_task_id", this.LJJIJL.libfinsertTaskId);
            LIZLLL("boost_task_id", this.LJJIJL.boostHistoryId);
        }
        appendExtraParams(CoCreatorUtils.LIZ(this.LJJIJL));
        if (this.LJJJJLL) {
            LIZLLL("coverlabel_title", this.LJJJJLI);
        }
        LIZLLL("displayed_title", this.LJJJJZ);
        LIZLLL(MiPushMessage.KEY_TITLE, this.LJJJJZI);
    }

    public ShowVideoMetricsEvent(int i) {
        super("client_show_homepage");
        this.LJIJJ = "0";
        this.LJJJJJ = -1;
    }

    public final void LJIJJLI(int i, Aweme aweme) {
        String str;
        long id;
        LJIIL(aweme);
        this.LJJIJL = aweme;
        if (aweme != null) {
            this.LJIJJLI = aweme.getLiveType();
            this.LJIL = aweme.getAid();
            this.LJJ = AbstractC20793016Ib.LJIILL(aweme);
            this.LJJIIJZLJL = AbstractC20793016Ib.LJIIZILJ(i, aweme);
            int awemeType = aweme.getAwemeType();
            if (awemeType != 2) {
                if (awemeType != 68) {
                    if (awemeType != 101) {
                        if (awemeType != 3001) {
                            if (awemeType != 3002) {
                                str = UGCMonitor.TYPE_VIDEO;
                            } else {
                                str = "operation_card";
                            }
                        } else {
                            str = "leaderboard";
                        }
                    } else {
                        str = "live";
                    }
                } else {
                    str = "multi_photo";
                }
            } else {
                str = UGCMonitor.TYPE_PHOTO;
            }
            this.LJJIII = str;
            if (aweme.getMusic() == null) {
                id = 0;
            } else {
                id = aweme.getMusic().getId();
            }
            this.LJJII = Long.valueOf(id);
            aweme.getAid();
            this.LJJIIZ = C16EO.LJJ(aweme.getDistance());
            if (aweme.isForwardAweme()) {
                this.LJJI = aweme.getRepostFromGroupId();
                this.LJJIFFI = aweme.getRepostFromUserId();
            }
            if (aweme.isPoiOperate()) {
                this.LJJIJIIJIL = aweme.getPoiOpCardStruct().getCardId();
                this.LJJIIZI = String.valueOf(aweme.getPoiOpCardStruct().getLocationIndex() + 1);
            }
            if (aweme.getHotListStruct() != null && aweme.getHotListStruct().getType() == 9) {
                this.LJJJ = aweme.getHotListStruct().getTitile();
            }
            if (TextUtils.equals(this.LIZJ, "homepage_fresh") || TextUtils.equals(this.LIZJ, "homepage_hot")) {
                if (aweme.getNearbyCircleTip() != null) {
                    this.LJJIJ = aweme.getNearbyCircleTip().circleTitle;
                } else if (aweme.getRelationLabel() != null && !TextUtils.isEmpty(aweme.getRelationLabel().getTabText()) && aweme.getRelationLabel().getType() == 26) {
                    this.LJJIJ = aweme.getRelationLabel().getTabText();
                }
            }
            RelationDynamicLabel relationLabel = aweme.getRelationLabel();
            if (relationLabel != null) {
                if (relationLabel.getType() == 30) {
                    this.LJJIJIIJI = "tongxiang";
                } else {
                    if (relationLabel.getType() != 31) {
                        return;
                    }
                    this.LJJIJIIJI = "university";
                }
            }
        }
    }
}
