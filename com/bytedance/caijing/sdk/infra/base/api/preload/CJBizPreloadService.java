package com.bytedance.caijing.sdk.infra.base.api.preload;

import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes35.dex */
public interface CJBizPreloadService extends ICJService {
    boolean checkYuefuTemplatePreloaded(String str);

    void preloadYuefuTemplate();
}
