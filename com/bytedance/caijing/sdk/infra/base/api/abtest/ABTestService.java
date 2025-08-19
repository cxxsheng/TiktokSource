package com.bytedance.caijing.sdk.infra.base.api.abtest;

import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import java.util.Map;

/* loaded from: classes5.dex */
public interface ABTestService extends ICJService {
    void addExtraParameter(Map<String, String> map);

    boolean checkABSDKInstalled();

    <T> T experimentKeyGetValue(String str, Class<T> cls, T t2, boolean z);

    void setting(String str);
}
