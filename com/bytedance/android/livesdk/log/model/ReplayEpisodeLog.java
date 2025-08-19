package com.bytedance.android.livesdk.log.model;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes34.dex */
public final class ReplayEpisodeLog {
    public static final /* synthetic */ int LJJIJLIJ = 0;
    public boolean LJII;
    public int LJIILIIL;
    public boolean LJJ;
    public long LJJIII;
    public long LJJIIJ;
    public boolean LJJIIZ;
    public boolean LJJIIZI;
    public boolean LJJIJ;
    public boolean LJJIJIIJI;
    public Long LJJIJIIJIL;
    public boolean LJJIJIL;
    public HashMap<String, String> LJJIJL;
    public String LIZ = "";
    public String LIZIZ = "";
    public final String LIZJ = "replay";
    public String LIZLLL = "";
    public String LJ = "";
    public int LJFF = 1;
    public String LJI = "";
    public String LJIIIIZZ = "";
    public String LJIIIZ = "";
    public String LJIIJ = "";
    public String LJIIJJI = "";
    public String LJIIL = "";
    public int LJIILJJIL = -1;
    public String LJIILL = "";
    public String LJIILLIIL = "";
    public String LJIIZILJ = "";
    public String LJIJ = "";
    public String LJIJI = "";
    public String LJIJJ = "";
    public String LJIJJLI = "";
    public String LJIL = "";
    public boolean LJJI = true;
    public String LJJIFFI = "try";
    public String LJJII = "";
    public String LJJIIJZLJL = "";

    public final Map<String, String> LIZ() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        Object obj7;
        Object obj8;
        String str;
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(this.LJIJI)) {
            String strDecode = Uri.decode(this.LJIJI);
            map.put("log_params", strDecode);
            try {
                Map map2 = (Map) new Gson().fromJson(strDecode, new TypeToken<Map<String, ? extends String>>() { // from class: X.01ku
                }.getType());
                if (map2 != null) {
                    map.putAll(map2);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.log.mo.rep44", "tma", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        HashMap<String, String> map3 = this.LJJIJL;
        if (map3 != null) {
            map.putAll(map3);
        }
        boolean z21 = false;
        if (this.LIZ.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            map.put("room_id", this.LIZ);
        }
        if (this.LIZIZ.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            map.put("vs_episode_id", this.LIZIZ);
        }
        if (this.LIZJ.length() > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            map.put("vs_episode_stage", this.LIZJ);
        }
        if (this.LJ.length() > 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            map.put("vs_season_id", this.LJ);
        }
        if (this.LIZLLL.length() > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            map.put("anchor_id", this.LIZLLL);
        }
        if (this.LJI.length() > 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            map.put("replay_enter_type", this.LJI);
        }
        if (this.LJIIIZ.length() > 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z7) {
            map.put("card_order", this.LJIIIZ);
        }
        if (this.LJIIJ.length() > 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (z8) {
            map.put("content_type", this.LJIIJ);
        }
        if (this.LJIIJJI.length() > 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            map.put("token_form", this.LJIIJJI);
        }
        if (this.LJIIL.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            map.put("is_rolling_type", this.LJIIL);
        }
        boolean z22 = this.LJII;
        if (z22) {
            map.put("enter_with_video_model", String.valueOf(z22));
        }
        if (LiveAudienceAvatarConfig.DEFAULT.length() > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            map.put("vs_episode_sub_type", LiveAudienceAvatarConfig.DEFAULT);
        }
        if (this.LJIIIIZZ.length() > 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            map.put("replay_bottom_bar_start_type", this.LJIIIIZZ);
        }
        int i = this.LJFF;
        if (i >= 0) {
            if (i != 0 && i != 6) {
                str = "portrait";
            } else {
                str = "landscape";
            }
            map.put("vs_screen_type", str);
        }
        int i2 = this.LJIILJJIL;
        String str2 = "0";
        if (i2 >= 0) {
            if (i2 != 2) {
                obj8 = "0";
            } else {
                obj8 = ProfileManager.VERSION;
            }
            map.put("vs_is_portrait_content", obj8);
        }
        int i3 = this.LJIILIIL;
        if (i3 > 0) {
            map.put("replay_type", String.valueOf(i3));
        }
        if (!this.LJJ) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("has_buy_ticket", obj);
        if (!this.LJJI) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("has_full_right", obj2);
        if (!this.LJJIIZI) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        map.put("is_from_highlight_moment", obj3);
        if (!this.LJJIIZ) {
            obj4 = "0";
        } else {
            obj4 = ProfileManager.VERSION;
        }
        map.put("is_click_highlight", obj4);
        if (!this.LJJIJ) {
            obj5 = "0";
        } else {
            obj5 = ProfileManager.VERSION;
        }
        map.put("is_ecom", obj5);
        if (!this.LJJIJIIJI) {
            obj6 = "0";
        } else {
            obj6 = ProfileManager.VERSION;
        }
        map.put("is_live_streaming", obj6);
        if (!TextUtils.isEmpty(this.LJIJJ)) {
            map.put("is_paidlive", this.LJIJJ);
        }
        if (this.LJIJJLI.length() > 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (z13) {
            map.put("is_paid_machine", this.LJIJJLI);
        }
        if (this.LJIL.length() > 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (z14) {
            map.put("pay_num", this.LJIL);
        }
        if (this.LJIILLIIL.length() > 0) {
            z15 = true;
        } else {
            z15 = false;
        }
        if (z15) {
            map.put("vs_machine_id", this.LJIILLIIL);
        }
        if (this.LJIIZILJ.length() > 0) {
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            map.put("vs_machine_type", this.LJIIZILJ);
        }
        if (this.LJIJ.length() > 0) {
            z17 = true;
        } else {
            z17 = false;
        }
        if (z17) {
            map.put("vs_machine_title", this.LJIJ);
        }
        if (this.LJJIFFI.length() > 0) {
            z18 = true;
        } else {
            z18 = false;
        }
        if (z18) {
            map.put("watch_paidlive_status", this.LJJIFFI);
        }
        if (this.LJJII.length() > 0) {
            z19 = true;
        } else {
            z19 = false;
        }
        if (z19) {
            map.put("privilege_status", this.LJJII);
        }
        if (this.LJIILL.length() > 0) {
            z20 = true;
        } else {
            z20 = false;
        }
        if (z20) {
            map.put("video_id", this.LJIILL);
        }
        if (this.LJJIII != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(this.LJJIII);
            map.put("ticket_id", StringBuilderCache.release(sb));
        }
        if (this.LJJIIJ != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(this.LJJIIJ);
            map.put("try_duration", StringBuilderCache.release(sb2));
        }
        if (this.LJJIIJZLJL.length() > 0) {
            z21 = true;
        }
        if (z21) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("");
            sb3.append(this.LJJIIJZLJL);
            map.put("ticket_type", StringBuilderCache.release(sb3));
        }
        Long l = this.LJJIJIIJIL;
        if (l != null) {
            map.put("vs_content_id", String.valueOf(l));
        }
        if (!this.LJJIJIL) {
            obj7 = "0";
        } else {
            obj7 = ProfileManager.VERSION;
        }
        map.put("is_vip_replay", obj7);
        if (this.LJFF != 1) {
            str2 = ProfileManager.VERSION;
        }
        map.put("is_hor", str2);
        map.put("is_vs", ProfileManager.VERSION);
        return map;
    }

    public final void setTransferLogParams(HashMap<String, String> map) {
        this.LJJIJL = map;
    }
}
