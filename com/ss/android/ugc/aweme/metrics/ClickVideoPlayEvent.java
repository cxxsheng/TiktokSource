package com.ss.android.ugc.aweme.metrics;

import X.AbstractC20793016Ib;
import X.InterfaceC1992507kW;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes18.dex */
public class ClickVideoPlayEvent extends AbstractC20793016Ib {
    public Aweme LJIJJ;
    public final String LJIJJLI;
    public String LJIL;
    public String LJJ;
    public String LJJI;
    public String LJJIFFI;

    public ClickVideoPlayEvent() {
        super("click_video_play");
        this.LJIJJLI = "0";
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        String str;
        LIZLLL("background_mode_on", this.LJIJJLI);
        if (AppMonitor.INSTANCE.isAppBackground()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        LIZLLL("is_background_mode", str);
        Aweme aweme = this.LJIJJ;
        if (aweme != null) {
            if (aweme.getAuthor() != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LJIJJ.getAuthor().getFollowStatus());
                sb.append("");
                LJ("relation_tag", StringBuilderCache.release(sb), InterfaceC1992507kW.LIZ);
            }
            if (this.LJIJJ.getAwemeType() >= 0) {
                LJ("aweme_type", String.valueOf(this.LJIJJ.getAwemeType()), InterfaceC1992507kW.LIZ);
            }
            if (this.LJIJJ.getAid() != null) {
                LIZLLL("group_id", this.LJIJJ.getAid());
            }
            if (this.LJIJJ.getAuthorUid() != null) {
                LIZLLL("author_id", this.LJIJJ.getAuthorUid());
            }
            if (this.LJIJJ.getVideo() != null && this.LJIJJ.getVideo().getDuration() > 0) {
                LIZLLL("item_duration", String.valueOf(this.LJIJJ.getVideo().getDuration() / 1000));
            }
        }
        if (!TextUtils.isEmpty(this.LJIL) || TextUtils.isEmpty(this.LIZLLL)) {
            LIZLLL("enter_method", this.LJIL);
        }
        LIZLLL("small_window_enter_method", this.LJJ);
        LIZLLL("is_auto_slide_on", this.LJJI);
        LIZLLL("enter_from", this.LJJIFFI);
    }
}
