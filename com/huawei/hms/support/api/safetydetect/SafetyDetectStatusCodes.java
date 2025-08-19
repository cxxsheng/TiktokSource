package com.huawei.hms.support.api.safetydetect;

import android.text.TextUtils;
import com.huawei.hms.common.api.CommonStatusCodes;
import com.huawei.hms.support.api.entity.auth.AuthCode;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.lang.reflect.Field;

/* loaded from: classes3.dex */
public class SafetyDetectStatusCodes extends CommonStatusCodes {
    public static String a(int i) {
        String strA = a(i, CommonCode.class, CommonCode.StatusCode.class, CommonCode.ErrorCode.class, AuthCode.StatusCode.class, AuthCode.ErrorCode.class);
        if (TextUtils.isEmpty(strA)) {
            strA = CommonStatusCodes.getStatusCodeString(i);
        }
        return strA.contains(String.valueOf(i)) ? "FRAMEWORK_INNER_ERROR" : strA;
    }

    public static String a(int i, Class... clsArr) {
        if (clsArr == null) {
            return "";
        }
        for (Class cls : clsArr) {
            try {
                for (Field field : cls.getDeclaredFields()) {
                    String name = field.getName();
                    if (i == ((Integer) cls.getField(name).get(null)).intValue()) {
                        return name;
                    }
                }
            } catch (IllegalAccessException | NoSuchFieldException unused) {
            }
        }
        return "";
    }

    public static String getStatusCodeString(int i) {
        String strA = a(i, SafetyDetectStatusCodes.class);
        return TextUtils.isEmpty(strA) ? a(i) : strA;
    }
}
