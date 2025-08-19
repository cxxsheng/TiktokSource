package com.oplus.pantanal.seedling.convertor;

import android.os.Bundle;
import com.oplus.pantanal.seedling.util.Logger;
import java.util.Iterator;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class JsonToBundleConvertor implements IConvertor<JSONObject, Bundle> {
    @Override // com.oplus.pantanal.seedling.convertor.IConvertor
    public JSONObject from(Bundle data) throws JSONException {
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObject = new JSONObject();
        Set<String> setKeySet = data.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "data.keySet()");
        for (String str : setKeySet) {
            Object objFrom = data.get(str);
            if (objFrom instanceof Bundle) {
                objFrom = ConvertorFactory.INSTANCE.get(JsonToBundleConvertor.class).from(objFrom);
            }
            jSONObject.put(str, JSONObject.wrap(objFrom));
        }
        return jSONObject;
    }

    @Override // com.oplus.pantanal.seedling.convertor.IConvertor
    public Bundle to(JSONObject data) throws JSONException {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(data, "data");
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = data.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "data.keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = data.get(next);
            if (obj instanceof String) {
                bundle.putString(next, (String) obj);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(next, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(next, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(next, ((Number) obj).longValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(next, ((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(next, ((Number) obj).doubleValue());
            } else if (obj instanceof JSONObject) {
                bundle.putBundle(next, (Bundle) ConvertorFactory.INSTANCE.get(JsonToBundleConvertor.class).to(obj));
            } else if (obj instanceof JSONArray) {
                bundle.putString(next, obj.toString());
                Logger.INSTANCE.i("JsonToBundleConvertor", " JsonToBundleConvertor is not support JSONArray, JSONArray convert to String");
            } else {
                try {
                    bundle.putString(next, obj.toString());
                    Logger.INSTANCE.i("JsonToBundleConvertor", "JsonToBundleConvertor is not support type, convert to String");
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    Logger.INSTANCE.i("JsonToBundleConvertor error", thM1869exceptionOrNullimpl.toString());
                }
            }
        }
        return bundle;
    }
}
