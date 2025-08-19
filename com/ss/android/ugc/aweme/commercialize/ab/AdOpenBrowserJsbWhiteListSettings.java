package com.ss.android.ugc.aweme.commercialize.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("ad_open_browser_jsb_white_list")
/* loaded from: classes.dex */
public final class AdOpenBrowserJsbWhiteListSettings {

    @Group(isDefault = true)
    public static final ArrayList<String> LIZ = new ArrayList<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((AdOpenBrowserJsbWhiteListSettings$whiteList$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.commercialize.ab.AdOpenBrowserJsbWhiteListSettings$whiteList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                ArrayList<String> arrayList = AdOpenBrowserJsbWhiteListSettings.LIZ;
                List<? extends String> list = (List) settingsManager.getValueSafely("ad_open_browser_jsb_white_list", ArrayList.class, arrayList);
                if (list == null) {
                    ArrayList<String> arrayList2 = AdOpenBrowserJsbWhiteListSettings.LIZ;
                    return arrayList;
                }
                return list;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ab.AdOpenBrowserJsbWhiteListSettings$whiteList$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                ArrayList<String> arrayList3 = AdOpenBrowserJsbWhiteListSettings.LIZ;
                return AdOpenBrowserJsbWhiteListSettings.LIZ;
            }
        }
    });
}
