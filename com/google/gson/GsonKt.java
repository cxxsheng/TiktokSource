package com.google.gson;

import com.GlobalProxyLancet;
import com.google.gson.Gson;
import com.google.gson.patch.GsonPatchMerger;
import com.google.gson.patch.PatchElement;
import com.google.gson.patch.PatchTree;
import com.google.gson.patch.PatchTypeAdapter;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class GsonKt {
    public static final GsonKt INSTANCE = new GsonKt();
    public static Field sFutureTypeAdapterDelegateField;

    static {
        try {
            Field declaredField = Gson.FutureTypeAdapter.class.getDeclaredField("delegate");
            sFutureTypeAdapterDelegateField = declaredField;
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final Map<String, Object> convertJsonStringToMap(String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        JsonObject asJsonObject = new JsonParser().parse(jsonString).getAsJsonObject();
        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
        HashMap map = new HashMap();
        for (Map.Entry<String, JsonElement> entry : asJsonObject.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(entry, "next(...)");
            Map.Entry<String, JsonElement> entry2 = entry;
            map.put(entry2.getKey(), entry2.getValue().toString());
        }
        return map;
    }

    public final Map<Object, Set<String>> applyPatch(Gson gson, PatchElement patchEl, Object instance) {
        Intrinsics.checkNotNullParameter(gson, "<this>");
        Intrinsics.checkNotNullParameter(patchEl, "patchEl");
        Intrinsics.checkNotNullParameter(instance, "instance");
        return applyPatch(gson, patchEl.toPatchTree$legacy_release(), instance);
    }

    public final Map<Object, Set<String>> applyPatch(Gson gson, String patch, Object instance) {
        Intrinsics.checkNotNullParameter(gson, "<this>");
        Intrinsics.checkNotNullParameter(patch, "patch");
        Intrinsics.checkNotNullParameter(instance, "instance");
        return applyPatch(gson, ((PatchElement) gson.fromJson(patch, PatchElement.class)).toPatchTree$legacy_release(), instance);
    }

    public final boolean isFieldDirty(Map<Object, ? extends Set<String>> map, Object obj, Function1<? super Set<String>, Boolean> prediction) {
        Set<String> set;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(prediction, "prediction");
        if (obj == null || (set = map.get(obj)) == null || !prediction.invoke(set).booleanValue()) {
            return false;
        }
        return true;
    }

    private final Map<Object, Set<String>> applyPatch(Gson gson, PatchTree patchTree, Object obj) {
        IdentityHashMap identityHashMap = new IdentityHashMap();
        try {
            TypeToken typeToken = TypeToken.get((Class) obj.getClass());
            Intrinsics.checkNotNull(typeToken, "null cannot be cast to non-null type com.google.gson.reflect.TypeToken<*>");
            TypeAdapter adapter = gson.getAdapter(typeToken);
            if (adapter instanceof PatchTypeAdapter) {
                ((PatchTypeAdapter) adapter).apply(patchTree, obj, identityHashMap);
            }
            return identityHashMap;
        } catch (IOException e) {
            throw new JsonSyntaxException(e);
        } catch (IllegalStateException e2) {
            throw new JsonSyntaxException(e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final <E> E applyPatch(TypeAdapter<?> typeAdapter, Gson gson, PatchTree patch, E e, Map<Object, ? extends Set<String>> dirtyFieldsOut) throws IllegalAccessException, IllegalArgumentException {
        Object obj;
        Intrinsics.checkNotNullParameter(typeAdapter, "<this>");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(patch, "patch");
        Intrinsics.checkNotNullParameter(dirtyFieldsOut, "dirtyFieldsOut");
        if (typeAdapter instanceof Gson.FutureTypeAdapter) {
            Field field = sFutureTypeAdapterDelegateField;
            if (field != null) {
                obj = field.get(typeAdapter);
            } else {
                obj = null;
            }
            if (!(obj instanceof TypeAdapter) || (typeAdapter = (TypeAdapter) obj) == null) {
                return null;
            }
        }
        if (typeAdapter instanceof PatchTypeAdapter) {
            return (E) ((PatchTypeAdapter) typeAdapter).apply(patch, e, dirtyFieldsOut);
        }
        if (e instanceof JsonObject) {
            GsonPatchMerger.applyPatchToJsonObject(gson, patch, (JsonObject) e);
            return e;
        }
        if (!(e instanceof JsonArray)) {
            return e;
        }
        GsonPatchMerger.applyPatchToJsonArray(gson, patch, (JsonArray) e);
        return e;
    }
}
