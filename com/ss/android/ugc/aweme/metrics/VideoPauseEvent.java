package com.ss.android.ugc.aweme.metrics;

import X.C0YR2;
import X.C16EO;
import X.C21629519e6;
import X.C8398039t;
import X.InterfaceC1992507kW;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import org.json.JSONException;

/* loaded from: classes18.dex */
public class VideoPauseEvent extends CommonMetricsEvent<VideoPauseEvent> {
    public final String LJJJJZ;
    public String LJJJJZI;
    public String LJJJLIIL;
    public Aweme LJJJLL;
    public int LJJJLZIJ;
    public String LJJJZ;
    public Long LJJL;
    public String LJJLI;
    public String LJJLIIIIJ;

    public VideoPauseEvent() {
        super("video_pause");
        this.LJJJJZ = "0";
        this.LJJJLZIJ = -1;
        this.LJJL = -1L;
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() throws JSONException {
        String str;
        LJII();
        if (!TextUtils.isEmpty(null)) {
            LJ("author_id", null, InterfaceC1992507kW.LIZ);
        } else {
            LJ("author_id", C16EO.LIZJ(this.LJJJLL), InterfaceC1992507kW.LIZ);
        }
        LIZJ(this.LJJJLIIL);
        String str2 = this.LJJJJZI;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("enter_from", str2, c8398039t);
        Aweme aweme = this.LJJJLL;
        if (aweme != null && aweme.getAuthor() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJJJLL.getAuthor().getFollowStatus());
            sb.append("");
            LJ("relation_tag", StringBuilderCache.release(sb), c8398039t);
        }
        if (this.LIZ.equals("video_play_pause")) {
            String str3 = this.LJJJJZI;
            if (str3 != null && TextUtils.equals(str3, "compilation_play")) {
                str3 = "general_search";
            }
            appendExtraParams(C0YR2.LIZLLL(this.LJJJLL, "video_play_pause", str3));
        } else {
            appendExtraParams(C0YR2.LIZLLL(this.LJJJLL, "video_pause", this.LJJJJZI));
        }
        int i = this.LJJJLZIJ;
        if (i >= 0) {
            LJ("aweme_type", String.valueOf(i), c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJJZ) || TextUtils.isEmpty(this.LIZLLL)) {
            LIZLLL("enter_method", this.LJJJZ);
        }
        LIZLLL("background_mode_on", this.LJJJJZ);
        LIZLLL("small_window_enter_method", this.LJJLI);
        LIZLLL("is_auto_slide_on", this.LJJLIIIIJ);
        if (AppMonitor.INSTANCE.isAppBackground()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        LIZLLL("is_background_mode", str);
        if (this.LJJL.longValue() > -1) {
            LIZLLL("pause_time", this.LJJL.toString());
        }
        Aweme aweme2 = this.LJJJLL;
        if (aweme2 != null) {
            if (aweme2.getAid() != null) {
                LIZLLL("group_id", this.LJJJLL.getAid());
            }
            if (this.LJJJLL.getAuthorUid() != null) {
                LIZLLL("author_id", this.LJJJLL.getAuthorUid());
            }
        }
    }

    public VideoPauseEvent(int i) {
        super("video_play_pause");
        this.LJJJJZ = "0";
        this.LJJJLZIJ = -1;
        this.LJJL = -1L;
    }

    public final void LJJJJIZL(int i, Aweme aweme) {
        LJIJJLI(aweme);
        if (aweme != null) {
            this.LJJJLL = aweme;
            this.LJJJLIIL = RequestIdService.LJ().LIZIZ(i, aweme);
            this.LJJIIJZLJL = C16EO.LIZIZ(aweme);
            this.LJJJLZIJ = aweme.getAwemeType();
            if (C21629519e6.LJJJIL(aweme)) {
                aweme.images.size();
                if (!TextUtils.isEmpty(aweme.getDesc())) {
                    aweme.getDesc().getClass();
                }
            }
        }
    }
}
