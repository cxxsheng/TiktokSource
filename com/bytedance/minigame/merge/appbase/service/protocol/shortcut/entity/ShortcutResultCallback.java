package com.bytedance.minigame.merge.appbase.service.protocol.shortcut.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes3.dex */
public interface ShortcutResultCallback {

    public static final class DefaultImpls {
        public static void onCancel(ShortcutResultCallback shortcutResultCallback) {
        }
    }

    public enum ShortcutError {
        PERMISSION_DENY,
        FEATURE_UNSUPPORTED,
        TIMEOUT,
        FAIL,
        UPDATE_DENY,
        USER_CANCEL
    }

    void onCancel();

    void onFail(ShortcutError shortcutError);

    void onSuccess(ShortcutInfo shortcutInfo);

    public static final class ShortcutInfo {
        public final boolean isInstalled;
        public final boolean isNeedUpdate;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.isInstalled), Boolean.valueOf(this.isNeedUpdate)};
        }

        public final boolean component1() {
            return this.isInstalled;
        }

        public final boolean component2() {
            return this.isNeedUpdate;
        }

        public final ShortcutInfo copy(boolean z, boolean z2) {
            return new ShortcutInfo(z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ShortcutInfo) {
                return CheckNpe.checkEqual(((ShortcutInfo) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("ShortcutResultCallback$ShortcutInfo:%s,%s", getObjects());
        }

        public ShortcutInfo(boolean z, boolean z2) {
            this.isInstalled = z;
            this.isNeedUpdate = z2;
        }
    }
}
