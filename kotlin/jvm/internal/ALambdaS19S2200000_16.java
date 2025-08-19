package kotlin.jvm.internal;

import X.C0R2S;
import X.C1391640mD1;
import X.C1G4K;
import X.C500380Jd3;
import X.C697470RHi;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.dylite.theme.ThemeMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.sticker.types.DiyPropMobHelper;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.RefactorEditBeautyMobImpl;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniPublishMusicPanelComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public class ALambdaS19S2200000_16 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS19S2200000_16 aLambdaS19S2200000_16, Object obj) {
        int iIntValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("tag_type", aLambdaS19S2200000_16.s1);
        creativeMobEvent.appendParam("click_type", aLambdaS19S2200000_16.s0);
        C1G4K.LIZ((CreationData) aLambdaS19S2200000_16.l2, creativeMobEvent);
        Integer num = (Integer) aLambdaS19S2200000_16.l3;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        creativeMobEvent.appendParam("pic_location", iIntValue + 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS19S2200000_16 aLambdaS19S2200000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZIZ = ThemeMobHelper.LIZIZ((ShortVideoContext) aLambdaS19S2200000_16.l2);
        eventMapBuilderLIZIZ.appendParam("concept_name", ((C0R2S) aLambdaS19S2200000_16.l3).LJII);
        eventMapBuilderLIZIZ.appendParam("prop_order", ((C0R2S) aLambdaS19S2200000_16.l3).LJFF);
        C0R2S c0r2s = (C0R2S) aLambdaS19S2200000_16.l3;
        Intrinsics.checkNotNullParameter(c0r2s, "<this>");
        eventMapBuilderLIZIZ.appendParam("demo_group_id", c0r2s.LJIIIIZZ);
        eventMapBuilderLIZIZ.appendParam("concept_order", ((C0R2S) aLambdaS19S2200000_16.l3).LJI);
        eventMapBuilderLIZIZ.appendParam("prop_id", aLambdaS19S2200000_16.s1);
        eventMapBuilderLIZIZ.appendParam("music_id", aLambdaS19S2200000_16.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS19S2200000_16 aLambdaS19S2200000_16, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS19S2200000_16.l3).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((VideoPublishEditModel) aLambdaS19S2200000_16.l3).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("draft_id", ((VideoPublishEditModel) aLambdaS19S2200000_16.l3).getEditReportModel().getDraftId());
        creativeMobEvent.appendParam("enter_method", aLambdaS19S2200000_16.s0);
        if (((VideoPublishEditModel) aLambdaS19S2200000_16.l3).isInCoverEditPage()) {
            str = "cover_editor_page";
        } else {
            str = "video_edit_page";
        }
        creativeMobEvent.appendParam("enter_from", str);
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) aLambdaS19S2200000_16.l3));
        creativeMobEvent.appendParam("filter_name", aLambdaS19S2200000_16.s1);
        creativeMobEvent.appendParam("filter_id", (Integer) aLambdaS19S2200000_16.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS19S2200000_16 aLambdaS19S2200000_16, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("impr_position", C697470RHi.LJ(((DiyPropMobHelper) aLambdaS19S2200000_16.l3).LIZIZ));
        creativeMobEvent.appendParam("shoot_way", ((DiyPropMobHelper) aLambdaS19S2200000_16.l3).LIZ.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("tab_name", C697470RHi.LJI(((DiyPropMobHelper) aLambdaS19S2200000_16.l3).LIZIZ));
        creativeMobEvent.appendParam("enter_from", "video_shoot_page");
        creativeMobEvent.appendParam("camera_direction", C697470RHi.LIZIZ(((DiyPropMobHelper) aLambdaS19S2200000_16.l3).LIZJ));
        creativeMobEvent.appendParam("enter_method", aLambdaS19S2200000_16.s0);
        creativeMobEvent.appendParam("text", aLambdaS19S2200000_16.s1);
        creativeMobEvent.appendParam("prop_id", C697470RHi.LJFF((Effect) aLambdaS19S2200000_16.l2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS19S2200000_16 aLambdaS19S2200000_16, Object obj) {
        String strLJI;
        Effect effect;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("toast_type", aLambdaS19S2200000_16.s1);
        creativeMobEvent.appendParam("btn_type", aLambdaS19S2200000_16.s0);
        C1391640mD1 c1391640mD1 = (C1391640mD1) aLambdaS19S2200000_16.l3;
        String name = null;
        if (c1391640mD1 != null) {
            strLJI = c1391640mD1.LJI();
        } else {
            strLJI = null;
        }
        creativeMobEvent.appendParam("style_id", strLJI);
        C1391640mD1 c1391640mD12 = (C1391640mD1) aLambdaS19S2200000_16.l3;
        if (c1391640mD12 != null && (effect = c1391640mD12.LIZ) != null) {
            name = effect.getName();
        }
        creativeMobEvent.appendParam("style_name", name);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL((CreationData) aLambdaS19S2200000_16.l2));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ((CreationData) aLambdaS19S2200000_16.l2));
        String creationId = ((CreationData) aLambdaS19S2200000_16.l2).getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("shoot_way", ((CreationData) aLambdaS19S2200000_16.l2).getEditReportModel().getShootWay());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS19S2200000_16 aLambdaS19S2200000_16, Object obj) {
        String strLJI;
        Effect effect;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("toast_type", aLambdaS19S2200000_16.s1);
        creativeMobEvent.appendParam("btn_type", aLambdaS19S2200000_16.s0);
        C1391640mD1 c1391640mD1 = (C1391640mD1) aLambdaS19S2200000_16.l2;
        String name = null;
        if (c1391640mD1 != null) {
            strLJI = c1391640mD1.LJI();
        } else {
            strLJI = null;
        }
        creativeMobEvent.appendParam("style_id", strLJI);
        C1391640mD1 c1391640mD12 = (C1391640mD1) aLambdaS19S2200000_16.l2;
        if (c1391640mD12 != null && (effect = c1391640mD12.LIZ) != null) {
            name = effect.getName();
        }
        creativeMobEvent.appendParam("style_name", name);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((RefactorEditBeautyMobImpl) aLambdaS19S2200000_16.l3).LIZ));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((RefactorEditBeautyMobImpl) aLambdaS19S2200000_16.l3).LIZ));
        String creationId = ((RefactorEditBeautyMobImpl) aLambdaS19S2200000_16.l3).LIZ.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        creativeMobEvent.appendParam("shoot_way", ((RefactorEditBeautyMobImpl) aLambdaS19S2200000_16.l3).LIZ.getEditReportModel().getShootWay());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS19S2200000_16 r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS19S2200000_16.invoke$5(kotlin.jvm.internal.ALambdaS19S2200000_16, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0189  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS19S2200000_16 r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS19S2200000_16.invoke$6(kotlin.jvm.internal.ALambdaS19S2200000_16, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S2200000_16(ShortVideoContext shortVideoContext, C0R2S c0r2s, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = shortVideoContext;
        this.l3 = c0r2s;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S2200000_16(String str, InfiniMusicPanelComponent infiniMusicPanelComponent, EditMusicModel editMusicModel, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l3 = infiniMusicPanelComponent;
        this.l2 = editMusicModel;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S2200000_16(String str, InfiniPublishMusicPanelComponent infiniPublishMusicPanelComponent, EditMusicModel editMusicModel, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l3 = infiniPublishMusicPanelComponent;
        this.l2 = editMusicModel;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S2200000_16(DiyPropMobHelper diyPropMobHelper, String str, String str2, Effect effect, int i) {
        super(1);
        this.$t = i;
        this.l3 = diyPropMobHelper;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S2200000_16(String str, String str2, C1391640mD1 c1391640mD1, RefactorEditBeautyMobImpl refactorEditBeautyMobImpl, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = c1391640mD1;
        this.l3 = refactorEditBeautyMobImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S2200000_16(String str, String str2, CreationData creationData, Integer num, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = creationData;
        this.l3 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S2200000_16(String str, String str2, C1391640mD1 c1391640mD1, CreationData creationData, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = c1391640mD1;
        this.l2 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS19S2200000_16(VideoPublishEditModel videoPublishEditModel, String str, String str2, Integer num, int i) {
        super(1);
        this.$t = i;
        this.l3 = videoPublishEditModel;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = num;
    }
}
