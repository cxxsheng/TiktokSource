package com.bytedance.kmp.gamecp.base.settings;

import X.C07WH;
import X.C09VJ;
import X.C09VQ;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class FilterRuleSerialImpl extends SerializableObjectBase<C09VQ> implements C09VQ, C07WH {
    public final String ruleKey;
    public final List<String> ruleValue;

    public String getRuleKey() {
        FlexDataNode dataNode = getDataNode();
        C09VQ.LLLLLILLIL.getClass();
        return (String) dataNode.get(C09VJ.LIZIZ, null);
    }

    public List<String> getRuleValue() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        C09VQ.LLLLLILLIL.getClass();
        return (List) dataNode.get(C09VJ.LIZJ, arrayList);
    }
}
