package com.ss.android.ugc.aweme.metrics;

import X.C21629919eA;
import X.C8398039t;
import X.InterfaceC1992507kW;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class RecommendUserEvent extends CommonMetricsEvent<RecommendUserEvent> {
    public String LJJJJZ;
    public String LJJJJZI;
    public String LJJJLIIL;
    public String LJJJLL;
    public int LJJJLZIJ;
    public String LJJJZ;
    public int LJJL;
    public int LJJLI;
    public String LJJLIIIIJ;
    public String LJJLIIIJ;
    public String LJJLIIIJILLIZJL;
    public boolean LJJLIIIJJI;
    public final String LJJLIIIJJIZ;
    public final int LJJLIIIJL;
    public String LJJLIIIJLJLI;
    public String LJJLIIIJLLLLLLLZ;
    public String LJJLIIJ;
    public String LJJLIL;
    public String LJJLJ;
    public String LJJLJLI;
    public String LJJLL;
    public boolean LJJZ;
    public int LJJZZI;
    public boolean LJJZZIII;
    public boolean LJL;
    public String LJLI;
    public final String LJLIIIL;
    public int LJLIIL;
    public Integer LJLIL;
    public String LJLILLLLZI;
    public String LJLJI;
    public String LJLJJI;

    public RecommendUserEvent() {
        this(0);
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        String str;
        int iIntValue;
        String str2 = this.LJJJJZ;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("rec_uid", str2, c8398039t);
        LJ("enter_from", this.LIZJ, c8398039t);
        LJ("event_type", this.LJJJLIIL, c8398039t);
        LJ("is_now", String.valueOf(this.LJLIIL), c8398039t);
        LJ("req_id", this.LJJJLL, c8398039t);
        LJ("impr_order", String.valueOf(this.LJJJLZIJ), c8398039t);
        LJ("rec_reason", this.LJJJZ, c8398039t);
        LJ("page_status", this.LJJLIIIJILLIZJL, c8398039t);
        if (!this.LJJLIIIJJI) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        LIZLLL("is_gold_coins_show", str);
        LJ("scene_id", this.LJJLIIIJJIZ, c8398039t);
        LJ("card_type", this.LJJLIIIIJ, c8398039t);
        LJ("contains_post", this.LJJJJZI, c8398039t);
        LJ("repost_from_group_id", this.LJJLIIIJ, c8398039t);
        if (!Intrinsics.areEqual(this.LIZJ, "homepage_familiar")) {
            LJ("feed_order", String.valueOf(0), c8398039t);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJLJLI)) {
            LIZLLL("push_id", this.LJJLIIIJLJLI);
            LIZLLL("previous_page", "out_push");
        }
        if (!TextUtils.isEmpty(this.LJLI)) {
            LIZLLL("gd_label", this.LJLI);
        }
        if (!TextUtils.isEmpty(this.LJJLIIJ)) {
            LIZLLL("user_id", this.LJJLIIJ);
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJLLLLLLLZ)) {
            LIZLLL("enter_method", this.LJJLIIIJLLLLLLLZ);
        }
        if (!TextUtils.isEmpty(this.LJJLJ)) {
            LIZLLL("rec_user_type", this.LJJLJ);
        }
        if (!TextUtils.isEmpty(this.LJJLJLI)) {
            LIZLLL("follow_type", this.LJJLJLI);
        }
        if (this.LJJZ) {
            LIZLLL("is_next_card", ProfileManager.VERSION);
        } else {
            LIZLLL("is_next_card", "0");
        }
        int i = this.LJJLIIIJL;
        if (i != -1) {
            LIZLLL("sub_order", String.valueOf(i));
        }
        if (this.LJL) {
            LIZLLL("is_big_follow_button", ProfileManager.VERSION);
        } else {
            LIZLLL("is_big_follow_button", "0");
        }
        Integer num = this.LJLIL;
        if (num != null && (iIntValue = num.intValue()) > 0) {
            LIZLLL("big_card_impr", String.valueOf(iIntValue));
        }
        LIZLLL("is_red_follow_button", "0");
        if (Intrinsics.areEqual(this.LIZJ, "find_friends")) {
            LIZLLL("is_highlight", String.valueOf(this.LJJZZI));
        }
        if (!TextUtils.isEmpty(this.LJJLIL)) {
            LIZLLL("previous_page", this.LJJLIL);
        }
        if (!TextUtils.isEmpty(this.LJLIIIL)) {
            LIZLLL("task_id", this.LJLIIIL);
        }
        if (!TextUtils.isEmpty(null)) {
            LIZLLL("activity_name", null);
        }
        LIZLLL("is_add_friend", String.valueOf(this.LJJL));
        LIZLLL("relation_tag", String.valueOf(this.LJJLI));
        String str3 = this.LJJJJI;
        if (str3 != null && str3.length() != 0) {
            LIZLLL(Scene.SCENE_SERVICE, this.LJJJJI);
        }
        String str4 = this.LJLILLLLZI;
        if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
            LIZLLL("item_source", this.LJLILLLLZI);
        }
        if (this.LJJZZIII) {
            LIZLLL("is_from_cache", ProfileManager.VERSION);
        }
        LIZLLL("card_background", this.LJJLL);
        C21629919eA.LIZ(AppMonitor.INSTANCE.getCurrentActivity(), this);
        LJJJJIZL(this.LJLJI);
        LJJJJIZL(this.LJLJJI);
    }

    public /* synthetic */ RecommendUserEvent(int i) {
        this("follow_card");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendUserEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
        this.LJJJJZ = "";
        this.LJJJJZI = "0";
        this.LJJJLIIL = "";
        this.LJJJLL = "";
        this.LJJJZ = "";
        this.LJJLIIIIJ = "";
        this.LJJLIIIJ = "";
        this.LJJLIIIJILLIZJL = "";
        this.LJJLIIIJJIZ = "";
        this.LJJLIIIJL = -1;
        this.LJJLIIIJLJLI = "";
        this.LJJLIIIJLLLLLLLZ = "";
        this.LJJLIIJ = "";
        this.LJJLIL = "";
        this.LJJLJ = "";
        this.LJJLJLI = "";
        this.LJJLL = "default";
        this.LJLI = "";
        this.LJLIIIL = "";
        this.LJII = true;
    }

    public final void LJJJJIZL(String str) {
        if (str != null && str.length() != 0) {
            try {
                for (Map.Entry<String, JsonElement> entry : ((JsonObject) new Gson().fromJson(str, JsonObject.class)).entrySet()) {
                    Intrinsics.checkNotNull(entry);
                    LJ(entry.getKey(), entry.getValue().getAsString(), InterfaceC1992507kW.LIZ);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.met2.RecommendUserEvent", "appenTrackInfo", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
