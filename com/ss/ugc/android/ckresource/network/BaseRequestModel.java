package com.ss.ugc.android.ckresource.network;

import android.text.TextUtils;
import com.ss.ugc.android.ckresource.CKConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public abstract class BaseRequestModel {
    public String LIZ = "";
    public String LIZIZ = "";

    public abstract HashMap<String, Object> toParamsMap(CKConfig cKConfig, Map<String, ? extends Object> map, boolean z);

    public final String getCustomHost() {
        return this.LIZ;
    }

    public final String getCustomPath() {
        return this.LIZIZ;
    }

    public final void setCustomHost(String str) {
        this.LIZ = str;
    }

    public final void setCustomPath(String str) {
        this.LIZIZ = str;
    }

    public final String toQueryString(CKConfig cKConfig, Map<String, ? extends Object> map, boolean z) {
        HashMap<String, Object> paramsMap = toParamsMap(cKConfig, map, z);
        CKRequestUtil.LIZ.getClass();
        StringBuilder sb = new StringBuilder();
        if (!paramsMap.isEmpty()) {
            sb.append("?");
            int i = 0;
            for (Map.Entry<String, Object> entry : paramsMap.entrySet()) {
                if (entry.getValue() != null) {
                    String key = entry.getKey();
                    String strValueOf = String.valueOf(entry.getValue());
                    if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(strValueOf)) {
                        if (i == 0) {
                            sb.append(key);
                            sb.append("=");
                            sb.append(strValueOf);
                        } else {
                            sb.append("&");
                            sb.append(key);
                            sb.append("=");
                            sb.append(strValueOf);
                        }
                    }
                    i++;
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "urlBuilder.toString()");
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HashMap toParamsMap$default(BaseRequestModel baseRequestModel, CKConfig cKConfig, Map map, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                map = null;
            }
            if ((i & 4) != 0) {
                z = true;
            }
            return baseRequestModel.toParamsMap(cKConfig, map, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toParamsMap");
    }
}
