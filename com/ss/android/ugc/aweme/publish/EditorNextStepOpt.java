package com.ss.android.ugc.aweme.publish;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("editor_next_step_opt_switch")
/* loaded from: classes11.dex */
public final class EditorNextStepOpt {

    @Group(isDefault = true)
    public static final Config LIZ = new Config(false, false, false, 0, false, false, false, false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(298));

    public static final class Config {

        @SerializedName("data_prefetch_data_diff_opt")
        public final boolean dataPrefetchDataDiffOpt;

        @SerializedName("editor_diff_nle_opt")
        public final int editorDiffNleOpt;

        @SerializedName("editor_diff_opt")
        public final boolean editorDiffOpt;

        @SerializedName("metadata_read_opt")
        public final boolean metadataReadOpt;

        @SerializedName("next_task_queue_opt")
        public final boolean nextTaskQueueOpt;

        @SerializedName("no_page_animation")
        public final boolean noPageAnimation;

        @SerializedName("publish_backup_cover_opt")
        public final boolean publishBackupCoverOpt;

        @SerializedName("publish_bottom_bar_load_opt")
        public final boolean publishBottomBarLoadOpt;

        @SerializedName("publish_pre_publish_delay")
        public final boolean publishPrePublishDelay;

        @SerializedName("publish_settings_load_delay")
        public final boolean publishSettingsLoadDelay;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.metadataReadOpt), Boolean.valueOf(this.nextTaskQueueOpt), Boolean.valueOf(this.editorDiffOpt), Integer.valueOf(this.editorDiffNleOpt), Boolean.valueOf(this.dataPrefetchDataDiffOpt), Boolean.valueOf(this.noPageAnimation), Boolean.valueOf(this.publishSettingsLoadDelay), Boolean.valueOf(this.publishPrePublishDelay), Boolean.valueOf(this.publishBottomBarLoadOpt), Boolean.valueOf(this.publishBackupCoverOpt)};
        }

        public final Config copy(boolean z, boolean z2, boolean z3, int i, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
            return new Config(z, z2, z3, i, z4, z5, z6, z7, z8, z9);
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
            return CheckNpe.toStringFormat("EditorNextStepOpt$Config:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final boolean getDataPrefetchDataDiffOpt() {
            return this.dataPrefetchDataDiffOpt;
        }

        public final int getEditorDiffNleOpt() {
            return this.editorDiffNleOpt;
        }

        public final boolean getEditorDiffOpt() {
            return this.editorDiffOpt;
        }

        public final boolean getMetadataReadOpt() {
            return this.metadataReadOpt;
        }

        public final boolean getNextTaskQueueOpt() {
            return this.nextTaskQueueOpt;
        }

        public final boolean getNoPageAnimation() {
            return this.noPageAnimation;
        }

        public final boolean getPublishBackupCoverOpt() {
            return this.publishBackupCoverOpt;
        }

        public final boolean getPublishBottomBarLoadOpt() {
            return this.publishBottomBarLoadOpt;
        }

        public final boolean getPublishPrePublishDelay() {
            return this.publishPrePublishDelay;
        }

        public final boolean getPublishSettingsLoadDelay() {
            return this.publishSettingsLoadDelay;
        }

        public Config() {
            this(false, false, false, 0, false, false, false, false, false, false);
        }

        public Config(boolean z, boolean z2, boolean z3, int i, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
            this.metadataReadOpt = z;
            this.nextTaskQueueOpt = z2;
            this.editorDiffOpt = z3;
            this.editorDiffNleOpt = i;
            this.dataPrefetchDataDiffOpt = z4;
            this.noPageAnimation = z5;
            this.publishSettingsLoadDelay = z6;
            this.publishPrePublishDelay = z7;
            this.publishBottomBarLoadOpt = z8;
            this.publishBackupCoverOpt = z9;
        }
    }

    public static Config LIZ() {
        return (Config) LIZIZ.getValue();
    }
}
