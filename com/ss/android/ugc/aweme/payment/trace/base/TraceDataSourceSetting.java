package com.ss.android.ugc.aweme.payment.trace.base;

import X.C362501Me;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("trace_data_source_config")
/* loaded from: classes.dex */
public final class TraceDataSourceSetting {
    public static final TraceDataSourceSetting LIZ = new TraceDataSourceSetting();

    @Group(isDefault = true, value = "默认值")
    public static final C362501Me LIZIZ = new C362501Me(null);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((TraceDataSourceSetting$value$2) new Function0<C362501Me>() { // from class: com.ss.android.ugc.aweme.payment.trace.base.TraceDataSourceSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C362501Me invoke() {
            return (C362501Me) SettingsManager.getInstance().getValueSafely("trace_data_source_config", C362501Me.class, TraceDataSourceSetting.LIZIZ);
        }
    });
}
