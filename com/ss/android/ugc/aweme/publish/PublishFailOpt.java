package com.ss.android.ugc.aweme.publish;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("publish_fail_opt_switch")
/* loaded from: classes11.dex */
public final class PublishFailOpt {

    @Group(isDefault = true)
    public static final Config LIZ = new Config(false, false, false, false, false, false, false, false, false, false, false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(334));

    public static final class Config {

        @SerializedName("ai_image_expand_task_opt")
        public final boolean aiImageExpandTaskOpt;

        @SerializedName("aweme_visible_ctrl_opt")
        public final boolean awemeVisibleCtrlOpt;

        @SerializedName("compile_background_stop_opt")
        public final boolean compileBackgroundStopOpt;

        @SerializedName("draft_restore_check_opt")
        public final boolean draftRestoreCheckOpt;

        @SerializedName("draft_save_check_opt")
        public final boolean draftSaveCheckOpt;

        @SerializedName("editor_copy_draft_opt")
        public final boolean editorCopyDraftOpt;

        @SerializedName("editor_to_publish_check_opt")
        public final boolean editorToPublishCheckOpt;

        @SerializedName("low_version_image_compile_opt")
        public final boolean lowVersionImageCompileOpt;

        @SerializedName("no_login_opt")
        public final boolean noLoginOpt;

        @SerializedName("publish_background_notification_opt")
        public final boolean publishBackgroundNotificationOpt;

        @SerializedName("share_video_opt")
        public final boolean shareVideoOpt;

        @SerializedName("ttnet_error_retry_opt")
        public final boolean ttnetErrorRetryOpt;

        @SerializedName("video_id_null_opt")
        public final boolean videoIdNullOpt;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.aiImageExpandTaskOpt), Boolean.valueOf(this.ttnetErrorRetryOpt), Boolean.valueOf(this.compileBackgroundStopOpt), Boolean.valueOf(this.publishBackgroundNotificationOpt), Boolean.valueOf(this.lowVersionImageCompileOpt), Boolean.valueOf(this.noLoginOpt), Boolean.valueOf(this.videoIdNullOpt), Boolean.valueOf(this.editorCopyDraftOpt), Boolean.valueOf(this.draftSaveCheckOpt), Boolean.valueOf(this.draftRestoreCheckOpt), Boolean.valueOf(this.editorToPublishCheckOpt), Boolean.valueOf(this.shareVideoOpt), Boolean.valueOf(this.awemeVisibleCtrlOpt)};
        }

        public final Config copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13) {
            return new Config(z, z2, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, z13);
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
            return CheckNpe.toStringFormat("PublishFailOpt$Config:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final boolean getAiImageExpandTaskOpt() {
            return this.aiImageExpandTaskOpt;
        }

        public final boolean getAwemeVisibleCtrlOpt() {
            return this.awemeVisibleCtrlOpt;
        }

        public final boolean getCompileBackgroundStopOpt() {
            return this.compileBackgroundStopOpt;
        }

        public final boolean getDraftRestoreCheckOpt() {
            return this.draftRestoreCheckOpt;
        }

        public final boolean getDraftSaveCheckOpt() {
            return this.draftSaveCheckOpt;
        }

        public final boolean getEditorCopyDraftOpt() {
            return this.editorCopyDraftOpt;
        }

        public final boolean getEditorToPublishCheckOpt() {
            return this.editorToPublishCheckOpt;
        }

        public final boolean getLowVersionImageCompileOpt() {
            return this.lowVersionImageCompileOpt;
        }

        public final boolean getNoLoginOpt() {
            return this.noLoginOpt;
        }

        public final boolean getPublishBackgroundNotificationOpt() {
            return this.publishBackgroundNotificationOpt;
        }

        public final boolean getShareVideoOpt() {
            return this.shareVideoOpt;
        }

        public final boolean getTtnetErrorRetryOpt() {
            return this.ttnetErrorRetryOpt;
        }

        public final boolean getVideoIdNullOpt() {
            return this.videoIdNullOpt;
        }

        public Config() {
            this(false, false, false, false, false, false, false, false, false, false, false, false, false);
        }

        public Config(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13) {
            this.aiImageExpandTaskOpt = z;
            this.ttnetErrorRetryOpt = z2;
            this.compileBackgroundStopOpt = z3;
            this.publishBackgroundNotificationOpt = z4;
            this.lowVersionImageCompileOpt = z5;
            this.noLoginOpt = z6;
            this.videoIdNullOpt = z7;
            this.editorCopyDraftOpt = z8;
            this.draftSaveCheckOpt = z9;
            this.draftRestoreCheckOpt = z10;
            this.editorToPublishCheckOpt = z11;
            this.shareVideoOpt = z12;
            this.awemeVisibleCtrlOpt = z13;
        }
    }

    public static Config LIZ() {
        return (Config) LIZIZ.getValue();
    }
}
