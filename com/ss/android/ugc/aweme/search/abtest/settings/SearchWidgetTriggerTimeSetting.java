package com.ss.android.ugc.aweme.search.abtest.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("search_widget_trigger_time")
/* loaded from: classes.dex */
public final class SearchWidgetTriggerTimeSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchWidgetTriggerTimeSetting$triggerTimeFactor$2) new Function0<Float>() { // from class: com.ss.android.ugc.aweme.search.abtest.settings.SearchWidgetTriggerTimeSetting$triggerTimeFactor$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Float invoke() {
            float floatValue = 0.0f;
            try {
                floatValue = SettingsManager.getInstance().getFloatValue("search_widget_trigger_time", 0.0f);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ab.set1.SearchWidgetTriggerTimeSetting$triggerTimeFactor$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = SearchWidgetTriggerTimeSetting.LIZ;
            }
            return Float.valueOf(floatValue);
        }
    });
}
