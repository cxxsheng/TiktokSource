package com.lynx.tasm.gesture.detector;

import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes46.dex */
public class GestureDetector {
    public final ReadableMap configMap;
    public final List<String> gestureCallbackNames;
    public final int gestureID;
    public final int gestureType;
    public final Map<String, List<Integer>> relationMap;

    public ReadableMap getConfigMap() {
        return this.configMap;
    }

    public List<String> getGestureCallbackNames() {
        return this.gestureCallbackNames;
    }

    public int getGestureID() {
        return this.gestureID;
    }

    public int getGestureType() {
        return this.gestureType;
    }

    public Map<String, List<Integer>> getRelationMap() {
        return this.relationMap;
    }

    public static Map<Integer, GestureDetector> convertGestureDetectors(ReadableArray readableArray) {
        if (readableArray == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < readableArray.size(); i++) {
            ReadableMap map2 = readableArray.getMap(i);
            int i2 = map2.getInt("id");
            int i3 = map2.getInt("type");
            ReadableArray array = map2.getArray("callbackNames");
            ArrayList arrayList = new ArrayList();
            if (array != null) {
                for (int i4 = 0; i4 < array.size(); i4++) {
                    arrayList.add(array.getString(i4));
                }
            }
            HashMap map3 = new HashMap();
            ReadableMap map4 = map2.getMap("relationMap");
            if (map4 != null) {
                ReadableArray array2 = map4.getArray("simultaneous");
                if (array2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i5 = 0; i5 < array2.size(); i5++) {
                        arrayList2.add(Integer.valueOf(array2.getInt(i5)));
                    }
                    map3.put("simultaneous", arrayList2);
                }
                ReadableArray array3 = map4.getArray("waitFor");
                if (array3 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (int i6 = 0; i6 < array3.size(); i6++) {
                        arrayList3.add(Integer.valueOf(array3.getInt(i6)));
                    }
                    map3.put("waitFor", arrayList3);
                }
                ReadableArray array4 = map4.getArray("continueWith");
                if (array4 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    for (int i7 = 0; i7 < array4.size(); i7++) {
                        arrayList4.add(Integer.valueOf(array4.getInt(i7)));
                    }
                    map3.put("continueWith", arrayList4);
                }
            }
            map.put(Integer.valueOf(i2), new GestureDetector(i2, i3, arrayList, map3, map2.getMap("configMap")));
        }
        return map;
    }

    public GestureDetector(int i, int i2, List<String> list, Map<String, List<Integer>> map) {
        this.gestureID = i;
        this.gestureType = i2;
        if (list != null) {
            this.gestureCallbackNames = new ArrayList(list);
        } else {
            this.gestureCallbackNames = new ArrayList();
        }
        if (map != null) {
            this.relationMap = new HashMap(map);
        } else {
            this.relationMap = new HashMap();
        }
        this.configMap = null;
    }

    public GestureDetector(int i, int i2, List<String> list, Map<String, List<Integer>> map, ReadableMap readableMap) {
        this.gestureID = i;
        this.gestureType = i2;
        if (list != null) {
            this.gestureCallbackNames = new ArrayList(list);
        } else {
            this.gestureCallbackNames = new ArrayList();
        }
        if (map != null) {
            this.relationMap = new HashMap(map);
        } else {
            this.relationMap = new HashMap();
        }
        this.configMap = readableMap;
    }
}
