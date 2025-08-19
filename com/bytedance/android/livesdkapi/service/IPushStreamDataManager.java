package com.bytedance.android.livesdkapi.service;

import com.bytedance.android.live.base.IService;
import java.util.Map;

/* loaded from: classes8.dex */
public interface IPushStreamDataManager extends IService {
    Map<String, Double> getEffectInfo();

    String getEffectParams();

    Map<String, String> getPerfToolsNormalData();

    Map<String, Double> getPushStreamInfo();
}
