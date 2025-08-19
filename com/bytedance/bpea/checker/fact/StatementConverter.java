package com.bytedance.bpea.checker.fact;

import com.google.gson.JsonObject;

/* loaded from: classes21.dex */
public interface StatementConverter<T> {
    T convert(JsonObject jsonObject);
}
