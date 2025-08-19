package com.ss.android.ugc.aweme.text;

import X.C740080Stn;
import X.C744300T1l;
import X.InterfaceC744940T3x;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.nativetext.NativeTextContentData;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniNativeTextData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.HashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS33S2100000_9;
import kotlin.jvm.internal.ALambdaS4S3000000_16;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class NativeTextMobHelper {
    public static final HashSet<String> LIZ = new HashSet<>();
    public static final C740080Stn LIZIZ = new C740080Stn(0);

    public static void LIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("add_hashtag_trending_word", new ALambdaS67S1000000_16(enterFrom, 34));
    }

    public static void LIZLLL(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("click_at_entrance", new ALambdaS67S1000000_16(enterFrom, 35));
    }

    public static void LJ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("click_tag_entrance", new ALambdaS67S1000000_16(enterFrom, 36));
    }

    public static void LJFF(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        CreativeMonitorExperiment.LJII("click_text_entrance", new ALambdaS893S0100000_9(shortVideoContext, 695));
    }

    public static void LJI(CreationData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (LIZIZ.LIZ != 0) {
            CreativeMonitorExperiment.LJII("enter_edit_text_mode", new ALambdaS901S0100000_17(data, 270));
        }
    }

    public static void LJIIIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("input_text", new ALambdaS67S1000000_16(enterFrom, 37));
    }

    public static void LIZJ(EventMapBuilder builder, InterfaceC744940T3x provider) {
        int length;
        Long lValueOf;
        NativeTextTemplateModel templateItem;
        String name;
        NativeTextTemplateModel templateItem2;
        NativeTextContentData textContent;
        List<String> contentOfEachLine;
        String strLJIIZILJ;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(provider, "provider");
        boolean zMl = provider.ml();
        builder.appendParam("is_native_text", zMl ? 1 : 0);
        if (zMl) {
            InfiniNativeTextData infiniNativeTextData = provider.to();
            if (infiniNativeTextData != null && (textContent = infiniNativeTextData.getTextContent()) != null && (contentOfEachLine = textContent.getContentOfEachLine()) != null && (strLJIIZILJ = C744300T1l.LJIIZILJ(contentOfEachLine)) != null) {
                length = strLJIIZILJ.length();
            } else {
                length = 0;
            }
            builder.appendParam("native_text_length", length);
            InfiniNativeTextData infiniNativeTextData2 = provider.to();
            String str = "";
            if (infiniNativeTextData2 == null || (templateItem2 = infiniNativeTextData2.getTemplateItem()) == null) {
                lValueOf = "";
            } else {
                lValueOf = Long.valueOf(templateItem2.getTemplateId());
            }
            builder.appendParam("native_text_template_id", lValueOf);
            InfiniNativeTextData infiniNativeTextData3 = provider.to();
            if (infiniNativeTextData3 != null && infiniNativeTextData3.getTemplateItem() != null) {
                InfiniNativeTextData infiniNativeTextData4 = provider.to();
                if (infiniNativeTextData4 != null && (templateItem = infiniNativeTextData4.getTemplateItem()) != null && (name = templateItem.getName()) != null) {
                    str = name;
                }
            } else {
                str = "custom";
            }
            builder.appendParam("native_text_template_name", str);
        }
    }

    public static void LJIIJJI(final long j, final String id, final boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        CreativeMonitorExperiment.LJII("switch_native_text_template", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.text.NativeTextMobHelper$switchTemplate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("template_id", id);
                creativeMobEvent.appendParam("use_cache", Boolean.valueOf(z));
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZIZ(CreationData data, String id, String name) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        CreativeMonitorExperiment.LJII("native_text_template_click", new ALambdaS33S2100000_9(data, id, name, 22));
    }

    public static void LJII(String enterFrom, String shootWay, String creationId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        CreativeMonitorExperiment.LJII("enter_simplified_text_editor_page", new ALambdaS4S3000000_16(creationId, shootWay, enterFrom, 3));
    }

    public static void LJIIJ(CreationData data, String id, String name) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        HashSet<String> hashSet = LIZ;
        if (hashSet.contains(name)) {
            return;
        }
        hashSet.add(name);
        CreativeMonitorExperiment.LJII("native_text_template_show", new ALambdaS33S2100000_9(data, id, name, 23));
    }

    public static void LJIIIIZZ(final long j, final long j2, final long j3, final String id, final String str, final int i, final boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        CreativeMonitorExperiment.LJII("fetch_text_template", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.text.NativeTextMobHelper$fetchTextTemplate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("total_duration", j);
                creativeMobEvent.appendParam("request_duration", j2);
                creativeMobEvent.appendParam("download_duration", j3);
                creativeMobEvent.appendParam("template_id", id);
                creativeMobEvent.appendParam("count", 1);
                creativeMobEvent.appendParam("success", Boolean.valueOf(z));
                String str2 = str;
                if (str2 == null) {
                    str2 = "";
                }
                creativeMobEvent.appendParam("failed_reason", str2);
                creativeMobEvent.appendParam("text_num", i);
                return Unit.INSTANCE;
            }
        });
    }
}
