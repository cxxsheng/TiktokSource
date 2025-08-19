package com.ss.android.ugc.aweme.publish;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("publish_fail_opt_2_switch")
/* loaded from: classes2.dex */
public final class PublishFailOpt2 {

    @Group(isDefault = true)
    public static final Config LIZ = new Config(false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(456));

    public static final class Config {

        @SerializedName("draft_restore_check_opt")
        public final boolean draftRestoreCheckOpt;

        @SerializedName("editor_to_publish_check_file_opt")
        public final boolean editorToPublishCheckFileOpt;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.editorToPublishCheckFileOpt), Boolean.valueOf(this.draftRestoreCheckOpt)};
        }

        public final Config copy(boolean z, boolean z2) {
            return new Config(z, z2);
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
            return CheckNpe.toStringFormat("PublishFailOpt2$Config:%s,%s", getObjects());
        }

        public final boolean getDraftRestoreCheckOpt() {
            return this.draftRestoreCheckOpt;
        }

        public final boolean getEditorToPublishCheckFileOpt() {
            return this.editorToPublishCheckFileOpt;
        }

        public Config() {
            this(false, false);
        }

        public Config(boolean z, boolean z2) {
            this.editorToPublishCheckFileOpt = z;
            this.draftRestoreCheckOpt = z2;
        }
    }
}
