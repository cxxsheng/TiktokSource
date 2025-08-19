package com.ss.android.ugc.gamora.editor.cutsame.helper;

import X.InterfaceC1377840lql;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS0S1201101_16;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CutSameMobHelper implements InterfaceC1377840lql {
    public final VideoPublishEditModel LIZ;
    public final Function0<String> LIZIZ;
    public final String LIZJ;
    public final Lazy LIZLLL;

    @Override // X.InterfaceC1377840lql
    public final void LJIILIIL(int i, long j, Long l) {
    }

    @Override // X.InterfaceC1377840lql
    public final void LJIILL(long j) {
    }

    @Override // X.InterfaceC1377840lql
    public final void LJIJJ() {
    }

    @Override // X.InterfaceC1377840lql
    public final String getEnterMethod() {
        return this.LIZIZ.invoke();
    }

    @Override // X.InterfaceC1377840lql
    public final void LIZJ() {
        if (!this.LIZ.fromDraft()) {
            CreativeMonitorExperiment.LJII("tools_album_auto_film_performance_cutsame", AFLambdaS375S0000000_18.get$arr$(348));
        }
    }

    @Override // X.InterfaceC1377840lql
    public final void LIZ(Long l) {
        LJJIII("edit_mv_time_window", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l))));
    }

    @Override // X.InterfaceC1377840lql
    public final void LIZIZ(Long l) {
        LJJIII("select_mv_text", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l))));
    }

    @Override // X.InterfaceC1377840lql
    public final void LIZLLL(Long l) {
        LJJIII("edit_mv_text", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l))));
    }

    @Override // X.InterfaceC1377840lql
    public final void LJ(Long l) {
        LJJIII("cancel_mv_text", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l))));
    }

    @Override // X.InterfaceC1377840lql
    public final void LJI(Long l) {
        LJJIII("edit_mv_material", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l))));
    }

    @Override // X.InterfaceC1377840lql
    public final void LJII(Long l) {
        LJJIII("cancel_mv_single_material", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l))));
    }

    @Override // X.InterfaceC1377840lql
    public final void LJIIIZ(Long l) {
        LJJIII("save_mv_text", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l))));
    }

    @Override // X.InterfaceC1377840lql
    public final void LJIIJ(Long l) {
        LJJIII("edit_mv_pic", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l))));
    }

    @Override // X.InterfaceC1377840lql
    public final void LJIIL(Long l) {
        LJJIII("cancel_template", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l))));
    }

    @Override // X.InterfaceC1377840lql
    public final void LJIILJJIL(Long l) {
        LJJIII("save_mv_single_material", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l))));
    }

    @Override // X.InterfaceC1377840lql
    public final void LJIILLIIL(Long l) {
        LJJIII("cancel_mv_material", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l))));
    }

    @Override // X.InterfaceC1377840lql
    public final void LJIJI(Long l) {
        LJJIII("complete_mv_text", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l))));
    }

    @Override // X.InterfaceC1377840lql
    public final void LJIJJLI(Long l) {
        LJJIII("enter_template_preview_page", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l))));
    }

    @Override // X.InterfaceC1377840lql
    public final void LJIL(Long l) {
        LJJIII("save_mv_material", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l))));
    }

    @Override // X.InterfaceC1377840lql
    public final void LJJI(Long l) {
        LJJIII("replace_mv_material", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l))));
    }

    @Override // X.InterfaceC1377840lql
    public final void LJJIFFI(Long l) {
        LJJIII("click_mv_material_entrance", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l))));
    }

    @Override // X.InterfaceC1377840lql
    public final void LJJII(Long l) {
        LJJIII("click_mv_text_entrance", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l))));
    }

    public CutSameMobHelper(VideoPublishEditModel mModel, Function0<String> enterMethod) {
        String str;
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = mModel;
        this.LIZIZ = enterMethod;
        this.LIZJ = "";
        int smartVideoType = mModel.getSmartVideoType();
        if (smartVideoType != 0) {
            if (smartVideoType != 3) {
                str = "ai_upload";
            } else {
                str = "smart_mv";
            }
        } else {
            str = "jianying_mv";
        }
        this.LIZJ = str;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 930));
    }

    @Override // X.InterfaceC1377840lql
    public final void LJFF(int i, Long l) {
        LJJIII("cancel_mv_edit", MapsKt__MapsKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l)), TuplesKt.to("mv_index", String.valueOf(i))));
    }

    @Override // X.InterfaceC1377840lql
    public final void LJIIIIZZ(int i, Long l) {
        LJJIII("save_mv_edit", MapsKt__MapsKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l)), TuplesKt.to("mv_index", String.valueOf(i))));
    }

    public final void LJJIII(String str, Map<String, String> map) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_edit_page");
        String shootWay = this.LIZ.getEditReportModel().getShootWay();
        String str2 = "";
        if (shootWay == null) {
            shootWay = "";
        }
        eventMapBuilderNewBuilder.appendParam("shoot_way", shootWay);
        eventMapBuilderNewBuilder.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ(this.LIZ));
        eventMapBuilderNewBuilder.appendParam("content_type", this.LIZJ);
        String creationId = this.LIZ.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        eventMapBuilderNewBuilder.appendParam("creation_id", creationId);
        String str3 = this.LIZ.aiUploadEntrance;
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("ai_upload_entrance", str3);
        eventMapBuilderNewBuilder.appendParam("is_multi_content", MobUtilsKt.LJJJJLL(this.LIZ));
        eventMapBuilderNewBuilder.appendParam("pic_cnt", MobUtilsKt.LJJLIIIJ(this.LIZ).getSecond().intValue());
        eventMapBuilderNewBuilder.appendParam("video_cnt", MobUtilsKt.LJJLIIIJ(this.LIZ).getFirst().intValue());
        eventMapBuilderNewBuilder.appendParam("mv_source", (String) this.LIZLLL.getValue());
        eventMapBuilderNewBuilder.appendParam("mv_type", "jianying_mv");
        eventMapBuilderNewBuilder.appendParam(map);
        if (VideoPublishEditModelExtKt.LJLJL(this.LIZ)) {
            eventMapBuilderNewBuilder.appendParam("enter_method", this.LIZIZ.invoke());
        }
        if (this.LIZ.getSmartVideoType() == 2 && this.LIZ.getSmartVideoExtra() != null) {
            String str4 = this.LIZ.getSmartVideoExtra().get("mv_request_id");
            if (str4 == null) {
                str4 = "";
            }
            eventMapBuilderNewBuilder.appendParam("mv_request_id", str4);
        }
        if (this.LIZ.getSmartVideoType() == 3 && this.LIZ.getSmartVideoExtra() != null) {
            String str5 = this.LIZ.getSmartVideoExtra().get("single_song_music_id");
            if (str5 != null) {
                str2 = str5;
            }
            eventMapBuilderNewBuilder.appendParam("single_song_music_id", str2);
            eventMapBuilderNewBuilder.appendParam("music_id", this.LIZ.musicId);
        }
        if (this.LIZ.getCutSameEditData().isMusicBeatTemplate()) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            MobUtilsKt.LJJIFFI(eventMapBuilderNewBuilder, this.LIZ.getCutSameEditData());
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        final Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        CreativeMonitorExperiment.LJII(str, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.editor.cutsame.helper.CutSameMobHelper$baseMobBuilder$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(mapBuilder);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC1377840lql
    public final void LJIIZILJ(int i, Long l, String meta) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        LJJIII("select_mv_template", MapsKt__MapsKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l)), TuplesKt.to("mv_index", String.valueOf(i)), TuplesKt.to("recommend_reason", meta)));
    }

    @Override // X.InterfaceC1377840lql
    public final void LJIJ(int i, Long l, String meta) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        LJJIII("show_mv_template", MapsKt__MapsKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l)), TuplesKt.to("mv_index", String.valueOf(i)), TuplesKt.to("recommend_reason", meta)));
    }

    @Override // X.InterfaceC1377840lql
    public final void LJJ(int i, long j, Long l, String meta) {
        String str;
        Intrinsics.checkNotNullParameter(meta, "meta");
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("mv_id", String.valueOf(l));
        pairArr[1] = TuplesKt.to("mv_index", String.valueOf(i));
        pairArr[2] = TuplesKt.to("recommend_reason", meta);
        if (i == 0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[3] = TuplesKt.to("is_auto_play", str);
        LJJIII("mv_template_play", MapsKt__MapsKt.mapOf(pairArr));
    }

    @Override // X.InterfaceC1377840lql
    public final void LJIIJJI(Long l, float f, int i, String message, long j) {
        Intrinsics.checkNotNullParameter(message, "message");
        CreativeMonitorExperiment.LJII("smart_video_import_template_finish", new ALambdaS0S1201101_16(this, l, f, j, i, message, 1));
    }
}
