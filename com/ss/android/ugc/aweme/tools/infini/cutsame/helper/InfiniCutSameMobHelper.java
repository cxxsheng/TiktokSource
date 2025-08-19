package com.ss.android.ugc.aweme.tools.infini.cutsame.helper;

import X.InterfaceC1377840lql;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvThemeCreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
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
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class InfiniCutSameMobHelper implements InterfaceC1377840lql {
    public final CreationData LIZ;
    public final Function0<String> LIZIZ;
    public final String LIZJ;
    public Long LIZLLL;
    public Long LJ;
    public Integer LJFF;
    public boolean LJI;
    public long LJII;
    public final Lazy LJIIIIZZ;

    @Override // X.InterfaceC1377840lql
    public final String getEnterMethod() {
        return this.LIZIZ.invoke();
    }

    @Override // X.InterfaceC1377840lql
    public final void LIZJ() {
        if (!this.LIZ.fromDraft()) {
            CreativeMonitorExperiment.LJII("tools_album_auto_film_performance_cutsame", AFLambdaS375S0000000_18.get$arr$(218));
        }
    }

    @Override // X.InterfaceC1377840lql
    public final void LJIJJ() {
        Long l = this.LIZLLL;
        if (l != null) {
            long jLongValue = l.longValue();
            Long l2 = this.LJ;
            if (l2 != null) {
                LJJIII("mv_template_play_time", MapsKt__MapsKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l2.longValue())), TuplesKt.to("mv_index", String.valueOf(this.LJFF)), TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - jLongValue)), TuplesKt.to("all_duration", String.valueOf(this.LJII))));
            }
        }
    }

    @Override // X.InterfaceC1377840lql
    public final void LJIILL(long j) {
        this.LJII = j;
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

    public InfiniCutSameMobHelper(CreationData mModel, Function0<String> enterMethod) {
        String str;
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = mModel;
        this.LIZIZ = enterMethod;
        this.LIZJ = "";
        this.LJI = true;
        int iLJLJI = CreationReviewerExtKt.LJLJI(mModel);
        if (iLJLJI != 0) {
            if (iLJLJI != 3) {
                str = "ai_upload";
            } else {
                str = "smart_mv";
            }
        } else {
            str = "jianying_mv";
        }
        this.LIZJ = str;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 496));
    }

    @Override // X.InterfaceC1377840lql
    public final void LJFF(int i, Long l) {
        LJJIII("cancel_mv_edit", MapsKt__MapsKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l)), TuplesKt.to("mv_index", String.valueOf(i))));
        LJIJJ();
    }

    @Override // X.InterfaceC1377840lql
    public final void LJIIIIZZ(int i, Long l) {
        LJJIII("save_mv_edit", MapsKt__MapsKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l)), TuplesKt.to("mv_index", String.valueOf(i))));
        LJIJJ();
    }

    public final void LJJIII(String str, Map<String, String> map) {
        String aiUploadEntrance;
        String plusIconType;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_edit_page");
        String shootWay = this.LIZ.getEditReportModel().getShootWay();
        String str2 = "";
        if (shootWay == null) {
            shootWay = "";
        }
        eventMapBuilderNewBuilder.appendParam("shoot_way", shootWay);
        eventMapBuilderNewBuilder.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(this.LIZ));
        eventMapBuilderNewBuilder.appendParam("content_type", this.LIZJ);
        String creationId = this.LIZ.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        eventMapBuilderNewBuilder.appendParam("creation_id", creationId);
        MvThemeCreationData mvThemeCreationData = this.LIZ.getMvThemeCreationData();
        if (mvThemeCreationData == null || (aiUploadEntrance = mvThemeCreationData.getAiUploadEntrance()) == null) {
            aiUploadEntrance = "";
        }
        eventMapBuilderNewBuilder.appendParam("ai_upload_entrance", aiUploadEntrance);
        eventMapBuilderNewBuilder.appendParam("pic_cnt", this.LIZ.getEditorData().getMediaCount().LIZIZ);
        eventMapBuilderNewBuilder.appendParam("video_cnt", this.LIZ.getEditorData().getMediaCount().LIZ);
        eventMapBuilderNewBuilder.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(this.LIZ));
        eventMapBuilderNewBuilder.appendParam("mv_source", (String) this.LJIIIIZZ.getValue());
        eventMapBuilderNewBuilder.appendParam("mv_type", "jianying_mv");
        eventMapBuilderNewBuilder.appendParam(map);
        if (CreationReviewerExtKt.v(this.LIZ)) {
            eventMapBuilderNewBuilder.appendParam("enter_method", this.LIZIZ.invoke());
        }
        if (CreationReviewerExtKt.LJLJI(this.LIZ) == 2 && CreationReviewerExtKt.LJLIL(this.LIZ) != null) {
            String str3 = CreationReviewerExtKt.LJLIL(this.LIZ).get("mv_request_id");
            if (str3 == null) {
                str3 = "";
            }
            eventMapBuilderNewBuilder.appendParam("mv_request_id", str3);
        }
        if (CreationReviewerExtKt.LJLJI(this.LIZ) == 3 && CreationReviewerExtKt.LJLIL(this.LIZ) != null) {
            String str4 = CreationReviewerExtKt.LJLIL(this.LIZ).get("single_song_music_id");
            if (str4 != null) {
                str2 = str4;
            }
            eventMapBuilderNewBuilder.appendParam("single_song_music_id", str2);
        }
        CutSameEditData cutSameEditData = this.LIZ.getCutSameEditData();
        if (cutSameEditData != null && cutSameEditData.isMusicBeatTemplate()) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            MobUtilsKt.LJJIFFI(eventMapBuilderNewBuilder, this.LIZ.getCutSameEditData());
        }
        String strLJJJJ = VideoPublishEditModelExtKt.LJJJJ(this.LIZ);
        if ((true ^ StringsKt__StringsKt.isBlank(strLJJJJ)) && strLJJJJ != null) {
            eventMapBuilderNewBuilder.appendParam("is_posterior_upload_type", strLJJJJ);
        }
        MvMobModel mvMobModelLJJLIIIJLLLLLLLZ = CreationReviewerExtKt.LJJLIIIJLLLLLLLZ(this.LIZ);
        if (mvMobModelLJJLIIIJLLLLLLLZ != null && (plusIconType = mvMobModelLJJLIIIJLLLLLLLZ.getPlusIconType()) != null) {
            eventMapBuilderNewBuilder.appendParam("plus_icon_type", plusIconType);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        final Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        CreativeMonitorExperiment.LJII(str, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.cutsame.helper.InfiniCutSameMobHelper$baseMobBuilder$1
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
    public final void LJIILIIL(int i, long j, Long l) {
        LJJIII("mv_template_play_finish", MapsKt__MapsKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l)), TuplesKt.to("mv_index", String.valueOf(i)), TuplesKt.to("duration", String.valueOf(j))));
    }

    @Override // X.InterfaceC1377840lql
    public final void LJIJ(int i, Long l, String meta) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        LJJIII("show_mv_template", MapsKt__MapsKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l)), TuplesKt.to("mv_index", String.valueOf(i)), TuplesKt.to("recommend_reason", meta)));
    }

    @Override // X.InterfaceC1377840lql
    public final void LJIIZILJ(int i, Long l, String meta) {
        String str;
        Intrinsics.checkNotNullParameter(meta, "meta");
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("mv_id", String.valueOf(l));
        pairArr[1] = TuplesKt.to("mv_index", String.valueOf(i));
        pairArr[2] = TuplesKt.to("recommend_reason", meta);
        if (this.LJI) {
            str = "auto";
        } else {
            str = "click";
        }
        pairArr[3] = TuplesKt.to("click_type", str);
        LJJIII("select_mv_template", MapsKt__MapsKt.mapOf(pairArr));
        if (!this.LJI) {
            LJIJJ();
        }
    }

    @Override // X.InterfaceC1377840lql
    public final void LJJ(int i, long j, Long l, String meta) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        this.LIZLLL = Long.valueOf(System.currentTimeMillis());
        this.LJ = l;
        this.LJFF = Integer.valueOf(i);
        if (j != 0) {
            this.LJII = j;
        }
        LJJIII("mv_template_play", MapsKt__MapsKt.mapOf(TuplesKt.to("mv_id", String.valueOf(l)), TuplesKt.to("mv_index", String.valueOf(i)), TuplesKt.to("recommend_reason", meta)));
        if (this.LJI) {
            LJIIZILJ(i, l, meta);
            this.LJI = false;
        }
    }

    @Override // X.InterfaceC1377840lql
    public final void LJIIJJI(Long l, float f, int i, String message, long j) {
        Intrinsics.checkNotNullParameter(message, "message");
        CreativeMonitorExperiment.LJII("smart_video_import_template_finish", new ALambdaS0S1201101_16(this, l, f, j, i, message, 0));
    }
}
