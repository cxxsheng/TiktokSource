package com.ss.android.ugc.awemepushlib.interaction;

import X.C0HDD;
import X.C0I1O;
import X.C3104012d;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.awemepushapi.IPushSettingsManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class PushSettingManagerService implements IPushSettingsManager {
    public static volatile PushSettingManagerService LIZ;

    public static PushSettingManagerService LJ() {
        if (LIZ == null) {
            synchronized (PushSettingManagerService.class) {
                if (LIZ == null) {
                    LIZ = new PushSettingManagerService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushSettingsManager
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushSettingsManager
    public final void LIZIZ() {
        C0I1O.LIZ().storeLong("push_setting_red_dot_click_time_v4", System.currentTimeMillis());
    }

    public static IPushSettingsManager LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPushSettingsManager.class, false);
        if (serviceFromMap != null) {
            return (IPushSettingsManager) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushSettingsManager
    public final boolean canShowRedDot() {
        long j = C0I1O.LIZ().getLong("push_setting_red_dot_click_time_v4", 0L);
        if (C3104012d.LIZ && System.currentTimeMillis() - j > ABManager.getInstance().getLongValue(true, "push_setting_red_dot_interval", 31744, 2592000000L) && !C0HDD.LIZJ(ApplicationHolder.getApplication())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.awemepushapi.IPushSettingsManager
    public final boolean LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return false;
        }
        boolean z = C0I1O.LIZ().getBoolean("push_setting_update_toast_v4", false);
        if (!C3104012d.LIZ || z) {
            return false;
        }
        CharSequence text = fragmentActivity.getText(R.string.__res_0x7f1172aa);
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivity, text, null, null, 0, false, null, false, 236, null);
        C0I1O.LIZ().storeBoolean("push_setting_update_toast_v4", true);
        return true;
    }
}
