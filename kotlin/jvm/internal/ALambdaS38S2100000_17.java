package kotlin.jvm.internal;

import X.C427770GjE;
import X.C738770Srg;
import X.C738780Srh;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobMobHelper;
import com.ss.android.ugc.aweme.sticker.text2.edit.ui.VideoTextStickerInputLayoutHelper;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.BottomBarMobHelper;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniPublishMusicPanelComponent;
import com.ss.android.ugc.tools.sticker.model.TextReadModel;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS38S2100000_17 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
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
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS38S2100000_17 aLambdaS38S2100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        BottomBarMobHelper.LIZ((CreationData) aLambdaS38S2100000_17.l2, creativeMobEvent);
        creativeMobEvent.appendParam("sound_effect_id", aLambdaS38S2100000_17.s0);
        creativeMobEvent.appendParam("sound_effect_name", aLambdaS38S2100000_17.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS38S2100000_17 aLambdaS38S2100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJIIIIZZ = NoteMobUtils.LJIIIIZZ((CreationData) aLambdaS38S2100000_17.l2);
        eventMapBuilderLJIIIIZZ.appendParam("tab_name", aLambdaS38S2100000_17.s1);
        eventMapBuilderLJIIIIZZ.appendParam("enter_tab_type", aLambdaS38S2100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLJIIIIZZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS38S2100000_17 aLambdaS38S2100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLJIIIIZZ = NoteMobUtils.LJIIIIZZ((CreationData) aLambdaS38S2100000_17.l2);
        eventMapBuilderLJIIIIZZ.appendParam("tab_name", aLambdaS38S2100000_17.s1);
        eventMapBuilderLJIIIIZZ.appendParam("enter_tab_type", aLambdaS38S2100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLJIIIIZZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS38S2100000_17 aLambdaS38S2100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZIZ = ((NewCoverMob) aLambdaS38S2100000_17.l2).LIZIZ();
        eventMapBuilderLIZIZ.appendParam(MiPushMessage.KEY_TITLE, aLambdaS38S2100000_17.s1);
        eventMapBuilderLIZIZ.appendParam("title_id", "cover_template");
        eventMapBuilderLIZIZ.appendParam("title_source", "cover_template");
        eventMapBuilderLIZIZ.appendParam("cover_template_id", aLambdaS38S2100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS38S2100000_17 aLambdaS38S2100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZIZ = ((NewCoverMob) aLambdaS38S2100000_17.l2).LIZIZ();
        eventMapBuilderLIZIZ.appendParam("tab_name", aLambdaS38S2100000_17.s1);
        eventMapBuilderLIZIZ.appendParam("enter_tab_type", aLambdaS38S2100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS38S2100000_17 aLambdaS38S2100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZIZ = ((NewCoverMob) aLambdaS38S2100000_17.l2).LIZIZ();
        eventMapBuilderLIZIZ.appendParam("tab_name", aLambdaS38S2100000_17.s1);
        eventMapBuilderLIZIZ.appendParam("enter_tab_type", aLambdaS38S2100000_17.s0);
        creativeMobEvent.appendParam(eventMapBuilderLIZIZ.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS38S2100000_17 aLambdaS38S2100000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((EditInfoStickerConfigure) aLambdaS38S2100000_17.l2).LIZ);
        creativeMobEvent.appendParam("shoot_way", ((EditInfoStickerConfigure) aLambdaS38S2100000_17.l2).LIZJ);
        creativeMobEvent.appendParam("content_type", ((EditInfoStickerConfigure) aLambdaS38S2100000_17.l2).LIZLLL);
        creativeMobEvent.appendParam("content_source", ((EditInfoStickerConfigure) aLambdaS38S2100000_17.l2).LJFF);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        if (((EditInfoStickerConfigure) aLambdaS38S2100000_17.l2).LJIJ) {
            str = "text_mode";
        } else {
            str = "general_mode";
        }
        creativeMobEvent.appendParam("text_type", str);
        creativeMobEvent.appendParam("is_multi_content", ((EditInfoStickerConfigure) aLambdaS38S2100000_17.l2).LJ);
        creativeMobEvent.appendParam("sticker_type", aLambdaS38S2100000_17.s1);
        creativeMobEvent.appendParam("btn_type", aLambdaS38S2100000_17.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS38S2100000_17 aLambdaS38S2100000_17, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((EditInfoStickerConfigure) aLambdaS38S2100000_17.l2).LIZ);
        creativeMobEvent.appendParam("shoot_way", ((EditInfoStickerConfigure) aLambdaS38S2100000_17.l2).LIZJ);
        creativeMobEvent.appendParam("content_type", ((EditInfoStickerConfigure) aLambdaS38S2100000_17.l2).LIZLLL);
        creativeMobEvent.appendParam("content_source", ((EditInfoStickerConfigure) aLambdaS38S2100000_17.l2).LJFF);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        if (((EditInfoStickerConfigure) aLambdaS38S2100000_17.l2).LJIJ) {
            str = "text_mode";
        } else {
            str = "general_mode";
        }
        creativeMobEvent.appendParam("text_type", str);
        creativeMobEvent.appendParam("is_multi_content", ((EditInfoStickerConfigure) aLambdaS38S2100000_17.l2).LJ);
        creativeMobEvent.appendParam("sticker_type", aLambdaS38S2100000_17.s1);
        creativeMobEvent.appendParam("type", aLambdaS38S2100000_17.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS38S2100000_17 aLambdaS38S2100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(VideoTextStickerInputLayoutHelper.LIZ((VideoTextStickerInputLayoutHelper) aLambdaS38S2100000_17.l2).builder());
        creativeMobEvent.appendParam("to_status", aLambdaS38S2100000_17.s1);
        creativeMobEvent.appendParam("change_method", aLambdaS38S2100000_17.s0);
        creativeMobEvent.appendParam("is_subtitle", 0);
        Pair<Integer, Integer> pairLIZJ = ((VideoTextStickerInputLayoutHelper) aLambdaS38S2100000_17.l2).LIZ.getMobData().LIZJ();
        if (pairLIZJ != null) {
            int iIntValue = pairLIZJ.getFirst().intValue();
            creativeMobEvent.appendParam("pic_cnt", pairLIZJ.getSecond().intValue());
            creativeMobEvent.appendParam("video_cnt", iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS38S2100000_17 aLambdaS38S2100000_17, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("category_name", aLambdaS38S2100000_17.s0);
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("shoot_way", ((InfiniPublishMusicPanelComponent) aLambdaS38S2100000_17.l2).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((InfiniPublishMusicPanelComponent) aLambdaS38S2100000_17.l2).getCreationData().getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniPublishMusicPanelComponent) aLambdaS38S2100000_17.l2).getCreationData()));
        creativeMobEvent.appendParam("shoot_entrance", C427770GjE.LIZ(((InfiniPublishMusicPanelComponent) aLambdaS38S2100000_17.l2).getCreationData(), "shoot_entrance"));
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniPublishMusicPanelComponent) aLambdaS38S2100000_17.l2).getCreationData()));
        creativeMobEvent.appendParam("prop_id", aLambdaS38S2100000_17.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS38S2100000_17 aLambdaS38S2100000_17, Object obj) {
        String str;
        String str2;
        TextReadModel textReadModel;
        HashMap<String, String> params;
        FlashMobInfoStruct flashMobInfoStruct;
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str3 = aLambdaS38S2100000_17.s1;
        int i = 1;
        if (str3 != null && str3.length() == 0) {
            InteractStickerStruct interactStickerStructLJ = ((IEditDataDelegate) aLambdaS38S2100000_17.l2).LJZ().LJ();
            if (interactStickerStructLJ != null && (flashMobInfoStruct = interactStickerStructLJ.flashMobInfo) != null) {
                str = flashMobInfoStruct.text;
            } else {
                str = null;
            }
        } else {
            str = aLambdaS38S2100000_17.s1;
        }
        it.appendParam("flash_mob_title", str);
        it.appendParam("flash_mob_invite_num", 0);
        it.appendParam("shoot_enter_from", ((IEditDataDelegate) aLambdaS38S2100000_17.l2).getShortVideoContext().getEditReportModel().getShootEnterFrom());
        InteractStickerStruct interactStickerStructLJ2 = ((IEditDataDelegate) aLambdaS38S2100000_17.l2).LJZ().LJ();
        if (interactStickerStructLJ2 == null || (params = interactStickerStructLJ2.getParams()) == null || (str2 = params.get("flash_mob_title_from")) == null) {
            str2 = "";
        }
        it.appendParam("flash_mob_title_from", str2);
        it.appendParam("flash_mob_title_from", aLambdaS38S2100000_17.s0);
        it.appendParam("is_title_editable", 1);
        C738780Srh c738780Srh = C738770Srg.LIZ;
        if (c738780Srh == null || (textReadModel = c738780Srh.a) == null || !textReadModel.getHasReadTextAudio()) {
            i = 0;
        }
        it.appendParam("is_flash_mob_reading", i);
        FlashMobMobHelper.LIZLLL(((IEditDataDelegate) aLambdaS38S2100000_17.l2).getShortVideoContext().getEditReportModel().getActivityMobJson(), it);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S2100000_17(EditInfoStickerConfigure editInfoStickerConfigure, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = editInfoStickerConfigure;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S2100000_17(VideoTextStickerInputLayoutHelper videoTextStickerInputLayoutHelper, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = videoTextStickerInputLayoutHelper;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S2100000_17(NewCoverMob newCoverMob, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = newCoverMob;
        this.s1 = str;
        this.s0 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S2100000_17(String str, InfiniPublishMusicPanelComponent infiniPublishMusicPanelComponent, String str2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = infiniPublishMusicPanelComponent;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S2100000_17(String str, IEditDataDelegate iEditDataDelegate, String str2, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.l2 = iEditDataDelegate;
        this.s0 = str2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS38S2100000_17(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r3, java.lang.String r4, java.lang.String r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            switch(r6) {
                case 0: goto L11;
                case 1: goto L11;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l2 = r3
            r1.s0 = r4
            r1.s1 = r5
            r0 = 1
        Ld:
            r1.<init>(r0)
            return
        L11:
            r1 = r2
            r1.l2 = r3
            r1.s1 = r4
            r1.s0 = r5
            r0 = 1
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS38S2100000_17.<init>(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, java.lang.String, java.lang.String, int):void");
    }
}
