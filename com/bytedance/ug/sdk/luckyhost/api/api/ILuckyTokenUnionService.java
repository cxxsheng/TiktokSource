package com.bytedance.ug.sdk.luckyhost.api.api;

import com.bytedance.ug.sdk.luckydog.api.callback.IDogTokenListener;
import java.util.Map;

/* loaded from: classes19.dex */
public interface ILuckyTokenUnionService {
    void addTokenInitListener(IDogTokenListener iDogTokenListener);

    boolean checkNeedInterceptUrl(String str);

    Map<String, String> getAccountAllData();

    String getActHash(String str);

    void syncTokenToClipboard();
}
