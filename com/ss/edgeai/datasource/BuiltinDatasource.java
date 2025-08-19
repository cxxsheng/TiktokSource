package com.ss.edgeai.datasource;

import com.ss.edgeai.Datasource;
import com.ss.edgeai.utils.EventParams;

/* loaded from: classes47.dex */
public class BuiltinDatasource implements Datasource {
    @Override // com.ss.edgeai.Datasource
    public String getScope() {
        return null;
    }

    @Override // com.ss.edgeai.Datasource
    public Float getValue(String str, EventParams eventParams) {
        if (str == null) {
            return null;
        }
        if (!str.equals("os_ios")) {
            if (!str.equals("os_android")) {
                return null;
            }
            return Float.valueOf(1.0f);
        }
        return Float.valueOf(0.0f);
    }
}
