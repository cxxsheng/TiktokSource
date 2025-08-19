package com.bytedance.im.core.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ImCopyShareMergeABManager {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new ImCopyShareMergeABManager();
    }

    public static final class ShareMergeRefactorConfig {

        @SerializedName("enable")
        public final boolean LIZ;

        @SerializedName("version")
        public final int LIZIZ;

        public final Object[] LIZIZ() {
            return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ShareMergeRefactorConfig) {
                return CheckNpe.checkEqual(((ShareMergeRefactorConfig) obj).LIZIZ(), LIZIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("ImCopyShareMergeABManager$ShareMergeRefactorConfig:%s,%s", LIZIZ());
        }

        public final boolean LIZ() {
            return this.LIZ;
        }

        public final int LIZJ() {
            return this.LIZIZ;
        }

        public ShareMergeRefactorConfig() {
            this(false, 1);
        }

        public ShareMergeRefactorConfig(boolean z, int i) {
            this.LIZ = z;
            this.LIZIZ = i;
        }
    }

    @JvmStatic
    public static final ShareMergeRefactorConfig LIZ(IMSdkContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
            ShareMergeRefactorConfig shareMergeRefactorConfig = new ShareMergeRefactorConfig(false, 1);
            aBSettingsManager.getClass();
            return (ShareMergeRefactorConfig) ABSettingsManager.LIZLLL(context, "im_share_merge_refactor_copy", shareMergeRefactorConfig, false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.exp1.ImCopyShareMergeABManager", "gva", "java/lang/Exception", ProfileManager.VERSION);
            return new ShareMergeRefactorConfig(false, 1);
        }
    }
}
