package com.ss.android.ugc.aweme.profile.panda.network;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@SettingsKey("profile_network_ban_report_list")
/* loaded from: classes.dex */
public final class ProfileNetworkBanReportConfigSettings {

    @Group(isDefault = true, value = "默认列表")
    public static final ArrayList<String> LIZ = new ArrayList<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.profile.panda.network.ProfileNetworkBanReportConfigSettings$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                ArrayList<String> arrayList = ProfileNetworkBanReportConfigSettings.LIZ;
                List<? extends String> list = (List) settingsManager.getValueSafely("profile_network_ban_report_list", ArrayList.class, arrayList);
                if (list == null) {
                    ArrayList<String> arrayList2 = ProfileNetworkBanReportConfigSettings.LIZ;
                    return arrayList;
                }
                return list;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.n.ProfileNetworkBanReportConfigSettings$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                ArrayList<String> arrayList3 = ProfileNetworkBanReportConfigSettings.LIZ;
                return ProfileNetworkBanReportConfigSettings.LIZ;
            }
        }
    });
}
