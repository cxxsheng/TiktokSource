package com.bytedance.ies.im.core.opt;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.client.IMSdkTraceConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("im_sdk_trace_config")
/* loaded from: classes37.dex */
public final class SdkOptionsTraceConfigSettings {

    @Group(isDefault = true, value = "Default")
    public static final IMSdkTraceConfig DEFAULT;
    public static final SdkOptionsTraceConfigSettings INSTANCE = new SdkOptionsTraceConfigSettings();
    public static final Lazy value$delegate;

    public final IMSdkTraceConfig getDEFAULT() {
        return DEFAULT;
    }

    public final IMSdkTraceConfig getValue() {
        return (IMSdkTraceConfig) value$delegate.getValue();
    }

    static {
        IMSdkTraceConfig iMSdkTraceConfig = new IMSdkTraceConfig();
        iMSdkTraceConfig.enableNetworkTrace = true;
        iMSdkTraceConfig.logCmdUsage = true;
        DEFAULT = iMSdkTraceConfig;
        value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(54));
    }
}
