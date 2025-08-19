package com.tananaev.jsonpatch;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tananaev.jsonpatch.operation.AddOperation;
import com.tananaev.jsonpatch.operation.MoveOperation;
import com.tananaev.jsonpatch.operation.RemoveOperation;
import com.tananaev.jsonpatch.operation.ReplaceOperation;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;

/* loaded from: classes21.dex */
public class JsonPatchFactory {
    public LongestCommonSubsequenceFactory lcsf = new LongestCommonSubsequenceFactory();

    private List<JsonElement> convertToList(JsonArray jsonArray) {
        ArrayList arrayList = new ArrayList();
        Iterator<JsonElement> it = jsonArray.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    private SortedSet<String> extractProps(JsonObject jsonObject) {
        TreeSet treeSet = new TreeSet();
        Iterator<Map.Entry<String, JsonElement>> it = jsonObject.entrySet().iterator();
        while (it.hasNext()) {
            treeSet.add(it.next().getKey());
        }
        return treeSet;
    }

    public JsonPatch create(JsonElement jsonElement, JsonElement jsonElement2) {
        JsonPatch jsonPatch = new JsonPatch();
        new PostProcessor();
        do {
        } while (processPatch(jsonPatch, new JsonPath("/"), jsonPatch.apply(jsonElement), jsonElement2));
        return jsonPatch;
    }

    private <T> List<Integer> findOccurnacesIn(T t2, List<T> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equals(t2)) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    private boolean processPatch(JsonPatch jsonPatch, JsonPath jsonPath, JsonElement jsonElement, JsonElement jsonElement2) {
        if (jsonElement == null) {
            jsonPatch.add(new ReplaceOperation(jsonPath, jsonElement2));
            return true;
        }
        if (jsonElement.equals(jsonElement2)) {
            return false;
        }
        if (jsonElement.isJsonArray() && jsonElement2.isJsonArray()) {
            return processArrayPatch(jsonPatch, jsonPath, jsonElement.getAsJsonArray(), jsonElement2.getAsJsonArray());
        }
        if (jsonElement.isJsonObject() && jsonElement2.isJsonObject()) {
            return processObjectPatch(jsonPatch, jsonPath, jsonElement.getAsJsonObject(), jsonElement2.getAsJsonObject());
        }
        jsonPatch.add(new ReplaceOperation(jsonPath, jsonElement2));
        return true;
    }

    private boolean processArrayPatch(JsonPatch jsonPatch, JsonPath jsonPath, JsonArray jsonArray, JsonArray jsonArray2) {
        List<JsonElement> listConvertToList = convertToList(jsonArray);
        List<JsonElement> listConvertToList2 = convertToList(jsonArray2);
        if (listConvertToList.isEmpty()) {
            jsonPatch.add(new AddOperation(jsonPath.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER), listConvertToList2.get(0)));
            return true;
        }
        List<JsonElement> listSearch = this.lcsf.search(listConvertToList, listConvertToList2);
        int iFindStartIndex = this.lcsf.findStartIndex(listSearch, listConvertToList);
        int iFindStartIndex2 = this.lcsf.findStartIndex(listSearch, listConvertToList2);
        if (listConvertToList2.size() == listSearch.size()) {
            if (iFindStartIndex != 0) {
                jsonPatch.addLast(new RemoveOperation(jsonPath.append(0)));
                return true;
            }
            jsonPatch.addLast(new RemoveOperation(jsonPath.append(iFindStartIndex + listSearch.size())));
            return true;
        }
        if (iFindStartIndex2 != 0) {
            return expandCommon(jsonPatch, jsonPath, listConvertToList, listConvertToList2, listSearch, iFindStartIndex, iFindStartIndex2 - 1, iFindStartIndex);
        }
        return expandCommon(jsonPatch, jsonPath, listConvertToList, listConvertToList2, listSearch, iFindStartIndex, listSearch.size(), iFindStartIndex + listSearch.size());
    }

    private boolean processObjectPatch(JsonPatch jsonPatch, JsonPath jsonPath, JsonObject jsonObject, JsonObject jsonObject2) {
        SortedSet<String> sortedSetExtractProps = extractProps(jsonObject);
        SortedSet<String> sortedSetExtractProps2 = extractProps(jsonObject2);
        for (String str : sortedSetExtractProps) {
            JsonElement jsonElement = jsonObject.get(str);
            if (jsonObject2.has(str)) {
                sortedSetExtractProps2.remove(str);
                JsonElement jsonElement2 = jsonObject2.get(str);
                if (!jsonElement.equals(jsonElement2)) {
                    return processPatch(jsonPatch, jsonPath.append(str), jsonElement, jsonElement2);
                }
            } else {
                for (String str2 : sortedSetExtractProps2) {
                    if (jsonObject2.get(str2).equals(jsonElement)) {
                        jsonPatch.addLast(new MoveOperation(jsonPath.append(str), jsonPath.append(str2)));
                        return true;
                    }
                }
                jsonPatch.addLast(new RemoveOperation(jsonPath.append(str)));
                return true;
            }
        }
        if (sortedSetExtractProps2.size() != 0) {
            String strFirst = sortedSetExtractProps2.first();
            jsonPatch.addLast(new AddOperation(jsonPath.append(strFirst), jsonObject2.get(strFirst)));
            return true;
        }
        throw new JsonPatchException("theoretically Unreachable");
    }

    private boolean expandCommon(JsonPatch jsonPatch, JsonPath jsonPath, List<JsonElement> list, List<JsonElement> list2, List<JsonElement> list3, int i, int i2, int i3) {
        String string;
        JsonElement jsonElement = list2.get(i2);
        if (list.size() > i3 && !list2.contains(list.get(i3))) {
            jsonPatch.addLast(new RemoveOperation(jsonPath.append(i3)));
            return true;
        }
        Iterator<Integer> it = findOccurnacesIn(jsonElement, list).iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue >= list3.size() + i) {
                jsonPatch.addLast(new MoveOperation(jsonPath.append(iIntValue), jsonPath.append(i3)));
                return true;
            }
            if (iIntValue < i) {
                if (i3 < iIntValue) {
                    i3--;
                }
                JsonPath jsonPathAppend = jsonPath.append(iIntValue);
                if (i3 >= list.size()) {
                    string = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
                } else {
                    string = Integer.toString(i3);
                }
                jsonPatch.addLast(new MoveOperation(jsonPathAppend, jsonPath.append(string)));
                return true;
            }
        }
        jsonPatch.addLast(new AddOperation(jsonPath.append(i3), jsonElement));
        return true;
    }
}
