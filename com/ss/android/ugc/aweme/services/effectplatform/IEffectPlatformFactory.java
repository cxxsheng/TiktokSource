package com.ss.android.ugc.aweme.services.effectplatform;

import X.C0GU1;
import com.ss.android.ugc.effectmanager.EffectConfiguration;
import com.ss.android.ugc.effectmanager.link.model.host.Host;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public interface IEffectPlatformFactory {
    C0GU1 create(EffectPlatformBuilder effectPlatformBuilder);

    C0GU1 create(EffectPlatformBuilder effectPlatformBuilder, boolean z);

    C0GU1 create(EffectConfiguration.Builder builder, Function1<? super EffectConfiguration, Unit> function1);

    EffectConfiguration.Builder createEffectConfigurationBuilder(EffectPlatformBuilder effectPlatformBuilder, boolean z);

    String getAccessKey();

    String getEffectChannel();

    List<Host> getHosts();

    public static final class DefaultImpls {
        public static /* synthetic */ EffectConfiguration.Builder createEffectConfigurationBuilder$default(IEffectPlatformFactory iEffectPlatformFactory, EffectPlatformBuilder effectPlatformBuilder, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    z = true;
                }
                return iEffectPlatformFactory.createEffectConfigurationBuilder(effectPlatformBuilder, z);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createEffectConfigurationBuilder");
        }
    }
}
