package kotlin.jvm.internal;

import X.C01ZR;
import X.C0RGI;
import X.C687760Qrb;
import X.C701330RWe;
import X.C757910ThS;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.im.IMRecognizeSenseEntryData;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.CKRecordBeautyComponent;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitorAddParamHelperKt;
import com.ss.android.ugc.aweme.sticker.mob.AVStickerMobHelper;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.gamora.recorder.choosemusic.recommend.RecommendMusicModule;
import com.ss.android.ugc.gamora.recorder.exit.RecordExitController;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class ALambdaS15S1100100_16 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l1;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS15S1100100_16 aLambdaS15S1100100_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam((HashMap<? extends String, ? extends String>) C757910ThS.LJ(((AVStickerMobHelper) aLambdaS15S1100100_16.l1).b, TuplesKt.to("duration", String.valueOf(aLambdaS15S1100100_16.j2)), TuplesKt.to("effect_id", aLambdaS15S1100100_16.s0)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS15S1100100_16 aLambdaS15S1100100_16, Object obj) {
        C0RGI c0rgi = (C0RGI) obj;
        if (c0rgi != null) {
            RecommendMusicModule recommendMusicModule = RecommendMusicModule.LIZ;
            long j = aLambdaS15S1100100_16.j2;
            recommendMusicModule.getClass();
            RecommendMusicModule.LJ(c0rgi, j, false);
            ((Function1) aLambdaS15S1100100_16.l1).invoke(c0rgi);
            RecommendMusicModule.LJ.put(aLambdaS15S1100100_16.s0, c0rgi);
        } else {
            RecommendMusicModule.LIZ.getClass();
            C0RGI c0rgi2 = RecommendMusicModule.LIZJ;
            RecommendMusicModule.LJ(c0rgi2, aLambdaS15S1100100_16.j2, false);
            ((Function1) aLambdaS15S1100100_16.l1).invoke(c0rgi2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS15S1100100_16 aLambdaS15S1100100_16, Object obj) {
        String shootEnterFrom;
        String flashMobId;
        EditReportModel editReportModel;
        FlashMobExtraData flashMobExtraData;
        EditReportModel editReportModel2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = ((AvAlbumModel) aLambdaS15S1100100_16.l1).i;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam("creation_id", str);
        String str3 = ((AvAlbumModel) aLambdaS15S1100100_16.l1).c;
        if (str3 == null) {
            str3 = "";
        }
        creativeMobEvent.appendParam("shoot_way", str3);
        creativeMobEvent.appendParam("enter_method", ((AvAlbumModel) aLambdaS15S1100100_16.l1).j);
        creativeMobEvent.appendParam("enter_from", ((AvAlbumModel) aLambdaS15S1100100_16.l1).d);
        ShortVideoContext shortVideoContext = ((AvAlbumModel) aLambdaS15S1100100_16.l1).b;
        String str4 = null;
        if (shortVideoContext != null && (editReportModel2 = shortVideoContext.getEditReportModel()) != null) {
            shootEnterFrom = editReportModel2.getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        creativeMobEvent.appendParam("shoot_enter_from", shootEnterFrom);
        creativeMobEvent.appendParam("exit_method", aLambdaS15S1100100_16.s0);
        creativeMobEvent.appendParam("duration", aLambdaS15S1100100_16.j2);
        String str5 = ((AvAlbumModel) aLambdaS15S1100100_16.l1).b4;
        if (str5 != null) {
            str2 = str5;
        }
        creativeMobEvent.appendParam("material_source", str2);
        ShortVideoContext shortVideoContext2 = ((AvAlbumModel) aLambdaS15S1100100_16.l1).b;
        if (shortVideoContext2 != null && (editReportModel = shortVideoContext2.getEditReportModel()) != null && (flashMobExtraData = editReportModel.getFlashMobExtraData()) != null) {
            flashMobId = flashMobExtraData.getFlashMobId();
        } else {
            flashMobId = null;
        }
        creativeMobEvent.appendParam("flash_mob_id", flashMobId);
        ShortVideoContext shortVideoContext3 = ((AvAlbumModel) aLambdaS15S1100100_16.l1).b;
        if (shortVideoContext3 != null) {
            str4 = shortVideoContext3.m6;
        }
        MobUtilsKt.LJIIJJI(str4, creativeMobEvent);
        if (Intrinsics.areEqual(((AvAlbumModel) aLambdaS15S1100100_16.l1).c, "comment_page")) {
            creativeMobEvent.appendParam("poi_id", ((AvAlbumModel) aLambdaS15S1100100_16.l1).f8565J);
            creativeMobEvent.appendParam("poi_backend_type", ((AvAlbumModel) aLambdaS15S1100100_16.l1).K);
            MobUtilsKt.LJJJ(creativeMobEvent, ((AvAlbumModel) aLambdaS15S1100100_16.l1).b);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS15S1100100_16 aLambdaS15S1100100_16, Object obj) {
        IPerfStepMonitor.IBuilder path = (IPerfStepMonitor.IBuilder) obj;
        Intrinsics.checkNotNullParameter(path, "$this$path");
        String str = aLambdaS15S1100100_16.s0;
        if (str != null) {
            try {
                for (Map.Entry entry : ((HashMap) C01ZR.LJ(new JSONObject(str))).entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        path.param(str2, (String) value);
                    } else if (value instanceof Integer) {
                        path.param(str2, ((Number) value).intValue());
                    } else if (value instanceof Long) {
                        path.param(str2, ((Number) value).longValue());
                    } else if (value instanceof Boolean) {
                        path.param(str2, ((Boolean) value).booleanValue());
                    } else {
                        path.param(str2, value.toString());
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.cre19", "apeftra8", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        path.step("beauty_first_frame_end", Long.valueOf(aLambdaS15S1100100_16.j2));
        path.param("beauty_first_frame_end", aLambdaS15S1100100_16.j2);
        PerfStepMonitorAddParamHelperKt.LIZIZ(path, ((CKRecordBeautyComponent) aLambdaS15S1100100_16.l1).getShortVideoContext());
        path.pathEndWait("camera_first_frame_end", "beauty_first_frame_end");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS15S1100100_16 aLambdaS15S1100100_16, Object obj) {
        String str;
        String str2;
        IMRecognizeSenseEntryData recognizeSenseData;
        String str3;
        Map<String, String> feParams;
        Map<String, String> feParams2;
        BizData bizData;
        Map<String, String> passThrough;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((RecordExitController) aLambdaS15S1100100_16.l1).LIZIZ.F);
        creativeMobEvent.appendParam("shoot_way", ((RecordExitController) aLambdaS15S1100100_16.l1).LIZIZ.getEditReportModel().getShootWay());
        String str4 = C687760Qrb.LIZ;
        creativeMobEvent.appendParam("tab_name", C687760Qrb.LIZIZ(((RecordExitController) aLambdaS15S1100100_16.l1).LIZIZ.x2));
        creativeMobEvent.appendParam("exit_method", aLambdaS15S1100100_16.s0);
        if (((RecordExitController) aLambdaS15S1100100_16.l1).LIZIZ.y1) {
            str = "video_edit_page";
        } else {
            str = "video_shoot_page";
        }
        creativeMobEvent.appendParam("enter_from", str);
        creativeMobEvent.appendParam("shoot_enter_from", ((RecordExitController) aLambdaS15S1100100_16.l1).LIZIZ.getEditReportModel().getShootEnterFrom());
        Creation creation = ((RecordExitController) aLambdaS15S1100100_16.l1).LIZIZ.U6;
        String str5 = null;
        if (creation != null && (bizData = creation.getBizData()) != null && (passThrough = bizData.getPassThrough()) != null) {
            str2 = passThrough.get("relation_tag");
        } else {
            str2 = null;
        }
        creativeMobEvent.appendParam("relation_tag", str2);
        creativeMobEvent.appendParam("duration", aLambdaS15S1100100_16.j2);
        BeautifySegmentInfo beautifySegmentInfo = ((RecordExitController) aLambdaS15S1100100_16.l1).LIZIZ.T2;
        if (beautifySegmentInfo != null) {
            creativeMobEvent.appendParam(beautifySegmentInfo.getBeautyParams());
        }
        creativeMobEvent.appendParam("login_status", CreativeLoginDSLKt.LJI());
        if (C701330RWe.LJJJIL(((RecordExitController) aLambdaS15S1100100_16.l1).LIZIZ)) {
            creativeMobEvent.appendParam("is_direct_shoot", 1);
        }
        if (C701330RWe.LJJIJIIJIL(((RecordExitController) aLambdaS15S1100100_16.l1).LIZIZ.getEditReportModel().getShootWay())) {
            InfiniIMShareModel infiniIMShareModelLJIIJJI = C701330RWe.LJIIJJI(((RecordExitController) aLambdaS15S1100100_16.l1).LIZIZ);
            if (infiniIMShareModelLJIIJJI != null) {
                recognizeSenseData = infiniIMShareModelLJIIJJI.getRecognizeSenseData();
            } else {
                recognizeSenseData = null;
            }
            if (recognizeSenseData == null || (feParams2 = recognizeSenseData.getFeParams()) == null || (str3 = feParams2.get("params_for_activity")) == null) {
                str3 = "2025mango";
            }
            creativeMobEvent.appendParam("params_for_activity", str3);
            if (recognizeSenseData != null && (feParams = recognizeSenseData.getFeParams()) != null) {
                str5 = feParams.get("activity_enter_from");
            }
            creativeMobEvent.appendParam("activity_enter_from", str5);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1100100_16(AVStickerMobHelper aVStickerMobHelper, long j, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aVStickerMobHelper;
        this.j2 = j;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1100100_16(String str, long j, CKRecordBeautyComponent cKRecordBeautyComponent, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j2 = j;
        this.l1 = cKRecordBeautyComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1100100_16(AvAlbumModel avAlbumModel, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = avAlbumModel;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS15S1100100_16(RecordExitController recordExitController, String str, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = recordExitController;
        this.s0 = str;
        this.j2 = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS15S1100100_16) (LINE:67502083) kotlin.jvm.internal.ALambdaS15S1100100_16.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS15S1100100_16) (LINE:67502085) kotlin.jvm.internal.ALambdaS15S1100100_16.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS15S1100100_16, kotlin.jvm.internal.Lambda] */
    public ALambdaS15S1100100_16(long j, long j2, Function1<? super C0RGI, Unit> function1, String str) {
        long j3;
        Object obj;
        lambda.$t = str;
        lambda.j2 = j3;
        lambda.l1 = obj;
        lambda.s0 = function1;
        ?? lambda = new Lambda(1);
    }
}
