package com.bytedance.lighten.core.converter;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes45.dex */
public class BaseImageUrlModel {
    public final List<String> LIZ = new ArrayList();

    public final boolean LIZ() {
        List<String> list = this.LIZ;
        if (list != null && !((ArrayList) list).isEmpty()) {
            return false;
        }
        return true;
    }

    public BaseImageUrlModel(List<String> list) {
        if (list != null && !list.isEmpty()) {
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    this.LIZ.add(str);
                }
            }
        }
    }
}
