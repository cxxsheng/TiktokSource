package com.ss.android.ugc.aweme.poi.anchor.poi.event;

import X.C1006140cBF;
import X.C1020003s3;
import X.C1489940olZ;
import X.C1495120otv;
import X.C16EJ;
import X.C207682168n;
import X.C2401111IsM;
import X.InterfaceC207680168l;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.event.tag.annotation.EventAssembler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.basic.utils.NearbyStateMobHelper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.poi.anchor.AnchorType;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSetting;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorCommentStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsCommentAnchorTags;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class CommentAnchorEventBuilder extends C16EJ {
    @Override // X.C16EJ
    public final boolean LIZ() {
        PoiVideoSetting.LIZ.getClass();
        return PoiVideoSetting.LIZ();
    }

    public final void LIZIZ(String str, InterfaceC207680168l interfaceC207680168l) {
        if (!C1020003s3.LIZIZ(str) && str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    interfaceC207680168l.put(next, jSONObject.get(next));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.ev.com78", "ajpar", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @EventAssembler(targets = {"life_comment_entrance_show"})
    public final void buildShowEvent(InterfaceC207680168l event, C207682168n deps) {
        PoiStruct poiStruct;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(deps, "deps");
        if (Intrinsics.areEqual(deps.LJII, Boolean.TRUE)) {
            return;
        }
        Aweme aweme = deps.LIZ;
        LIZLLL(event, aweme, deps.LIZIZ, deps.LJ, deps.LJFF, deps.LJI);
        PoiMobUtils.LJIJJ(event, aweme);
        String aid = null;
        if (aweme != null) {
            poiStruct = aweme.getPoiStruct();
        } else {
            poiStruct = null;
        }
        LIZJ(event, poiStruct, deps.LIZLLL, deps.LIZJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("buildShowEvent, ");
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        ALog.d("CommentAnchorEventBuilder", StringBuilderCache.release(sb));
    }

    @EventAssembler(targets = {"life_comment_entrance_click"})
    public final void buildClickEvent(InterfaceC207680168l event, C207682168n deps) {
        PoiStruct poiStruct;
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(deps, "deps");
        if (Intrinsics.areEqual(deps.LJII, Boolean.TRUE)) {
            return;
        }
        Aweme aweme = deps.LIZ;
        LIZLLL(event, aweme, deps.LIZIZ, deps.LJ, deps.LJFF, deps.LJI);
        PoiMobUtils.LJIJJ(event, aweme);
        PoiStruct poiStruct2 = null;
        if (aweme != null) {
            poiStruct = aweme.getPoiStruct();
        } else {
            poiStruct = null;
        }
        LIZJ(event, poiStruct, deps.LIZLLL, deps.LIZJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("buildClickEvent, ");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ALog.d("CommentAnchorEventBuilder", StringBuilderCache.release(sb));
        if (aweme != null) {
            poiStruct2 = aweme.getPoiStruct();
        }
        LIZJ(event, poiStruct2, deps.LIZLLL, deps.LIZJ);
        for (Map.Entry<String, String> entry : CoCreatorUtils.LIZ(aweme).entrySet()) {
            event.put(entry.getKey(), entry.getValue());
        }
    }

    public final void LIZJ(InterfaceC207680168l interfaceC207680168l, PoiStruct poiStruct, AnchorType anchorType, PoiTradeGoodsLifeComment poiTradeGoodsLifeComment) {
        int i;
        PoiItemExtStruct poiItemExtStruct;
        PoiAnchorCommentStruct anchorComment;
        Map<String, String> logExtra;
        String logExtra2;
        PoiExtJsonStruct poiExtJsonStruct = null;
        if (poiStruct != null) {
            poiExtJsonStruct = poiStruct.poiJsonStruct;
        }
        if (anchorType == null) {
            i = -1;
        } else {
            i = C1495120otv.LIZ[anchorType.ordinal()];
            if (i == 1) {
                if (poiExtJsonStruct == null || (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) == null || (anchorComment = poiItemExtStruct.getAnchorComment()) == null || (logExtra = anchorComment.getLogExtra()) == null) {
                    return;
                }
                for (Map.Entry<String, String> entry : logExtra.entrySet()) {
                    interfaceC207680168l.put(entry.getKey(), entry.getValue());
                }
                return;
            }
        }
        if (i != 2 && i != 3) {
            ALog.d("CommentAnchorEventBuilder", "anchor type not support: " + anchorType);
            return;
        }
        if (poiTradeGoodsLifeComment == null) {
            return;
        }
        try {
            String logExtra3 = poiTradeGoodsLifeComment.getLogExtra();
            if (logExtra3 != null) {
                JSONObject jSONObject = new JSONObject(logExtra3);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    interfaceC207680168l.put(next, jSONObject.optString(next));
                }
            }
            PoiTradeGoodsCommentAnchorTags tradeGoodsCommentAnchorTags = poiTradeGoodsLifeComment.getTradeGoodsCommentAnchorTags();
            if (tradeGoodsCommentAnchorTags == null || (logExtra2 = tradeGoodsCommentAnchorTags.getLogExtra()) == null) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject(logExtra2);
            Iterator<String> itKeys2 = jSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                interfaceC207680168l.put(next2, jSONObject2.optString(next2));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.ev.com78", "aplex", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("CommentAnchorEventBuilder", "append log extra failed", e);
        }
    }

    public final void LIZLLL(InterfaceC207680168l interfaceC207680168l, Aweme aweme, String str, String str2, Map<String, String> map, Integer num) {
        PoiStruct poiStruct;
        boolean zEquals;
        String str3;
        String aid;
        String authorUid;
        String code;
        String str4;
        Integer numValueOf;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiAnchorCommentStruct anchorComment;
        String anchorContentJson;
        String str5;
        String logExtra;
        PoiBackendType poiBackendType;
        String cityCode;
        String str6 = null;
        if (aweme != null) {
            poiStruct = aweme.getPoiStruct();
        } else {
            poiStruct = null;
        }
        if (poiStruct != null && (cityCode = poiStruct.getCityCode()) != null) {
            zEquals = StringsKt__StringsJVMKt.equals(cityCode, C1006140cBF.LIZJ(), true);
        } else {
            zEquals = false;
        }
        PoiMobUtils.LJFF(new C1489940olZ(aweme), interfaceC207680168l, true);
        interfaceC207680168l.put("distance_km", str2);
        interfaceC207680168l.put("enter_from", str);
        interfaceC207680168l.put("enter_method", "click_comment");
        if (poiStruct != null) {
            str3 = poiStruct.poiId;
        } else {
            str3 = null;
        }
        interfaceC207680168l.put("poi_id", str3);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        interfaceC207680168l.put("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        interfaceC207680168l.put("author_id", authorUid);
        if (poiStruct != null && (poiBackendType = poiStruct.poiBackendType) != null) {
            code = poiBackendType.getCode();
        } else {
            code = null;
        }
        interfaceC207680168l.put("poi_backend_type", code);
        if (zEquals) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        interfaceC207680168l.put("poi_device_samecity", str4);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        interfaceC207680168l.put("aweme_type", numValueOf);
        interfaceC207680168l.put("anchor_frame", "old");
        if (Intrinsics.areEqual(str, "life_mall_channel")) {
            if (aweme != null) {
                str5 = aweme.channelTrackParam;
            } else {
                str5 = null;
            }
            if (map != null) {
                str6 = map.get("life_mall_tracker_data");
            }
            LIZIZ(str6, interfaceC207680168l);
            if (num != null) {
                interfaceC207680168l.put("inner_item_order", String.valueOf(num.intValue()));
            }
            if (aweme != null) {
                try {
                    AnchorInfo anchorInfo = aweme.getAnchorInfo();
                    if (anchorInfo != null && (logExtra = anchorInfo.getLogExtra()) != null) {
                        String strOptString = new JSONObject(logExtra).optString("log_id", "");
                        if (strOptString != null) {
                            interfaceC207680168l.put("req_id", strOptString);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.ev.com78", "fil1tra14cha2p", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            LIZIZ(str5, interfaceC207680168l);
        }
        if (poiStruct != null && (poiExtJsonStruct = poiStruct.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (anchorComment = poiItemExtStruct.getAnchorComment()) != null && (anchorContentJson = anchorComment.getAnchorContentJson()) != null) {
            interfaceC207680168l.put("anchor_content_json", anchorContentJson);
        }
        C2401111IsM.LIZIZ.LLLLLILLIL().LJFF();
        NearbyStateMobHelper nearbyStateMobHelper = NearbyStateMobHelper.LIZ;
        if (str == null) {
            str = "";
        }
        nearbyStateMobHelper.LJIIJJI(aweme, str, new ALambdaS979S0100000_42(interfaceC207680168l, 48));
    }
}
