package com.ss.android.ugc.aweme.search.smart.api;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes.dex */
public interface IFeaturePool {
    void addFeature(String str, Object obj);

    void addFeature(Map<String, ? extends Object> map);

    void addFeatureProvider(String str, Function0<? extends Object> function0);

    void addFeatureProvider(Map<String, ? extends Function0<? extends Object>> map);

    void addWeakFeatureProvider(String str, Function0<? extends Object> function0);

    void addWeakFeatureProvider(Map<String, ? extends Function0<? extends Object>> map);

    JSONObject getAllFeature();

    JSONObject getFeature(String str);

    JSONObject getFeature(List<String> list);

    <T> T getFeatureAsClass(String str);

    List<?> getFeatureAsList(String str);

    String getPoolId();

    void removeAllFeature();

    void removeAllFeatureAndProvider();

    void removeAllProvider();

    void removeFeature(String str);

    void removeFeature(List<String> list);

    void removeFeatureProvider(String str);

    void removeFeatureProvider(List<String> list);

    void removeWeakFeatureProvider(String str);

    void removeWeakFeatureProvider(List<String> list);
}
