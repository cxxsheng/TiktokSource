package com.bytedance.caijing.sdk.infra.base.api.plugin;

import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import java.util.Map;

/* loaded from: classes35.dex */
public interface PlugInSaasService extends ICJService {
    boolean checkIsCaijingSaasEnv();

    Map<String, String> getSaasHeaders();

    String getSaasUrl(String str);

    boolean hasEnvHeader(String str);

    boolean isSaasJsbRequest(String str);

    boolean isSaasRequest(String str);
}
