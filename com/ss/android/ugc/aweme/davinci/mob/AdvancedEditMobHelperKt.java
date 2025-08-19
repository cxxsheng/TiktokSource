package com.ss.android.ugc.aweme.davinci.mob;

import X.C1G59;
import X.C711530Roq;
import X.C718060RzN;
import X.InterfaceC744940T3x;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS12S1210000_17;
import kotlin.jvm.internal.ALambdaS15S1110000_17;
import kotlin.jvm.internal.ALambdaS19S1101000_17;
import kotlin.jvm.internal.ALambdaS22S0000100_17;
import kotlin.jvm.internal.ALambdaS3S2110000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS87S0110000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS99S1200000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AdvancedEditMobHelperKt {
    public static int LIZ = 0;
    public static String LIZIZ = "";
    public static long LIZJ;
    public static long LIZLLL;

    public static final void LJIILLIIL(long j) {
        CreativeMonitorExperiment.LJII("acc_advanced_edit_add_audio_clip_duration", new ALambdaS22S0000100_17(j, 0));
    }

    public static final void LJIJ(long j) {
        CreativeMonitorExperiment.LJII("acc_advanced_edit_add_transition_duration", new ALambdaS22S0000100_17(j, 1));
    }

    public static final void LJJ(long j) {
        CreativeMonitorExperiment.LJII("acc_advanced_edit_delete_audio_clip_duration", new ALambdaS22S0000100_17(j, 3));
    }

    public static final void LJJI(long j) {
        CreativeMonitorExperiment.LJII("acc_advanced_edit_delete_video_clip_duration", new ALambdaS22S0000100_17(j, 4));
    }

    public static final void LJJIIZ(long j) {
        CreativeMonitorExperiment.LJII("acc_advanced_edit_split_video_clip_duration", new ALambdaS22S0000100_17(j, 5));
    }

    public static final void LJFF(InterfaceC744940T3x publishEditModel) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        CreativeMonitorExperiment.LJII("auto_sync_soundtrack", new ALambdaS901S0100000_17(publishEditModel, 52));
    }

    public static final void LJIJJ(InterfaceC744940T3x publishEditModel) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        CreativeMonitorExperiment.LJII("click_video_trim", new ALambdaS901S0100000_17(publishEditModel, 53));
    }

    public static final void LJJIL(final String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        final boolean z = true;
        final Integer num = null;
        CreativeMonitorExperiment.LJII("add_music_audio", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt$mobAddMusicAudio$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                Integer num2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", !z ? 1 : 0);
                creativeMobEvent.appendParam("error_msg", errorMsg);
                if (!z && (num2 = num) != null) {
                    creativeMobEvent.appendParam("error_code", num2.intValue());
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJJJ(InterfaceC744940T3x publishEditModel) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        CreativeMonitorExperiment.LJII("cancel_range", new ALambdaS901S0100000_17(publishEditModel, 54));
    }

    public static final void LJJJI(InterfaceC744940T3x publishEditModel) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        CreativeMonitorExperiment.LJII("adjust_range", new ALambdaS901S0100000_17(publishEditModel, 55));
    }

    public static final EventMapBuilder LJJIJIIJIL(InterfaceC744940T3x interfaceC744940T3x) {
        String str;
        Intrinsics.checkNotNullParameter(interfaceC744940T3x, "<this>");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", interfaceC744940T3x.getEditContextModel().getCreationId());
        eventMapBuilderNewBuilder.appendParam("shoot_way", interfaceC744940T3x.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("draft_id", interfaceC744940T3x.getEditReportModel().getDraftId());
        eventMapBuilderNewBuilder.appendParam("content_type", interfaceC744940T3x.Cj(false));
        eventMapBuilderNewBuilder.appendParam("content_source", interfaceC744940T3x.getContentSource());
        if (interfaceC744940T3x.fs()) {
            str = "sync_on";
        } else if (interfaceC744940T3x.Sq()) {
            str = "sync_off";
        } else {
            str = "none";
        }
        eventMapBuilderNewBuilder.appendParam("sync_mode", str);
        eventMapBuilderNewBuilder.appendParam("is_draft", interfaceC744940T3x.Vr() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_sync_page", LIZ);
        return eventMapBuilderNewBuilder;
    }

    public static final void LJJIZ(final Function1 function1) {
        final long jCurrentTimeMillis = System.currentTimeMillis() - LIZJ;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - LIZLLL;
        CreativeMonitorExperiment.LJII("performance_first_frame", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt$mobAdvancedEditorFirstFrame$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("cost_time", jCurrentTimeMillis);
                Function1<EventMapBuilder, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(creativeMobEvent);
                }
                return Unit.INSTANCE;
            }
        });
        CreativeMonitorExperiment.LJII("performance_first_frame_ve", new ALambdaS22S0000100_17(jCurrentTimeMillis2, 6));
        C718060RzN c718060RzN = C718060RzN.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobAdvancedEditorFirstFrame: fistFrameTime ==> ");
        sb.append(jCurrentTimeMillis);
        sb.append(" firstVeFrameTime: ===> ");
        sb.append(jCurrentTimeMillis2);
        C1G59.LJIILIIL(c718060RzN, StringBuilderCache.release(sb));
    }

    public static final void LIZ(InterfaceC744940T3x publishEditModel, Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("add_audio", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) 8));
    }

    public static final void LIZLLL(InterfaceC744940T3x publishEditModel, Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("apply_entire", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) 14));
    }

    public static final void LJI(InterfaceC744940T3x publishEditModel, Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("cancel_fade", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) 15));
    }

    public static final void LJII(InterfaceC744940T3x publishEditModel, Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("cancel_speed_mode", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) 16));
    }

    public static final void LJIIIIZZ(InterfaceC744940T3x videoPublishEditModel, Map<String, String> nleEventMap) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        Intrinsics.checkNotNullParameter(nleEventMap, "nleEventMap");
        CreativeMonitorExperiment.LJII("cancel_transfer_effect", new ALambdaS490S0200000_17(videoPublishEditModel, (InterfaceC744940T3x) nleEventMap, (Map<String, String>) 17));
    }

    public static final void LJIIIZ(InterfaceC744940T3x publishEditModel, Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("cancel_volume_setting", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) 18));
    }

    public static final void LJIIJ(InterfaceC744940T3x publishEditModel, boolean z) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        CreativeMonitorExperiment.LJII("change_sync_mode", new ALambdaS87S0110000_17(publishEditModel, z, 1));
    }

    public static final void LJIIJJI(InterfaceC744940T3x publishEditModel, Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("choose_fade_value", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) 19));
    }

    public static final void LJIIL(InterfaceC744940T3x publishEditModel, Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("choose_speed_value", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) 20));
    }

    public static final void LJIILJJIL(InterfaceC744940T3x publishEditModel, Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("choose_volume_value", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) 21));
    }

    public static final void LJIIZILJ(InterfaceC744940T3x publishEditModel, Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("add_material", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) 22));
    }

    public static final void LJIJJLI(InterfaceC744940T3x publishEditModel, Map<String, String> nleEventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(nleEventMap, "nleEventMap");
        CreativeMonitorExperiment.LJII("cancel_backward", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) nleEventMap, (Map<String, String>) 23));
    }

    public static final void LJIL(InterfaceC744940T3x publishEditModel, Map<String, String> nleEventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(nleEventMap, "nleEventMap");
        CreativeMonitorExperiment.LJII("edit_clip_delete", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) nleEventMap, (Map<String, String>) 24));
    }

    public static final void LJJIFFI(InterfaceC744940T3x publishEditModel, Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("edit_speed", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) 25));
    }

    public static final void LJJII(InterfaceC744940T3x publishEditModel, Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("edit_volume", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) 26));
    }

    public static final void LJJIIJ(InterfaceC744940T3x publishEditModel, Map<String, String> nleEventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(nleEventMap, "nleEventMap");
        CreativeMonitorExperiment.LJII("play_backward", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) nleEventMap, (Map<String, String>) 27));
    }

    public static final void LJJIIJZLJL(InterfaceC744940T3x publishEditModel, Map<String, String> nleEventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(nleEventMap, "nleEventMap");
        CreativeMonitorExperiment.LJII("spin_canvas", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) nleEventMap, (Map<String, String>) 28));
    }

    public static final void LJJIJ(InterfaceC744940T3x publishEditModel, Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("click_trim_cancel", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) 31));
    }

    public static final void LJJIJIIJI(InterfaceC744940T3x publishEditModel, Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("click_trim_complete", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) 32));
    }

    public static final void LJJIJIL(InterfaceC744940T3x publishEditModel, Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("confirm_material", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) 33));
    }

    public static final void LJJJIL(InterfaceC744940T3x publishEditModel, Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("click_full_screen", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) 34));
    }

    public static final void LJJJJ(InterfaceC744940T3x publishEditModel, Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("preview_item", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) 35));
    }

    public static final void LJJJJIZL(InterfaceC744940T3x publishEditModel, int i) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        CreativeMonitorExperiment.LJII("save_range", new ALambdaS19S1101000_17(publishEditModel, "icon", i, 0));
    }

    public static final void LJJJJJ(InterfaceC744940T3x publishEditModel, Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("select_range", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) 38));
    }

    public static final void LJJJJL(InterfaceC744940T3x publishEditModel, Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("pre_unselect_music", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) 39));
    }

    public static final void LJJJJLI(InterfaceC744940T3x publishEditModel, Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("save_fade", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) 40));
    }

    public static final void LJJJJLL(InterfaceC744940T3x publishEditModel, Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("save_speed_mode", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) 41));
    }

    public static final void LJJJJZI(InterfaceC744940T3x publishEditModel, Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("save_volume_setting", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) 42));
    }

    public static final void LJJJLIIL(InterfaceC744940T3x publishEditModel, Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("divide_material", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) 43));
    }

    public static final void LJJJLL(InterfaceC744940T3x publishEditModel, Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("divide_material_success", new ALambdaS490S0200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) 44));
    }

    public static final void LJJJLZIJ(final String enterMethod, final String musicSelectedFrom) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(musicSelectedFrom, "musicSelectedFrom");
        CreativeMonitorExperiment.LJII("unselect_music", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt$unSelectMusic$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(TuplesKt.to("enter_method", enterMethod), TuplesKt.to("music_selected_from", musicSelectedFrom)));
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LIZJ(CreationData creationData, EventMapBuilder eventMapBuilder) {
        int i;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        C711530Roq mediaCount = creationData.getEditorData().getMediaCount();
        Pair pair = new Pair(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        eventMapBuilder.appendParam("creation_id", creationData.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("shoot_way", creationData.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("content_type", CreationReviewerExtKt.LJJIL(creationData));
        eventMapBuilder.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(creationData));
        int i2 = 0;
        if (iIntValue + iIntValue2 > 1) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilder.appendParam("is_multi_content", i);
        eventMapBuilder.appendParam("pic_cnt", iIntValue2);
        eventMapBuilder.appendParam("enter_from", "video_edit_page");
        eventMapBuilder.appendParam("is_sync_page", LIZ);
        eventMapBuilder.appendParam("is_draft", Boolean.valueOf(creationData.fromDraft()));
        if (iIntValue2 > 0 && iIntValue > 0) {
            i2 = 1;
        }
        eventMapBuilder.appendParam("mix_type", i2);
    }

    public static final void LJJJJJL(final int i, final int i2, final String musicId) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        CreativeMonitorExperiment.LJII("advanced_editor_beat_error", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt$mobSyncError$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", i);
                creativeMobEvent.appendParam("music_id", musicId);
                if (i != 0) {
                    creativeMobEvent.appendParam("error_code", i2);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LIZIZ(InterfaceC744940T3x publishEditModel, Map eventMap, String musicId) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        CreativeMonitorExperiment.LJII("adjust_fade", new ALambdaS99S1200000_17(publishEditModel, (InterfaceC744940T3x) eventMap, (Map<String, String>) musicId, (String) 1));
    }

    public static final void LJIILL(CreationData creationData, String enterFrom, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("edit_adjustment_deleted", new ALambdaS15S1110000_17(creationData, enterFrom, z, 0));
    }

    public static final void LJJJJI(final int i, final String errorMsg, final long j, final Integer num) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        CreativeMonitorExperiment.LJII("reverse_video", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt$mobReverseVideo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                Integer num2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", i);
                creativeMobEvent.appendParam("error_msg", errorMsg);
                creativeMobEvent.appendParam("cost_time", j);
                if (i == 1 && (num2 = num) != null) {
                    creativeMobEvent.appendParam("error_code", num2.intValue());
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJIILIIL(final InterfaceC744940T3x publishEditModel, final float f, final String transferId, final Map nleEventMap) {
        Intrinsics.checkNotNullParameter(transferId, "transferId");
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(nleEventMap, "nleEventMap");
        CreativeMonitorExperiment.LJII("choose_transfer_effect_duration", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt$chooseTransferDuration$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                EventMapBuilder eventMapBuilderLJJIJIIJIL = AdvancedEditMobHelperKt.LJJIJIIJIL(publishEditModel);
                eventMapBuilderLJJIJIIJIL.appendParam("transfer_effect_duration", Float.valueOf(f));
                eventMapBuilderLJJIJIIJIL.appendParam("transfer_effect_id", transferId);
                eventMapBuilderLJJIJIIJIL.appendParam(nleEventMap);
                creativeMobEvent.appendParam(eventMapBuilderLJJIJIIJIL.builder());
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJIJI(CreationData creationData, String featureName, String enterFrom, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("click_edit_adjustment", new ALambdaS3S2110000_17(creationData, featureName, enterFrom, z, 1));
    }

    public static final void LJJIII(CreationData creationData, String tabName, String enterFrom, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("change_filter_adjustment_tab", new ALambdaS3S2110000_17(creationData, tabName, enterFrom, z, 2));
    }

    public static final void LJJIIZI(boolean z, InterfaceC744940T3x publishEditModel, String tabName, Map nleEventMap) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(nleEventMap, "nleEventMap");
        CreativeMonitorExperiment.LJII("click_transfer_tab", new ALambdaS12S1210000_17(z, (boolean) publishEditModel, (InterfaceC744940T3x) tabName, (String) nleEventMap, (Map<String, String>) 0));
    }

    public static final void LJJIJL(final long j, final String errorMsg, final Integer num, final boolean z) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        CreativeMonitorExperiment.LJII("download_transition_effect_item", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt$downloadTransitionEffectItem$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                Integer num2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", !z ? 1 : 0);
                creativeMobEvent.appendParam("error_msg", errorMsg);
                creativeMobEvent.appendParam("cost_time", j);
                if (!z && (num2 = num) != null) {
                    creativeMobEvent.appendParam("error_code", num2.intValue());
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJJIJLIJ(final long j, final String errorMsg, final Integer num, final boolean z) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        CreativeMonitorExperiment.LJII("load_transition_effect_list", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt$loadTransitionEffectList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                Integer num2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("status", !z ? 1 : 0);
                creativeMobEvent.appendParam("error_msg", errorMsg);
                creativeMobEvent.appendParam("cost_time", j);
                if (!z && (num2 = num) != null) {
                    creativeMobEvent.appendParam("error_code", num2.intValue());
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJJJJZ(final boolean z, final boolean z2, final InterfaceC744940T3x videoPublishEditModel, final Map nleEventMap, final String str, final Float f) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        Intrinsics.checkNotNullParameter(nleEventMap, "nleEventMap");
        CreativeMonitorExperiment.LJII("save_transfer_effect", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt$saveTransfer$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                if (z) {
                    str2 = "icon";
                } else {
                    str2 = "blank";
                }
                boolean z3 = z2;
                EventMapBuilder eventMapBuilderLJJIJIIJIL = AdvancedEditMobHelperKt.LJJIJIIJIL(videoPublishEditModel);
                eventMapBuilderLJJIJIIJIL.appendParam("save_type", str2);
                eventMapBuilderLJJIJIIJIL.appendParam("is_none", z3 ? 1 : 0);
                eventMapBuilderLJJIJIIJIL.appendParam(nleEventMap);
                String str3 = str;
                Float f2 = f;
                if (str3 != null && str3.length() != 0) {
                    eventMapBuilderLJJIJIIJIL.appendParam("transfer_effect_id", str3);
                }
                if (f2 != null) {
                    eventMapBuilderLJJIJIIJIL.appendParam("transfer_effect_duration", f2);
                }
                creativeMobEvent.appendParam(eventMapBuilderLJJIJIIJIL.builder());
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJJJZ(final CreationData creationData, final String featureName, final int i, final int i2, final String enterFrom, final boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("change_edit_adjustment_value", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt$updateAdjustmentItem$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                AdvancedEditMobHelperKt.LIZJ(creationData, creativeMobEvent);
                creativeMobEvent.appendParam("feature_name", featureName);
                creativeMobEvent.appendParam("before_value", i);
                creativeMobEvent.appendParam("after_value", i2);
                creativeMobEvent.appendParam("enter_from", enterFrom);
                if (Intrinsics.areEqual(enterFrom, "clip_edit_page")) {
                    creativeMobEvent.appendParam("is_segmented_edit", z ? 1 : 0);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static final void LJ(final boolean z, final boolean z2, final InterfaceC744940T3x videoPublishEditModel, final String str, final Map nleEventMap, final String tabName, final Float f) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        Intrinsics.checkNotNullParameter(nleEventMap, "nleEventMap");
        CreativeMonitorExperiment.LJII("click_transfer_effect", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt$applyTransfer$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                boolean z3 = z;
                boolean z4 = z2;
                EventMapBuilder eventMapBuilderLJJIJIIJIL = AdvancedEditMobHelperKt.LJJIJIIJIL(videoPublishEditModel);
                eventMapBuilderLJJIJIIJIL.appendParam("is_auto", z3 ? 1 : 0);
                eventMapBuilderLJJIJIIJIL.appendParam("tab_name", tabName);
                eventMapBuilderLJJIJIIJIL.appendParam("is_none", z4 ? 1 : 0);
                eventMapBuilderLJJIJIIJIL.appendParam(nleEventMap);
                String str2 = str;
                Float f2 = f;
                if (str2 != null && str2.length() != 0) {
                    eventMapBuilderLJJIJIIJIL.appendParam("transfer_effect_id", str2);
                }
                if (f2 != null) {
                    eventMapBuilderLJJIJIIJIL.appendParam("transfer_effect_duration", f2);
                }
                creativeMobEvent.appendParam(eventMapBuilderLJJIJIIJIL.builder());
                return Unit.INSTANCE;
            }
        });
    }
}
