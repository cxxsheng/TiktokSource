package com.bytedance.ttcjpaysdk.code.fkm.api;

import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import com.bytedance.ttcjpaysdk.code.fkm.api.experiment.ICJFkmHostExperimentApi;

/* loaded from: classes35.dex */
public interface CJFkmHostService extends ICJService {
    ICJFkmHostExperimentApi getHostExperimentApi();

    void refreshHomeSideBar(String str, String str2);
}
