package com.ss.android.ugc.aweme.metrics;

import X.C1066960dlL;
import X.C1093580eSH;
import X.C10W6;
import X.C16EO;
import X.C1992407kV;
import X.C1992607kX;
import X.C2253641D2p;
import X.C8398039t;
import X.InterfaceC1992507kW;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import org.json.JSONException;

/* loaded from: classes18.dex */
public class EnterTagDetailEvent extends AbsDetailEnterEvent<EnterTagDetailEvent> {
    public String LJJJLZIJ;
    public String LJJJZ;
    public String LJJL;
    public String LJJLI;
    public String LJJLIIIIJ;
    public String LJJLIIIJ;
    public String LJJLIIIJILLIZJL;
    public Aweme LJJLIIIJJI;
    public String LJJLIIIJJIZ;
    public String LJJLIIIJL;
    public String LJJLIIIJLJLI;
    public String LJJLIIIJLLLLLLLZ;
    public boolean LJJLIIJ;
    public String LJJLIL;
    public String LJJLJ;
    public String LJJLJLI;
    public String LJJLL;
    public String LJJZ;
    public String LJJZZI;
    public int LJJZZIII;

    public EnterTagDetailEvent() {
        super("enter_tag_detail");
        this.LJII = true;
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() throws JSONException {
        String str;
        LJII();
        String str2 = this.LJJJLZIJ;
        C1992407kV c1992407kV = InterfaceC1992507kW.LIZIZ;
        LJ("group_id", str2, c1992407kV);
        LJ("author_id", this.LJJJZ, c1992407kV);
        LJ("tag_id", this.LJJL, c1992407kV);
        String str3 = this.LJJLI;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("tag_name", str3, c8398039t);
        LJ("request_id", this.LJJLIIIIJ, c8398039t);
        if (!StringUtils.isEmpty(this.LJJLIIIJ)) {
            LJ("content_type", this.LJJLIIIJ, c8398039t);
        }
        appendExtraParams(C1093580eSH.LIZIZ.LJFF().LJ(this.LJJLIIIJJI, this.LJJLIIIJILLIZJL));
        if (C1992607kX.LIZIZ().LIZJ(this.LJJJLZIJ)) {
            LJ("previous_page", "push", c8398039t);
            LJ("o_url", C1992607kX.LIZIZ().LIZ(), c8398039t);
        } else if (!TextUtils.isEmpty(this.LJJLJLI)) {
            LJ("previous_page", this.LJJLJLI, c8398039t);
        }
        if (C16EO.LJJJJIZL(this.LIZJ)) {
            LIZJ(this.LJJLIIIIJ);
        }
        if (!TextUtils.isEmpty(null)) {
            LJ(null, null, c8398039t);
        }
        if (!TextUtils.isEmpty(null)) {
            LJ("playlist_type", null, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJJIZ)) {
            LJ("impr_type", this.LJJLIIIJJIZ, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJL)) {
            LJ("compilation_id", this.LJJLIIIJL, c8398039t);
        }
        LIZLLL("impr_id", this.LJJLIIIIJ);
        if (C1066960dlL.LIZ) {
            LIZLLL("is_fullscreen", ProfileManager.VERSION);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJLJLI)) {
            LJ("search_keyword", this.LJJLIIIJLJLI, c8398039t);
        }
        if (C16EO.LJJIL(this.LIZJ)) {
            if (this.LJJLIIJ) {
                str = "follow";
            } else {
                str = "unfollow";
            }
            LIZLLL("relation_type", str);
            LIZLLL("video_type", this.LJJLIL);
            LIZLLL("rec_uid", this.LJJLJ);
        }
        if (!TextUtils.isEmpty(this.LJIJJLI)) {
            LIZLLL("tab_name", this.LJIJJLI);
        }
        if (!TextUtils.isEmpty(this.LJJLL)) {
            LIZLLL("hashtag", this.LJJLL);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJLLLLLLLZ)) {
            LIZLLL("search_type", this.LJJLIIIJLLLLLLLZ);
        }
        if (!TextUtils.isEmpty(this.LJJZ)) {
            LIZLLL("from_group_id", this.LJJZ);
        }
        if (!TextUtils.isEmpty(this.LJJII)) {
            LIZLLL("folder_id", this.LJJII);
        }
        if (!TextUtils.isEmpty(this.LJJIII)) {
            LIZLLL("fast_type", this.LJJIII);
        }
        LIZLLL("aweme_type", String.valueOf(this.LJJZZIII));
        if (!TextUtils.isEmpty(this.LJJZZI)) {
            LIZLLL("from_page", this.LJJZZI);
        }
        appendExtraParams(CoCreatorUtils.LIZ(this.LJJIIZ));
        LIZLLL("is_friend_watching", C2253641D2p.LIZIZ.LJJZ(this.LJJLIIIJJI));
    }

    public final void LJJJJZ(String str) {
        if (!StringUtils.isEmpty(str)) {
            this.LJJLIIIIJ = str;
        }
    }

    public final void LJJJJLL(Aweme aweme) {
        String uid;
        String str;
        LJIJJLI(aweme);
        if (aweme != null) {
            this.LJJLIIIJJI = aweme;
            this.LJJJLZIJ = aweme.getAid();
            if (TextUtils.isEmpty(this.LJJLIIIIJ)) {
                this.LJJLIIIIJ = aweme.getRequestId();
            }
            if (aweme.getAuthor() != null) {
                uid = aweme.getAuthor().getUid();
            } else {
                uid = "";
            }
            this.LJJJZ = uid;
            this.LJJLIIIJ = C16EO.LJIIIIZZ(aweme);
            this.LJJLIIIJJIZ = C16EO.LJIIJ(aweme);
            if (aweme.getMixInfo() != null) {
                this.LJJLIIIJL = aweme.getMixInfo().mixId;
            }
            this.LJJLIIJ = C10W6.LJIIL(aweme);
            this.LJJLIL = C16EO.LJIIL(aweme);
            this.LJJLJ = C16EO.LJIIJJI(aweme);
            this.LJJII = aweme.getFolderId();
            this.LJJZZIII = aweme.getAwemeType();
            if (aweme.isStory()) {
                if (aweme.getAwemeType() == 0) {
                    str = "fast_video";
                } else {
                    str = "fast_photo";
                }
                this.LJJIII = str;
            }
        }
    }
}
