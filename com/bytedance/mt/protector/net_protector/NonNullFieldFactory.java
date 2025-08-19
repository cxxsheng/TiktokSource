package com.bytedance.mt.protector.net_protector;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.google.gson.InstanceCreator;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes21.dex */
public class NonNullFieldFactory implements TypeAdapterFactory {
    public static final Map<Type, List<Field>> a = new ConcurrentHashMap();
    public static final Map<Class<? extends InstanceCreator>, InstanceCreator> b = new ConcurrentHashMap();

    public static Object LIZ(Field field, Type type) {
        InstanceCreator instanceCreatorNewInstance;
        Class<? extends InstanceCreator> clsValue = ((NonNullField) field.getAnnotation(NonNullField.class)).value();
        synchronized (NonNullFieldFactory.class) {
            Map<Class<? extends InstanceCreator>, InstanceCreator> map = b;
            instanceCreatorNewInstance = (InstanceCreator) ((ConcurrentHashMap) map).get(clsValue);
            if (instanceCreatorNewInstance == null) {
                try {
                    instanceCreatorNewInstance = clsValue.newInstance();
                    ((ConcurrentHashMap) map).put(clsValue, instanceCreatorNewInstance);
                } catch (IllegalAccessException | InstantiationException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("InstanceCreator ");
                    sb.append(clsValue);
                    sb.append(" create failure");
                    throw new RuntimeException(StringBuilderCache.release(sb), e);
                }
            }
        }
        Object objCreateInstance = instanceCreatorNewInstance.createInstance(type);
        LIZIZ(TypeToken.get(type), objCreateInstance);
        return objCreateInstance;
    }

    public static void LIZIZ(TypeToken typeToken, Object obj) throws IllegalAccessException, IllegalArgumentException {
        List<Field> list;
        if (obj != null && (list = (List) ((ConcurrentHashMap) a).get(typeToken.getType())) != null && !list.isEmpty()) {
            for (Field field : list) {
                try {
                    if (field.get(obj) != null) {
                        continue;
                    } else {
                        Object objLIZ = LIZ(field, C$Gson$Types.resolve(typeToken.getType(), typeToken.getRawType(), field.getGenericType()));
                        if (objLIZ != null) {
                            field.set(obj, objLIZ);
                        } else {
                            throw new RuntimeException(String.format("Create field %s for type %s failure", field.getName(), typeToken.getType()));
                        }
                    }
                } catch (IllegalAccessException | IllegalArgumentException unused) {
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, final TypeToken<T> typeToken) throws SecurityException {
        Class<? super T> rawType = typeToken.getRawType();
        TypeToken<T> typeToken2 = typeToken;
        List list = null;
        while (true) {
            int i = 0;
            if (rawType == null || rawType == Object.class || rawType.isPrimitive() || rawType.isEnum() || rawType.isArray()) {
                break;
            }
            String name = rawType.getPackage().getName();
            if (name.startsWith("java") || name.startsWith("android")) {
                break;
            }
            Field[] declaredFields = rawType.getDeclaredFields();
            int length = declaredFields.length;
            ?? arrayList = list;
            while (i < length) {
                Field field = declaredFields[i];
                field.setAccessible(true);
                arrayList = arrayList;
                if (field.getAnnotation(NonNullField.class) != null) {
                    if (arrayList == 0) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(field);
                }
                i++;
                arrayList = arrayList;
            }
            Type typeResolve = C$Gson$Types.resolve(typeToken2.getType(), typeToken2.getRawType(), rawType.getGenericSuperclass());
            if (typeResolve != null) {
                typeToken2 = TypeToken.get(typeResolve);
            }
            rawType = typeToken2.getRawType();
            list = arrayList;
        }
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        Type type = typeToken.getType();
        if (list == null || list.isEmpty()) {
            return null;
        }
        ((ConcurrentHashMap) a).put(type, list);
        final TypeAdapter<T> delegateAdapter = gson.getDelegateAdapter(this, typeToken);
        return new TypeAdapter<T>() { // from class: com.bytedance.mt.protector.net_protector.NonNullFieldFactory.1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public final Object com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader jsonReader) throws IllegalAccessException, IllegalArgumentException {
                if (this == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
                }
                Object objCom_squareup_wire_ByteStringTypeAdapter__read$___twin___ = delegateAdapter.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonReader);
                NonNullFieldFactory.LIZIZ(typeToken, objCom_squareup_wire_ByteStringTypeAdapter__read$___twin___);
                return objCom_squareup_wire_ByteStringTypeAdapter__read$___twin___;
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(JsonWriter jsonWriter, T t2) {
                delegateAdapter.write(jsonWriter, t2);
            }
        };
    }
}
