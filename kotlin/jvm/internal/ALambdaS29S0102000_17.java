package kotlin.jvm.internal;

import X.C0T4C;
import X.C0T70;
import X.C0TRM;
import X.C1289670jYY;
import X.C715360Rv1;
import X.InterfaceC744940T3x;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.publish.entrance.EditorComposerPublishEntrance;
import com.ss.android.ugc.aweme.shortvideo.publish.entrance.ShortCutPublishEntrance;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.tools.infini.nativetext.InfiniNativeTextEditComponent;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.creative.CreationModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class ALambdaS29S0102000_17 extends Lambda implements Function1 {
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS29S0102000_17 aLambdaS29S0102000_17, Object obj) {
        int i;
        Object creationMode;
        CreationModel creationModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("scene_id", 1004);
        creativeMobEvent.appendParam("creation_id", ((EditorComposerPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getEditContextModel().getCreationId());
        String str = "";
        creativeMobEvent.appendParam("group_id", "");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(((EditorComposerPublishEntrance) aLambdaS29S0102000_17.l0).getModel()));
        creativeMobEvent.appendParam("download_type", "self");
        boolean z = true;
        creativeMobEvent.appendParam("is_watermarked_self", !C715360Rv1.LIZ() ? 1 : 0);
        creativeMobEvent.appendParam("download_method", "download_with_publish");
        if (aLambdaS29S0102000_17.i2 + aLambdaS29S0102000_17.i1 > 1) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("category_da", VideoPublishEditModelExtKt.LJIJ(((EditorComposerPublishEntrance) aLambdaS29S0102000_17.l0).getModel()));
        creativeMobEvent.appendParam("shoot_way", ((EditorComposerPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("from_group_id", C1289670jYY.LIZIZ());
        creativeMobEvent.appendParam("prop_list", ((EditorComposerPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getStickers());
        String str2 = ((EditorComposerPublishEntrance) aLambdaS29S0102000_17.l0).getModel().mStickerTabTypes;
        if (str2 != null) {
            str = str2;
        }
        creativeMobEvent.appendParam("tab_type", str);
        C0T70.LIZIZ(creativeMobEvent, "enter_method", ((EditorComposerPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getEditReportModel().getEnterMethod(), Intrinsics.areEqual(((EditorComposerPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getEditReportModel().getEnterMethod(), "re_edit_after_delete"));
        String canvasBaseColorType = ((EditorComposerPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getEditReportModel().getCanvasBaseColorType();
        if (((EditorComposerPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getEditReportModel().getCanvasBaseColorType() == null) {
            z = false;
        }
        C0T70.LIZIZ(creativeMobEvent, "color_type", canvasBaseColorType, z);
        C0T4C.LJFF(((EditorComposerPublishEntrance) aLambdaS29S0102000_17.l0).getModel(), creativeMobEvent);
        creativeMobEvent.appendParam("prop_selected_from", ((EditorComposerPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getPropSelectFrom());
        EditReportModel editReportModel = ((EditorComposerPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getEditReportModel();
        if (editReportModel == null || (creationModel = editReportModel.getCreationModel()) == null || (creationMode = creationModel.getCreationMode()) == null) {
            creationMode = "0";
        }
        creativeMobEvent.appendParam("creation_mode", creationMode);
        C0TRM.LJIILL(((EditorComposerPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getEditReportModel().getMusicPublishFrom(), creativeMobEvent);
        for (Map.Entry<String, String> entry : ((EditorComposerPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getEditReportModel().getPassthoughMobParams().entrySet()) {
            creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
        }
        C0TRM.LJIILJJIL(((EditorComposerPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getEditReportModel().getActivityMobJson(), creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS29S0102000_17 aLambdaS29S0102000_17, Object obj) {
        String contentType;
        int i;
        String imprPosition;
        Object creationMode;
        String musicPublishFrom;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("scene_id", 1004);
        creativeMobEvent.appendParam("creation_id", ((InterfaceC744940T3x) aLambdaS29S0102000_17.l0).getEditContextModel().getCreationId());
        String str = "";
        creativeMobEvent.appendParam("group_id", "");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        if (((InterfaceC744940T3x) aLambdaS29S0102000_17.l0).isImageEditMode()) {
            contentType = "multi_photo";
        } else {
            contentType = ((InterfaceC744940T3x) aLambdaS29S0102000_17.l0).getContentType();
        }
        creativeMobEvent.appendParam("content_type", contentType);
        creativeMobEvent.appendParam("download_type", "self");
        boolean z = true;
        creativeMobEvent.appendParam("is_watermarked_self", !C715360Rv1.LIZ() ? 1 : 0);
        creativeMobEvent.appendParam("download_method", "download_with_publish");
        if (aLambdaS29S0102000_17.i2 + aLambdaS29S0102000_17.i1 > 1) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("category_da", ((InterfaceC744940T3x) aLambdaS29S0102000_17.l0).Ej());
        creativeMobEvent.appendParam("shoot_way", ((InterfaceC744940T3x) aLambdaS29S0102000_17.l0).getEditReportModel().getShootWay());
        String strQk = ((InterfaceC744940T3x) aLambdaS29S0102000_17.l0).qk();
        if (strQk == null) {
            strQk = "";
        }
        creativeMobEvent.appendParam("tab_type", strQk);
        C0T70.LIZIZ(creativeMobEvent, "enter_method", ((InterfaceC744940T3x) aLambdaS29S0102000_17.l0).getEditReportModel().getEnterMethod(), Intrinsics.areEqual(((InterfaceC744940T3x) aLambdaS29S0102000_17.l0).getEditReportModel().getEnterMethod(), "re_edit_after_delete"));
        String canvasBaseColorType = ((InterfaceC744940T3x) aLambdaS29S0102000_17.l0).getEditReportModel().getCanvasBaseColorType();
        if (((InterfaceC744940T3x) aLambdaS29S0102000_17.l0).getEditReportModel().getCanvasBaseColorType() == null) {
            z = false;
        }
        C0T70.LIZIZ(creativeMobEvent, "color_type", canvasBaseColorType, z);
        StickerInfo stickerInfoZi = ((InterfaceC744940T3x) aLambdaS29S0102000_17.l0).zi();
        if (stickerInfoZi != null) {
            imprPosition = stickerInfoZi.getImprPosition();
        } else {
            imprPosition = null;
        }
        creativeMobEvent.appendParam("prop_impr_position", imprPosition);
        creativeMobEvent.appendParam("prop_selected_from", ((InterfaceC744940T3x) aLambdaS29S0102000_17.l0).Cn());
        creativeMobEvent.appendParam("is_default_prop", ((InterfaceC744940T3x) aLambdaS29S0102000_17.l0).Yq());
        creativeMobEvent.appendParam("prop_selected_from", ((InterfaceC744940T3x) aLambdaS29S0102000_17.l0).Ll());
        CreationModel creationModel = ((InterfaceC744940T3x) aLambdaS29S0102000_17.l0).getEditReportModel().getCreationModel();
        if (creationModel == null || (creationMode = creationModel.getCreationMode()) == null) {
            creationMode = "0";
        }
        creativeMobEvent.appendParam("creation_mode", creationMode);
        EditReportModel editReportModel = ((InterfaceC744940T3x) aLambdaS29S0102000_17.l0).getEditReportModel();
        if (editReportModel != null && (musicPublishFrom = editReportModel.getMusicPublishFrom()) != null) {
            str = musicPublishFrom;
        }
        creativeMobEvent.appendParam("music_publish_from", str);
        C0TRM.LJIILL(((InterfaceC744940T3x) aLambdaS29S0102000_17.l0).getEditReportModel().getMusicPublishFrom(), creativeMobEvent);
        for (Map.Entry<String, String> entry : ((InterfaceC744940T3x) aLambdaS29S0102000_17.l0).getEditReportModel().getPassthoughMobParams().entrySet()) {
            creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
        }
        C0TRM.LJIILJJIL(((InterfaceC744940T3x) aLambdaS29S0102000_17.l0).getEditReportModel().getActivityMobJson(), creativeMobEvent);
        ((InterfaceC744940T3x) aLambdaS29S0102000_17.l0).uk(creativeMobEvent);
        SlideImageTemplateModel slideImageTemplateModelCr = ((InterfaceC744940T3x) aLambdaS29S0102000_17.l0).cr();
        if (slideImageTemplateModelCr != null) {
            creativeMobEvent.appendParam("retouch_id", slideImageTemplateModelCr.getTemplateId());
            creativeMobEvent.appendParam("prop_source", "video_edit_page");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS29S0102000_17 aLambdaS29S0102000_17, Object obj) {
        String strLJIL;
        int i;
        String imprPosition;
        CreationModel creationModel;
        Integer creationMode;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("scene_id", 1004);
        creativeMobEvent.appendParam("creation_id", ((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getEditContextModel().getCreationId());
        String str = "";
        creativeMobEvent.appendParam("group_id", "");
        creativeMobEvent.appendParam("enter_from", "video_edit_page");
        if (((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel().isImageEditMode()) {
            strLJIL = "multi_photo";
        } else {
            strLJIL = VideoPublishEditModelExtKt.LJIL(((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel());
        }
        creativeMobEvent.appendParam("content_type", strLJIL);
        creativeMobEvent.appendParam("download_type", "self");
        boolean z = true;
        creativeMobEvent.appendParam("is_watermarked_self", !C715360Rv1.LIZ() ? 1 : 0);
        creativeMobEvent.appendParam("download_method", "download_with_publish");
        if (aLambdaS29S0102000_17.i2 + aLambdaS29S0102000_17.i1 > 1) {
            i = 1;
        } else {
            i = 0;
        }
        creativeMobEvent.appendParam("is_multi_content", i);
        creativeMobEvent.appendParam("category_da", VideoPublishEditModelExtKt.LJIJ(((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel()));
        creativeMobEvent.appendParam("shoot_way", ((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getEditReportModel().getShootWay());
        String str2 = ((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel().mStickerTabTypes;
        if (str2 != null) {
            str = str2;
        }
        creativeMobEvent.appendParam("tab_type", str);
        C0T70.LIZIZ(creativeMobEvent, "enter_method", ((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getEditReportModel().getEnterMethod(), ArraysKt___ArraysKt.contains(new String[]{"re_edit_after_delete", "click_anchor"}, ((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getEditReportModel().getEnterMethod()));
        String canvasBaseColorType = ((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getEditReportModel().getCanvasBaseColorType();
        if (((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getEditReportModel().getCanvasBaseColorType() == null) {
            z = false;
        }
        C0T70.LIZIZ(creativeMobEvent, "color_type", canvasBaseColorType, z);
        C0T4C.LJFF(((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel(), creativeMobEvent);
        StickerInfo stickerInfo = ((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getStickerInfo();
        if (stickerInfo != null) {
            imprPosition = stickerInfo.getImprPosition();
        } else {
            imprPosition = null;
        }
        creativeMobEvent.appendParam("prop_impr_position", imprPosition);
        creativeMobEvent.appendParam("prop_selected_from", ((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getPropSelectFrom());
        creativeMobEvent.appendParam("music_id", ((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getPublishMusicId());
        String str3 = ((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel().isDefaultProp;
        Object obj2 = "0";
        if (str3 == null) {
            str3 = "0";
        }
        creativeMobEvent.appendParam("is_default_prop", str3);
        creativeMobEvent.appendParam("is_minimalism", VideoPublishEditModelExt.LJJLIIIIJ(((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel()) ? 1 : 0);
        creativeMobEvent.appendParam("prop_selected_from", ((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getPropSelectFrom());
        EditReportModel editReportModel = ((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getEditReportModel();
        if (editReportModel != null && (creationModel = editReportModel.getCreationModel()) != null && (creationMode = creationModel.getCreationMode()) != null) {
            obj2 = creationMode;
        }
        creativeMobEvent.appendParam("creation_mode", obj2);
        SlideImageTemplateModel slideImageTemplateModel = ((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getSlideImageTemplateModel();
        if (slideImageTemplateModel != null) {
            creativeMobEvent.appendParam("retouch_id", slideImageTemplateModel.getTemplateId());
        }
        C0TRM.LJIILL(((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getEditReportModel().getMusicPublishFrom(), creativeMobEvent);
        for (Map.Entry<String, String> entry : ((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getEditReportModel().getPassthoughMobParams().entrySet()) {
            creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
        }
        C0TRM.LJIILJJIL(((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getEditReportModel().getActivityMobJson(), creativeMobEvent);
        MobUtilsKt.LJJIIZ(((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel(), creativeMobEvent);
        SlideGenericTemplateModel slideGenericTemplateModel = ((ShortCutPublishEntrance) aLambdaS29S0102000_17.l0).getModel().getSlideGenericTemplateModel();
        if (slideGenericTemplateModel != null && slideGenericTemplateModel.getUseGenericTemplate()) {
            creativeMobEvent.appendParam("retouch_id", slideGenericTemplateModel.getTemplateId());
            creativeMobEvent.appendParam("prop_source", "video_edit_page");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02d4 A[PHI: r10 r18 r19
      0x02d4: PHI (r10v5 float) = (r10v4 float), (r10v10 float) binds: [B:100:0x02d0, B:55:0x018a] A[DONT_GENERATE, DONT_INLINE]
      0x02d4: PHI (r18v2 float) = (r18v1 float), (r18v6 float) binds: [B:100:0x02d0, B:55:0x018a] A[DONT_GENERATE, DONT_INLINE]
      0x02d4: PHI (r19v3 float) = (r19v2 float), (r19v7 float) binds: [B:100:0x02d0, B:55:0x018a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0265 A[Catch: JSONException -> 0x0276, TryCatch #0 {JSONException -> 0x0276, blocks: (B:87:0x024c, B:89:0x025b, B:92:0x026c, B:91:0x0265), top: B:112:0x024c }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02cf A[PHI: r18 r19
      0x02cf: PHI (r18v1 float) = (r18v0 float), (r18v7 float) binds: [B:97:0x02cb, B:52:0x017f] A[DONT_GENERATE, DONT_INLINE]
      0x02cf: PHI (r19v2 float) = (r19v1 float), (r19v8 float) binds: [B:97:0x02cb, B:52:0x017f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS29S0102000_17 r28, java.lang.Object r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 779
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS29S0102000_17.invoke$3(kotlin.jvm.internal.ALambdaS29S0102000_17, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S0102000_17(ShortCutPublishEntrance shortCutPublishEntrance, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = shortCutPublishEntrance;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S0102000_17(EditorComposerPublishEntrance editorComposerPublishEntrance, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = editorComposerPublishEntrance;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S0102000_17(InterfaceC744940T3x interfaceC744940T3x, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = interfaceC744940T3x;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS29S0102000_17(InfiniNativeTextEditComponent infiniNativeTextEditComponent, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = infiniNativeTextEditComponent;
        this.i2 = i;
        this.i1 = i2;
    }
}
