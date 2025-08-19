package com.ss.android.ugc.aweme.poi.anchor.poi.event;

import X.C1014680cP1;
import X.C1020003s3;
import X.C1029690cnE;
import X.C1489940olZ;
import X.C160M;
import X.C16EJ;
import X.C16EO;
import X.C207716169v;
import X.C405200Fnv;
import X.InterfaceC207680168l;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.event.tag.annotation.EventAssembler;
import com.bytedance.event.tag.annotation.EventParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PoiAnchorDataWrapper;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.anchor.IEvent;
import com.ss.android.ugc.aweme.poi.anchor.poi.PoiViewModel;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSetting;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorInfoExtra;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorTag;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.utils.PoiMobConstants;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class AnchorEventBuilder extends C16EJ {
    @Override // X.C16EJ
    public final boolean LIZ() {
        PoiVideoSetting.LIZ.getClass();
        return PoiVideoSetting.LIZ();
    }

    public final String LJ(Aweme aweme) {
        PoiStruct poiStruct;
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-poi_anchor_v_one_calculate_distance_from_cache_to_mob", "");
        if (aweme == null) {
            poiStruct = null;
        } else {
            try {
                poiStruct = aweme.getPoiStruct();
            } finally {
                if (zTransmitTokenInfo) {
                    BPEATransmit.restore();
                }
            }
        }
        return PoiMobUtils.LJIILLIIL(SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(TokenCert.Companion.with("bpea-poi_anchor_v_one_calculate_distance_from_cache_to_mob")), poiStruct);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.ev.anc3", "ajpar", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @EventAssembler(targets = {"show_poi_tag"})
    public final void anchorExpandSuffixInfo(InterfaceC207680168l event, C207716169v vm) {
        PoiItemAnchorTag suffix;
        boolean z;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(vm, "vm");
        PoiStruct poiStruct = vm.f11661m;
        String string = null;
        if (poiStruct != null && (poiExtJsonStruct = poiStruct.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) != null) {
            suffix = poiItemAnchorInfo.getSuffix();
            if (suffix != null) {
                string = Integer.valueOf(suffix.getType()).toString();
            }
        } else {
            suffix = null;
        }
        event.put(string);
        event.put("minor_tags", vm.gl1());
        if (suffix != null && suffix.getType() == 16) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            event.put("tag_type", "xindong_restaurant");
        } else {
            event.put("tag_type", "mini_app");
        }
    }

    @EventAssembler(targets = {"poi_anchor_bubble_show"})
    public final void anchorShowPopupEvent(InterfaceC207680168l event, C207716169v vm) {
        String aid;
        String authorUid;
        PoiStruct poiStruct;
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Aweme aweme = vm.d;
        String str2 = vm.e;
        vm.fl1();
        event.put("enter_from", str2);
        String str3 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        event.put("group_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        event.put("author_id", authorUid);
        event.put("poi_id", C16EO.LJJIFFI(aweme));
        event.put("poi_backend_type", C16EO.LJFF(aweme));
        if (aweme != null && (poiStruct = aweme.getPoiStruct()) != null) {
            event.put("poi_city", poiStruct.getCityCode());
            if (C160M.LIZJ(poiStruct.getCityCode())) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            event.put("poi_device_samecity", str);
            String typeCode = poiStruct.getTypeCode();
            if (typeCode != null) {
                str3 = typeCode;
            }
            event.put("poi_type", str3);
        }
    }

    @EventAssembler(targets = {"show_poi_tag"})
    public final Unit anchorExpandEvent(InterfaceC207680168l event, C207716169v vm) {
        String aid;
        String authorUid;
        String requestId;
        String anchorContentJson;
        PoiStruct poiStruct;
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Aweme aweme = vm.d;
        String str2 = vm.e;
        PoiItemAnchorInfo poiItemAnchorInfoFl1 = vm.fl1();
        event.put("enter_from", str2);
        String str3 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        event.put("group_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        event.put("author_id", authorUid);
        event.put("poi_id", C16EO.LJJIFFI(aweme));
        if (poiItemAnchorInfoFl1 == null || (requestId = poiItemAnchorInfoFl1.getRequestId()) == null) {
            requestId = "";
        }
        event.put("request_id", requestId);
        if (poiItemAnchorInfoFl1 == null || (anchorContentJson = poiItemAnchorInfoFl1.getAnchorContentJson()) == null) {
            anchorContentJson = "";
        }
        event.put("anchor_content_json", anchorContentJson);
        event.put("poi_backend_type", C16EO.LJFF(aweme));
        if (aweme != null && (poiStruct = aweme.getPoiStruct()) != null) {
            String poiSubTitle = poiStruct.getPoiSubTitle();
            if (poiSubTitle == null) {
                poiSubTitle = "";
            }
            poiStruct.put("content_type", poiSubTitle);
            poiStruct.put("poi_label_type", Integer.valueOf(poiStruct.getPoiSubTitleType()));
            poiStruct.put("is_important_poi", PoiMobConstants.LIZIZ(poiStruct.getBackendTypeCode()));
            poiStruct.put("poi_city", poiStruct.getCityCode());
            if (C160M.LIZJ(poiStruct.getCityCode())) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            poiStruct.put("poi_device_samecity", str);
            String typeCode = poiStruct.getTypeCode();
            if (typeCode != null) {
                str3 = typeCode;
            }
            poiStruct.put("poi_type", str3);
        }
        JSONObject jSONObject = vm.c;
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                event.put(next, jSONObject.optString(next));
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    @EventAssembler(targets = {"general_show", "general_click"})
    public final void build(InterfaceC207680168l event, @EventParams(name = "btm_id") String str, @EventParams(name = "dcm") String str2) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.put("btm_id", str);
        event.put("dcm", str2);
    }

    public final void LIZLLL(InterfaceC207680168l interfaceC207680168l, PoiViewModel poiViewModel, IEvent iEvent) {
        int iIntValue;
        String str;
        Integer num;
        Aweme aweme = poiViewModel.d;
        if (aweme != null && (num = aweme.duration) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        interfaceC207680168l.put("video_play_time", Integer.valueOf((int) (iIntValue * (iEvent.LJ + (iEvent.LIZJ / 100.0f)))));
        interfaceC207680168l.put("video_play_count", Integer.valueOf(iEvent.LJ));
        interfaceC207680168l.put("video_duration", Integer.valueOf(iIntValue));
        interfaceC207680168l.put("video_play_percent", Integer.valueOf((int) iEvent.LIZJ));
        interfaceC207680168l.put("distance_km", LJ(aweme));
        if (poiViewModel.ml1()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        interfaceC207680168l.put("has_suffix", str);
    }

    @EventAssembler(targets = {"feed_poi_anchor_slide"})
    public final void anchorSlideEvent(InterfaceC207680168l event, @EventParams(name = "poi_view_model") C207716169v vm, @EventParams(name = "poi_event_helper") C1029690cnE et) {
        String str;
        String aid;
        String authorUid;
        String str2;
        Object obj;
        Object obj2;
        Object obj3;
        PoiStruct poiStruct;
        String backendTypeCode;
        PoiStruct poiStruct2;
        PoiExtJsonStruct poiExtJsonStruct;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(et, "et");
        Aweme aweme = vm.d;
        String str3 = vm.e;
        boolean zBooleanValue = ((Boolean) vm.n.getValue()).booleanValue();
        PoiStruct poiStruct3 = vm.f11661m;
        PoiAnchorInfoExtra poiAnchorInfoExtra = null;
        if (poiStruct3 != null && (poiExtJsonStruct = poiStruct3.poiJsonStruct) != null) {
            poiAnchorInfoExtra = poiExtJsonStruct.getPoiAnchorInfoExtra();
        }
        event.put("enter_from", str3);
        if (vm.aM()) {
            str = "poi_comment";
        } else {
            str = "poi";
        }
        event.put("anchor_type", str);
        String str4 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        event.put("group_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        event.put("author_id", authorUid);
        if (aweme == null || (poiStruct2 = aweme.getPoiStruct()) == null || (str2 = poiStruct2.poiId) == null) {
            str2 = "";
        }
        event.put("poi_id", str2);
        if (aweme != null && (poiStruct = aweme.getPoiStruct()) != null && (backendTypeCode = poiStruct.getBackendTypeCode()) != null) {
            str4 = backendTypeCode;
        }
        event.put("poi_backend_type", str4);
        event.put("distance_km", LJ(aweme));
        String str5 = ProfileManager.VERSION;
        if (!zBooleanValue) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        event.put("poi_device_samecity", obj);
        if (poiAnchorInfoExtra == null || poiAnchorInfoExtra.getBizType() != 1) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        event.put("has_group_buy", obj2);
        if (poiAnchorInfoExtra == null || poiAnchorInfoExtra.getBizType() != 2) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        event.put("has_mini_app", obj3);
        if (!vm.ml1()) {
            str5 = "0";
        }
        event.put("has_suffix", str5);
        LIZLLL(event, vm, et);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event:");
        sb.append(event.getName());
        sb.append(", content:");
        sb.append(event.toJson());
        ALog.d("AnchorEventBuilder", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(50:0|2|(1:134)(50:6|(1:8)|9|(1:13)|14|(1:18)|19|(1:23)|24|(1:28)|29|(1:31)(1:133)|32|(1:34)(1:132)|35|(33:(0)(1:131)|55|(1:57)(1:128)|58|(1:127)(1:62)|63|(1:67)|68|(1:72)|73|(2:75|76)|77|(1:81)|82|(1:111)(1:88)|89|(1:91)(1:110)|92|(1:94)|95|(3:97|(4:101|(1:103)(1:109)|104|(5:171|136|137|(6:140|169|141|175|174|138)|173))|146)|147|(1:149)|150|(2:153|151)|167|154|157|(1:161)|162|(1:164)|165|166)(5:41|(1:47)|48|(1:50)|51)|52|(1:54)(0)|55|(0)(0)|58|(2:60|127)(0)|63|(2:65|67)(0)|68|(2:70|72)(0)|73|(0)|77|(2:79|81)(0)|82|(2:84|111)(0)|89|(0)(0)|92|(0)|95|(0)|147|(0)|150|(1:151)|167|154|157|(2:159|161)|162|(0)|165|166)|135|9|(2:11|13)(0)|14|(2:16|18)(0)|19|(2:21|23)(0)|24|(2:26|28)(0)|29|(0)(0)|32|(0)(0)|35|(3:37|39|(0)(2:52|(0)(0)))(0)|55|(0)(0)|58|(0)(0)|63|(0)(0)|68|(0)(0)|73|(0)|77|(0)(0)|82|(0)(0)|89|(0)(0)|92|(0)|95|(0)|147|(0)|150|(1:151)|167|154|157|(0)|162|(0)|165|166) */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x026f, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0270, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.s.a.u.aw.p.an.p.ev.anc3", "fil1mpar", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0248 A[LOOP:1: B:151:0x0242->B:153:0x0248, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.InterfaceC207680168l r17, com.ss.android.ugc.aweme.feed.model.Aweme r18, com.ss.android.ugc.aweme.poi.model.PoiStruct r19, java.lang.String r20, org.json.JSONObject r21) {
        /*
            Method dump skipped, instructions count: 694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.poi.event.AnchorEventBuilder.LIZJ(X.168l, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.poi.model.PoiStruct, java.lang.String, org.json.JSONObject):void");
    }

    @EventAssembler(targets = {"anchor_entrance_show", "anchor_entrance_click", "general_show", "general_click"})
    public final void buildForPlatformEvent(InterfaceC207680168l event, @EventParams(name = "aweme") Aweme aweme, @EventParams(name = "event_type") String eventType, @EventParams(name = "request_id", optional = true) JSONObject jSONObject, @EventParams(name = "if_new_type", optional = true) Integer num, @EventParams(name = "show_from", optional = true) String str, @EventParams(name = "is_graphic_minidetail", optional = true) String str2) {
        AnchorInfo anchorInfo;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        PoiStruct poiStruct = null;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            event.put("anchor_id", anchorInfo.getId());
            event.put("anchor_title", anchorInfo.getTitle());
            event.put("anchor_title_tag", anchorInfo.getTitleTag());
        }
        if (num != null) {
            num.intValue();
            event.put("if_new_type", num);
        }
        if (str != null) {
            event.put("show_from", str);
        }
        if (str2 != null) {
            event.put("is_graphic_minidetail", str2);
        }
        if (aweme != null) {
            poiStruct = aweme.getPoiStruct();
        }
        LIZJ(event, aweme, poiStruct, eventType, jSONObject);
        PoiMobUtils.LJFF(new C1489940olZ(aweme), event, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0100 A[Catch: all -> 0x0180, TryCatch #0 {all -> 0x0180, blocks: (B:58:0x00f4, B:60:0x0100, B:62:0x0106, B:63:0x010e, B:65:0x0114, B:67:0x012a, B:69:0x0130, B:71:0x0136, B:72:0x013c, B:74:0x0140, B:76:0x0144, B:78:0x014c, B:80:0x0152, B:82:0x0158, B:84:0x016d, B:85:0x0173, B:86:0x0178), top: B:93:0x00f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @com.bytedance.event.tag.annotation.EventAssembler(targets = {"life_comment_entrance_show", "life_comment_entrance_click", "life_anchor_entrance_click", "life_anchor_entrance_show", "life_anchor_entrance_new_icon_show", "life_anchor_with_card_entrance_show", "anchor_entrance_show", "anchor_entrance_click", "general_show", "general_click"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void build(X.InterfaceC207680168l r13, @com.bytedance.event.tag.annotation.EventParams(name = "poi_view_model") com.ss.android.ugc.aweme.poi.anchor.poi.PoiViewModel r14, @com.bytedance.event.tag.annotation.EventParams(name = "poi_event_helper") X.C1029690cnE r15, @com.bytedance.event.tag.annotation.EventParams(name = "is_anchor_icon_change", optional = true) java.lang.Integer r16, @com.bytedance.event.tag.annotation.EventParams(name = "icon_click_area", optional = true) java.lang.String r17, @com.bytedance.event.tag.annotation.EventParams(name = "anchor_frame", optional = true) java.lang.String r18, @com.bytedance.event.tag.annotation.EventParams(name = "life_mall_deps", optional = true) X.C0CW3 r19) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.poi.event.AnchorEventBuilder.build(X.168l, com.ss.android.ugc.aweme.poi.anchor.poi.PoiViewModel, X.0cnE, java.lang.Integer, java.lang.String, java.lang.String, X.0CW3):void");
    }

    @EventAssembler(targets = {"life_anchor_tempo_card_analysis"})
    public final void build(InterfaceC207680168l event, @EventParams(name = "video_item_param") VideoItemParams videoItemParams, @EventParams(name = "multi_anchor_info_item") AnchorInfo anchorInfo, @EventParams(name = "status", optional = true) Integer num, @EventParams(name = "error_code", optional = true) Integer num2, @EventParams(name = "error_msg", optional = true) String str, @EventParams(name = "tempo_url", optional = true) String str2, @EventParams(name = "response", optional = true) String str3) {
        Aweme aweme;
        String eventType;
        JSONObject jSONObjectLJJIJIIJIL;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Unit unit = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
            eventType = videoItemParams.getEventType();
            jSONObjectLJJIJIIJIL = videoItemParams.LJJIJIIJIL();
        } else {
            aweme = null;
            eventType = null;
            jSONObjectLJJIJIIJIL = null;
        }
        if (num != null) {
            try {
                num.intValue();
                event.put("status", num);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.an.p.ev.anc3", "bu", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (aweme != null && aweme.getAid() != null) {
            event.put("aweme_id", aweme.getAid());
        }
        if (num2 != null) {
            num2.intValue();
            event.put("error_code", num2);
        }
        if (str != null) {
            event.put("error_msg", str);
        }
        if (str2 != null) {
            event.put("tempo_url", str2);
        }
        if (str3 != null) {
            event.put("response", str3);
            unit = Unit.INSTANCE;
        }
        Result.m1866constructorimpl(unit);
        LIZJ(event, aweme, C405200Fnv.LIZ(anchorInfo), eventType, jSONObjectLJJIJIIJIL);
    }

    @EventAssembler(targets = {"life_anchor_entrance_click", "life_anchor_entrance_show", "life_anchor_entrance_new_icon_show", "life_anchor_with_card_entrance_show", "anchor_entrance_show", "anchor_entrance_click", "general_show", "general_click"})
    public final void build(InterfaceC207680168l event, @EventParams(name = "video_item_param") VideoItemParams videoItemParams, @EventParams(name = "multi_anchor_info_item") AnchorInfo anchorInfo, @EventParams(name = "from_panel", optional = true) Boolean bool, @EventParams(name = "is_anchor_icon_change", optional = true) Integer num, @EventParams(name = "icon_click_area", optional = true) String str, @EventParams(name = "anchor_icon_type", optional = true) String str2, @EventParams(name = "anchor_frame", optional = true) String str3) {
        Aweme aweme;
        String eventType;
        JSONObject jSONObjectLJJIJIIJIL;
        String str4;
        Object obj;
        Unit unit;
        Map map;
        String string;
        JSONObject jSONObjectLIZ;
        String strOptString;
        PoiAnchorDataWrapper poiAnchorDataWrapper;
        Map<String, Object> data;
        Integer type;
        AnchorInfo anchorInfo2;
        Unit unit2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Aweme awemeM838clone = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
            eventType = videoItemParams.getEventType();
            jSONObjectLJJIJIIJIL = videoItemParams.LJJIJIIJIL();
        } else {
            aweme = null;
            eventType = null;
            jSONObjectLJJIJIIJIL = null;
        }
        if (str3 != null) {
            event.put("anchor_frame", str3);
        }
        String str5 = "";
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str4 = "";
        } else {
            str4 = "anchor_panel";
        }
        event.put("from_panel", str4);
        if (num != null) {
            try {
                event.put("is_anchor_icon_change", Integer.valueOf(num.intValue()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.an.p.ev.anc3", "bu", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (str == null) {
            unit2 = null;
        } else {
            event.put("icon_click_area", str);
            unit2 = Unit.INSTANCE;
        }
        Result.m1866constructorimpl(unit2);
        boolean z = true;
        if (Intrinsics.areEqual(str2, "card")) {
            try {
                event.put("anchor_icon_type", str2);
                if (aweme == null || (poiAnchorDataWrapper = aweme.getPoiAnchorDataWrapper()) == null || (data = poiAnchorDataWrapper.getData()) == null) {
                    obj = null;
                } else {
                    obj = data.get("card_info");
                }
                if ((obj instanceof Map) && (map = (Map) obj) != null && (string = FormatExtensionKtKt.getString(map, "laxin_banner_raw_data")) != null && string.length() > 0 && (jSONObjectLIZ = C1014680cP1.LIZ(string)) != null) {
                    event.put("banner_type", Integer.valueOf(jSONObjectLIZ.optInt("banner_type")));
                    JSONObject jSONObjectOptJSONObject = jSONObjectLIZ.optJSONObject(MiPushMessage.KEY_EXTRA);
                    if (jSONObjectOptJSONObject != null) {
                        strOptString = jSONObjectOptJSONObject.optString("banner_amount");
                    } else {
                        strOptString = null;
                    }
                    event.put("anchor_card_discount", strOptString);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.an.p.ev.anc3", "bu", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
        PoiStruct poiStructLIZ = C405200Fnv.LIZ(anchorInfo);
        LIZJ(event, aweme, poiStructLIZ, eventType, jSONObjectLJJIJIIJIL);
        if (aweme != null && (anchorInfo2 = aweme.getAnchorInfo()) != null) {
            type = anchorInfo2.getType();
        } else {
            type = null;
        }
        if (!Intrinsics.areEqual(type, anchorInfo.getType())) {
            String id = anchorInfo.getId();
            if (id != null) {
                str5 = id;
            }
            event.put("anchor_id", str5);
            if (aweme != null && (awemeM838clone = aweme.m838clone()) != null) {
                awemeM838clone.setAnchorInfo(anchorInfo);
                awemeM838clone.setPoiStruct(poiStructLIZ);
            }
            aweme = awemeM838clone;
        }
        if (poiStructLIZ == null) {
            z = false;
        }
        PoiMobUtils.LJFF(new C1489940olZ(aweme), event, z);
    }

    @EventAssembler(targets = {"life_comment_entrance_show", "life_comment_entrance_click", "life_anchor_entrance_click", "life_anchor_entrance_show", "life_anchor_entrance_new_icon_show", "general_show", "general_click"})
    public final void build(InterfaceC207680168l event, @EventParams(name = "aweme") Aweme aweme, @EventParams(name = "event_type") String eventType, @EventParams(name = "request_id", optional = true) JSONObject jSONObject, @EventParams(name = "show_from", optional = true) String str, @EventParams(name = "is_from_image_slide", optional = true) Boolean bool, @EventParams(name = "is_anchor_icon_change", optional = true) Integer num, @EventParams(name = "icon_click_area", optional = true) String str2, @EventParams(name = "is_from_feed_label", optional = true) String str3, @EventParams(name = "anchor_frame", optional = true) String str4) {
        Unit unit;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (str != null) {
            event.put("show_from", str);
        }
        if (str3 != null) {
            event.put("is_from_feed_label", str3);
        }
        if (str4 != null) {
            event.put("anchor_frame", str4);
        }
        if (num != null) {
            try {
                event.put("is_anchor_icon_change", Integer.valueOf(num.intValue()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.an.p.ev.anc3", "bu", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (str2 == null) {
            unit = null;
        } else {
            event.put("icon_click_area", str2);
            unit = Unit.INSTANCE;
        }
        Result.m1866constructorimpl(unit);
        LIZJ(event, aweme, aweme.getPoiStruct(), eventType, jSONObject);
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            event.put("enter_method", "from_pic_detail");
        }
        PoiMobUtils.LJFF(new C1489940olZ(aweme), event, true);
        ALog.d("AnchorEventBuilder", "event:" + event.getName() + ", content:" + event.toJson());
    }
}
