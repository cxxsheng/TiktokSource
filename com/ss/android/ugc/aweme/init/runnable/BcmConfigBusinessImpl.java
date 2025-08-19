package com.ss.android.ugc.aweme.init.runnable;

import X.C2303171Eym;
import com.bytedance.android.bcm.api.provider.IBcmConfigBusinessProvider;
import com.ss.android.ugc.aweme.experiment.BcmSdkLazyInitOpt;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class BcmConfigBusinessImpl implements IBcmConfigBusinessProvider {
    public static final BcmConfigBusinessImpl LIZ = new BcmConfigBusinessImpl();

    public static BcmConfigBusinessImpl LIZIZ() {
        return new BcmConfigBusinessImpl();
    }

    @Override // com.bytedance.android.bcm.api.provider.IBcmConfigBusinessProvider
    public final boolean isLazyOpt() {
        return ((Boolean) BcmSdkLazyInitOpt.LIZIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.bcm.api.provider.IBcmConfigBusinessProvider
    public final Map<String, C2303171Eym> LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C2303171Eym c2303171Eym = new C2303171Eym();
        c2303171Eym.LIZ = true;
        linkedHashMap.put("page_show", c2303171Eym);
        return linkedHashMap;
    }
}
