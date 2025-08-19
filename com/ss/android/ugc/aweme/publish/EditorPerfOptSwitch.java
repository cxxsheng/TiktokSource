package com.ss.android.ugc.aweme.publish;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("editor_and_publish_pref_opt_1_switch")
/* loaded from: classes11.dex */
public final class EditorPerfOptSwitch {

    @Group(isDefault = true)
    public static final Config LIZ = new Config(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(299));

    public static final class Config {

        @SerializedName("edit_big_intent_opt")
        public final boolean editBigIntentOpt;

        @SerializedName("edit_bottom_bubble_show_opt")
        public final boolean editBottomBubbleShowOpt;

        @SerializedName("edit_byte_bench_register_opt")
        public final boolean editByteBenchRegisterOpt;

        @SerializedName("edit_generic_template_component_lazy_load_fast_opt")
        public final boolean editGenericTemplateComponentLazyLoadFastOpt;

        @SerializedName("edit_generic_template_component_lazy_load_opt")
        public final boolean editGenericTemplateComponentLazyLoadOpt;

        @SerializedName("edit_hdr_tool_bar_opt")
        public final boolean editHdrToolBarOpt;

        @SerializedName("edit_ila_sdk_load_opt")
        public final boolean editIlaSdkLoadOpt;

        @SerializedName("edit_infini_fake_frame_remove_opt")
        public final boolean editInfiniFakeFrameRemoveOpt;

        @SerializedName("edit_infini_project_sdk_load_opt")
        public final boolean editInfiniProjectSdkLoadOpt;

        @SerializedName("edit_meta_read_opt")
        public final boolean editMetaReadOpt;

        @SerializedName("edit_music_cut_opt")
        public final boolean editMusicCutOpt;

        @SerializedName("edit_note_thumbnail_component_lazy_load_opt")
        public final boolean editNoteThumbnailComponentLazyLoadOpt;

        @SerializedName("edit_edit_page_check_point_opt")
        public final boolean editPageCheckPointOpt;

        @SerializedName("edit_perf_mob_opt")
        public final boolean editPerfMobOpt;

        @SerializedName("edit_play_ctrl_component_lazy_load_opt")
        public final boolean editPlayControlComponentLazyLoadOpt;

        @SerializedName("edit_preload_music_opt")
        public final boolean editPreloadMusicOpt;

        @SerializedName("edit_preview_bmp_helper_opt")
        public final boolean editPreviewBmpHelperOpt;

        @SerializedName("edit_progress_bar_component_lazy_load_opt")
        public final boolean editProgressBarComponentLazyLoadOpt;

        @SerializedName("edit_publish_reedit_clear_times_opt")
        public final boolean editPublishReeditClearTimesOpt;

        @SerializedName("edit_slide_effect_component_lazy_load_fast_opt")
        public final boolean editSlideEffectComponentLazyLoadFastOpt;

        @SerializedName("edit_slide_effect_component_lazy_load_opt")
        public final boolean editSlideEffectComponentLazyLoadOpt;

        @SerializedName("edit_template_sdk_load_opt")
        public final boolean editTemplateSdkLoadOpt;

        @SerializedName("edit_thumbnail_component_lazy_load_opt")
        public final boolean editThumbnailComponentLazyLoadOpt;

        @SerializedName("edit_toolbar_component_lazy_load_fast_opt")
        public final boolean editToolbarComponentLazyLoadFastOpt;

        @SerializedName("edit_toolbar_component_lazy_load_opt")
        public final boolean editToolbarComponentLazyLoadOpt;

        @SerializedName("publish_anchor_force_check_opt")
        public final boolean publishAnchorForceCheckOpt;

        @SerializedName("publish_cancel_smart_beauty_opt")
        public final boolean publishCancelSmartBeautyOpt;

        @SerializedName("publish_co_create_opt")
        public final boolean publishCoCreateOpt;

        @SerializedName("publish_enter_page_mob_crash_opt")
        public final boolean publishEnterPageMobCrashOpt;

        @SerializedName("publish_enter_page_mob_opt")
        public final boolean publishEnterPageMobOpt;

        @SerializedName("publish_go_next_dialog_opt")
        public final boolean publishGoNextDialogOpt;

        @SerializedName("publish_hash_tag_request_opt")
        public final boolean publishHashTagRequestOpt;

        @SerializedName("publish_high_quality_reason_opt")
        public final boolean publishHighQualityReasonOpt;

        @SerializedName("publish_task_forbid_anchor_note_opt")
        public final boolean publishTaskForbidAnchorNoteOpt;

        @SerializedName("publish_task_publish_mob_crash_opt")
        public final boolean publishTaskPublishMobCrashOpt;

        @SerializedName("publish_task_publish_mob_opt")
        public final boolean publishTaskPublishMobOpt;

        @SerializedName("publish_task_start_dialog_opt")
        public final boolean publishTaskStartDialogOpt;

        @SerializedName("edit_slide_slip_bottom_sticker_load_music_panel_opt")
        public final boolean sliceSlipBottomStickerLoadMusicPanelOpt;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.editPerfMobOpt), Boolean.valueOf(this.editInfiniFakeFrameRemoveOpt), Boolean.valueOf(this.editBigIntentOpt), Boolean.valueOf(this.editMusicCutOpt), Boolean.valueOf(this.editTemplateSdkLoadOpt), Boolean.valueOf(this.editIlaSdkLoadOpt), Boolean.valueOf(this.editByteBenchRegisterOpt), Boolean.valueOf(this.editHdrToolBarOpt), Boolean.valueOf(this.editSlideEffectComponentLazyLoadOpt), Boolean.valueOf(this.editSlideEffectComponentLazyLoadFastOpt), Boolean.valueOf(this.editGenericTemplateComponentLazyLoadOpt), Boolean.valueOf(this.editGenericTemplateComponentLazyLoadFastOpt), Boolean.valueOf(this.editPlayControlComponentLazyLoadOpt), Boolean.valueOf(this.editToolbarComponentLazyLoadOpt), Boolean.valueOf(this.editToolbarComponentLazyLoadFastOpt), Boolean.valueOf(this.editThumbnailComponentLazyLoadOpt), Boolean.valueOf(this.editNoteThumbnailComponentLazyLoadOpt), Boolean.valueOf(this.editProgressBarComponentLazyLoadOpt), Boolean.valueOf(this.editPageCheckPointOpt), Boolean.valueOf(this.editMetaReadOpt), Boolean.valueOf(this.editPreviewBmpHelperOpt), Boolean.valueOf(this.editBottomBubbleShowOpt), Boolean.valueOf(this.editInfiniProjectSdkLoadOpt), Boolean.valueOf(this.editPreloadMusicOpt), Boolean.valueOf(this.editPublishReeditClearTimesOpt), Boolean.valueOf(this.sliceSlipBottomStickerLoadMusicPanelOpt), Boolean.valueOf(this.publishEnterPageMobOpt), Boolean.valueOf(this.publishEnterPageMobCrashOpt), Boolean.valueOf(this.publishCancelSmartBeautyOpt), Boolean.valueOf(this.publishGoNextDialogOpt), Boolean.valueOf(this.publishHighQualityReasonOpt), Boolean.valueOf(this.publishCoCreateOpt), Boolean.valueOf(this.publishHashTagRequestOpt), Boolean.valueOf(this.publishTaskStartDialogOpt), Boolean.valueOf(this.publishTaskPublishMobOpt), Boolean.valueOf(this.publishTaskPublishMobCrashOpt), Boolean.valueOf(this.publishAnchorForceCheckOpt), Boolean.valueOf(this.publishTaskForbidAnchorNoteOpt)};
        }

        public final Config copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24, boolean z25, boolean z26, boolean z27, boolean z28, boolean z29, boolean z30, boolean z31, boolean z32, boolean z33, boolean z34, boolean z35, boolean z36, boolean z37, boolean z38) {
            return new Config(z, z2, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, z13, z14, z15, z16, z17, z18, z19, z20, z21, z22, z23, z24, z25, z26, z27, z28, z29, z30, z31, z32, z33, z34, z35, z36, z37, z38);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Config) {
                return CheckNpe.checkEqual(((Config) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("EditorPerfOptSwitch$Config:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final boolean getEditBigIntentOpt() {
            return this.editBigIntentOpt;
        }

        public final boolean getEditBottomBubbleShowOpt() {
            return this.editBottomBubbleShowOpt;
        }

        public final boolean getEditByteBenchRegisterOpt() {
            return this.editByteBenchRegisterOpt;
        }

        public final boolean getEditGenericTemplateComponentLazyLoadFastOpt() {
            return this.editGenericTemplateComponentLazyLoadFastOpt;
        }

        public final boolean getEditGenericTemplateComponentLazyLoadOpt() {
            return this.editGenericTemplateComponentLazyLoadOpt;
        }

        public final boolean getEditHdrToolBarOpt() {
            return this.editHdrToolBarOpt;
        }

        public final boolean getEditIlaSdkLoadOpt() {
            return this.editIlaSdkLoadOpt;
        }

        public final boolean getEditInfiniFakeFrameRemoveOpt() {
            return this.editInfiniFakeFrameRemoveOpt;
        }

        public final boolean getEditInfiniProjectSdkLoadOpt() {
            return this.editInfiniProjectSdkLoadOpt;
        }

        public final boolean getEditMetaReadOpt() {
            return this.editMetaReadOpt;
        }

        public final boolean getEditMusicCutOpt() {
            return this.editMusicCutOpt;
        }

        public final boolean getEditNoteThumbnailComponentLazyLoadOpt() {
            return this.editNoteThumbnailComponentLazyLoadOpt;
        }

        public final boolean getEditPageCheckPointOpt() {
            return this.editPageCheckPointOpt;
        }

        public final boolean getEditPerfMobOpt() {
            return this.editPerfMobOpt;
        }

        public final boolean getEditPlayControlComponentLazyLoadOpt() {
            return this.editPlayControlComponentLazyLoadOpt;
        }

        public final boolean getEditPreloadMusicOpt() {
            return this.editPreloadMusicOpt;
        }

        public final boolean getEditPreviewBmpHelperOpt() {
            return this.editPreviewBmpHelperOpt;
        }

        public final boolean getEditProgressBarComponentLazyLoadOpt() {
            return this.editProgressBarComponentLazyLoadOpt;
        }

        public final boolean getEditPublishReeditClearTimesOpt() {
            return this.editPublishReeditClearTimesOpt;
        }

        public final boolean getEditSlideEffectComponentLazyLoadFastOpt() {
            return this.editSlideEffectComponentLazyLoadFastOpt;
        }

        public final boolean getEditSlideEffectComponentLazyLoadOpt() {
            return this.editSlideEffectComponentLazyLoadOpt;
        }

        public final boolean getEditTemplateSdkLoadOpt() {
            return this.editTemplateSdkLoadOpt;
        }

        public final boolean getEditThumbnailComponentLazyLoadOpt() {
            return this.editThumbnailComponentLazyLoadOpt;
        }

        public final boolean getEditToolbarComponentLazyLoadFastOpt() {
            return this.editToolbarComponentLazyLoadFastOpt;
        }

        public final boolean getEditToolbarComponentLazyLoadOpt() {
            return this.editToolbarComponentLazyLoadOpt;
        }

        public final boolean getPublishAnchorForceCheckOpt() {
            return this.publishAnchorForceCheckOpt;
        }

        public final boolean getPublishCancelSmartBeautyOpt() {
            return this.publishCancelSmartBeautyOpt;
        }

        public final boolean getPublishCoCreateOpt() {
            return this.publishCoCreateOpt;
        }

        public final boolean getPublishEnterPageMobCrashOpt() {
            return this.publishEnterPageMobCrashOpt;
        }

        public final boolean getPublishEnterPageMobOpt() {
            return this.publishEnterPageMobOpt;
        }

        public final boolean getPublishGoNextDialogOpt() {
            return this.publishGoNextDialogOpt;
        }

        public final boolean getPublishHashTagRequestOpt() {
            return this.publishHashTagRequestOpt;
        }

        public final boolean getPublishHighQualityReasonOpt() {
            return this.publishHighQualityReasonOpt;
        }

        public final boolean getPublishTaskForbidAnchorNoteOpt() {
            return this.publishTaskForbidAnchorNoteOpt;
        }

        public final boolean getPublishTaskPublishMobCrashOpt() {
            return this.publishTaskPublishMobCrashOpt;
        }

        public final boolean getPublishTaskPublishMobOpt() {
            return this.publishTaskPublishMobOpt;
        }

        public final boolean getPublishTaskStartDialogOpt() {
            return this.publishTaskStartDialogOpt;
        }

        public final boolean getSliceSlipBottomStickerLoadMusicPanelOpt() {
            return this.sliceSlipBottomStickerLoadMusicPanelOpt;
        }

        public Config() {
            this(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
        }

        public Config(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, boolean z23, boolean z24, boolean z25, boolean z26, boolean z27, boolean z28, boolean z29, boolean z30, boolean z31, boolean z32, boolean z33, boolean z34, boolean z35, boolean z36, boolean z37, boolean z38) {
            this.editPerfMobOpt = z;
            this.editInfiniFakeFrameRemoveOpt = z2;
            this.editBigIntentOpt = z3;
            this.editMusicCutOpt = z4;
            this.editTemplateSdkLoadOpt = z5;
            this.editIlaSdkLoadOpt = z6;
            this.editByteBenchRegisterOpt = z7;
            this.editHdrToolBarOpt = z8;
            this.editSlideEffectComponentLazyLoadOpt = z9;
            this.editSlideEffectComponentLazyLoadFastOpt = z10;
            this.editGenericTemplateComponentLazyLoadOpt = z11;
            this.editGenericTemplateComponentLazyLoadFastOpt = z12;
            this.editPlayControlComponentLazyLoadOpt = z13;
            this.editToolbarComponentLazyLoadOpt = z14;
            this.editToolbarComponentLazyLoadFastOpt = z15;
            this.editThumbnailComponentLazyLoadOpt = z16;
            this.editNoteThumbnailComponentLazyLoadOpt = z17;
            this.editProgressBarComponentLazyLoadOpt = z18;
            this.editPageCheckPointOpt = z19;
            this.editMetaReadOpt = z20;
            this.editPreviewBmpHelperOpt = z21;
            this.editBottomBubbleShowOpt = z22;
            this.editInfiniProjectSdkLoadOpt = z23;
            this.editPreloadMusicOpt = z24;
            this.editPublishReeditClearTimesOpt = z25;
            this.sliceSlipBottomStickerLoadMusicPanelOpt = z26;
            this.publishEnterPageMobOpt = z27;
            this.publishEnterPageMobCrashOpt = z28;
            this.publishCancelSmartBeautyOpt = z29;
            this.publishGoNextDialogOpt = z30;
            this.publishHighQualityReasonOpt = z31;
            this.publishCoCreateOpt = z32;
            this.publishHashTagRequestOpt = z33;
            this.publishTaskStartDialogOpt = z34;
            this.publishTaskPublishMobOpt = z35;
            this.publishTaskPublishMobCrashOpt = z36;
            this.publishAnchorForceCheckOpt = z37;
            this.publishTaskForbidAnchorNoteOpt = z38;
        }
    }

    public static Config LIZ() {
        return (Config) LIZIZ.getValue();
    }
}
