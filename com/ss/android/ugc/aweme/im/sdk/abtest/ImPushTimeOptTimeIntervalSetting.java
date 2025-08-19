package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_inner_push_delay_time_sec")
/* loaded from: classes.dex */
public final class ImPushTimeOptTimeIntervalSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ImPushTimeOptTimeIntervalSetting$TIME_INTERVAL$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.ImPushTimeOptTimeIntervalSetting$TIME_INTERVAL$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            int intValue = SettingsManager.getInstance().getIntValue("im_inner_push_delay_time_sec", 1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("settingTime ");
            sb.append(intValue);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            long j = 1000;
            if (intValue >= 0) {
                j = 1000 * intValue;
            }
            return Long.valueOf(j);
        }
    });

    public static final long LIZ() {
        return ((Number) LIZ.getValue()).longValue();
    }
}
