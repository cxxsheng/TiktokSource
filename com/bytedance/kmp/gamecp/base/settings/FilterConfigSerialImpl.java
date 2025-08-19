package com.bytedance.kmp.gamecp.base.settings;

import X.C07WH;
import X.C09VS;
import X.C09WY;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class FilterConfigSerialImpl extends SerializableObjectBase<C09VS> implements C09VS, C07WH {
    public final JsonElement filterValue;
    public final JsonArray rules;

    public JsonElement getFilterValue() {
        FlexDataNode dataNode = getDataNode();
        C09VS.LLLLLIL.getClass();
        return (JsonElement) dataNode.get(C09WY.LIZJ, null);
    }

    public JsonArray getRules() {
        FlexDataNode dataNode = getDataNode();
        C09VS.LLLLLIL.getClass();
        return (JsonArray) dataNode.get(C09WY.LIZIZ, null);
    }
}
