package com.bytedance.android.shopping.api.host;

import com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;

/* loaded from: classes38.dex */
public interface IECABHostService {
    int disableDynamicApi();

    int getAddShopCartAB();

    int getDetailLiveDegradeAB();

    int getDisclaimerOptAB();

    boolean getECPlayerMemLeakFixAB();

    Map<String, Object> getEnumerateValues(List<String> list);

    int getFeedProductCardAB();

    int getPreloadClassOptAB();

    <T> T getRawValue(String str);

    int getShowRecInShopAB();

    boolean getShowSearchSameProductEntry();

    int getStoreHotSearchNative();

    int getStoreListStyleAB();

    Object getValue(String str);

    Map<String, Object> getValues(List<String> list);

    JsonObject nativePrefetchSetting();

    boolean showChoosePanel();
}
