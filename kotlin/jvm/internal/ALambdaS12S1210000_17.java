package kotlin.jvm.internal;

import X.C759160TjT;
import X.InterfaceC744940T3x;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.davinci.mob.AdvancedEditMobHelperKt;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleMobExtKt;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.StickerMobHelper;
import com.ss.android.ugc.aweme.tools.infini.subtitle.mob.InfiniSubtitleMobKt;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS12S1210000_17 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S1210000_17 aLambdaS12S1210000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        boolean z = aLambdaS12S1210000_17.z3;
        EventMapBuilder eventMapBuilderLJJIJIIJIL = AdvancedEditMobHelperKt.LJJIJIIJIL((InterfaceC744940T3x) aLambdaS12S1210000_17.l2);
        eventMapBuilderLJJIJIIJIL.appendParam("is_auto", z ? 1 : 0);
        eventMapBuilderLJJIJIIJIL.appendParam("tab_name", aLambdaS12S1210000_17.s0);
        eventMapBuilderLJJIJIIJIL.appendParam((Map<? extends String, ? extends String>) aLambdaS12S1210000_17.l1);
        creativeMobEvent.appendParam(eventMapBuilderLJJIJIIJIL.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS12S1210000_17 aLambdaS12S1210000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = SubtitleMobExtKt.LIZ((VideoPublishEditModel) aLambdaS12S1210000_17.l1, false);
        eventMapBuilderLIZ.appendParam("language", aLambdaS12S1210000_17.s0);
        eventMapBuilderLIZ.appendParam("subtitle_cnt", (Integer) aLambdaS12S1210000_17.l2);
        eventMapBuilderLIZ.appendParam("is_clickable", aLambdaS12S1210000_17.z3 ? 1 : 0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS12S1210000_17 aLambdaS12S1210000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        StickerMobHelper.LIZ((CreationData) aLambdaS12S1210000_17.l1, creativeMobEvent);
        creativeMobEvent.appendParam("material_type", StickerMobHelper.LIZIZ((BaseSticker) aLambdaS12S1210000_17.l2));
        creativeMobEvent.appendParam("pinch_type", aLambdaS12S1210000_17.s0);
        creativeMobEvent.appendParam("is_rotated", aLambdaS12S1210000_17.z3 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS12S1210000_17 aLambdaS12S1210000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = InfiniSubtitleMobKt.LIZ((CreationData) aLambdaS12S1210000_17.l1);
        eventMapBuilderLIZ.appendParam("language", aLambdaS12S1210000_17.s0);
        eventMapBuilderLIZ.appendParam("subtitle_cnt", (Integer) aLambdaS12S1210000_17.l2);
        eventMapBuilderLIZ.appendParam("is_clickable", aLambdaS12S1210000_17.z3 ? 1 : 0);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S1210000_17 aLambdaS12S1210000_17, Object obj) {
        String str;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        String mvSource;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((EditInfoStickerConfigure) aLambdaS12S1210000_17.l1).LIZ);
        creativeMobEvent.appendParam("draft_id", ((EditInfoStickerConfigure) aLambdaS12S1210000_17.l1).LIZIZ);
        creativeMobEvent.appendParam("enter_method", ((EditInfoStickerConfigure) aLambdaS12S1210000_17.l1).LJII);
        if (!aLambdaS12S1210000_17.z3) {
            str = "video_edit_page";
        } else {
            str = "edit_post_page";
        }
        creativeMobEvent.appendParam("enter_from", str);
        creativeMobEvent.appendParam("prop_id", aLambdaS12S1210000_17.s0);
        creativeMobEvent.appendParam("content_type", ((EditInfoStickerConfigure) aLambdaS12S1210000_17.l1).LIZLLL);
        creativeMobEvent.appendParam("content_source", ((EditInfoStickerConfigure) aLambdaS12S1210000_17.l1).LJFF);
        creativeMobEvent.appendParam("is_multi_content", ((EditInfoStickerConfigure) aLambdaS12S1210000_17.l1).LJ);
        creativeMobEvent.appendParam("shoot_way", ((EditInfoStickerConfigure) aLambdaS12S1210000_17.l1).LIZJ);
        StickerMobParams stickerMobParams = (StickerMobParams) aLambdaS12S1210000_17.l2;
        String mvType = null;
        if (stickerMobParams != null) {
            boolValueOf = Boolean.valueOf(stickerMobParams.getInTemplateListPage());
        } else {
            boolValueOf = null;
        }
        if (C759160TjT.LIZLLL(boolValueOf)) {
            creativeMobEvent.appendParam("enter_from", "template_detail_page");
        } else {
            creativeMobEvent.appendParam("enter_from", "video_edit_page");
        }
        StickerMobParams stickerMobParams2 = (StickerMobParams) aLambdaS12S1210000_17.l2;
        if (stickerMobParams2 != null) {
            boolValueOf2 = Boolean.valueOf(stickerMobParams2.getInPixelTemplate());
        } else {
            boolValueOf2 = null;
        }
        creativeMobEvent.appendParam("is_pic_template", C759160TjT.LIZLLL(boolValueOf2) ? 1 : 0);
        StickerMobParams stickerMobParams3 = (StickerMobParams) aLambdaS12S1210000_17.l2;
        if (stickerMobParams3 != null) {
            boolValueOf3 = Boolean.valueOf(stickerMobParams3.isMattingImage());
        } else {
            boolValueOf3 = null;
        }
        creativeMobEvent.appendParam("is_matting_image", boolValueOf3);
        StickerMobParams stickerMobParams4 = (StickerMobParams) aLambdaS12S1210000_17.l2;
        if (stickerMobParams4 != null) {
            mvSource = stickerMobParams4.getMvSource();
        } else {
            mvSource = null;
        }
        creativeMobEvent.appendParam("mv_source", mvSource);
        StickerMobParams stickerMobParams5 = (StickerMobParams) aLambdaS12S1210000_17.l2;
        if (stickerMobParams5 != null) {
            mvType = stickerMobParams5.getMvType();
        }
        creativeMobEvent.appendParam("mv_type", mvType);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S1210000_17(CreationData creationData, String str, Integer num, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = creationData;
        this.s0 = str;
        this.l2 = num;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S1210000_17(EditInfoStickerConfigure editInfoStickerConfigure, boolean z, String str, StickerMobParams stickerMobParams, int i) {
        super(1);
        this.$t = i;
        this.l1 = editInfoStickerConfigure;
        this.z3 = z;
        this.s0 = str;
        this.l2 = stickerMobParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S1210000_17(CreationData creationData, BaseSticker baseSticker, String str, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = creationData;
        this.l2 = baseSticker;
        this.s0 = str;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS12S1210000_17(VideoPublishEditModel videoPublishEditModel, String str, Integer num, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = videoPublishEditModel;
        this.s0 = str;
        this.l2 = num;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS12S1210000_17(boolean z, boolean z2, InterfaceC744940T3x interfaceC744940T3x, String str, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.z3 = z;
        this.l2 = z2;
        this.s0 = interfaceC744940T3x;
        this.l1 = str;
    }
}
