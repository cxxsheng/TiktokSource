package com.ss.android.ugc.aweme.tools.infini.subtitle.mob;

import X.C0T70;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleMobExtKt;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SlotsType;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS11S3100000_17;
import kotlin.jvm.internal.ALambdaS121S0101000_17;
import kotlin.jvm.internal.ALambdaS12S1210000_17;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.ALambdaS15S1110000_17;
import kotlin.jvm.internal.ALambdaS1S0320000_17;
import kotlin.jvm.internal.ALambdaS1S2121000_17;
import kotlin.jvm.internal.ALambdaS1S2210000_17;
import kotlin.jvm.internal.ALambdaS3S2110000_17;
import kotlin.jvm.internal.ALambdaS4S1111000_17;
import kotlin.jvm.internal.ALambdaS6S2101000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniSubtitleMobKt {
    public static final void LJJI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("retry_auto_subtitle", new ALambdaS901S0100000_17(creationData, 655));
    }

    public static final void LJJIIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("edit_text", new ALambdaS901S0100000_17(creationData, 656));
    }

    public static final EventMapBuilder LIZ(CreationData creationData) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_edit_page");
        eventMapBuilderNewBuilder.appendParam("shoot_way", creationData.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("creation_id", creationData.getEditContextModel().getCreationId());
        eventMapBuilderNewBuilder.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(creationData));
        eventMapBuilderNewBuilder.appendParam("content_type", CreationReviewerExtKt.LJJIL(creationData));
        eventMapBuilderNewBuilder.appendParam("is_draft", Boolean.valueOf(creationData.fromDraft()));
        eventMapBuilderNewBuilder.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(creationData));
        eventMapBuilderNewBuilder.appendParam("mix_type", CreationReviewerExtKt.LJJLIIIJJI(creationData));
        eventMapBuilderNewBuilder.appendParam("is_sync_page", 0);
        return eventMapBuilderNewBuilder;
    }

    public static final void LJJIIZI(final long j, final String style) {
        Intrinsics.checkNotNullParameter(style, "style");
        CreativeMonitorExperiment.LJII("subtitle_template_load", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt$mobTemplateLoadDuration$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("style", style);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJIIJ(CreationData creationData, int i) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("select_text_color", new ALambdaS121S0101000_17(creationData, i, 22));
    }

    public static final void LJIIJJI(CreationData creationData, String font) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(font, "font");
        CreativeMonitorExperiment.LJII("select_text_font", new ALambdaS142S1100000_17(creationData, font, 49));
    }

    public static final void LJIIL(CreationData creationData, int i) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("select_text_style", new ALambdaS121S0101000_17(creationData, i, 23));
    }

    public static final void LJIILIIL(CreationData creationData, String str) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("auto_subtitle_again", new ALambdaS142S1100000_17(creationData, str, 50));
    }

    public static final void LJIILJJIL(CreationData creationData, String str) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("cancel_subtitle_recognition", new ALambdaS142S1100000_17(creationData, str, 51));
    }

    public static final void LJIILLIIL(CreationData creationData, String enterMethod) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("cancel_subtitle_index", new ALambdaS142S1100000_17(creationData, enterMethod, 52));
    }

    public static final void LJIIZILJ(CreationData creationData, String enterMethod) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("change_subtitle_index", new ALambdaS142S1100000_17(creationData, enterMethod, 53));
    }

    public static final void LJIJJ(CreationData creationData, String str) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_exit_subtitle", new ALambdaS142S1100000_17(creationData, str, 54));
    }

    public static final void LJIJJLI(CreationData creationData, String str) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("keep_auto_subtitle", new ALambdaS142S1100000_17(creationData, str, 55));
    }

    public static final void LJIL(CreationData creationData, String str) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("auto_subtitle_popup", new ALambdaS142S1100000_17(creationData, str, 56));
    }

    public static final void LJFF(final int i, final int i2, final long j) {
        CreativeMonitorExperiment.LJII("face_detect_cost_time", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt$mobDetectFaceInfoTime$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("image_count", i);
                creativeMobEvent.appendParam("sentences_count", i2);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJII(final long j, final String style, final boolean z) {
        Intrinsics.checkNotNullParameter(style, "style");
        CreativeMonitorExperiment.LJII("intelligent_pack", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt$mobIntelligentPack$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("success", z ? 1 : 0);
                creativeMobEvent.appendParam("style", style);
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LIZJ(CreationData creationData, String recognitionStatus, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(recognitionStatus, "recognitionStatus");
        CreativeMonitorExperiment.LJII("audio_track_selection_show", new ALambdaS15S1110000_17(creationData, z, recognitionStatus, 9));
    }

    public static final void LJIILL(CreationData creationData, String str, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("cancel_auto_subtitle", new ALambdaS15S1110000_17(creationData, str, z, 10));
    }

    public static final void LJIJ(CreationData creationData, String str, String str2) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("click_style_entrance", new ALambdaS3S2110000_17(creationData, str2, str, true, 6));
    }

    public static final void LJJIFFI(CreationData creationData, String str, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("save_subtitle", new ALambdaS15S1110000_17(creationData, z, str, 11));
    }

    public static final void LJI(CreationData creationData, int i, boolean z, String str) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("exit_auto_subtitle_page", new ALambdaS4S1111000_17(creationData, i, z, str, 2));
    }

    public static final void LJIJI(CreationData creationData, String enterMethod, String str, String str2) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("enter_edit_subtitle", new ALambdaS11S3100000_17(creationData, str2, enterMethod, str, 4));
    }

    public static final void LJJ(CreationData creationData, String enterMethod, String str, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("preview_subtitle", new ALambdaS3S2110000_17(creationData, str, z, enterMethod, 7));
    }

    public static final void LJJIII(CreationData creationData, int i, String effectId, String effectName) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(effectName, "effectName");
        CreativeMonitorExperiment.LJII("use_subtitle_template", new ALambdaS6S2101000_17(creationData, effectId, effectName, i, 2));
    }

    public static final void LJJIIJ(CreationData creationData, int i, String effectId, String effectName) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(effectName, "effectName");
        CreativeMonitorExperiment.LJII("subtitle_template_show", new ALambdaS6S2101000_17(creationData, effectId, effectName, i, 3));
    }

    public static final void LJJIIJZLJL(CreationData creationData, String enterMethod, String str, String enterFrom) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("text_delete", new ALambdaS11S3100000_17(creationData, enterFrom, enterMethod, str, 5));
    }

    public static final void LJJIJIIJI(CreationData creationData, String str, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("subtitle_to_mandarin_show", new ALambdaS12S1210000_17(creationData, str, num, z, 4));
    }

    public static final void LJJIJIIJIL(CreationData creationData, boolean z, Integer num, boolean z2, Long l) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("subtitle_to_mandarin_end", new ALambdaS1S0320000_17(creationData, z, num, z2, l, 1));
    }

    public static final void LIZIZ(CreationData creationData, boolean z, String recognitionStatus, String enterMethod, SlotsType slotsType) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(recognitionStatus, "recognitionStatus");
        Intrinsics.checkNotNullParameter(slotsType, "slotsType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("audio_track_selection_click", new ALambdaS1S2210000_17(creationData, z, enterMethod, recognitionStatus, slotsType, 1));
    }

    public static final void LJ(CreationData creationData, boolean z, String recognitionStatus, String enterMethod, SlotsType slotsType) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(recognitionStatus, "recognitionStatus");
        Intrinsics.checkNotNullParameter(slotsType, "slotsType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("click_subtitle_recognition", new ALambdaS1S2210000_17(creationData, z, enterMethod, recognitionStatus, slotsType, 2));
    }

    public static final void LJIIIZ(final CreationData creationData, final boolean z, final SlotsType slotsType, final String effectId, final String effectName, final int i) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(effectName, "effectName");
        Intrinsics.checkNotNullParameter(slotsType, "slotsType");
        CreativeMonitorExperiment.LJII("select_subtitle_template", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt$mobSelectSubtitleTemplate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ(creationData);
                if (z) {
                    str = "clip_edit_page";
                } else {
                    str = "video_edit_page";
                }
                eventMapBuilderLIZ.appendParam("enter_from", str);
                String strName = slotsType.name();
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = strName.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                eventMapBuilderLIZ.appendParam("track_type", lowerCase);
                eventMapBuilderLIZ.appendParam("mv_id", effectId);
                eventMapBuilderLIZ.appendParam("effect_name", effectName);
                eventMapBuilderLIZ.appendParam("subtitle_cnt", i);
                creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJJII(CreationData creationData, String str, int i, String str2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("save_edit_subtitle", new ALambdaS1S2121000_17(creationData, str2, i, str, z, z2, 1));
    }

    public static final void LJJIJ(CreationData creationData, String str, int i, String str2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("subtitle_to_mandarin_click", new ALambdaS1S2121000_17(creationData, str, i, z, str2, z2, 2));
    }

    public static final void LJIIIIZZ(final CreationData creationData, final boolean z, final long j, final long j2, final long j3, final long j4) {
        final long j5;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (j4 != 0) {
            j5 = j4 - j;
        } else {
            j5 = j3 - j;
        }
        CreativeMonitorExperiment.LJII("modern_auto_caption_track", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt$mobModernAutoCaptionTrack$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                boolean z2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ(creationData);
                eventMapBuilderLIZ.appendParam("is_use_template", Boolean.valueOf(z));
                eventMapBuilderLIZ.appendParam("request_template_time", j2 - j);
                eventMapBuilderLIZ.appendParam("add_subtitles_time", j3 - j2);
                long j6 = j4;
                long j7 = j6 - j3;
                if (j6 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    eventMapBuilderLIZ.appendParam("add_text_template_time", j7);
                    Intrinsics.checkNotNull(eventMapBuilderLIZ);
                }
                eventMapBuilderLIZ.appendParam("total_time", j5);
                creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LIZLLL(final String str, final String loadStatus, final String str2, final CreationData creationData, final int i, final String stage, final Integer num, final String str3) {
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Iterator<Long> it = SubtitleMobExtKt.LJFF.iterator();
        final long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += it.next().longValue();
        }
        CreativeMonitorExperiment.LJII("auto_subtitle_end", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt$mobAutoSubtitleEnd$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ(creationData);
                String str4 = str3;
                C0T70.LIZIZ(eventMapBuilderLIZ, "enter_from", str4, StringExtKt.isNotNullOrEmpty(str4));
                eventMapBuilderLIZ.appendParam("video_duration", i);
                eventMapBuilderLIZ.appendParam("load_time", System.currentTimeMillis() - SubtitleMobExtKt.LIZ);
                eventMapBuilderLIZ.appendParam("load_status", loadStatus);
                eventMapBuilderLIZ.appendParam("action_type", SubtitleMobExtKt.LIZIZ);
                eventMapBuilderLIZ.appendParam(PushMessageHelper.ERROR_TYPE, str2);
                eventMapBuilderLIZ.appendParam("error_stage", stage);
                eventMapBuilderLIZ.appendParam("extract_audio_duration", SubtitleMobExtKt.LIZJ - SubtitleMobExtKt.LIZ);
                eventMapBuilderLIZ.appendParam("upload_audio_duration", SubtitleMobExtKt.LIZLLL - SubtitleMobExtKt.LIZJ);
                eventMapBuilderLIZ.appendParam("request_subtitle_num", SubtitleMobExtKt.LJ);
                eventMapBuilderLIZ.appendParam("request_subtitle_times", jLongValue);
                String str5 = str;
                Integer num2 = num;
                eventMapBuilderLIZ.appendParam("language", str5);
                if (num2 != null) {
                    eventMapBuilderLIZ.appendParam("subtitle_cnt", num2.intValue());
                }
                creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
                return Unit.INSTANCE;
            }
        });
    }
}
