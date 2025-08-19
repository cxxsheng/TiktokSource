package com.ss.android.ugc.aweme.publish;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("editor_anr_and_crash_fix_switch")
/* loaded from: classes11.dex */
public final class EditorAnrCrashFixSwitch {

    @Group(isDefault = true)
    public static final Config LIZ = new Config(false, false, false, false, false, false, false, false, PageSessionHandleDelay.DEFAULT, false, false, false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(297));

    public static final class Config {

        @SerializedName("advanced_video_reverse_video_opt")
        public final boolean advancedVideoReverseVideoOpt;

        @SerializedName("bottom_sticker_seek_time_opt")
        public final boolean bottomStickerSeekTimeOpt;

        @SerializedName("cut_same_seek_time_opt")
        public final boolean cutSameSeekTimeOpt;

        @SerializedName("draft_type_calc_crash_opt")
        public final boolean draftTypeCalcCrashOpt;

        @SerializedName("effect_seek_time_opt")
        public final boolean effectSeekTimeOpt;

        @SerializedName("enter_editor_composer_check_opt")
        public final boolean enterEditorComposerCheckOpt;

        @SerializedName("generic_template_seek_time_opt")
        public final boolean genericTemplateSeekTimeOpt;

        @SerializedName("get_music_default_algorithm_opt")
        public final boolean getMusicDefaultAlgorithmOpt;

        @SerializedName("live_photo_seek_time_opt")
        public final boolean livePhotoSeekTimeOpt;

        @SerializedName("music_seek_time_opt")
        public final boolean musicSeekTimeOpt;

        @SerializedName("nle_player_destroy_opt")
        public final boolean nlePlayerDestroyOpt;

        @SerializedName("outer_import_source_file_name_too_long_opt")
        public final boolean outerImportSourceFileNameTooLongOpt;

        @SerializedName("seek_time_opt_timeout")
        public final long seekTimeOptTimeout;

        @SerializedName("text_editor_drag_crash_opt")
        public final boolean textEditorDragCrashOpt;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.nlePlayerDestroyOpt), Boolean.valueOf(this.getMusicDefaultAlgorithmOpt), Boolean.valueOf(this.musicSeekTimeOpt), Boolean.valueOf(this.livePhotoSeekTimeOpt), Boolean.valueOf(this.effectSeekTimeOpt), Boolean.valueOf(this.cutSameSeekTimeOpt), Boolean.valueOf(this.bottomStickerSeekTimeOpt), Boolean.valueOf(this.genericTemplateSeekTimeOpt), Long.valueOf(this.seekTimeOptTimeout), Boolean.valueOf(this.textEditorDragCrashOpt), Boolean.valueOf(this.draftTypeCalcCrashOpt), Boolean.valueOf(this.advancedVideoReverseVideoOpt), Boolean.valueOf(this.outerImportSourceFileNameTooLongOpt), Boolean.valueOf(this.enterEditorComposerCheckOpt)};
        }

        public final Config copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, long j, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13) {
            return new Config(z, z2, z3, z4, z5, z6, z7, z8, j, z9, z10, z11, z12, z13);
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
            return CheckNpe.toStringFormat("EditorAnrCrashFixSwitch$Config:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final boolean getAdvancedVideoReverseVideoOpt() {
            return this.advancedVideoReverseVideoOpt;
        }

        public final boolean getBottomStickerSeekTimeOpt() {
            return this.bottomStickerSeekTimeOpt;
        }

        public final boolean getCutSameSeekTimeOpt() {
            return this.cutSameSeekTimeOpt;
        }

        public final boolean getDraftTypeCalcCrashOpt() {
            return this.draftTypeCalcCrashOpt;
        }

        public final boolean getEffectSeekTimeOpt() {
            return this.effectSeekTimeOpt;
        }

        public final boolean getEnterEditorComposerCheckOpt() {
            return this.enterEditorComposerCheckOpt;
        }

        public final boolean getGenericTemplateSeekTimeOpt() {
            return this.genericTemplateSeekTimeOpt;
        }

        public final boolean getGetMusicDefaultAlgorithmOpt() {
            return this.getMusicDefaultAlgorithmOpt;
        }

        public final boolean getLivePhotoSeekTimeOpt() {
            return this.livePhotoSeekTimeOpt;
        }

        public final boolean getMusicSeekTimeOpt() {
            return this.musicSeekTimeOpt;
        }

        public final boolean getNlePlayerDestroyOpt() {
            return this.nlePlayerDestroyOpt;
        }

        public final boolean getOuterImportSourceFileNameTooLongOpt() {
            return this.outerImportSourceFileNameTooLongOpt;
        }

        public final long getSeekTimeOptTimeout() {
            return this.seekTimeOptTimeout;
        }

        public final boolean getTextEditorDragCrashOpt() {
            return this.textEditorDragCrashOpt;
        }

        public Config() {
            this(false, false, false, false, false, false, false, false, PageSessionHandleDelay.DEFAULT, false, false, false, false, false);
        }

        public Config(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, long j, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13) {
            this.nlePlayerDestroyOpt = z;
            this.getMusicDefaultAlgorithmOpt = z2;
            this.musicSeekTimeOpt = z3;
            this.livePhotoSeekTimeOpt = z4;
            this.effectSeekTimeOpt = z5;
            this.cutSameSeekTimeOpt = z6;
            this.bottomStickerSeekTimeOpt = z7;
            this.genericTemplateSeekTimeOpt = z8;
            this.seekTimeOptTimeout = j;
            this.textEditorDragCrashOpt = z9;
            this.draftTypeCalcCrashOpt = z10;
            this.advancedVideoReverseVideoOpt = z11;
            this.outerImportSourceFileNameTooLongOpt = z12;
            this.enterEditorComposerCheckOpt = z13;
        }
    }

    public static Config LIZ() {
        return (Config) LIZIZ.getValue();
    }
}
