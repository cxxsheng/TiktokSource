package com.tt.miniapp.business.media.cut;

import android.app.Activity;
import com.bytedance.bdp.app.miniapp.bdpservice.IClipManager;
import com.bytedance.bdp.serviceapi.hostimpl.share.BdpShareCallback;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.option.share.ShareInfoModel;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class AbsClipManager implements IClipManager {

    public interface ClipCallback {
        void onFail(int i, String str);

        void onSuccess(ClipResult clipResult);
    }

    public interface ClipTask {
        void cancelClip();
    }

    public abstract ClipTask getClipTask();

    public abstract boolean isClipAbilityEnable();

    public abstract ClipTask silentClip(Activity activity, String str, List<String> list, ShareInfoModel shareInfoModel, ClipCallback clipCallback, BdpShareCallback bdpShareCallback);

    public static final class ClipResult {
        public final String generateVideoPath;

        private Object[] getObjects() {
            return new Object[]{this.generateVideoPath};
        }

        public final ClipResult copy(String generateVideoPath) {
            Intrinsics.checkNotNullParameter(generateVideoPath, "generateVideoPath");
            return new ClipResult(generateVideoPath);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ClipResult) {
                return CheckNpe.checkEqual(((ClipResult) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("AbsClipManager$ClipResult:%s", getObjects());
        }

        public final String getGenerateVideoPath() {
            return this.generateVideoPath;
        }

        public ClipResult(String generateVideoPath) {
            Intrinsics.checkNotNullParameter(generateVideoPath, "generateVideoPath");
            this.generateVideoPath = generateVideoPath;
        }
    }
}
