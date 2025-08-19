package com.bytedance.caijing.sdk.infra.base.impl.container.annie_container.extension;

import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.api.env.INetEnv;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes26.dex */
public final class CJPayEnvHelper {
    public static final CJPayEnvHelper LIZ = new CJPayEnvHelper();

    public static Map LIZ() {
        INetEnv netEnvHelper;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CJHostService cJHostService = (CJHostService) CJServiceManager.INSTANCE.getService(CJHostService.class);
        if (cJHostService != null && (netEnvHelper = cJHostService.getNetEnvHelper()) != null) {
            if (netEnvHelper.isBoe()) {
                linkedHashMap.put("X-USE-BOE", ProfileManager.VERSION);
                linkedHashMap.put("X-TT-ENV", KtSafeMethodExtensionKt.or(netEnvHelper.getEnvChannel(), "prod"));
            } else if (netEnvHelper.isPpe()) {
                linkedHashMap.put("X-USE-PPE", ProfileManager.VERSION);
                linkedHashMap.put("X-TT-ENV", KtSafeMethodExtensionKt.or(netEnvHelper.getEnvChannel(), "prod"));
                return linkedHashMap;
            }
        }
        return linkedHashMap;
    }
}
