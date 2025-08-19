package com.bytedance.bdp.serviceapi.hostimpl.ad.entity;

import java.util.List;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ParamCheckModel {
    public final String name;
    public final boolean required;
    public final Class type;

    public static ParamCheckModel checkParams(JSONObject jSONObject, List<ParamCheckModel> list) {
        if (jSONObject != null && list != null) {
            for (ParamCheckModel paramCheckModel : list) {
                Object objOpt = jSONObject.opt(paramCheckModel.name);
                if (objOpt == null) {
                    if (paramCheckModel.required) {
                        return paramCheckModel;
                    }
                } else if (!paramCheckModel.type.isInstance(objOpt)) {
                    return paramCheckModel;
                }
            }
        }
        return null;
    }

    public ParamCheckModel(String str, Class cls, boolean z) {
        this.name = str;
        this.type = cls;
        this.required = z;
    }
}
