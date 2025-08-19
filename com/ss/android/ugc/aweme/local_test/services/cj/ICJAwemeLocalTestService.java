package com.ss.android.ugc.aweme.local_test.services.cj;

import com.bytedance.ttcjpaysdk.code.fkm.api.experiment.ICJFkmHostExperimentApi;

/* loaded from: classes35.dex */
public interface ICJAwemeLocalTestService {
    ICJFkmHostExperimentApi getFkmHostExperimentApi();

    void showCJAnnieXToast(String str);

    void showCJH5DeprecatedTip();

    void showCJH5JSBRegisterFailMsg();

    void showCJH5OverrideFailMsg();

    void showPluginNotReadyEnvTip();
}
