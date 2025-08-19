package com.ss.android.ugc.aweme.feature.info;

import X.C03BI;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AwemeReflectUtils {
    public static final Lazy<AwemeReflectUtils> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS325S0000000_27.get$arr$(804));
    public HashMap<String, C03BI> LIZ;

    public static HashMap LIZJ(Field[] fieldArr) {
        HashMap map = new HashMap();
        for (Field field : fieldArr) {
            SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
            if (serializedName != null) {
                String strValue = serializedName.value();
                String name = field.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                map.put(strValue, new C03BI(name, null));
            }
        }
        return map;
    }

    public final Object LIZ(Aweme aweme, List<String> list) {
        HashMap<String, C03BI> mapLIZJ;
        HashMap<String, C03BI> map = this.LIZ;
        int i = 0;
        Object obj = aweme;
        for (String str : list) {
            int i2 = i + 1;
            String str2 = null;
            if (obj == null || map == null) {
                return null;
            }
            Object objLIZIZ = LIZIZ(obj, str, map);
            C03BI c03bi = map.get(str);
            if (c03bi != null) {
                mapLIZJ = c03bi.LIZIZ;
            } else {
                mapLIZJ = null;
            }
            C03BI c03bi2 = map.get(str);
            if (c03bi2 != null) {
                str2 = c03bi2.LIZ;
            }
            if (i < list.size() - 1 && objLIZIZ != null && mapLIZJ == null && str2 != null) {
                Field[] declaredFields = objLIZIZ.getClass().getDeclaredFields();
                Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
                mapLIZJ = LIZJ(declaredFields);
                map.put(str, new C03BI(str2, mapLIZJ));
            }
            map = mapLIZJ;
            i = i2;
            obj = objLIZIZ;
        }
        return obj;
    }

    public static Object LIZIZ(Object obj, String str, Map map) {
        C03BI c03bi;
        String str2;
        if (map != null && (c03bi = (C03BI) map.get(str)) != null && (str2 = c03bi.LIZ) != null) {
            try {
                Field declaredField = obj.getClass().getDeclaredField(str2);
                declaredField.setAccessible(true);
                return declaredField.get(obj);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fea.inf7.awe64", "gfie", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }
}
