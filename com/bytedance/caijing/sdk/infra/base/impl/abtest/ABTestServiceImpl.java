package com.bytedance.caijing.sdk.infra.base.impl.abtest;

import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.api.abtest.ABTestService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.ExperimentKey;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ABTestServiceImpl implements ABTestService {
    @Override // com.bytedance.caijing.sdk.infra.base.api.abtest.ABTestService
    public final boolean checkABSDKInstalled() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.dataplatform.ABExtraProvider");
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.ab.ABTestServiceImpl", "checkABSDKInstalled", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.abtest.ABTestService
    public final void addExtraParameter(Map<String, String> parameter) {
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        ExperimentManager.LIZ(parameter);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.abtest.ABTestService
    public final void setting(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (ExperimentEntityUtiilKt.setting(key, Object.class, new Object(), Setting.INSTANCE.isSticky()) == null) {
            Intrinsics.throwNpe();
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.abtest.ABTestService
    public final <T> T experimentKeyGetValue(String key, Class<T> type, T t2, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        ExperimentKey experimentKey = new ExperimentKey(key, type, t2);
        experimentKey.LIZ = false;
        return (T) experimentKey.LIZ(z);
    }
}
