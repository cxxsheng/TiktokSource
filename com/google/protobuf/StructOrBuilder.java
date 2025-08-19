package com.google.protobuf;

import java.util.Map;

/* loaded from: classes48.dex */
public interface StructOrBuilder extends MessageOrBuilder {
    boolean containsFields(String str);

    Map<String, Value> getFields();

    int getFieldsCount();

    Map<String, Value> getFieldsMap();

    Value getFieldsOrDefault(String str, Value value);

    Value getFieldsOrThrow(String str);
}
