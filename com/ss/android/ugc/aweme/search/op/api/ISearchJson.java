package com.ss.android.ugc.aweme.search.op.api;

import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public interface ISearchJson {
    JSONObject anyToJsonObject(Object obj, Gson gson);

    Type buildGenericArrayType(Type type);

    Type buildParameterizedType(Type type, Type... typeArr);

    <T> T fromJson(Object obj, Type type);

    <T> ArrayList<T> fromJsonAsArrayList(Object obj, Type type);

    JSONArray jsonArray(String str);

    JSONObject jsonObject(String str);

    JSONObject put(JSONObject jSONObject, String str, Object obj);

    String toJson(Object obj);
}
