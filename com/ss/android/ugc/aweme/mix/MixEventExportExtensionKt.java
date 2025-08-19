package com.ss.android.ugc.aweme.mix;

import X.C1693080u3D;
import X.C1693090u3E;
import X.C1694890u68;
import X.C1697090u9g;
import X.C1699130uCy;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.PreviewConfig;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MixEventExportExtensionKt {
    public static final void LIZIZ(EventMapBuilder eventMapBuilder, MixStruct mixStruct) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (mixStruct != null && C1694890u68.LIZJ(mixStruct)) {
            eventMapBuilder.appendParam("mix_id", mixStruct.mixId);
            eventMapBuilder.appendParam("mix_name", mixStruct.mixName);
            eventMapBuilder.appendParam("mix_category", "compilation");
        }
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, Aweme aweme, MixStruct mixStruct, int i) {
        int i2;
        String str;
        MixStruct mixInfo;
        if ((i & 1) != 0) {
            aweme = null;
        }
        if ((i & 2) != 0) {
            if (aweme != null) {
                mixStruct = aweme.getMixInfo();
            } else {
                mixStruct = null;
            }
        }
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (mixStruct != null) {
            if (C1699130uCy.LJII(mixStruct)) {
                eventMapBuilder.appendParam("mix_sub_type", mixStruct.getSubType());
            }
            eventMapBuilder.appendParam("mix_type", mixStruct.mixType);
            eventMapBuilder.appendParam("inner_type", mixStruct.innerType);
            if (aweme != null && (mixInfo = aweme.getMixInfo()) != null) {
                i2 = mixInfo.mixPicType;
            } else {
                i2 = mixStruct.mixPicType;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    str = UGCMonitor.TYPE_VIDEO;
                } else {
                    str = "picture";
                }
            } else {
                str = "video_pic_mix";
            }
            eventMapBuilder.appendParam("mix_pic_type", str);
        }
    }

    public static final void LIZJ(Aweme aweme, Integer num, String str, String str2, String str3, String str4) {
        String string;
        String strValueOf;
        String strValueOf2;
        String strValueOf3;
        Long lValueOf;
        Long lValueOf2;
        long j;
        MixStruct mixInfo;
        String str5;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Pair[] pairArr = new Pair[5];
        int i = 0;
        pairArr[0] = TuplesKt.to("enter_from", str);
        pairArr[1] = TuplesKt.to("compilation_id", str2);
        pairArr[2] = TuplesKt.to("group_id", str3);
        MixStruct mixInfo2 = null;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        pairArr[3] = TuplesKt.to("mix_type", string);
        pairArr[4] = TuplesKt.to("click_moment", str4);
        eventMapBuilderNewBuilder.appendParam(MapsKt__MapsKt.hashMapOf(pairArr));
        LIZ(eventMapBuilderNewBuilder, aweme, null, 2);
        if (aweme != null && (mixInfo = aweme.getMixInfo()) != null) {
            if (C1694890u68.LIZJ(mixInfo)) {
                eventMapBuilderNewBuilder.appendParam("compilation_name", mixInfo.mixName);
                eventMapBuilderNewBuilder.appendParam("payment_status", aweme.getSeriesPaidStatus());
                eventMapBuilderNewBuilder.appendParam("mix_id", mixInfo.mixId);
                eventMapBuilderNewBuilder.appendParam("mix_name", mixInfo.mixName);
                eventMapBuilderNewBuilder.appendParam("mix_category", "compilation");
            }
            if (C1699130uCy.LJFF(mixInfo)) {
                str5 = ProfileManager.VERSION;
            } else {
                str5 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_contain_vipvideo", str5);
        }
        AdAppendLogUtils.LJIIIIZZ().LJI(aweme, eventMapBuilderNewBuilder);
        if (C1693080u3D.LIZLLL(aweme)) {
            if (C1693090u3E.LJIIIZ(aweme) && !C1693090u3E.LJIIJ(aweme)) {
                PreviewConfig previewConfigLIZIZ = C1693090u3E.LIZIZ(aweme);
                if (previewConfigLIZIZ != null) {
                    lValueOf = Long.valueOf(previewConfigLIZIZ.startTime / 1000);
                } else {
                    lValueOf = null;
                }
                strValueOf = String.valueOf(lValueOf);
                PreviewConfig previewConfigLIZIZ2 = C1693090u3E.LIZIZ(aweme);
                if (previewConfigLIZIZ2 != null) {
                    lValueOf2 = Long.valueOf(previewConfigLIZIZ2.endTime / 1000);
                } else {
                    lValueOf2 = null;
                }
                strValueOf3 = String.valueOf(lValueOf2);
                PreviewConfig previewConfigLIZIZ3 = C1693090u3E.LIZIZ(aweme);
                long j2 = 0;
                if (previewConfigLIZIZ3 != null) {
                    j = previewConfigLIZIZ3.endTime;
                } else {
                    j = 0;
                }
                PreviewConfig previewConfigLIZIZ4 = C1693090u3E.LIZIZ(aweme);
                if (previewConfigLIZIZ4 != null) {
                    j2 = previewConfigLIZIZ4.startTime;
                }
                strValueOf2 = String.valueOf((j - j2) / 1000);
                i = 1;
            } else {
                strValueOf = "";
                strValueOf2 = "";
                strValueOf3 = "";
            }
            eventMapBuilderNewBuilder.appendParam("is_trailer", i);
            eventMapBuilderNewBuilder.appendParam("try_starttime", strValueOf);
            eventMapBuilderNewBuilder.appendParam("try_endtime", strValueOf3);
            eventMapBuilderNewBuilder.appendParam("trytime", strValueOf2);
        }
        if (aweme != null) {
            mixInfo2 = aweme.getMixInfo();
        }
        eventMapBuilderNewBuilder.appendParam("is_playlet_compilation", C1699130uCy.LJIJ(mixInfo2) ? 1 : 0);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Map<String, String> mapLJII = C1697090u9g.LJII(str, "compilation_bar_click", MapsKt__MapsKt.emptyMap(), aweme, null, Boolean.FALSE);
        if (mapLJII != null) {
            mapBuilder.putAll(mapLJII);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("compilation_bar_click", mapBuilder, "com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt", "com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt", "compilationBarClickEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static final void LIZLLL(String str, String str2, String str3, Bundle bundle, HashMap<String, String> map, MixStruct mixStruct) {
        int i;
        String str4;
        String str5;
        String string;
        String string2;
        String string3;
        String string4;
        String gameContentCollectionId;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        HashMap map2;
        if (str2 == null) {
            return;
        }
        if (mixStruct != null) {
            i = mixStruct.mixPicType;
        } else {
            i = 0;
        }
        if (i != 1) {
            if (i != 2) {
                str4 = UGCMonitor.TYPE_VIDEO;
            } else {
                str4 = "picture";
            }
        } else {
            str4 = "video_pic_mix";
        }
        if (mixStruct != null && C1699130uCy.LJIIL(mixStruct)) {
            str5 = "share_playlist";
        } else {
            str5 = "share_compilation";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Pair[] pairArr = new Pair[11];
        pairArr[0] = TuplesKt.to("enter_from", str);
        pairArr[1] = TuplesKt.to("compilation_id", str2);
        pairArr[2] = TuplesKt.to("author_id", str3);
        Serializable serializable = null;
        if (bundle != null) {
            string = bundle.getString("previous_page");
        } else {
            string = null;
        }
        pairArr[3] = TuplesKt.to("previous_page", string);
        if (bundle != null) {
            string2 = bundle.getString("mix_type");
        } else {
            string2 = null;
        }
        pairArr[4] = TuplesKt.to("mix_type", string2);
        if (bundle != null) {
            string3 = bundle.getString("pre_compilation_id");
        } else {
            string3 = null;
        }
        pairArr[5] = TuplesKt.to("pre_compilation_id", string3);
        pairArr[6] = TuplesKt.to("mix_pic_type", str4);
        if (bundle != null) {
            string4 = bundle.getString("compilation_enter_method");
        } else {
            string4 = null;
        }
        pairArr[7] = TuplesKt.to("compilation_enter_method", string4);
        pairArr[8] = TuplesKt.to("playlist_id", str2);
        if (mixStruct != null) {
            gameContentCollectionId = mixStruct.getGameContentCollectionId();
        } else {
            gameContentCollectionId = null;
        }
        pairArr[9] = TuplesKt.to("game_content_collection_id", gameContentCollectionId);
        if (bundle == null || (string5 = bundle.getString("is_landscape_status")) == null) {
            string5 = "0";
        }
        pairArr[10] = TuplesKt.to("is_landscape_status", string5);
        eventMapBuilderNewBuilder.appendParam(MapsKt__MapsKt.hashMapOf(pairArr));
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        if (bundle != null) {
            string6 = bundle.getString("log_pb");
        } else {
            string6 = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", string6);
        if (bundle != null) {
            string7 = bundle.getString("compilation_play_scene");
        } else {
            string7 = null;
        }
        if (string7 != null) {
            eventMapBuilderNewBuilder.appendParam("compilation_play_scene", string7);
            eventMapBuilderNewBuilder.appendParam("feed_group_id", bundle.getString("feed_group_id"));
            eventMapBuilderNewBuilder.appendParam("feed_author_id", bundle.getString("feed_author_id"));
        } else if (!Intrinsics.areEqual(str, "homepage_hot")) {
            if (bundle != null) {
                string8 = bundle.getString("feed_group_id");
            } else {
                string8 = null;
            }
            eventMapBuilderNewBuilder.appendParam("feed_group_id", string8);
            if (bundle != null) {
                string9 = bundle.getString("feed_author_id");
            } else {
                string9 = null;
            }
            eventMapBuilderNewBuilder.appendParam("feed_author_id", string9);
        }
        if (bundle != null) {
            string10 = bundle.getString("mix_sub_type");
        } else {
            string10 = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(string10)) {
            eventMapBuilderNewBuilder.appendParam("mix_sub_type", string10);
        }
        if (bundle != null) {
            serializable = bundle.getSerializable("log_extra");
        }
        if ((serializable instanceof HashMap) && (map2 = (HashMap) serializable) != null) {
            for (Map.Entry entry : map2.entrySet()) {
                if (!Intrinsics.areEqual(entry.getKey(), "enter_method")) {
                    eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
                }
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str5, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt", "com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt", "shareCompilationEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Ljava/util/HashMap;Lcom/ss/android/ugc/aweme/feed/model/MixStruct;)V", ProfileManager.VERSION);
    }

    public static void compilationSelectionPanelShowEvent$default(Aweme aweme, boolean z, String str, String str2, String str3, Integer num, MixStruct mixStruct, String str4, Map map, int i, Object obj) {
        String str5;
        String string;
        String str6;
        String string2;
        String str7 = str4;
        MixStruct mixInfo = mixStruct;
        if ((i & 64) != 0) {
            if (aweme != null) {
                mixInfo = aweme.getMixInfo();
            } else {
                mixInfo = null;
            }
        }
        if ((i & 128) != 0) {
            str7 = null;
        }
        if ((i & 256) != 0) {
            map = null;
        }
        if (z) {
            str5 = "compilation_selection_panel_show";
        } else {
            str5 = "compilation_selection_panel_cancel";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("enter_from", str);
        pairArr[1] = TuplesKt.to("enter_method", str2);
        pairArr[2] = TuplesKt.to("compilation_id", str3);
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        pairArr[3] = TuplesKt.to("mix_type", string);
        pairArr[4] = TuplesKt.to("previous_page", str7);
        eventMapBuilderNewBuilder.appendParam(MapsKt__MapsKt.hashMapOf(pairArr));
        LIZIZ(eventMapBuilderNewBuilder, mixInfo);
        LIZ(eventMapBuilderNewBuilder, null, mixInfo, 1);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (!Intrinsics.areEqual(entry.getKey(), "enter_method") && !Intrinsics.areEqual(entry.getKey(), "mix_sub_type")) {
                    eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
                }
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str5, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt", "com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt", "compilationSelectionPanelShowEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/ss/android/ugc/aweme/feed/model/MixStruct;Ljava/lang/String;Ljava/util/Map;)V", ProfileManager.VERSION);
        if (z) {
            str6 = "selection_panel_show";
        } else {
            str6 = "selection_panel_cancel";
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        Pair[] pairArr2 = new Pair[5];
        pairArr2[0] = TuplesKt.to("enter_from", str);
        pairArr2[1] = TuplesKt.to("enter_method", str2);
        pairArr2[2] = TuplesKt.to("compilation_id", str3);
        if (num != null) {
            string2 = num.toString();
        } else {
            string2 = null;
        }
        pairArr2[3] = TuplesKt.to("mix_type", string2);
        pairArr2[4] = TuplesKt.to("previous_page", str7);
        eventMapBuilderNewBuilder2.appendParam(MapsKt__MapsKt.hashMapOf(pairArr2));
        LIZIZ(eventMapBuilderNewBuilder2, mixInfo);
        LIZ(eventMapBuilderNewBuilder2, null, mixInfo, 1);
        if (map != null) {
            for (Map.Entry entry2 : map.entrySet()) {
                if (!Intrinsics.areEqual(entry2.getKey(), "enter_method") && !Intrinsics.areEqual(entry2.getKey(), "mix_sub_type")) {
                    eventMapBuilderNewBuilder2.appendParam((String) entry2.getKey(), entry2.getValue());
                }
            }
        }
        C1697090u9g.LJIILJJIL(str, str6, eventMapBuilderNewBuilder2.builder(), aweme, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(java.lang.String r14, java.lang.String r15, java.lang.String r16, com.ss.android.ugc.aweme.feed.model.Aweme r17, java.lang.String r18, java.lang.String r19, com.ss.android.ugc.aweme.feed.model.MixStruct r20, java.lang.Integer r21, java.lang.String r22, java.lang.Long r23, java.lang.String r24, java.lang.String r25, java.util.Map r26, int r27) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt.LJ(java.lang.String, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.feed.model.MixStruct, java.lang.Integer, java.lang.String, java.lang.Long, java.lang.String, java.lang.String, java.util.Map, int):void");
    }
}
