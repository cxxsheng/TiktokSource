package com.ss.android.ugc.aweme.feed.cocreate.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("cocreate_accept_higher_priority_enter_from_page_list")
/* loaded from: classes.dex */
public final class CoCreateHigherPriorityPageListSettings {

    @Group(isDefault = true)
    public static final String[] LIZ = {"message"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((CoCreateHigherPriorityPageListSettings$higherPriorityListValue$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.feed.cocreate.experiment.CoCreateHigherPriorityPageListSettings$higherPriorityListValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            boolean z;
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                String[] strArr = CoCreateHigherPriorityPageListSettings.LIZ;
                String[] strArr2 = (String[]) settingsManager.getValueSafely("cocreate_accept_higher_priority_enter_from_page_list", String[].class, strArr);
                boolean z2 = true;
                if (strArr2 != null) {
                    if (strArr2.length != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        z2 = false;
                    }
                }
                if (!z2) {
                    return ArraysKt___ArraysJvmKt.asList(strArr2);
                }
                return ArraysKt___ArraysJvmKt.asList(strArr);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.coc.ex.CoCreateHigherPriorityPageListSettings$higherPriorityListValue$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return ArraysKt___ArraysJvmKt.asList(CoCreateHigherPriorityPageListSettings.LIZ);
            }
        }
    });
}
