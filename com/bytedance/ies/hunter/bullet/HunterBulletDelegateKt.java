package com.bytedance.ies.hunter.bullet;

import android.os.Bundle;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.lynx.tasm.TemplateData;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class HunterBulletDelegateKt {
    public static final Map<String, Object> LIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<String> setKeySet = bundle.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "this.keySet()");
        for (String it : setKeySet) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            Object obj = bundle.get(it);
            Intrinsics.checkNotNull(obj);
            linkedHashMap.put(it, obj);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final TemplateData toTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
        TemplateData templateDataEmpty;
        if (lynxInitDataWrapper == null) {
            return null;
        }
        String str = lynxInitDataWrapper.LIZIZ;
        if (str != null) {
            templateDataEmpty = TemplateData.fromString(str);
        } else {
            templateDataEmpty = TemplateData.empty();
        }
        Intrinsics.checkNotNullExpressionValue(templateDataEmpty, "if (initData != null) {\n…emplateData.empty()\n    }");
        Map<String, Object> dataProxy = lynxInitDataWrapper.getDataProxy();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : dataProxy.entrySet()) {
            if (entry.getValue() instanceof Bundle) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Map<String, Object> dataProxy2 = lynxInitDataWrapper.getDataProxy();
            Object key = entry2.getKey();
            Object value = entry2.getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type android.os.Bundle");
            dataProxy2.put(key, LIZ((Bundle) value));
        }
        templateDataEmpty.updateData(lynxInitDataWrapper.getDataProxy());
        if (lynxInitDataWrapper.LIZ()) {
            templateDataEmpty.markReadOnly();
        }
        return templateDataEmpty;
    }
}
