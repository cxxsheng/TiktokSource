package com.bytedance.android.window.shop.repository.vo;

import X.C0NY8;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopComponentResponseVO implements Serializable {
    public List<C0NY8> components = new ArrayList();
    public String extraSchema;
    public Map<String, String> logExtra;

    public final List<C0NY8> getComponents() {
        return this.components;
    }

    public final String getExtraSchema() {
        return this.extraSchema;
    }

    public final Map<String, String> getLogExtra() {
        return this.logExtra;
    }

    public final void setExtraSchema(String str) {
        this.extraSchema = str;
    }

    public final void setLogExtra(Map<String, String> map) {
        this.logExtra = map;
    }

    public final void setComponents(List<C0NY8> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.components = list;
    }
}
