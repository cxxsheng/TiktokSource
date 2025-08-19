package com.ss.android.ugc.aweme.bullet.api;

import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import java.util.Map;

/* loaded from: classes25.dex */
public interface IBulletMonitorService {
    void reportXRequestError(XContextProviderFactory xContextProviderFactory, Map<String, ? extends Object> map);
}
