package com.bytedance.ies.bullet.service.sdk.param;

import X.C1526400piN;
import android.os.Bundle;
import com.bytedance.ies.bullet.service.schema.IParam;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class Param<T> implements IParam {
    public boolean _isSet;
    public String _key;
    public T _value;

    public abstract T stringToValue(String str);

    public final String getKey() {
        return this._key;
    }

    public final T getValue() {
        return this._value;
    }

    public final boolean isSet() {
        return this._isSet;
    }

    public Param(T t2) {
        this._value = t2;
    }

    public T objectToValue(Object value) {
        String str;
        Intrinsics.checkNotNullParameter(value, "value");
        if (!(value instanceof String) || (str = (String) value) == null) {
            return null;
        }
        return stringToValue(str);
    }

    public final void initWithData(ISchemaData data, String key, T t2) {
        Object obj;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(key, "key");
        C1526400piN c1526400piN = (C1526400piN) data;
        this._key = key;
        c1526400piN.getClass();
        String str = (String) ((LinkedHashMap) c1526400piN.LJIILL).get(key);
        if (str != null) {
            T tStringToValue = stringToValue(str);
            this._value = tStringToValue;
            if (tStringToValue != null) {
                this._isSet = true;
                return;
            }
            c1526400piN.LJIILIIL.put(key, str);
        }
        Bundle bundle = c1526400piN.LIZIZ;
        if (bundle != null && (obj = bundle.get(key)) != null) {
            T tObjectToValue = objectToValue(obj);
            this._value = tObjectToValue;
            if (tObjectToValue != null) {
                this._isSet = true;
                return;
            } else {
                String value = obj.toString();
                Intrinsics.checkNotNullParameter(value, "value");
                c1526400piN.LJIILIIL.put(key, value);
            }
        }
        this._value = t2;
    }
}
