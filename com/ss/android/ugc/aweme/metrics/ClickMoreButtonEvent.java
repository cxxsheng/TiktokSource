package com.ss.android.ugc.aweme.metrics;

import X.C032P;
import X.C1066960dlL;
import X.C1091320eOd;
import X.C1093580eSH;
import X.C16EO;
import X.C2025607pr;
import X.C2025707ps;
import X.C20793116Ic;
import X.C21629519e6;
import X.C407230FrC;
import X.C8398039t;
import X.InterfaceC1992507kW;
import Y.AObjectS743S0100000_24;
import Y.AObjectS753S0100000_44;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import org.json.JSONException;

/* loaded from: classes40.dex */
public class ClickMoreButtonEvent extends CommonMetricsEvent<ClickMoreButtonEvent> {
    public String LJJJJZ;
    public String LJJJJZI;
    public Aweme LJJJLIIL;
    public String LJJJLL;
    public String LJJJLZIJ;
    public String LJJJZ;
    public String LJJL;
    public int LJJLI;
    public Boolean LJJLIIIIJ;
    public String LJJLIIIJ;
    public String LJJLIIIJILLIZJL;
    public String LJJLIIIJJI;
    public String LJJLIIIJJIZ;
    public String LJJLIIIJL;
    public String LJJLIIIJLJLI;
    public String LJJLIIIJLLLLLLLZ;
    public String LJJLIIJ;
    public String LJJLIL;
    public int LJJLJ;
    public int LJJLJLI;
    public int LJJLL;
    public String LJJZ;
    public int LJJZZI;
    public String LJJZZIII;
    public String LJL;
    public String LJLI;
    public String LJLIIIL;
    public String LJLIIL;
    public int LJLIL;

    public ClickMoreButtonEvent() {
        super("click_more_button");
        this.LJLIL = 999;
        this.LJFF = new C20793116Ic();
        this.LJII = true;
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() throws JSONException {
        LJII();
        LJ("author_id", this.LJJJJZ, InterfaceC1992507kW.LIZIZ);
        if (!TextUtils.equals(this.LIZJ, "unread_folder")) {
            TextUtils.equals(this.LIZJ, "homepage_follow");
        } else {
            LIZLLL("content_cnt", String.valueOf(0));
            LIZLLL("current_index", String.valueOf(0));
            LIZLLL("from_index", String.valueOf(0));
            LIZLLL("is_unread_folder", "0");
            LJ("enter_play_method", "manul_play", InterfaceC1992507kW.LIZ);
        }
        if (this.LJJJLIIL != null) {
            appendExtraParams(C1093580eSH.LIZIZ.LJFF().LJ(this.LJJJLIIL, this.LJJJJZI));
            if (this.LJJJLIIL.getMobParams() != null) {
                String str = this.LJJJLIIL.getMobParams().get("alienation_status");
                if (str == null) {
                    str = "0";
                }
                LIZLLL("alienation_status", str);
            }
        }
        if (C16EO.LJJJJIZL(this.LIZJ)) {
            LIZJ(C16EO.LJJIJ(this.LJJJLIIL));
        }
        if (!TextUtils.isEmpty(this.LJJJLZIJ)) {
            LJ(this.LJJJLZIJ, this.LJJJZ, InterfaceC1992507kW.LIZ);
        }
        if (!TextUtils.isEmpty(this.LJJJLL)) {
            LJ("playlist_type", this.LJJJLL, InterfaceC1992507kW.LIZ);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJ)) {
            LJ("log_pb", this.LJJLIIIJ, InterfaceC1992507kW.LIZ);
        }
        if (!TextUtils.isEmpty(this.LJJL)) {
            LJ("prop_id", this.LJJL, InterfaceC1992507kW.LIZ);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJJIZ)) {
            LIZLLL("enter_method", this.LJJLIIIJJIZ);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJL)) {
            LIZLLL("from_group_id", this.LJJLIIIJL);
        }
        if (this.LJJLI != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJJLI);
            sb.append("");
            LJ("scene_id", StringBuilderCache.release(sb), InterfaceC1992507kW.LIZ);
        }
        Boolean bool = this.LJJLIIIIJ;
        if (bool != null) {
            if (bool.booleanValue()) {
                LIZLLL("is_half_screen", String.valueOf(1));
            } else {
                LIZLLL("is_half_screen", String.valueOf(0));
            }
        }
        if (!TextUtils.isEmpty(this.LJJLIIJ)) {
            LIZLLL("share_type", this.LJJLIIJ);
        }
        if (!TextUtils.isEmpty(this.LJJLIL)) {
            LIZLLL("aigc_type", this.LJJLIL);
        }
        Aweme aweme = this.LJJJLIIL;
        if (aweme != null) {
            LIZLLL("aweme_type", Integer.toString(aweme.getAwemeType()));
        }
        LIZLLL("is_horizontal_screen", "0");
        if (!TextUtils.isEmpty(this.LJJLIIIJLJLI)) {
            LIZLLL("interact_video_progress", this.LJJLIIIJLJLI);
        }
        LIZLLL("g_duration", C16EO.LJ(this.LJJIIZ));
        Aweme aweme2 = this.LJJIIZ;
        if (aweme2 != null && !TextUtils.isEmpty(aweme2.getSeriesId())) {
            LIZLLL("playlet_id", this.LJJIIZ.getSeriesId());
        }
        String str2 = this.LJJLIIIJILLIZJL;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("previous_page", str2, c8398039t);
        if (!TextUtils.isEmpty(this.LJJLIIIJJI)) {
            LJ("impr_type", this.LJJLIIIJJI, c8398039t);
        }
        LIZLLL("request_id", C16EO.LJJIJ(this.LJJJLIIL));
        if (C1066960dlL.LIZ) {
            LIZLLL("is_fullscreen", ProfileManager.VERSION);
        }
        if (!TextUtils.isEmpty(this.LJJII)) {
            LIZLLL("folder_id", this.LJJII);
        }
        if (!TextUtils.isEmpty(this.LJJIII)) {
            LIZLLL("fast_type", this.LJJIII);
        }
        Aweme aweme3 = this.LJJJLIIL;
        if (aweme3 != null && aweme3.isMeteor()) {
            LIZLLL("is_meteormode", ProfileManager.VERSION);
        } else {
            LIZLLL("is_meteormode", "0");
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJLLLLLLLZ)) {
            LIZLLL("task", this.LJJLIIIJLLLLLLLZ);
        }
        if (C21629519e6.LJJJIL(this.LJJIIZ)) {
            LIZLLL("pic_cnt", String.valueOf(this.LJJLJ));
            LIZLLL("text_length", String.valueOf(this.LJJLJLI));
            LIZLLL("dynamic_cnt", String.valueOf(this.LJJLL));
            LIZLLL("is_dynamic_content", this.LJJZ);
            LIZLLL("media_type", String.valueOf(this.LJJZZI));
        }
        if (!TextUtils.isEmpty(this.LJJZZIII)) {
            LIZLLL("previous_enter_from", this.LJJZZIII);
        }
        if (!TextUtils.isEmpty(this.LJL)) {
            LIZLLL("previous_enter_method", this.LJL);
        }
        if (!TextUtils.isEmpty(null)) {
            LIZLLL("is_mask", null);
        }
        if (!TextUtils.isEmpty(this.LJLI)) {
            LIZLLL("friends_ecom_tag", this.LJLI);
            if (!TextUtils.isEmpty(this.LJLIIL)) {
                LIZLLL("shop_id", this.LJLIIL);
            }
            if (!TextUtils.isEmpty(this.LJLIIIL)) {
                LIZLLL("tag_video_type", this.LJLIIIL);
            }
        }
        if (this.LJLIL != 999) {
            LIZLLL("is_share_chapter", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LJLIL);
            sb2.append("");
            LIZLLL("chapter_index", StringBuilderCache.release(sb2));
        } else {
            LIZLLL("is_share_chapter", "0");
            LIZLLL("chapter_index", "999");
        }
        LIZ(new C032P(this.LJJIIZ));
        Aweme aweme4 = this.LJJIIZ;
        if (aweme4 != null) {
            LIZLLL("clue_is_biz_account", AwemeUtilKt.LIZ(aweme4));
        }
        LJIIIIZZ();
        SchoolService schoolService = SchoolService.INSTANCE;
        Aweme aweme5 = this.LJJJLIIL;
        C2025607pr c2025607pr = new C2025607pr();
        c2025607pr.LIZ = this.LIZJ;
        schoolService.LJ(aweme5, new C2025707ps(c2025607pr), new AObjectS753S0100000_44(this, 4));
        C1091320eOd.LIZ.LJFF(this.LJJJLIIL, this.LIZJ, new AObjectS743S0100000_24(this, 0));
    }

    public final void LJJJJIZL(Aweme aweme) {
        String str;
        String str2;
        LJIJJLI(aweme);
        if (aweme != null) {
            this.LJJJLIIL = aweme;
            this.LJJIIJZLJL = aweme.getAid();
            this.LJJLIIIJJI = C16EO.LJIIJ(aweme);
            this.LJJII = aweme.getFolderId();
            if (aweme.isStory()) {
                if (aweme.getAwemeType() == 0) {
                    str2 = "fast_video";
                } else {
                    str2 = "fast_photo";
                }
                this.LJJIII = str2;
            }
            if (C21629519e6.LJJJIL(aweme)) {
                this.LJJLJ = aweme.images.size();
                if (TextUtils.isEmpty(this.LJJIIZ.getDesc())) {
                    this.LJJLJLI = 0;
                } else {
                    this.LJJLJLI = this.LJJIIZ.getDesc().length();
                }
                int iLIZ = C407230FrC.LIZ(aweme);
                this.LJJLL = iLIZ;
                if (iLIZ > 0) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                this.LJJZ = str;
                this.LJJZZI = this.LJJIIZ.mediaType;
            }
        }
    }
}
