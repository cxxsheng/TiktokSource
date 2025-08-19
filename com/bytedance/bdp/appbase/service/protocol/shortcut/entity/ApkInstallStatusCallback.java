package com.bytedance.bdp.appbase.service.protocol.shortcut.entity;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes3.dex */
public interface ApkInstallStatusCallback {
    public static final Companion Companion = Companion.LIZ;

    void onResult(int i);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final String[] LIZIZ = {"permission_denied", "not_in_whitelist", "download_fail", "user cancel", "install_fail", "install_success", "unknown_error", "internal_error", "feature is not supported in app", "already_newest", "not_exist", "need_update", "service_error", "param_error", "server_change_appid", "is_apk_installed", "service_error_no_version", "service_error_no_link", "user cancel install"};

        public final String getStatusValue(int i) {
            try {
                return LIZIZ[i];
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.se.pro12.sho2.ent1.apk4", "gstava", "java/lang/Exception", ProfileManager.VERSION);
                return "";
            }
        }
    }
}
