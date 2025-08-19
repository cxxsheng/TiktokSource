package kotlin.jvm.internal;

import X.C1880130yuu;
import X.C1880140yuv;
import X.C1880160yux;
import X.C1880290yvA;
import X.C331001Ab;
import X.C500380Jd3;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.album.importpipeline.core.TaskInstrumentation;
import com.ss.android.ugc.aweme.album.importpipeline.processors.ImagePreCopyProcessor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.frame_extract.model.FrameExtractParams;
import com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult;
import com.ss.android.ugc.aweme.tools.infini.perf.InfiniPerfComponent;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes32.dex */
public class ALambdaS45S0200100_37 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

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
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS45S0200100_37 aLambdaS45S0200100_37, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS45S0200100_37.j2);
        creativeMobEvent.appendParam("name", ((TaskInstrumentation) aLambdaS45S0200100_37.l1).LIZ);
        creativeMobEvent.appendParam("status", "success");
        creativeMobEvent.appendParam("mediaType", ((C1880290yvA) aLambdaS45S0200100_37.l0).LIZ.LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS45S0200100_37 aLambdaS45S0200100_37, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - aLambdaS45S0200100_37.j2);
        creativeMobEvent.appendParam("tarot_pre_copy_task", ((ImagePreCopyProcessor) aLambdaS45S0200100_37.l1).LJ);
        creativeMobEvent.appendParam("file_size", ((File) aLambdaS45S0200100_37.l0).length());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS45S0200100_37 aLambdaS45S0200100_37, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - aLambdaS45S0200100_37.j2);
        creativeMobEvent.appendParam("tarot_pre_copy_task", ((C1880160yux) aLambdaS45S0200100_37.l1).LJ);
        creativeMobEvent.appendParam("file_size", ((File) aLambdaS45S0200100_37.l0).length());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS45S0200100_37 aLambdaS45S0200100_37, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - aLambdaS45S0200100_37.j2);
        creativeMobEvent.appendParam("tarot_pre_copy_task", ((C1880130yuu) aLambdaS45S0200100_37.l1).LIZJ);
        creativeMobEvent.appendParam("file_size", ((File) aLambdaS45S0200100_37.l0).length());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS45S0200100_37 aLambdaS45S0200100_37, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - aLambdaS45S0200100_37.j2);
        creativeMobEvent.appendParam("tarot_pre_copy_task", ((C1880140yuv) aLambdaS45S0200100_37.l1).LIZJ);
        creativeMobEvent.appendParam("file_size", ((File) aLambdaS45S0200100_37.l0).length());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS45S0200100_37 aLambdaS45S0200100_37, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("mob_type", "extract_finish");
        creativeMobEvent.appendParam("creation_id", ((FrameExtractParams) aLambdaS45S0200100_37.l1).getCreationId());
        creativeMobEvent.appendParam("should_upload", String.valueOf(((FrameExtractParams) aLambdaS45S0200100_37.l1).getShouldUpload()));
        creativeMobEvent.appendParam("media_size", ((FrameExtractParams) aLambdaS45S0200100_37.l1).getMediaInfoList().size());
        creativeMobEvent.appendParam("extract_size", ((MediaExtractResult) aLambdaS45S0200100_37.l0).getExtractImages().size());
        creativeMobEvent.appendParam("result_from", ((MediaExtractResult) aLambdaS45S0200100_37.l0).getResultFrom());
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, ((FrameExtractParams) aLambdaS45S0200100_37.l1).getScene());
        int i = C331001Ab.LIZ;
        creativeMobEvent.appendParam("save_type", C331001Ab.LIZ);
        creativeMobEvent.appendParam("dur", aLambdaS45S0200100_37.j2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS45S0200100_37 aLambdaS45S0200100_37, Object obj) {
        boolean z;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("mob_type", "upload_finish");
        creativeMobEvent.appendParam("creation_id", ((FrameExtractParams) aLambdaS45S0200100_37.l0).getCreationId());
        creativeMobEvent.appendParam("should_upload", String.valueOf(((FrameExtractParams) aLambdaS45S0200100_37.l0).getShouldUpload()));
        creativeMobEvent.appendParam("media_size", ((FrameExtractParams) aLambdaS45S0200100_37.l0).getMediaInfoList().size());
        creativeMobEvent.appendParam("extract_size", ((MediaExtractResult) aLambdaS45S0200100_37.l1).getExtractImages().size());
        creativeMobEvent.appendParam("result_from", ((MediaExtractResult) aLambdaS45S0200100_37.l1).getResultFrom());
        String zipUri = ((MediaExtractResult) aLambdaS45S0200100_37.l1).getZipUri();
        if (zipUri != null && zipUri.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        creativeMobEvent.appendParam("zip_uri_is_null", String.valueOf(z));
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, ((FrameExtractParams) aLambdaS45S0200100_37.l0).getScene());
        int i = C331001Ab.LIZ;
        creativeMobEvent.appendParam("save_type", C331001Ab.LIZ);
        creativeMobEvent.appendParam("dur", aLambdaS45S0200100_37.j2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS45S0200100_37 aLambdaS45S0200100_37, Object obj) {
        String mvId;
        ArrayList arrayList;
        List<PixelRequireMaterial> pixelMaterialEditInfo;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String creationId = ((InfiniPerfComponent) aLambdaS45S0200100_37.l1).c.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("enter_from", ((InfiniPerfComponent) aLambdaS45S0200100_37.l1).c.getEditReportModel().getEnterFrom());
        String shootWay = ((InfiniPerfComponent) aLambdaS45S0200100_37.l1).c.getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        creativeMobEvent.appendParam("mv_source", ((PixelPlasticContextModel) aLambdaS45S0200100_37.l0).getMvSource().getName());
        creativeMobEvent.appendParam("mv_type", 14);
        PixelPlasticModel pixelPlasticModel = ((InfiniPerfComponent) aLambdaS45S0200100_37.l1).c.getPixelPlasticModel();
        if (pixelPlasticModel == null || (mvId = pixelPlasticModel.getMvId()) == null) {
            mvId = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        creativeMobEvent.appendParam("mv_id", mvId);
        creativeMobEvent.appendParam("event_status", 1);
        creativeMobEvent.appendParam("success", 1);
        creativeMobEvent.appendParam("is_cache", ((PixelPlasticContextModel) aLambdaS45S0200100_37.l0).getPerformanceMob().getDownloadModelHitCache() ? 1 : 0);
        creativeMobEvent.appendParam("download_duration", ((PixelPlasticContextModel) aLambdaS45S0200100_37.l0).getPerformanceMob().getDownloadModelDuration());
        creativeMobEvent.appendParam("fetch_model_duration", ((PixelPlasticContextModel) aLambdaS45S0200100_37.l0).getPerformanceMob().getFetchModelInfo());
        creativeMobEvent.appendParam("duration", aLambdaS45S0200100_37.j2 - ((PixelPlasticContextModel) aLambdaS45S0200100_37.l0).getPerformanceMob().getStartAlbumToEdit());
        creativeMobEvent.appendParam("apply_template_model_status", ((PixelPlasticContextModel) aLambdaS45S0200100_37.l0).getPerformanceMob().getApplyModelStatus());
        creativeMobEvent.appendParam("apply_template_model_duration", ((PixelPlasticContextModel) aLambdaS45S0200100_37.l0).getPerformanceMob().getApplyModelDuration());
        creativeMobEvent.appendParam("prepare_need", Boolean.valueOf(((PixelPlasticContextModel) aLambdaS45S0200100_37.l0).getPerformanceMob().getPrepareNeed()));
        creativeMobEvent.appendParam("prepare_success", Boolean.valueOf(((PixelPlasticContextModel) aLambdaS45S0200100_37.l0).getPerformanceMob().getPrepareSuccess()));
        creativeMobEvent.appendParam("prepare_duration", ((PixelPlasticContextModel) aLambdaS45S0200100_37.l0).getPerformanceMob().getPrepareForPresetDuration());
        creativeMobEvent.appendParam("prepare_error_msg", ((PixelPlasticContextModel) aLambdaS45S0200100_37.l0).getPerformanceMob().getPrepareErrorMsg());
        creativeMobEvent.appendParam("copy_duration", ((PixelPlasticContextModel) aLambdaS45S0200100_37.l0).getPerformanceMob().getTarotPrepareDuration());
        creativeMobEvent.appendParam("copy_success", ((PixelPlasticContextModel) aLambdaS45S0200100_37.l0).getPerformanceMob().getTarotPrepareSuccess() ? 1 : 0);
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, ((PixelPlasticContextModel) aLambdaS45S0200100_37.l0).getMvSource().getName());
        creativeMobEvent.appendParam("apply_duration", ((PixelPlasticContextModel) aLambdaS45S0200100_37.l0).getPerformanceMob().getTimestampApplyTemplateEnd() - ((PixelPlasticContextModel) aLambdaS45S0200100_37.l0).getPerformanceMob().getTimestampApplyTemplateStart());
        creativeMobEvent.appendParam("mv_ability", ((PixelPlasticContextModel) aLambdaS45S0200100_37.l0).getPerformanceMob().getMvAbility());
        creativeMobEvent.appendParam("aigc_duration", ((PixelPlasticContextModel) aLambdaS45S0200100_37.l0).getPerformanceMob().getAigcDuration());
        creativeMobEvent.appendParam("aigc_success", Boolean.valueOf(((PixelPlasticContextModel) aLambdaS45S0200100_37.l0).getPerformanceMob().getAigcSuccess()));
        creativeMobEvent.appendParam("aigc_error_msg", ((PixelPlasticContextModel) aLambdaS45S0200100_37.l0).getPerformanceMob().getAigcErrorMsg());
        PixelPlasticModel pixelPlasticModel2 = ((InfiniPerfComponent) aLambdaS45S0200100_37.l1).c.getPixelPlasticModel();
        if (pixelPlasticModel2 != null && (pixelMaterialEditInfo = pixelPlasticModel2.getPixelMaterialEditInfo()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(pixelMaterialEditInfo, 10));
            Iterator<T> it = pixelMaterialEditInfo.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((PixelRequireMaterial) it.next()).isEdit() ? 1 : 0));
            }
        } else {
            arrayList = null;
        }
        creativeMobEvent.appendParam("has_edit", FormatExtensionKtKt.toJSONString(arrayList));
        creativeMobEvent.appendParam("template_resource_size", ((PixelPlasticContextModel) aLambdaS45S0200100_37.l0).getPerformanceMob().getResourceSize());
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S0200100_37(long j, TaskInstrumentation taskInstrumentation, C1880290yvA c1880290yvA, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = taskInstrumentation;
        this.l0 = c1880290yvA;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS45S0200100_37(com.ss.android.ugc.aweme.frame_extract.model.FrameExtractParams r3, com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult r4, long r5, int r7) {
        /*
            r2 = this;
            r2.$t = r7
            int r7 = 6 - r7
            if (r7 == 0) goto L12
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r1.j2 = r5
            r0 = 1
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r1.j2 = r5
            r0 = 1
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS45S0200100_37.<init>(com.ss.android.ugc.aweme.frame_extract.model.FrameExtractParams, com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult, long, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S0200100_37(long j, C1880130yuu c1880130yuu, File file, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = c1880130yuu;
        this.l0 = file;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S0200100_37(long j, C1880160yux c1880160yux, File file, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = c1880160yux;
        this.l0 = file;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S0200100_37(long j, C1880140yuv c1880140yuv, File file, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = c1880140yuv;
        this.l0 = file;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S0200100_37(long j, ImagePreCopyProcessor imagePreCopyProcessor, File file, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = imagePreCopyProcessor;
        this.l0 = file;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS45S0200100_37(InfiniPerfComponent infiniPerfComponent, PixelPlasticContextModel pixelPlasticContextModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = infiniPerfComponent;
        this.l0 = pixelPlasticContextModel;
        this.j2 = j;
    }
}
