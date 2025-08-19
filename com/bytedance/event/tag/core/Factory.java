package com.bytedance.event.tag.core;

import X.C16EJ;
import Y.ACallableS429S0100000_42;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.event.tag.annotation.EventAssembler;
import com.bytedance.event.tag.annotation.EventParams;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.anchor.AnchorType;
import com.ss.android.ugc.aweme.poi.anchor.common.frequecycontrol.DefFrequencyControlManager;
import com.ss.android.ugc.aweme.poi.anchor.poi.event.AnchorEventBuilder;
import com.ss.android.ugc.aweme.poi.anchor.poi.event.AnchorEventBuilderV2;
import com.ss.android.ugc.aweme.poi.anchor.poi.event.CommentAnchorEventBuilder;
import com.ss.android.ugc.aweme.poi.anchor.poi.event.CommentAnchorEventBuilderV2;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSetting;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.poi.model.BubbleStruct;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.ugc.aweme.FeedComponentHideCtrl;
import defpackage.t5;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class Factory {
    public SendAction mAction;
    public final Map<String, LinkedList<IEventBuilder>> mCache = new HashMap();
    public boolean ready;

    public void _asmInject() {
        C16EJ c16ej = new C16EJ() { // from class: X.168i
            @Override // X.C16EJ
            public final boolean LIZ() {
                PoiVideoSetting.LIZ.getClass();
                return PoiVideoSetting.LIZ();
            }

            @EventAssembler(targets = {"life_comment_entrance_show", "life_comment_entrance_click", "life_anchor_entrance_click", "life_anchor_entrance_show", "general_show", "general_click"})
            public final void build(InterfaceC207680168l event, C207682168n deps) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(deps, "deps");
                build(event, deps.LIZ);
            }

            @EventAssembler(targets = {"life_comment_entrance_show", "life_comment_entrance_click", "life_anchor_entrance_click", "life_anchor_entrance_show", "general_show", "general_click"})
            public final void build(InterfaceC207680168l event, @EventParams(name = "poi_view_model") C207716169v vm) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(vm, "vm");
                build(event, vm.d);
            }

            @EventAssembler(targets = {"life_comment_entrance_show", "life_comment_entrance_click", "life_anchor_entrance_click", "life_anchor_entrance_show", "general_show", "general_click"})
            public final void build(InterfaceC207680168l event, @EventParams(name = "aweme") Aweme aweme) {
                IPoiService iPoiServiceLLJJJJLIIL;
                String strOptString;
                Long creativeId;
                Long creativeId2;
                String str;
                String logExtra;
                String logExtra2;
                Intrinsics.checkNotNullParameter(event, "event");
                if (aweme == null || !aweme.isAd() || AwemeRawAdExtensions.LIZIZ(aweme) == null || (iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL()) == null) {
                    return;
                }
                AnchorInfo anchorInfo = aweme.getAnchorInfo();
                if (anchorInfo != null && (logExtra2 = anchorInfo.getLogExtra()) != null) {
                    try {
                        strOptString = new JSONObject(logExtra2).optString("life_anchor_type");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.an.p.ev.ads15", "gancenso", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        Result.m1865boximpl(objCreateFailure);
                    }
                } else {
                    strOptString = null;
                }
                if (iPoiServiceLLJJJJLIIL.LJJLIIIJL(strOptString)) {
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    String str2 = "";
                    if (awemeRawAdLIZIZ == null || (creativeId = awemeRawAdLIZIZ.getCreativeId()) == null) {
                        creativeId = "";
                    }
                    event.put("value", creativeId);
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ2 == null || (creativeId2 = awemeRawAdLIZIZ2.getCreativeId()) == null) {
                        creativeId2 = "";
                    }
                    event.put("cid", creativeId2);
                    AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ3 != null && (logExtra = awemeRawAdLIZIZ3.getLogExtra()) != null) {
                        str2 = logExtra;
                    }
                    event.put("log_extra", str2);
                    AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ4 != null && awemeRawAdLIZIZ4.getSystemOrigin() == 1) {
                        str = "dou_plus";
                    } else {
                        str = "effective_ad";
                    }
                    event.put("is_other_channel", str);
                    event.put("event_time", Long.valueOf(System.currentTimeMillis() / 1000));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme:");
                sb.append(aweme.getAid());
                ALog.d("AdsAnchorEventBuilder", StringBuilderCache.release(sb));
            }
        };
        register("life_comment_entrance_show", c16ej);
        register("life_comment_entrance_click", c16ej);
        register("life_anchor_entrance_click", c16ej);
        register("life_anchor_entrance_show", c16ej);
        register("general_show", c16ej);
        register("general_click", c16ej);
        register("life_comment_entrance_show", c16ej);
        register("life_comment_entrance_click", c16ej);
        register("life_anchor_entrance_click", c16ej);
        register("life_anchor_entrance_show", c16ej);
        register("general_show", c16ej);
        register("general_click", c16ej);
        register("life_comment_entrance_show", c16ej);
        register("life_comment_entrance_click", c16ej);
        register("life_anchor_entrance_click", c16ej);
        register("life_anchor_entrance_show", c16ej);
        register("general_show", c16ej);
        register("general_click", c16ej);
        CommentAnchorEventBuilder commentAnchorEventBuilder = new CommentAnchorEventBuilder();
        register("life_comment_entrance_show", commentAnchorEventBuilder);
        register("life_comment_entrance_click", commentAnchorEventBuilder);
        register("anchor_entrance_show", new C16EJ() { // from class: X.168j
            @Override // X.C16EJ
            public final boolean LIZ() {
                PoiVideoSetting.LIZ.getClass();
                return PoiVideoSetting.LIZ();
            }

            @EventAssembler(targets = {"anchor_entrance_show"})
            public final void build(InterfaceC207680168l event, @EventParams(name = "poi_view_model") C207716169v vm) {
                String poiType;
                int i;
                int awemeType;
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(vm, "vm");
                String str = vm.e;
                if (!Intrinsics.areEqual(str, "homepage_fresh")) {
                    return;
                }
                int i2 = vm.g;
                int i3 = 1;
                if (i2 != 3 && i2 != 1) {
                    return;
                }
                PoiItemAnchorInfo poiItemAnchorInfoFl1 = vm.fl1();
                if (poiItemAnchorInfoFl1 != null) {
                    poiType = poiItemAnchorInfoFl1.getPoiType();
                } else {
                    poiType = null;
                }
                if (C0XWY.LIZ(poiType)) {
                    Aweme aweme = vm.d;
                    if (Intrinsics.areEqual("dual", C2401111IsM.LIZIZ.LLJILJILJ())) {
                        i = 6;
                    } else {
                        i3 = 0;
                        i = 0;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", str);
                    eventMapBuilderNewBuilder.appendParam("dual", i3);
                    if (aweme != null) {
                        awemeType = aweme.getAwemeType();
                    } else {
                        awemeType = -1;
                    }
                    eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
                    eventMapBuilderNewBuilder.appendParam("label_type", i);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("nearby_feed_distance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.poi.anchor.poi.event.NearbyAnchorEventBuilder", "com.ss.android.ugc.aweme.poi.anchor.poi.event.NearbyAnchorEventBuilder", "build", "(Lcom/bytedance/event/tag/core/BaseEvent;Lcom/ss/android/ugc/aweme/poi/anchor/poi/flavor/PoiFeedViewModel;)V", "0");
                }
                ALog.d("NearbyAnchorEventBuilder", "event:" + event.getName() + ", content:" + event.toJson());
            }
        });
        register("video_play", new C16EJ() { // from class: X.1692
            @Override // X.C16EJ
            public final boolean LIZ() {
                PoiVideoSetting.LIZ.getClass();
                return PoiVideoSetting.LIZ();
            }

            @EventAssembler(targets = {"video_play"})
            public final void build(InterfaceC207680168l event, @EventParams(name = "aweme") Aweme aweme) {
                PoiStruct poiStruct;
                PoiExtJsonStruct poiExtJsonStruct;
                PoiItemExtStruct poiItemExtStruct;
                PoiItemAnchorInfo poiItemAnchorInfo;
                Intrinsics.checkNotNullParameter(event, "event");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("enable:");
                sb.append(LIZ());
                ALog.d("event_video_play", StringBuilderCache.release(sb));
                String str = ProfileManager.VERSION;
                boolean z = false;
                if (aweme != null) {
                    if (aweme.isLifeItem) {
                        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
                        if (iPoiServiceLLJJJJLIIL != null && iPoiServiceLLJJJJLIIL.LLIZLLLIL(aweme)) {
                            event.put("has_life_anchor", "0");
                        } else {
                            event.put("has_life_anchor", ProfileManager.VERSION);
                        }
                    } else {
                        event.put("has_life_anchor", "0");
                    }
                    DefFrequencyControlManager defFrequencyControlManager = AnonymousClass1693.LIZ;
                    BubbleStruct bubbleStructLIZJ = C20773916As.LIZJ(aweme, true, false);
                    if (bubbleStructLIZJ != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("put the anchor_bubble_type: ");
                        sb2.append(bubbleStructLIZJ.getType());
                        ALog.d("event_video_play", StringBuilderCache.release(sb2));
                        event.put("anchor_bubble_type", String.valueOf(bubbleStructLIZJ.getType()));
                    }
                    FeedComponentHideCtrl feedComponentHideCtrl = aweme.feedComponentHideCtrl;
                    if (feedComponentHideCtrl != null && feedComponentHideCtrl.hideAnchor) {
                        z = true;
                    }
                } else {
                    event.put("has_life_anchor", GeckoXAdapter.INVALID_BUCKET_ID);
                }
                if (z) {
                    event.put("hide_anchor", ProfileManager.VERSION);
                } else {
                    event.put("hide_anchor", "0");
                }
                PoiMobUtils.LJFF(new C1489940olZ(aweme), event, true);
                if (aweme != null && (poiStruct = aweme.getPoiStruct()) != null && (poiExtJsonStruct = poiStruct.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) != null) {
                    if (!poiItemAnchorInfo.getHasMpSpu()) {
                        str = "0";
                    }
                    event.put("is_has_mp", str);
                }
            }
        });
        C16EJ c16ej2 = new C16EJ() { // from class: X.1696
            @Override // X.C16EJ
            public final boolean LIZ() {
                PoiVideoSetting.LIZ.getClass();
                return PoiVideoSetting.LIZ();
            }

            public static void LIZIZ(InterfaceC207680168l interfaceC207680168l, JSONObject jSONObject) {
                if (jSONObject == null) {
                    return;
                }
                try {
                    Iterator<String> itKeys = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        interfaceC207680168l.put(next, jSONObject.opt(next));
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.ev.anc62", "appoilex", "org/json/JSONException", ProfileManager.VERSION);
                    ALog.e("PoiExtension", "parse log extra failed", e);
                }
            }

            @EventAssembler(targets = {"add_label_btn_show"})
            public final void buildAddButtonShow(InterfaceC207680168l event, C1499210p0W data) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(data, "data");
                event.put("enter_from", data.LIZJ);
                event.put("business_type", Integer.valueOf(data.LIZ.getValue()));
                if (data.LIZ != AnchorType.Goods) {
                    return;
                }
                LIZIZ(event, data.LIZIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("event:");
                sb.append(event.getName());
                sb.append(", content:");
                sb.append(event.toJson());
                sb.append(", type:");
                sb.append(data.LIZ);
                ALog.d("AnchorPublishEventBuilder", StringBuilderCache.release(sb));
            }

            @EventAssembler(targets = {"add_label"})
            public final void buildAddLabel(InterfaceC207680168l event, C1499210p0W data) {
                C19517411Hl c19517411Hl;
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(data, "data");
                event.put("enter_from", data.LIZJ);
                event.put("business_type", Integer.valueOf(data.LIZ.getValue()));
                if (data.LIZ != AnchorType.Goods) {
                    return;
                }
                LIZIZ(event, data.LIZIZ);
                Pair<Long, C16XC> pair = C16B2.LIZ.LIZIZ;
                if (pair != null && (c19517411Hl = pair.getSecond().LJII) != null) {
                    event.put("author_type", c19517411Hl.LIZIZ);
                    event.put("life_account_id", c19517411Hl.LIZ);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("event:");
                    sb.append(event.getName());
                    sb.append(", content:");
                    sb.append(event.toJson());
                    sb.append(", type:");
                    sb.append(data.LIZ);
                    ALog.d("AnchorPublishEventBuilder", StringBuilderCache.release(sb));
                }
            }

            @EventAssembler(targets = {"should_show_label_entrance"})
            public final void buildShouldButtonShowEvent(InterfaceC207680168l event, C1499210p0W data) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(data, "data");
                event.put("enter_from", data.LIZJ);
                event.put("business_type", Integer.valueOf(data.LIZ.getValue()));
                if (data.LIZ != AnchorType.Goods) {
                    return;
                }
                LIZIZ(event, data.LIZIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("event:");
                sb.append(event.getName());
                sb.append(", content:");
                sb.append(event.toJson());
                sb.append(", type:");
                sb.append(data.LIZ);
                ALog.d("AnchorPublishEventBuilder", StringBuilderCache.release(sb));
            }
        };
        register("add_label", c16ej2);
        register("add_label_btn_show", c16ej2);
        register("should_show_label_entrance", c16ej2);
        register("video_client_show", new t5());
        CommentAnchorEventBuilderV2 commentAnchorEventBuilderV2 = new CommentAnchorEventBuilderV2();
        register("life_comment_entrance_show", commentAnchorEventBuilderV2);
        register("life_comment_entrance_click", commentAnchorEventBuilderV2);
        AnchorEventBuilder anchorEventBuilder = new AnchorEventBuilder();
        register("life_comment_entrance_show", anchorEventBuilder);
        register("life_comment_entrance_click", anchorEventBuilder);
        register("life_anchor_entrance_click", anchorEventBuilder);
        register("life_anchor_entrance_show", anchorEventBuilder);
        register("life_anchor_entrance_new_icon_show", anchorEventBuilder);
        register("general_show", anchorEventBuilder);
        register("general_click", anchorEventBuilder);
        register("anchor_entrance_show", anchorEventBuilder);
        register("anchor_entrance_click", anchorEventBuilder);
        register("general_show", anchorEventBuilder);
        register("general_click", anchorEventBuilder);
        register("life_anchor_entrance_click", anchorEventBuilder);
        register("life_anchor_entrance_show", anchorEventBuilder);
        register("life_anchor_entrance_new_icon_show", anchorEventBuilder);
        register("life_anchor_with_card_entrance_show", anchorEventBuilder);
        register("anchor_entrance_show", anchorEventBuilder);
        register("anchor_entrance_click", anchorEventBuilder);
        register("general_show", anchorEventBuilder);
        register("general_click", anchorEventBuilder);
        register("life_comment_entrance_show", anchorEventBuilder);
        register("life_comment_entrance_click", anchorEventBuilder);
        register("life_anchor_entrance_click", anchorEventBuilder);
        register("life_anchor_entrance_show", anchorEventBuilder);
        register("life_anchor_entrance_new_icon_show", anchorEventBuilder);
        register("life_anchor_with_card_entrance_show", anchorEventBuilder);
        register("anchor_entrance_show", anchorEventBuilder);
        register("anchor_entrance_click", anchorEventBuilder);
        register("general_show", anchorEventBuilder);
        register("general_click", anchorEventBuilder);
        register("feed_poi_anchor_slide", anchorEventBuilder);
        register("show_poi_tag", anchorEventBuilder);
        register("poi_anchor_bubble_show", anchorEventBuilder);
        register("show_poi_tag", anchorEventBuilder);
        register("life_anchor_tempo_card_analysis", anchorEventBuilder);
        register("general_show", anchorEventBuilder);
        register("general_click", anchorEventBuilder);
        AnchorEventBuilderV2 anchorEventBuilderV2 = new AnchorEventBuilderV2();
        register("life_anchor_entrance_click", anchorEventBuilderV2);
        register("life_anchor_entrance_show", anchorEventBuilderV2);
        register("life_anchor_entrance_new_icon_show", anchorEventBuilderV2);
        register("life_anchor_with_card_entrance_show", anchorEventBuilderV2);
        register("anchor_entrance_show", anchorEventBuilderV2);
        register("anchor_entrance_click", anchorEventBuilderV2);
        register("general_show", anchorEventBuilderV2);
        register("general_click", anchorEventBuilderV2);
        register("life_anchor_entrance_click", anchorEventBuilderV2);
        register("life_anchor_entrance_show", anchorEventBuilderV2);
        register("life_anchor_entrance_new_icon_show", anchorEventBuilderV2);
        register("general_show", anchorEventBuilderV2);
        register("general_click", anchorEventBuilderV2);
        register("show_poi_tag", anchorEventBuilderV2);
        register("show_poi_tag", anchorEventBuilderV2);
        register("publish_finish", new C16EJ() { // from class: X.16Wt
            @Override // X.C16EJ
            public final boolean LIZ() {
                PoiVideoSetting.LIZ.getClass();
                return PoiVideoSetting.LIZ();
            }

            /* JADX WARN: Removed duplicated region for block: B:107:0x019f  */
            /* JADX WARN: Removed duplicated region for block: B:115:0x01c7  */
            /* JADX WARN: Removed duplicated region for block: B:148:0x029a  */
            /* JADX WARN: Removed duplicated region for block: B:160:0x02c6  */
            /* JADX WARN: Removed duplicated region for block: B:195:0x03bf  */
            /* JADX WARN: Removed duplicated region for block: B:198:0x03c9  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x010a  */
            /* JADX WARN: Removed duplicated region for block: B:96:0x017c  */
            /* JADX WARN: Type inference failed for: r2v0, types: [X.168Y, X.168l, X.16Wu] */
            @com.bytedance.event.tag.annotation.EventAssembler(targets = {"publish_finish"})
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void build(X.InterfaceC207680168l r20, @com.bytedance.event.tag.annotation.EventParams(name = "publish_aweme_response") com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse r21, @com.bytedance.event.tag.annotation.EventParams(name = "publish_poi_model") com.ss.ugc.aweme.poi.POIModel r22, @com.bytedance.event.tag.annotation.EventParams(name = "publish_commerce_model") com.ss.ugc.aweme.commerce.CommerceModel r23) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1180
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20831216Wt.build(X.168l, com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse, com.ss.ugc.aweme.poi.POIModel, com.ss.ugc.aweme.commerce.CommerceModel):void");
            }
        });
        register("test", new C16EJ() { // from class: X.168o
            @EventAssembler(targets = {"test"})
            public final void build(C207684168p event, @EventParams(name = "hello") Object value) throws JSONException {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(value, "value");
                event.put("test_label", "event-tag");
            }
        });
        C16EJ c16ej3 = new C16EJ() { // from class: X.168m
            @Override // X.C16EJ
            public final boolean LIZ() {
                PoiVideoSetting.LIZ.getClass();
                return PoiVideoSetting.LIZ();
            }

            @EventAssembler(targets = {"cancel_favourite_video", "favourite_video"})
            public final void build(InterfaceC207680168l event, Aweme aweme) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                PoiMobUtils.LJFF(new C1489940olZ(aweme), event, true);
            }
        };
        register("cancel_favourite_video", c16ej3);
        register("favourite_video", c16ej3);
        C16EJ c16ej4 = new C16EJ() { // from class: X.168h
            /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x010a  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x0118  */
            @com.bytedance.event.tag.annotation.EventAssembler(targets = {"anchor_entrance_show", "anchor_entrance_click", "life_comment_entrance_show", "life_comment_entrance_click", "life_anchor_entrance_click", "life_anchor_entrance_show", "general_show", "general_click"})
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void build(X.InterfaceC207680168l r10, X.C1354850lFg r11) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 305
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C207676168h.build(X.168l, X.0lFg):void");
            }
        };
        register("anchor_entrance_show", c16ej4);
        register("anchor_entrance_click", c16ej4);
        register("life_comment_entrance_show", c16ej4);
        register("life_comment_entrance_click", c16ej4);
        register("life_anchor_entrance_click", c16ej4);
        register("life_anchor_entrance_show", c16ej4);
        register("general_show", c16ej4);
        register("general_click", c16ej4);
        register(new SendAction() { // from class: X.168k
            @Override // com.bytedance.event.tag.core.SendAction
            public final void send(InterfaceC207680168l event) {
                Intrinsics.checkNotNullParameter(event, "event");
                Task.call(new ACallableS429S0100000_42(event, 27), MobClickHelper.getExecutorService());
            }
        });
    }

    public void complete() {
        this.ready = true;
    }

    public SendAction getDefaultSender() {
        return this.mAction;
    }

    public boolean isReady() {
        return this.ready;
    }

    public void register(SendAction sendAction) {
        this.mAction = sendAction;
    }

    public List<IEventBuilder> get(String str) {
        LinkedList<IEventBuilder> linkedList = this.mCache.get(str);
        if (linkedList == null) {
            return Collections.emptyList();
        }
        return linkedList;
    }

    public void register(String str, IEventBuilder iEventBuilder) {
        if (!this.mCache.containsKey(str)) {
            this.mCache.put(str, new LinkedList<>());
        }
        LinkedList<IEventBuilder> linkedList = this.mCache.get(str);
        if (linkedList == null) {
            return;
        }
        linkedList.add(iEventBuilder);
    }
}
