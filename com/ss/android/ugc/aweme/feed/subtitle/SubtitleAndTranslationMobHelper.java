package com.ss.android.ugc.aweme.feed.subtitle;

import X.C09C6;
import X.C23646098f;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ClaInfo;
import com.ss.ugc.aweme.SubtitleItem;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SubtitleAndTranslationMobHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(426));
    public static final Map<String, C09C6> LIZIZ = new LinkedHashMap();

    public static long LIZ(String str) {
        C09C6 c09c6;
        long j = 0;
        if (str == null) {
            return 0L;
        }
        if (C23646098f.LIZ() && (c09c6 = (C09C6) ((LinkedHashMap) LIZIZ).get(str)) != null) {
            c09c6.LIZIZ += System.currentTimeMillis() - c09c6.LIZ;
        }
        Map<String, C09C6> map = LIZIZ;
        C09C6 c09c62 = (C09C6) ((LinkedHashMap) map).get(str);
        if (c09c62 != null) {
            j = c09c62.LIZIZ;
        }
        map.remove(str);
        return j;
    }

    public static void LIZJ(long j, String str) {
        ClaInfo claInfo;
        List<SubtitleItem> list;
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Aweme awemeById = ((IAwemeService) value).getAwemeById(str);
        if (str != null && awemeById != null && (claInfo = awemeById.claInfo) != null && (list = claInfo.list) != null && (!list.isEmpty())) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) LIZIZ;
            Object c09c6 = linkedHashMap.get(str);
            if (c09c6 == null) {
                c09c6 = new C09C6();
                linkedHashMap.put(str, c09c6);
            }
            ((C09C6) c09c6).LIZ = j;
        }
    }

    public static void LIZIZ(int i, Aweme aweme, String enterFrom, boolean z) {
        String aid;
        String str;
        String aid2;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (aweme != null && (aid2 = aweme.getAid()) != null) {
            if (z) {
                LinkedHashMap linkedHashMap = (LinkedHashMap) LIZIZ;
                Object c09c6 = linkedHashMap.get(aid2);
                if (c09c6 == null) {
                    c09c6 = new C09C6();
                    linkedHashMap.put(aid2, c09c6);
                }
                ((C09C6) c09c6).LIZ = System.currentTimeMillis();
            } else {
                C09C6 c09c62 = (C09C6) ((LinkedHashMap) LIZIZ).get(aid2);
                if (c09c62 != null) {
                    c09c62.LIZIZ += System.currentTimeMillis() - c09c62.LIZ;
                }
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        String authorUid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("enter_method", "on_off_setting");
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        eventMapBuilderNewBuilder.appendParam("to_status", str);
        eventMapBuilderNewBuilder.appendParam("from_language", i);
        eventMapBuilderNewBuilder.appendParam("to_language", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trans_subtitle_function", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationMobHelper", "com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationMobHelper", "mobSubtitleStatusChange", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;ZI)V", "0");
    }
}
