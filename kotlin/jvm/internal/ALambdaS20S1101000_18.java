package kotlin.jvm.internal;

import X.C761980To1;
import X.C769880U1v;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.images.mob.ImageThumbsMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.social.groot.GrootStickerEditingLayout;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.data.GrootDetailInfoStruct;
import com.ss.android.ugc.aweme.sticker.data.GrootModelResultStruct;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorMobHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS20S1101000_18 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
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
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS20S1101000_18 aLambdaS20S1101000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZJ = ImageThumbsMobHelper.LIZJ((VideoPublishEditModel) aLambdaS20S1101000_18.l1, aLambdaS20S1101000_18.i2, false);
        eventMapBuilderLIZJ.appendParam("enter_from", aLambdaS20S1101000_18.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZJ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS20S1101000_18 aLambdaS20S1101000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZJ = ImageThumbsMobHelper.LIZJ((VideoPublishEditModel) aLambdaS20S1101000_18.l1, aLambdaS20S1101000_18.i2, true);
        eventMapBuilderLIZJ.appendParam("enter_from", aLambdaS20S1101000_18.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZJ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS20S1101000_18 aLambdaS20S1101000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZJ = ImageThumbsMobHelper.LIZJ((VideoPublishEditModel) aLambdaS20S1101000_18.l1, aLambdaS20S1101000_18.i2, false);
        eventMapBuilderLIZJ.appendParam("enter_from", aLambdaS20S1101000_18.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZJ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS20S1101000_18 aLambdaS20S1101000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZIZ = C761980To1.LIZIZ((CreationData) aLambdaS20S1101000_18.l1, aLambdaS20S1101000_18.i2, true);
        eventMapBuilderLIZIZ.appendParam("enter_from", aLambdaS20S1101000_18.s0);
        eventMapBuilderLIZIZ.appendParam("is_infini", 1);
        creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS20S1101000_18 aLambdaS20S1101000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZIZ = C761980To1.LIZIZ((CreationData) aLambdaS20S1101000_18.l1, aLambdaS20S1101000_18.i2, false);
        eventMapBuilderLIZIZ.appendParam("enter_from", aLambdaS20S1101000_18.s0);
        eventMapBuilderLIZIZ.appendParam("is_infini", 1);
        creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS20S1101000_18 aLambdaS20S1101000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        UnifyEditorMobHelper.LJIILLIIL((CreationData) aLambdaS20S1101000_18.l1, creativeMobEvent);
        creativeMobEvent.appendParam("material_type", aLambdaS20S1101000_18.s0);
        creativeMobEvent.appendParam("material_duration", String.valueOf(aLambdaS20S1101000_18.i2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS20S1101000_18 aLambdaS20S1101000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        UnifyEditorMobHelper.LJIILLIIL((CreationData) aLambdaS20S1101000_18.l1, creativeMobEvent);
        creativeMobEvent.appendParam("material_type", aLambdaS20S1101000_18.s0);
        creativeMobEvent.appendParam("material_duration", String.valueOf(aLambdaS20S1101000_18.i2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS20S1101000_18 aLambdaS20S1101000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        UnifyEditorMobHelper.LJIILLIIL((CreationData) aLambdaS20S1101000_18.l1, creativeMobEvent);
        creativeMobEvent.appendParam("material_type", aLambdaS20S1101000_18.s0);
        creativeMobEvent.appendParam("material_duration", String.valueOf(aLambdaS20S1101000_18.i2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS20S1101000_18 aLambdaS20S1101000_18, Object obj) {
        String creationId;
        String enterFrom;
        String shootWay;
        Long lValueOf;
        String speciesName;
        String fromParentId;
        Integer numIsGrootNew;
        GrootStickerModel grootStickerModel;
        GrootStickerModel grootStickerModel2;
        GrootStickerModel grootStickerModel3;
        GrootStickerModel grootStickerModel4;
        GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct;
        GrootDetailInfoStruct reviewGrootInfo;
        GrootStickerModel grootStickerModel5;
        GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct2;
        GrootDetailInfoStruct reviewGrootInfo2;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        EditContextModel editContextModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        VideoPublishEditModel videoPublishEditModel = ((GrootStickerEditingLayout) aLambdaS20S1101000_18.l1).v;
        Integer numIsGrootToastShow = null;
        if (videoPublishEditModel != null && (editContextModel = videoPublishEditModel.getEditContextModel()) != null) {
            creationId = editContextModel.getCreationId();
        } else {
            creationId = null;
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        VideoPublishEditModel videoPublishEditModel2 = ((GrootStickerEditingLayout) aLambdaS20S1101000_18.l1).v;
        if (videoPublishEditModel2 != null && (editReportModel2 = videoPublishEditModel2.getEditReportModel()) != null) {
            enterFrom = editReportModel2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        creativeMobEvent.appendParam("enter_method", "");
        VideoPublishEditModel videoPublishEditModel3 = ((GrootStickerEditingLayout) aLambdaS20S1101000_18.l1).v;
        if (videoPublishEditModel3 != null && (editReportModel = videoPublishEditModel3.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        C769880U1v c769880U1v = ((GrootStickerEditingLayout) aLambdaS20S1101000_18.l1).n;
        if (c769880U1v == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c769880U1v = null;
        }
        creativeMobEvent.appendParam("rank", c769880U1v.d);
        VideoPublishEditModel videoPublishEditModel4 = ((GrootStickerEditingLayout) aLambdaS20S1101000_18.l1).v;
        if (videoPublishEditModel4 != null && (grootStickerModel5 = videoPublishEditModel4.grootStickerModel) != null && (grootModelResultStruct2 = grootStickerModel5.getGrootModelResultStruct()) != null && (reviewGrootInfo2 = grootModelResultStruct2.getReviewGrootInfo()) != null) {
            lValueOf = Long.valueOf(reviewGrootInfo2.getBaikeId());
        } else {
            lValueOf = null;
        }
        creativeMobEvent.appendParam("baike_id", lValueOf);
        VideoPublishEditModel videoPublishEditModel5 = ((GrootStickerEditingLayout) aLambdaS20S1101000_18.l1).v;
        if (videoPublishEditModel5 != null && (grootStickerModel4 = videoPublishEditModel5.grootStickerModel) != null && (grootModelResultStruct = grootStickerModel4.getGrootModelResultStruct()) != null && (reviewGrootInfo = grootModelResultStruct.getReviewGrootInfo()) != null) {
            speciesName = reviewGrootInfo.getSpeciesName();
        } else {
            speciesName = null;
        }
        creativeMobEvent.appendParam("species_name", speciesName);
        creativeMobEvent.appendParam("is_authorized", aLambdaS20S1101000_18.i2);
        creativeMobEvent.appendParam("confirm_type", aLambdaS20S1101000_18.s0);
        VideoPublishEditModel videoPublishEditModel6 = ((GrootStickerEditingLayout) aLambdaS20S1101000_18.l1).v;
        if (videoPublishEditModel6 != null && (grootStickerModel3 = videoPublishEditModel6.grootStickerModel) != null) {
            fromParentId = grootStickerModel3.getFromParentId();
        } else {
            fromParentId = null;
        }
        creativeMobEvent.appendParam("from_parent_id", fromParentId);
        VideoPublishEditModel videoPublishEditModel7 = ((GrootStickerEditingLayout) aLambdaS20S1101000_18.l1).v;
        if (videoPublishEditModel7 != null && (grootStickerModel2 = videoPublishEditModel7.grootStickerModel) != null) {
            numIsGrootNew = grootStickerModel2.isGrootNew();
        } else {
            numIsGrootNew = null;
        }
        creativeMobEvent.appendParam("is_groot_new", numIsGrootNew);
        VideoPublishEditModel videoPublishEditModel8 = ((GrootStickerEditingLayout) aLambdaS20S1101000_18.l1).v;
        if (videoPublishEditModel8 != null && (grootStickerModel = videoPublishEditModel8.grootStickerModel) != null) {
            numIsGrootToastShow = grootStickerModel.isGrootToastShow();
        }
        creativeMobEvent.appendParam("is_groot_toast_show", numIsGrootToastShow);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS20S1101000_18 aLambdaS20S1101000_18, Object obj) {
        String creationId;
        String enterFrom;
        String shootWay;
        Long lValueOf;
        String speciesName;
        String fromParentId;
        Integer numIsGrootNew;
        GrootStickerModel grootStickerModel;
        GrootStickerModel grootStickerModel2;
        GrootStickerModel grootStickerModel3;
        GrootStickerModel grootStickerModel4;
        GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct;
        GrootDetailInfoStruct reviewGrootInfo;
        GrootStickerModel grootStickerModel5;
        GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct2;
        GrootDetailInfoStruct reviewGrootInfo2;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        EditContextModel editContextModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        VideoPublishEditModel videoPublishEditModel = ((GrootStickerEditingLayout) aLambdaS20S1101000_18.l1).v;
        Integer numIsGrootToastShow = null;
        if (videoPublishEditModel != null && (editContextModel = videoPublishEditModel.getEditContextModel()) != null) {
            creationId = editContextModel.getCreationId();
        } else {
            creationId = null;
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        VideoPublishEditModel videoPublishEditModel2 = ((GrootStickerEditingLayout) aLambdaS20S1101000_18.l1).v;
        if (videoPublishEditModel2 != null && (editReportModel2 = videoPublishEditModel2.getEditReportModel()) != null) {
            enterFrom = editReportModel2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        creativeMobEvent.appendParam("enter_from", enterFrom);
        creativeMobEvent.appendParam("enter_method", "");
        VideoPublishEditModel videoPublishEditModel3 = ((GrootStickerEditingLayout) aLambdaS20S1101000_18.l1).v;
        if (videoPublishEditModel3 != null && (editReportModel = videoPublishEditModel3.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        C769880U1v c769880U1v = ((GrootStickerEditingLayout) aLambdaS20S1101000_18.l1).n;
        if (c769880U1v == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c769880U1v = null;
        }
        creativeMobEvent.appendParam("rank", c769880U1v.d);
        VideoPublishEditModel videoPublishEditModel4 = ((GrootStickerEditingLayout) aLambdaS20S1101000_18.l1).v;
        if (videoPublishEditModel4 != null && (grootStickerModel5 = videoPublishEditModel4.grootStickerModel) != null && (grootModelResultStruct2 = grootStickerModel5.getGrootModelResultStruct()) != null && (reviewGrootInfo2 = grootModelResultStruct2.getReviewGrootInfo()) != null) {
            lValueOf = Long.valueOf(reviewGrootInfo2.getBaikeId());
        } else {
            lValueOf = null;
        }
        creativeMobEvent.appendParam("baike_id", lValueOf);
        VideoPublishEditModel videoPublishEditModel5 = ((GrootStickerEditingLayout) aLambdaS20S1101000_18.l1).v;
        if (videoPublishEditModel5 != null && (grootStickerModel4 = videoPublishEditModel5.grootStickerModel) != null && (grootModelResultStruct = grootStickerModel4.getGrootModelResultStruct()) != null && (reviewGrootInfo = grootModelResultStruct.getReviewGrootInfo()) != null) {
            speciesName = reviewGrootInfo.getSpeciesName();
        } else {
            speciesName = null;
        }
        creativeMobEvent.appendParam("species_name", speciesName);
        creativeMobEvent.appendParam("is_authorized", aLambdaS20S1101000_18.i2);
        creativeMobEvent.appendParam("confirm_type", aLambdaS20S1101000_18.s0);
        VideoPublishEditModel videoPublishEditModel6 = ((GrootStickerEditingLayout) aLambdaS20S1101000_18.l1).v;
        if (videoPublishEditModel6 != null && (grootStickerModel3 = videoPublishEditModel6.grootStickerModel) != null) {
            fromParentId = grootStickerModel3.getFromParentId();
        } else {
            fromParentId = null;
        }
        creativeMobEvent.appendParam("from_parent_id", fromParentId);
        VideoPublishEditModel videoPublishEditModel7 = ((GrootStickerEditingLayout) aLambdaS20S1101000_18.l1).v;
        if (videoPublishEditModel7 != null && (grootStickerModel2 = videoPublishEditModel7.grootStickerModel) != null) {
            numIsGrootNew = grootStickerModel2.isGrootNew();
        } else {
            numIsGrootNew = null;
        }
        creativeMobEvent.appendParam("is_groot_new", numIsGrootNew);
        VideoPublishEditModel videoPublishEditModel8 = ((GrootStickerEditingLayout) aLambdaS20S1101000_18.l1).v;
        if (videoPublishEditModel8 != null && (grootStickerModel = videoPublishEditModel8.grootStickerModel) != null) {
            numIsGrootToastShow = grootStickerModel.isGrootToastShow();
        }
        creativeMobEvent.appendParam("is_groot_toast_show", numIsGrootToastShow);
        ((GrootStickerEditingLayout) aLambdaS20S1101000_18.l1).getClass();
        GrootStickerEditingLayout.LIZLLL(creativeMobEvent);
        creativeMobEvent.appendParam("is_authorized", aLambdaS20S1101000_18.i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S1101000_18(CreationData creationData, String str, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = creationData;
        this.s0 = str;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S1101000_18(VideoPublishEditModel videoPublishEditModel, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = videoPublishEditModel;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S1101000_18(CreationData creationData, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = creationData;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS20S1101000_18(GrootStickerEditingLayout grootStickerEditingLayout, int i, String str, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = grootStickerEditingLayout;
        this.i2 = i;
        this.s0 = str;
    }
}
