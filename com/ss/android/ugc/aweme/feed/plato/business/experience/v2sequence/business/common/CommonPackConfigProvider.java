package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.common;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.PackConfigProvider;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceConfig;
import java.util.List;

/* loaded from: classes12.dex */
public final class CommonPackConfigProvider implements PackConfigProvider {
    public static CommonPackConfigProvider LIZ() {
        return new CommonPackConfigProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.PackConfigProvider
    public final List<SequenceConfig> getConfigs() {
        CommonPackConfigData commonPackConfigData = CommonPackConfigAB.LIZ;
        return (List) CommonPackConfigAB.LIZIZ.getValue();
    }
}
