package com.ss.android.ugc.aweme.im.sdk.setting;

import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_feed_skylight_valid_role_id")
/* loaded from: classes.dex */
public final class IMGlobalPlaneTopWindowRoleIdSettings {

    @Group(isDefault = true, value = "默认")
    public static final ArrayList<Long> LIZ = new ArrayList<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((IMGlobalPlaneTopWindowRoleIdSettings$array$2) new Function0<ArrayList<Long>>() { // from class: com.ss.android.ugc.aweme.im.sdk.setting.IMGlobalPlaneTopWindowRoleIdSettings$array$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<Long> invoke() {
            ArrayList<Long> arrayList;
            try {
                arrayList = (ArrayList) SettingsManager.getInstance().getValueSafely("im_feed_skylight_valid_role_id", ArrayList.class, IMGlobalPlaneTopWindowRoleIdSettings.LIZ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.set.IMGlobalPlaneTopWindowRoleIdSettings$array$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C559630LqQ.LJI(th, false, false, 14);
                arrayList = null;
            }
            if (arrayList == null) {
                return IMGlobalPlaneTopWindowRoleIdSettings.LIZ;
            }
            return arrayList;
        }
    });
}
