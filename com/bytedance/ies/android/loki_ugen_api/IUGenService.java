package com.bytedance.ies.android.loki_ugen_api;

import android.app.Application;
import com.bytedance.ies.android.loki_api.host.IHostAbilityDepend;
import com.bytedance.ies.android.loki_base.service.ITypedComponentService;

/* loaded from: classes26.dex */
public interface IUGenService extends ITypedComponentService {
    void initialize(Application application, IHostAbilityDepend iHostAbilityDepend);
}
