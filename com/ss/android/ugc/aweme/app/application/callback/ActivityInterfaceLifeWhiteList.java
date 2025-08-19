package com.ss.android.ugc.aweme.app.application.callback;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("activity_interface_life_white_list_v2")
/* loaded from: classes.dex */
public final class ActivityInterfaceLifeWhiteList {

    @Group(isDefault = true)
    public static final ArrayList<String> LIZ = new ArrayList<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ActivityInterfaceLifeWhiteList$value$2) new Function0<ArrayList<String>>() { // from class: com.ss.android.ugc.aweme.app.application.callback.ActivityInterfaceLifeWhiteList$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<String> invoke() {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                ArrayList<String> arrayList = ActivityInterfaceLifeWhiteList.LIZ;
                ArrayList<String> arrayList2 = (ArrayList) settingsManager.getValueSafely("activity_interface_life_white_list_v2", ArrayList.class, arrayList);
                if (arrayList2 == null) {
                    ArrayList<String> arrayList3 = ActivityInterfaceLifeWhiteList.LIZ;
                    return arrayList;
                }
                return arrayList2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.app24.cal1.ActivityInterfaceLifeWhiteList$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                ArrayList<String> arrayList4 = ActivityInterfaceLifeWhiteList.LIZ;
                return ActivityInterfaceLifeWhiteList.LIZ;
            }
        }
    });
}
