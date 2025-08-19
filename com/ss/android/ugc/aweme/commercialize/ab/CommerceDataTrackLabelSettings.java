package com.ss.android.ugc.aweme.commercialize.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("commerce_data_track_label")
/* loaded from: classes.dex */
public final class CommerceDataTrackLabelSettings {

    @Group(isDefault = true)
    public static final String[] LIZ = new String[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((CommerceDataTrackLabelSettings$whiteList$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.commercialize.ab.CommerceDataTrackLabelSettings$whiteList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                String[] strArr = CommerceDataTrackLabelSettings.LIZ;
                String[] strArr2 = (String[]) settingsManager.getValueSafely("commerce_data_track_label", String[].class, strArr);
                if (strArr2 == null) {
                    String[] strArr3 = CommerceDataTrackLabelSettings.LIZ;
                    return strArr;
                }
                return strArr2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ab.CommerceDataTrackLabelSettings$whiteList$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                String[] strArr4 = CommerceDataTrackLabelSettings.LIZ;
                return CommerceDataTrackLabelSettings.LIZ;
            }
        }
    });
}
