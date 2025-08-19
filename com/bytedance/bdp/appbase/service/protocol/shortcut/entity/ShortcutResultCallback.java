package com.bytedance.bdp.appbase.service.protocol.shortcut.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes3.dex */
public interface ShortcutResultCallback {

    public enum ShortcutError {
        PERMISSION_DENY,
        DEVICE_UNSUPPORTED,
        FEATURE_UNSUPPORTED,
        TIMEOUT,
        PROCESS_FINISH,
        FAIL,
        UPDATE_DENY,
        USER_CANCEL
    }

    void onFail(ShortcutError shortcutError);

    void onSuccess(ShortcutInfo shortcutInfo);

    public static final class ShortcutInfo {
        public final boolean LIZ;
        public final boolean LIZIZ;

        public final Object[] LIZ() {
            return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ShortcutInfo) {
                return CheckNpe.checkEqual(((ShortcutInfo) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("ShortcutResultCallback$ShortcutInfo:%s,%s", LIZ());
        }

        public ShortcutInfo(boolean z, boolean z2) {
            this.LIZ = z;
            this.LIZIZ = z2;
        }
    }
}
