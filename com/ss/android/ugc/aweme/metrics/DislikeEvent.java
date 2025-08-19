package com.ss.android.ugc.aweme.metrics;

import X.C16EO;
import X.C1992607kX;
import X.C21629519e6;
import X.C8398039t;
import X.InterfaceC1992507kW;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes40.dex */
public class DislikeEvent extends CommonMetricsEvent<DislikeEvent> {
    public String LJJJJZ;
    public String LJJJJZI;
    public String LJJJLIIL;
    public String LJJJLL;
    public String LJJJLZIJ;
    public String LJJJZ;
    public int LJJL;
    public String LJJLI;
    public String LJJLIIIIJ;
    public int LJJLIIIJ;
    public int LJJLIIIJILLIZJL;
    public int LJJLIIIJJI;
    public int LJJLIIIJJIZ;
    public int LJJLIIIJL;
    public String LJJLIIIJLJLI;
    public int LJJLIIIJLLLLLLLZ;
    public String LJJLIIJ;
    public String LJJLIL;
    public int LJJLJ;
    public String LJJLJLI;
    public String LJJLL;
    public String LJJZ;
    public String LJJZZI;
    public String LJJZZIII;
    public String LJL;
    public String LJLI;

    public DislikeEvent() {
        super("dislike");
        this.LJJLIIJ = "";
        this.LJJLIL = "";
        this.LJJLJLI = "";
        this.LJJLL = "";
        this.LJJZ = "";
        this.LJJZZI = "";
        this.LJJZZIII = "";
        this.LJL = "";
        this.LJLI = "";
        this.LJII = true;
    }

    @Override // X.AbstractC20793016Ib
    public void LJIIJJI() throws JSONException {
        String str;
        HashMap map;
        LJII();
        LJ("author_id", this.LJJJJZ, InterfaceC1992507kW.LIZIZ);
        String str2 = this.LJJJJZI;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("enter_method", str2, c8398039t);
        if (C1992607kX.LIZIZ().LIZJ(this.LJJIIJZLJL)) {
            LJ("previous_page", "push", c8398039t);
            LJ("o_url", C1992607kX.LIZIZ().LIZ(), c8398039t);
        }
        if (C16EO.LJJJJIZL(this.LIZJ)) {
            LIZJ(this.LJJJLIIL);
        }
        if (!TextUtils.isEmpty(this.LJJJLL)) {
            LJ("impr_type", this.LJJJLL, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJJLZIJ)) {
            LJ("content_type", this.LJJJLZIJ, c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJJZ)) {
            LJ("display_method", this.LJJJZ, c8398039t);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJJL);
        sb.append("");
        LIZLLL("is_reposted", StringBuilderCache.release(sb));
        LIZLLL("repost_from_group_id", this.LJJLI);
        LIZLLL("repost_from_user_id", this.LJJLIIIIJ);
        LIZLLL("g_duration", C16EO.LJ(this.LJJIIZ));
        if (!TextUtils.isEmpty(this.LJJII)) {
            LIZLLL("folder_id", this.LJJII);
        }
        if (!TextUtils.isEmpty(this.LJJIII)) {
            LIZLLL("fast_type", this.LJJIII);
        }
        LIZLLL("aweme_type", String.valueOf(this.LJJLIIIJ));
        LIZLLL("pinch_zoom", String.valueOf(this.LJJLIIIJILLIZJL));
        if (C21629519e6.LJJJIL(this.LJJIIZ)) {
            LIZLLL("pic_cnt", String.valueOf(this.LJJLIIIJJI));
            LIZLLL("text_length", String.valueOf(this.LJJLIIIJJIZ));
            LIZLLL("dynamic_cnt", String.valueOf(this.LJJLIIIJL));
            LIZLLL("is_dynamic_content", this.LJJLIIIJLJLI);
            LIZLLL("media_type", String.valueOf(this.LJJLIIIJLLLLLLLZ));
        }
        if (!TextUtils.isEmpty(this.LJJLIIJ)) {
            LIZLLL("is_familiar", this.LJJLIIJ);
        }
        if (!TextUtils.isEmpty(this.LJJLIL)) {
            LIZLLL("relation_tag", this.LJJLIL);
        }
        if (!TextUtils.isEmpty(null)) {
            LIZLLL("is_mask", null);
        }
        Aweme aweme = this.LJJIIZ;
        if (aweme != null) {
            LIZLLL("clue_is_biz_account", AwemeUtilKt.LIZ(aweme));
        }
        appendExtraParams(CoCreatorUtils.LIZ(this.LJJIIZ));
        if ("dislike".equals(this.LIZ)) {
            LIZLLL("is_from_ad", Integer.toString(this.LJJLJ));
            if (CommonAdUtilsKt.LJIIJJI(this.LJJIIZ)) {
                LIZLLL("tag", "interstitial_ad");
            }
        }
        if (!TextUtils.isEmpty(this.LJJLJLI)) {
            LIZLLL("friends_ecom_tag", this.LJJLJLI);
        }
        if (!TextUtils.isEmpty(this.LJJLL)) {
            LIZLLL("tag_video_type", this.LJJLL);
        }
        if (!TextUtils.isEmpty(this.LJJZ)) {
            LIZLLL("shop_id", this.LJJZ);
        }
        if (IMProxy.get().getExperimentService().LJJLJLI(this.LJJIIZ, this.LIZJ)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        LIZLLL("is_unread_share", str);
        Aweme aweme2 = this.LJJIIZ;
        if (aweme2 != null && aweme2.getAnchorInfo() != null && this.LJJIIZ.getAnchorType() == 11002 && this.LJJIIZ.getAnchorInfo().getLogExtra() != null) {
            try {
                map = (HashMap) GsonUtil.fromJson(this.LJJIIZ.getAnchorInfo().getLogExtra(), HashMap.class);
            } catch (JsonSyntaxException | ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.met2.DislikeEvent", "bup", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                map = new HashMap();
            }
            for (Map.Entry entry : map.entrySet()) {
                LIZLLL((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (!TextUtils.isEmpty(this.LJJZZI)) {
            LIZLLL("is_game_video", this.LJJZZI);
        }
        if (!TextUtils.isEmpty(this.LJJZZIII)) {
            LIZLLL("game_tag_id", this.LJJZZIII);
        }
        if (!TextUtils.isEmpty(this.LJL)) {
            LIZLLL("game_tag_name", this.LJL);
        }
        if (!TextUtils.isEmpty(this.LJLI)) {
            LIZLLL("game_tag_content_type", this.LJLI);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJIZL(com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.metrics.DislikeEvent.LJJJJIZL(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
