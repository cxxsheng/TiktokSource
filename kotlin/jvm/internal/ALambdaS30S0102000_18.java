package kotlin.jvm.internal;

import X.C0T70;
import X.C0TRM;
import X.C1EKF;
import X.C425370GfM;
import X.C715360Rv1;
import X.InterfaceC741680SwN;
import X.InterfaceC744940T3x;
import X.InterfaceC760890TmG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.business.core.CreativeBizCoreMobEventName;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyEditorTrimMultiPackLogicStrategy;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.creative.CreationModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS30S0102000_18 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public int i2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS30S0102000_18 aLambdaS30S0102000_18, Object obj) {
        C1EKF setState = (C1EKF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1EKF.LIZ(setState, null, 0, aLambdaS30S0102000_18.i2, null, ((UnifyEditorTrimMultiPackLogicStrategy) aLambdaS30S0102000_18.l0).LJIJI(), false, ((UnifyEditorTrimMultiPackLogicStrategy) aLambdaS30S0102000_18.l0).LJIJ(), null, null, null, Integer.valueOf(aLambdaS30S0102000_18.i1), null, null, false, null, 0, 0, 259931);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS30S0102000_18 aLambdaS30S0102000_18, Object obj) {
        InterfaceC760890TmG updatePackList = (InterfaceC760890TmG) obj;
        Intrinsics.checkNotNullParameter(updatePackList, "$this$updatePackList");
        InterfaceC741680SwN interfaceC741680SwN = ((UnifyEditorTrimMultiPackLogicStrategy) aLambdaS30S0102000_18.l0).LJJIFFI().Ae().LJJIJLIJ().get(aLambdaS30S0102000_18.i1);
        updatePackList.LIZJ(interfaceC741680SwN);
        updatePackList.LJ(aLambdaS30S0102000_18.i2, interfaceC741680SwN);
        return interfaceC741680SwN;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS30S0102000_18 aLambdaS30S0102000_18, Object obj) {
        String contentType;
        int i;
        boolean z;
        String imprPosition;
        Object creationMode;
        AICreationEditModel aiCreationEditModel;
        String effectExtra;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("scene_id", 1004);
        creativeMobEvent.appendParam("creation_id", ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getEditContextModel().getCreationId());
        String str = "";
        creativeMobEvent.appendParam("group_id", "");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        if (((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).isImageEditMode()) {
            contentType = "multi_photo";
        } else {
            contentType = ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getContentType();
        }
        creativeMobEvent.appendParam("content_type", contentType);
        creativeMobEvent.appendParam("download_type", "self");
        int i2 = 1;
        creativeMobEvent.appendParam("is_watermarked_self", !C715360Rv1.LIZ() ? 1 : 0);
        creativeMobEvent.appendParam("download_method", "download_with_publish");
        if (aLambdaS30S0102000_18.i2 + aLambdaS30S0102000_18.i1 > 1) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("category_da", ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).Ej());
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("music_id", ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).Nn());
        String strQk = ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).qk();
        if (strQk != null) {
            str = strQk;
        }
        creativeMobEvent.appendParam("tab_type", str);
        C0T70.LIZIZ(creativeMobEvent, "enter_method", ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getEditReportModel().getEnterMethod(), Intrinsics.areEqual(((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getEditReportModel().getEnterMethod(), "re_edit_after_delete"));
        String canvasBaseColorType = ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getEditReportModel().getCanvasBaseColorType();
        if (((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getEditReportModel().getCanvasBaseColorType() != null) {
            z = true;
        } else {
            z = false;
        }
        C0T70.LIZIZ(creativeMobEvent, "color_type", canvasBaseColorType, z);
        StickerInfo stickerInfoZi = ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).zi();
        if (stickerInfoZi != null) {
            imprPosition = stickerInfoZi.getImprPosition();
        } else {
            imprPosition = null;
        }
        creativeMobEvent.appendParam("prop_impr_position", imprPosition);
        creativeMobEvent.appendParam("prop_source", ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).Cn());
        creativeMobEvent.appendParam("is_default_prop", ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).Yq());
        CreationModel creationModel = ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getEditReportModel().getCreationModel();
        String str2 = "0";
        if (creationModel == null || (creationMode = creationModel.getCreationMode()) == null) {
            creationMode = "0";
        }
        creativeMobEvent.appendParam("creation_mode", creationMode);
        creativeMobEvent.appendParam("prop_selected_from", ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).Ll());
        creativeMobEvent.appendParam("is_template_edit", ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getEditReportModel().getTemplateModelStickerEdited());
        C0TRM.LJIILJJIL(((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getEditReportModel().getActivityMobJson(), creativeMobEvent);
        C0TRM.LJIILL(((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getEditReportModel().getMusicPublishFrom(), creativeMobEvent);
        for (Map.Entry<String, String> entry : ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getEditReportModel().getPassthoughMobParams().entrySet()) {
            creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
        }
        C425370GfM.LIZ(creativeMobEvent, CreativeBizCoreMobEventName.DOWNLOAD, (InterfaceC744940T3x) aLambdaS30S0102000_18.l0);
        EditPageSlideEffectMobModel editPageSlideEffectMobModelRl = ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).rl();
        if (editPageSlideEffectMobModelRl != null && (aiCreationEditModel = editPageSlideEffectMobModelRl.getAiCreationEditModel()) != null && (effectExtra = aiCreationEditModel.getEffectExtra()) != null) {
            creativeMobEvent.appendParam("effect_extra", effectExtra);
        }
        ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).uk(creativeMobEvent);
        SlideImageTemplateModel slideImageTemplateModelCr = ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).cr();
        if (slideImageTemplateModelCr != null) {
            creativeMobEvent.appendParam("retouch_id", slideImageTemplateModelCr.getTemplateId());
        }
        MobUtilsKt.LIZ(creativeMobEvent, ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).rl());
        MobUtilsKt.LIZLLL(creativeMobEvent, (InterfaceC744940T3x) aLambdaS30S0102000_18.l0);
        MobUtilsKt.LJJIIJZLJL(creativeMobEvent, (InterfaceC744940T3x) aLambdaS30S0102000_18.l0);
        MobUtilsKt.LJJIJIIJI(creativeMobEvent, ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).cj(), false);
        creativeMobEvent.appendParam("prop_type", ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).pr());
        if (((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).isFromNotes() || ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).isFromNotesWithoutSkip()) {
            str2 = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("is_note", str2);
        if (((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).isFromNotesWithoutSkip()) {
            NoteMobUtils.LIZJ(creativeMobEvent, (InterfaceC744940T3x) aLambdaS30S0102000_18.l0);
        }
        creativeMobEvent.appendParam("is_edit_adjustment", ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).nm() ? 1 : 0);
        int iAp = ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).Ap();
        creativeMobEvent.appendParam("emoji_sticker_cnt", iAp);
        if (iAp <= 0) {
            i2 = 0;
        }
        creativeMobEvent.appendParam("is_emoji_sticker", i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS30S0102000_18 aLambdaS30S0102000_18, Object obj) {
        String contentType;
        int i;
        boolean z;
        String imprPosition;
        Object creationMode;
        AICreationEditModel aiCreationEditModel;
        String effectExtra;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("scene_id", 1004);
        creativeMobEvent.appendParam("creation_id", ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getEditContextModel().getCreationId());
        String str = "";
        creativeMobEvent.appendParam("group_id", "");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        if (((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).isImageEditMode()) {
            contentType = "multi_photo";
        } else {
            contentType = ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getContentType();
        }
        creativeMobEvent.appendParam("content_type", contentType);
        creativeMobEvent.appendParam("download_type", "self");
        int i2 = 1;
        creativeMobEvent.appendParam("is_watermarked_self", !C715360Rv1.LIZ() ? 1 : 0);
        creativeMobEvent.appendParam("download_method", "download_with_publish");
        if (aLambdaS30S0102000_18.i2 + aLambdaS30S0102000_18.i1 > 1) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("category_da", ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).Ej());
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("music_id", ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).Nn());
        String strQk = ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).qk();
        if (strQk != null) {
            str = strQk;
        }
        creativeMobEvent.appendParam("tab_type", str);
        C0T70.LIZIZ(creativeMobEvent, "enter_method", ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getEditReportModel().getEnterMethod(), Intrinsics.areEqual(((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getEditReportModel().getEnterMethod(), "re_edit_after_delete"));
        String canvasBaseColorType = ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getEditReportModel().getCanvasBaseColorType();
        if (((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getEditReportModel().getCanvasBaseColorType() != null) {
            z = true;
        } else {
            z = false;
        }
        C0T70.LIZIZ(creativeMobEvent, "color_type", canvasBaseColorType, z);
        StickerInfo stickerInfoZi = ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).zi();
        if (stickerInfoZi != null) {
            imprPosition = stickerInfoZi.getImprPosition();
        } else {
            imprPosition = null;
        }
        creativeMobEvent.appendParam("prop_impr_position", imprPosition);
        creativeMobEvent.appendParam("prop_source", ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).Cn());
        creativeMobEvent.appendParam("is_default_prop", ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).Yq());
        CreationModel creationModel = ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getEditReportModel().getCreationModel();
        String str2 = "0";
        if (creationModel == null || (creationMode = creationModel.getCreationMode()) == null) {
            creationMode = "0";
        }
        creativeMobEvent.appendParam("creation_mode", creationMode);
        creativeMobEvent.appendParam("prop_selected_from", ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).Ll());
        creativeMobEvent.appendParam("is_template_edit", ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getEditReportModel().getTemplateModelStickerEdited());
        C0TRM.LJIILJJIL(((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getEditReportModel().getActivityMobJson(), creativeMobEvent);
        C0TRM.LJIILL(((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getEditReportModel().getMusicPublishFrom(), creativeMobEvent);
        for (Map.Entry<String, String> entry : ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).getEditReportModel().getPassthoughMobParams().entrySet()) {
            creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
        }
        C425370GfM.LIZ(creativeMobEvent, CreativeBizCoreMobEventName.DOWNLOAD, (InterfaceC744940T3x) aLambdaS30S0102000_18.l0);
        EditPageSlideEffectMobModel editPageSlideEffectMobModelRl = ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).rl();
        if (editPageSlideEffectMobModelRl != null && (aiCreationEditModel = editPageSlideEffectMobModelRl.getAiCreationEditModel()) != null && (effectExtra = aiCreationEditModel.getEffectExtra()) != null) {
            creativeMobEvent.appendParam("effect_extra", effectExtra);
        }
        ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).uk(creativeMobEvent);
        SlideImageTemplateModel slideImageTemplateModelCr = ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).cr();
        if (slideImageTemplateModelCr != null) {
            creativeMobEvent.appendParam("retouch_id", slideImageTemplateModelCr.getTemplateId());
        }
        MobUtilsKt.LIZ(creativeMobEvent, ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).rl());
        MobUtilsKt.LIZLLL(creativeMobEvent, (InterfaceC744940T3x) aLambdaS30S0102000_18.l0);
        MobUtilsKt.LJJIIJZLJL(creativeMobEvent, (InterfaceC744940T3x) aLambdaS30S0102000_18.l0);
        MobUtilsKt.LJJIJIIJI(creativeMobEvent, ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).cj(), false);
        creativeMobEvent.appendParam("prop_type", ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).pr());
        if (((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).isFromNotes() || ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).isFromNotesWithoutSkip()) {
            str2 = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("is_note", str2);
        if (((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).isFromNotesWithoutSkip()) {
            NoteMobUtils.LIZJ(creativeMobEvent, (InterfaceC744940T3x) aLambdaS30S0102000_18.l0);
        }
        creativeMobEvent.appendParam("is_edit_adjustment", ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).nm() ? 1 : 0);
        int iAp = ((InterfaceC744940T3x) aLambdaS30S0102000_18.l0).Ap();
        creativeMobEvent.appendParam("emoji_sticker_cnt", iAp);
        if (iAp <= 0) {
            i2 = 0;
        }
        creativeMobEvent.appendParam("is_emoji_sticker", i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS30S0102000_18(InterfaceC744940T3x interfaceC744940T3x, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = interfaceC744940T3x;
        this.i2 = i;
        this.i1 = i2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS30S0102000_18(com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyEditorTrimMultiPackLogicStrategy r3, int r4, int r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            int r6 = 2 - r6
            if (r6 == 0) goto L12
            r1 = r2
            r1.l0 = r3
            r1.i1 = r4
            r1.i2 = r5
            r0 = 1
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l0 = r3
            r1.i2 = r4
            r1.i1 = r5
            r0 = 1
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS30S0102000_18.<init>(com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.editpanel.trim.UnifyEditorTrimMultiPackLogicStrategy, int, int, int):void");
    }
}
