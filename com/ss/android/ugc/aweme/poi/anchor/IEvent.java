package com.ss.android.ugc.aweme.poi.anchor;

import X.C1489930olY;
import X.C1489940olZ;
import X.C16B0;
import X.C16B6;
import X.C1IUN;
import X.InterfaceC207680168l;
import X.InterfaceC878110YQc;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtilsV2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class IEvent {
    public C16B6 LIZ;
    public C16B6 LIZIZ;
    public float LIZJ;
    public String LIZLLL;
    public int LJ = -1;
    public String LJFF = "";

    public final void LIZ(Aweme aweme, String eventType, InterfaceC207680168l params) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Object obj;
        JSONObject jSONObjectLIZLLL;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        params.put("anchor_frame", "old");
        params.put("enter_from", eventType);
        params.put("page_type", this.LJFF);
        params.put("anchor_type", "poi");
        if (C16B0.LJFF(this.LIZLLL) || C16B0.LJ(this.LIZLLL)) {
            params.put("enter_method", "from_pic_detail");
        }
        String str = ProfileManager.VERSION;
        if (aweme != null) {
            params.put("author_id", aweme.getAuthorUid());
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            params.put("group_id", aid);
            InterfaceC878110YQc interfaceC878110YQcLLZZJLIL = C1IUN.LIZJ.LLZZJLIL();
            if (interfaceC878110YQcLLZZJLIL != null && (jSONObjectLIZLLL = interfaceC878110YQcLLZZJLIL.LIZLLL(AppMonitor.INSTANCE.getCurrentActivity(), aweme)) != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            params.put("search_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            params.put("is_ad", Boolean.valueOf(aweme.isAd()));
            RelationDynamicLabel relationLabel = aweme.getRelationLabel();
            if (relationLabel == null || relationLabel.getType() != 90) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            params.put("has_unuse_order_tips", obj);
            params.put("aweme_type", Integer.valueOf(aweme.getAwemeType()));
        }
        C16B6 c16b6 = this.LIZ;
        if (c16b6 != null) {
            if (c16b6.LIZ == QUIModuleBusinessScene.COMMENT) {
                params.put("show_from", "comment_panel");
            }
            if (c16b6.LIZ == QUIModuleBusinessScene.FEED_LAYER_MASK) {
                params.put("show_from", "title_toast");
            }
            if (c16b6.LIZ == QUIModuleBusinessScene.RELATED_VIDEO) {
                params.put("show_from", "related_video_page");
            }
            if (c16b6.LIZ == QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
                params.put("show_from", "player_ctrl_mode");
            }
            if (c16b6.LIZ == QUIModuleBusinessScene.FEED) {
                params.put("is_from_feed_label", ProfileManager.VERSION);
                params.put("enter_method", "click_label");
            } else {
                params.put("is_from_feed_label", "0");
            }
            PhotosService.LIZIZ.LJJLIIIJJIZ(c16b6.LIZIZ, new IEvent$fillCommonAnchorParams$2$1(params));
        }
        if (!PoiMobUtils.LJJIJ(aweme)) {
            str = "0";
        }
        params.put("need_suffix", str);
        PoiMobUtils.LJIJJLI(params, aweme);
        PoiMobUtils.LJFF(new C1489940olZ(aweme), params, true);
    }

    public final void LIZIZ(Aweme aweme, String eventType, InterfaceC207680168l params) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Object obj;
        JSONObject jSONObjectLIZLLL;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        params.put("anchor_frame", "new");
        params.put("enter_from", eventType);
        params.put("page_type", this.LJFF);
        params.put("anchor_type", "poi");
        String str = ProfileManager.VERSION;
        params.put("is_new_anchor_frame", ProfileManager.VERSION);
        if (C16B0.LJFF(this.LIZLLL) || C16B0.LJ(this.LIZLLL)) {
            params.put("enter_method", "from_pic_detail");
        }
        if (aweme != null) {
            params.put("author_id", aweme.getAuthorUid());
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            params.put("group_id", aid);
            InterfaceC878110YQc interfaceC878110YQcLLZZJLIL = C1IUN.LIZJ.LLZZJLIL();
            if (interfaceC878110YQcLLZZJLIL != null && (jSONObjectLIZLLL = interfaceC878110YQcLLZZJLIL.LIZLLL(AppMonitor.INSTANCE.getCurrentActivity(), aweme)) != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            params.put("search_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            params.put("is_ad", Boolean.valueOf(aweme.isAd()));
            RelationDynamicLabel relationLabel = aweme.getRelationLabel();
            if (relationLabel == null || relationLabel.getType() != 90) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            params.put("has_unuse_order_tips", obj);
            params.put("aweme_type", Integer.valueOf(aweme.getAwemeType()));
        }
        C16B6 c16b6 = this.LIZIZ;
        if (c16b6 != null) {
            if (c16b6.LIZ == QUIModuleBusinessScene.COMMENT) {
                params.put("show_from", "comment_panel");
            }
            if (c16b6.LIZ == QUIModuleBusinessScene.FEED_LAYER_MASK) {
                params.put("show_from", "title_toast");
            }
            if (c16b6.LIZ == QUIModuleBusinessScene.RELATED_VIDEO) {
                params.put("show_from", "related_video_page");
            }
            if (c16b6.LIZ == QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
                params.put("show_from", "player_ctrl_mode");
            }
            if (c16b6.LIZ == QUIModuleBusinessScene.FEED) {
                params.put("is_from_feed_label", ProfileManager.VERSION);
                params.put("enter_method", "click_label");
            } else {
                params.put("is_from_feed_label", "0");
            }
            PhotosService.LIZIZ.LJJLIIIJJIZ(c16b6.LIZIZ, new IEvent$fillCommonAnchorParamsV2$2$1(params));
        }
        if (!PoiMobUtilsV2.LJIILIIL(aweme)) {
            str = "0";
        }
        params.put("need_suffix", str);
        PoiMobUtilsV2.LJIIIZ(params, aweme);
        PoiMobUtilsV2.LIZIZ(new C1489930olY(aweme), params, true);
    }
}
