package com.google.gson.patch;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.internal.bind.BoundField;
import com.google.gson.internal.bind.JsonTreeReader;
import com.google.gson.stream.JsonReader;
import com.tananaev.jsonpatch.JsonPatch;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.StringReader;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes21.dex */
public final class GsonPatchMerger<T> {
    public static void applyPatchToJsonArray(Gson gson, PatchTree patchTree, JsonArray jsonArray) {
        List<PatchTree> children = patchTree.getChildren();
        if (children != null && !children.isEmpty()) {
            for (PatchTree patchTree2 : children) {
                try {
                    String name = patchTree2.getName();
                    int size = Constants.ACCEPT_TIME_SEPARATOR_SERVER.equals(name) ? children.size() - 1 : Integer.parseInt(name);
                    if (size >= 0 && size < jsonArray.size()) {
                        String op = patchTree2.getOp();
                        JsonElement value = patchTree2.getValue();
                        JsonElement jsonElement = jsonArray.get(size);
                        if (op == null) {
                            if (jsonElement instanceof JsonObject) {
                                applyPatchToJsonObject(gson, patchTree2, (JsonObject) jsonElement);
                            } else if (jsonElement instanceof JsonArray) {
                                applyPatchToJsonArray(gson, patchTree2, (JsonArray) jsonElement);
                            }
                        } else if ("remove".equals(op)) {
                            jsonArray.remove(size);
                        } else if ("add".equals(op)) {
                            jsonArray.add(value);
                            for (int size2 = jsonArray.size() - 1; size2 > size; size2--) {
                                jsonArray.set(size2, jsonArray.get(size2 - 1));
                            }
                            jsonArray.set(size, value);
                        } else if ("replace".equals(op)) {
                            jsonArray.set(size, value);
                        } else if ("unmarshal".equals(op) || "ssr_unmarshal".equals(op)) {
                            if ((jsonElement instanceof JsonPrimitive) && ((JsonPrimitive) jsonElement).isString()) {
                                jsonArray.set(size, new JsonPrimitive(((JsonPatch) gson.fromJson(new JsonTreeReader(value), JsonPatch.class)).apply((JsonElement) gson.fromJson(new JsonReader(new StringReader(jsonElement.getAsString())), JsonElement.class)).toString()));
                            }
                        }
                    }
                } catch (NumberFormatException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public static JsonObject applyPatchToJsonObject(Gson gson, PatchTree patchTree, JsonObject jsonObject) {
        List<PatchTree> children = patchTree.getChildren();
        if (children != null && !children.isEmpty()) {
            for (PatchTree patchTree2 : children) {
                String name = patchTree2.getName();
                String op = patchTree2.getOp();
                JsonElement value = patchTree2.getValue();
                JsonElement jsonElement = jsonObject.get(name);
                if (op == null) {
                    if (jsonElement instanceof JsonObject) {
                        applyPatchToJsonObject(gson, patchTree2, (JsonObject) jsonElement);
                    } else if (jsonElement instanceof JsonArray) {
                        applyPatchToJsonArray(gson, patchTree2, (JsonArray) jsonElement);
                    }
                } else if ("remove".equals(op)) {
                    jsonObject.remove(name);
                } else if (!"add".equals(op) && !"replace".equals(op)) {
                    if ("unmarshal".equals(op) || "ssr_unmarshal".equals(op)) {
                        if ((jsonElement instanceof JsonPrimitive) && ((JsonPrimitive) jsonElement).isString()) {
                            JsonReader jsonReader = new JsonReader(new StringReader(jsonElement.getAsString()));
                            JsonTreeReader jsonTreeReader = new JsonTreeReader(value);
                            jsonObject.add(name, new JsonPrimitive(((JsonPatch) gson.fromJson(jsonTreeReader, JsonPatch.class)).apply((JsonElement) gson.fromJson(jsonReader, JsonElement.class)).toString()));
                        }
                    }
                } else {
                    jsonObject.add(name, value);
                }
            }
        }
        return jsonObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void applyPatchToList(Gson gson, PatchTree patchTree, List<T> list, PatchTypeAdapter<T> patchTypeAdapter, Map<Object, Set<String>> map) throws NumberFormatException {
        List<PatchTree> children = patchTree.getChildren();
        if (children != null && !children.isEmpty()) {
            for (PatchTree patchTree2 : children) {
                try {
                    String name = patchTree2.getName();
                    int size = Constants.ACCEPT_TIME_SEPARATOR_SERVER.equals(name) ? children.size() - 1 : Integer.parseInt(name);
                    if (size >= 0 && size < list.size()) {
                        String op = patchTree2.getOp();
                        JsonElement value = patchTree2.getValue();
                        Object obj = list.get(size);
                        if (op == null) {
                            T tApply = patchTypeAdapter.apply(patchTree2, obj, map);
                            if (tApply != obj) {
                                list.set(size, tApply);
                            }
                        } else if ("remove".equals(op)) {
                            list.remove(size);
                        } else if ("add".equals(op)) {
                            list.add(size, patchTypeAdapter.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(new JsonTreeReader(value)));
                        } else if ("replace".equals(op)) {
                            list.set(size, patchTypeAdapter.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(new JsonTreeReader(value)));
                        } else if ("unmarshal".equals(op) || "ssr_unmarshal".equals(op)) {
                            if (obj instanceof String) {
                                list.set(size, ((JsonPatch) gson.fromJson(new JsonTreeReader(value), JsonPatch.class)).apply((JsonElement) gson.fromJson(new JsonReader(new StringReader((String) obj)), JsonElement.class)).toString());
                            }
                        }
                    }
                } catch (IOException | NumberFormatException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <K, V> void applyPatchToMap(Gson gson, PatchTree patchTree, Map<K, V> map, PatchTypeAdapter<V> patchTypeAdapter, Map<Object, Set<String>> map2) {
        List<PatchTree> children = patchTree.getChildren();
        if (children != null && !children.isEmpty()) {
            for (PatchTree patchTree2 : children) {
                try {
                    String name = patchTree2.getName();
                    String op = patchTree2.getOp();
                    JsonElement value = patchTree2.getValue();
                    Object obj = map.get(name);
                    if (op == null) {
                        V vApply = patchTypeAdapter.apply(patchTree2, obj, map2);
                        if (vApply != obj) {
                            map.put(name, vApply);
                        }
                    } else if ("remove".equals(op)) {
                        map.remove(name);
                    } else if ("add".equals(op)) {
                        map.put(name, patchTypeAdapter.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(new JsonTreeReader(value)));
                    } else if ("replace".equals(op)) {
                        JsonTreeReader jsonTreeReader = new JsonTreeReader(value);
                        map.remove(name);
                        map.put(name, patchTypeAdapter.com_squareup_wire_ByteStringTypeAdapter__read$___twin___(jsonTreeReader));
                    } else if ("unmarshal".equals(op) || "ssr_unmarshal".equals(op)) {
                        if (obj instanceof String) {
                            JsonReader jsonReader = new JsonReader(new StringReader((String) obj));
                            JsonTreeReader jsonTreeReader2 = new JsonTreeReader(value);
                            map.put(name, ((JsonPatch) gson.fromJson(jsonTreeReader2, JsonPatch.class)).apply((JsonElement) gson.fromJson(jsonReader, JsonElement.class)).toString());
                        }
                    }
                } catch (IOException | NumberFormatException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public static <T> T applyPatchToObject(Gson gson, Map<String, BoundField> map, PatchTree patchTree, T t2, Map<Object, Set<String>> map2) {
        List<PatchTree> children = patchTree.getChildren();
        if (children != null && !children.isEmpty()) {
            for (PatchTree patchTree2 : children) {
                String name = patchTree2.getName();
                BoundField boundField = map.get(name);
                if (boundField != null && boundField.deserialized) {
                    Set<String> hashSet = map2.get(t2);
                    if (hashSet == null) {
                        hashSet = new HashSet<>();
                        map2.put(t2, hashSet);
                    }
                    hashSet.add(name);
                    String op = patchTree2.getOp();
                    JsonElement value = patchTree2.getValue();
                    if (op == null) {
                        if (t2 != null) {
                            try {
                                if (boundField.getField() != null && boundField.getField().get(t2) != null) {
                                    boundField.apply(patchTree2, t2, map2);
                                }
                            } catch (IOException | IllegalAccessException e) {
                                throw new RuntimeException(e);
                            }
                        } else {
                            continue;
                        }
                    } else if ("remove".equals(op)) {
                        Object fileValue = boundField.getFileValue(t2);
                        if (fileValue instanceof Number) {
                            boundField.setFieldValue(t2, 0);
                        } else if (fileValue instanceof Boolean) {
                            boundField.setFieldValue(t2, Boolean.FALSE);
                        } else {
                            boundField.setFieldValue(t2, null);
                        }
                    } else if (!"add".equals(op) && !"replace".equals(op)) {
                        if (!"unmarshal".equals(op) && !"ssr_unmarshal".equals(op)) {
                            if ("ssr_patch".equals(op) && value != null) {
                                HashSet hashSet2 = new HashSet();
                                hashSet2.add(value.toString());
                                map2.put("ssr_patch_data", hashSet2);
                            }
                        } else {
                            Object fileValue2 = boundField.getFileValue(t2);
                            if (fileValue2 instanceof String) {
                                JsonReader jsonReader = new JsonReader(new StringReader((String) fileValue2));
                                JsonTreeReader jsonTreeReader = new JsonTreeReader(value);
                                boundField.setFieldValue(t2, ((JsonPatch) gson.fromJson(jsonTreeReader, JsonPatch.class)).apply((JsonElement) gson.fromJson(jsonReader, JsonElement.class)).toString());
                            }
                        }
                    } else {
                        boundField.read(new JsonTreeReader(value), t2);
                    }
                }
            }
        }
        return t2;
    }
}
