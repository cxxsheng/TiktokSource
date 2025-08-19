package kotlin.jvm.internal;

import X.C673290QMi;
import X.C757910ThS;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvThemeCreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.sticker.mob.AVStickerMobHelper;
import com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniChangeMaterialsConfig;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.config.ChangeMaterialsConfig;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public class ALambdaS11S0101100_16 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public long j2;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S0101100_16 aLambdaS11S0101100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("first_frame_duration", aLambdaS11S0101100_16.j2 - ((C673290QMi) aLambdaS11S0101100_16.l0).B);
        creativeMobEvent.appendParam("pic_size", aLambdaS11S0101100_16.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS11S0101100_16 aLambdaS11S0101100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        ShortVideoContext shortVideoContext = ((AVStickerMobHelper) aLambdaS11S0101100_16.l0).b;
        Pair[] pairArr = new Pair[3];
        boolean z = false;
        pairArr[0] = TuplesKt.to("duration", String.valueOf(aLambdaS11S0101100_16.j2));
        pairArr[1] = TuplesKt.to("status", String.valueOf(aLambdaS11S0101100_16.i1));
        AVStickerMobHelper aVStickerMobHelper = (AVStickerMobHelper) aLambdaS11S0101100_16.l0;
        if (aVStickerMobHelper.i) {
            aVStickerMobHelper.i = false;
            z = true;
        }
        pairArr[2] = TuplesKt.to("cold_start", String.valueOf(z));
        creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) C757910ThS.LJ(shortVideoContext, pairArr));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS11S0101100_16 aLambdaS11S0101100_16, Object obj) {
        String str;
        MvThemeCreationData mvThemeCreationData;
        String aiUploadEntrance;
        String mvMusicId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        String shootWay = ((InfiniChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJIZL().getEditReportModel().getShootWay();
        String str2 = "";
        if (shootWay == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJIZL()));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJIZL()));
        String creationId = ((InfiniChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJIZL().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("mv_id", aLambdaS11S0101100_16.j2);
        if (aLambdaS11S0101100_16.i1 == 0) {
            str = "material";
        } else {
            str = "template";
        }
        creativeMobEvent.appendParam("entrance_name", str);
        if (CreationReviewerExtKt.LJLJI(((InfiniChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJIZL()) == 2 && CreationReviewerExtKt.LJLILLLLZI(((InfiniChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJIZL()).getSvExtra() != null) {
            String str3 = CreationReviewerExtKt.LJLILLLLZI(((InfiniChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJIZL()).getSvExtra().get("mv_request_id");
            if (str3 == null) {
                str3 = "";
            }
            creativeMobEvent.appendParam("mv_request_id", str3);
        }
        String aiUploadEntrance2 = null;
        if (CreationReviewerExtKt.LJLJI(((InfiniChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJIZL()) == 3 && CreationReviewerExtKt.LJLILLLLZI(((InfiniChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJIZL()).getSvExtra() != null) {
            String str4 = CreationReviewerExtKt.LJLILLLLZI(((InfiniChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJIZL()).getSvExtra().get("single_song_music_id");
            if (str4 != null) {
                str2 = str4;
            }
            creativeMobEvent.appendParam("single_song_music_id", str2);
            MvThemeCreationData mvThemeCreationData2 = ((InfiniChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJIZL().getMvThemeCreationData();
            if (mvThemeCreationData2 != null) {
                mvMusicId = mvThemeCreationData2.getMvMusicId();
            } else {
                mvMusicId = null;
            }
            creativeMobEvent.appendParam("music_id", mvMusicId);
        }
        if (Intrinsics.areEqual(CreationReviewerExtKt.LJJIL(((InfiniChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJIZL()), "ai_upload") && (mvThemeCreationData = ((InfiniChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJIZL().getMvThemeCreationData()) != null && (aiUploadEntrance = mvThemeCreationData.getAiUploadEntrance()) != null && !StringsKt__StringsKt.isBlank(aiUploadEntrance)) {
            MvThemeCreationData mvThemeCreationData3 = ((InfiniChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJIZL().getMvThemeCreationData();
            if (mvThemeCreationData3 != null) {
                aiUploadEntrance2 = mvThemeCreationData3.getAiUploadEntrance();
            }
            creativeMobEvent.appendParam("ai_upload_entrance", aiUploadEntrance2);
        }
        MobUtilsKt.LJJIFFI(creativeMobEvent, ((InfiniChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJIZL().getCutSameEditData());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS11S0101100_16 aLambdaS11S0101100_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        String shootWay = ((EditRootScene) aLambdaS11S0101100_16.l0).LLLLIILL().getEditReportModel().getShootWay();
        String str2 = "";
        if (shootWay == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ(((EditRootScene) aLambdaS11S0101100_16.l0).LLLLIILL()));
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(((EditRootScene) aLambdaS11S0101100_16.l0).LLLLIILL()));
        String creationId = ((EditRootScene) aLambdaS11S0101100_16.l0).LLLLIILL().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("mv_id", aLambdaS11S0101100_16.j2);
        if (aLambdaS11S0101100_16.i1 == 0) {
            str = "material";
        } else {
            str = "template";
        }
        creativeMobEvent.appendParam("entrance_name", str);
        if (((EditRootScene) aLambdaS11S0101100_16.l0).LLLLIILL().getSmartVideoType() == 2 && ((EditRootScene) aLambdaS11S0101100_16.l0).LLLLIILL().getSmartVideoExtra() != null) {
            String str3 = ((EditRootScene) aLambdaS11S0101100_16.l0).LLLLIILL().getSmartVideoExtra().get("mv_request_id");
            if (str3 == null) {
                str3 = "";
            }
            creativeMobEvent.appendParam("mv_request_id", str3);
        }
        if (((EditRootScene) aLambdaS11S0101100_16.l0).LLLLIILL().getSmartVideoType() == 3 && ((EditRootScene) aLambdaS11S0101100_16.l0).LLLLIILL().getSmartVideoExtra() != null) {
            String str4 = ((EditRootScene) aLambdaS11S0101100_16.l0).LLLLIILL().getSmartVideoExtra().get("single_song_music_id");
            if (str4 != null) {
                str2 = str4;
            }
            creativeMobEvent.appendParam("single_song_music_id", str2);
            creativeMobEvent.appendParam("music_id", ((EditRootScene) aLambdaS11S0101100_16.l0).LLLLIILL().musicId);
        }
        if (Intrinsics.areEqual(VideoPublishEditModelExtKt.LJIL(((EditRootScene) aLambdaS11S0101100_16.l0).LLLLIILL()), "ai_upload")) {
            String str5 = ((EditRootScene) aLambdaS11S0101100_16.l0).LLLLIILL().aiUploadEntrance;
            if (str5 == null) {
                str5 = "general_mode";
            }
            creativeMobEvent.appendParam("ai_upload_entrance", str5);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS11S0101100_16 aLambdaS11S0101100_16, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        String shootWay = ((ChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJJL().getEditReportModel().getShootWay();
        String str3 = "";
        if (shootWay == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        creativeMobEvent.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ(((ChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJJL()));
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(((ChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJJL()));
        String creationId = ((ChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJJL().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("mv_id", aLambdaS11S0101100_16.j2);
        if (aLambdaS11S0101100_16.i1 == 0) {
            str = "material";
        } else {
            str = "template";
        }
        creativeMobEvent.appendParam("entrance_name", str);
        if (((ChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJJL().getSmartVideoType() == 2 && ((ChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJJL().getSmartVideoExtra() != null) {
            String str4 = ((ChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJJL().getSmartVideoExtra().get("mv_request_id");
            if (str4 == null) {
                str4 = "";
            }
            creativeMobEvent.appendParam("mv_request_id", str4);
        }
        if (((ChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJJL().getSmartVideoType() == 3 && ((ChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJJL().getSmartVideoExtra() != null) {
            String str5 = ((ChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJJL().getSmartVideoExtra().get("single_song_music_id");
            if (str5 != null) {
                str3 = str5;
            }
            creativeMobEvent.appendParam("single_song_music_id", str3);
            creativeMobEvent.appendParam("music_id", ((ChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJJL().musicId);
        }
        if (Intrinsics.areEqual(VideoPublishEditModelExtKt.LJIL(((ChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJJL()), "ai_upload") && (str2 = ((ChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJJL().aiUploadEntrance) != null && !StringsKt__StringsKt.isBlank(str2)) {
            creativeMobEvent.appendParam("ai_upload_entrance", ((ChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJJL().aiUploadEntrance);
        }
        MobUtilsKt.LJJIFFI(creativeMobEvent, ((ChangeMaterialsConfig) aLambdaS11S0101100_16.l0).LJJJJJL().getCutSameEditData());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0101100_16(EditRootScene editRootScene, long j, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = editRootScene;
        this.j2 = j;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0101100_16(AVStickerMobHelper aVStickerMobHelper, long j, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = aVStickerMobHelper;
        this.j2 = j;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0101100_16(InfiniChangeMaterialsConfig infiniChangeMaterialsConfig, long j, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = infiniChangeMaterialsConfig;
        this.j2 = j;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0101100_16(ChangeMaterialsConfig changeMaterialsConfig, long j, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = changeMaterialsConfig;
        this.j2 = j;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0101100_16(long j, C673290QMi c673290QMi, int i, int i2) {
        super(1);
        this.$t = i2;
        this.j2 = j;
        this.l0 = c673290QMi;
        this.i1 = i;
    }
}
