package com.bytedance.android.livesdkapi.service;

import com.bytedance.android.live.base.IService;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public interface IDiagnoseDataManager extends IService {
    void addDiagnoseData(JSONObject jSONObject);

    boolean isInit();
}
