package com.bytedance.android.window.shop.repository.dto;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonSyntaxException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GsonDeserializer {
    public static final Gson LIZ = new Gson();
    public static final Map<Class<?>, List<Field>> LIZIZ = new LinkedHashMap();

    public static final class WrapperJsonDeserializer<T> implements JsonDeserializer<T> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.JsonDeserializer
        public final T deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws IllegalAccessException, SecurityException, IllegalArgumentException {
            T t2;
            Object objFromJson;
            if (jsonElement == null || type == null) {
                return null;
            }
            Gson gson = GsonDeserializer.LIZ;
            try {
                t2 = (T) GsonProtectorUtils.fromJson(GsonDeserializer.LIZ, jsonElement, type);
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.rep.dt.gso10", "saffj", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                t2 = null;
            }
            if (t2 == null) {
                return null;
            }
            Gson gson2 = GsonDeserializer.LIZ;
            Class<?> cls = t2.getClass();
            List list = (List) ((LinkedHashMap) GsonDeserializer.LIZIZ).get(cls);
            List<Field> list2 = list;
            if (list == null) {
                Field[] declaredFields = cls.getDeclaredFields();
                Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
                ArrayList arrayList = new ArrayList();
                for (Field field : declaredFields) {
                    if (field.isAnnotationPresent(SubDTO.class)) {
                        arrayList.add(field);
                    }
                }
                GsonDeserializer.LIZIZ.put(cls, arrayList);
                list2 = arrayList;
            }
            for (Field field2 : list2) {
                try {
                    objFromJson = GsonDeserializer.LIZ.fromJson(jsonElement, (Class<Object>) field2.getType());
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.wi.sho1.rep.dt.gso11", "des2", "java/lang/Exception", ProfileManager.VERSION);
                    objFromJson = null;
                }
                if (objFromJson != null) {
                    field2.setAccessible(true);
                    field2.set(t2, objFromJson);
                }
            }
            return t2;
        }
    }
}
