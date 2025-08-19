package com.ss.android.ugc.aweme.search.smart.api;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public interface IFeatureCenter {
    void addFeaturePool(String str);

    void addFeaturePool(String str, IFeaturePool iFeaturePool);

    String getCenterId();

    IFeaturePool getCommonFeaturePool();

    JSONObject getFeature(Map<String, ? extends List<String>> map);

    IFeaturePool getFeaturePool(String str);

    HashMap<String, IFeaturePool> getFeaturePool();
}
