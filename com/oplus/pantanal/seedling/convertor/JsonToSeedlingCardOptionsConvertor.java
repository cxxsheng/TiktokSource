package com.oplus.pantanal.seedling.convertor;

import com.oplus.pantanal.seedling.bean.CancelPanelActionConfigEnum;
import com.oplus.pantanal.seedling.bean.PanelActionEnum;
import com.oplus.pantanal.seedling.bean.SeedlingHostEnum;
import com.oplus.pantanal.seedling.update.SeedlingCardOptions;
import com.oplus.pantanal.seedling.util.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class JsonToSeedlingCardOptionsConvertor implements IConvertor<JSONObject, SeedlingCardOptions> {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    private final /* synthetic */ <T, K, V> Map<String, T> enumToStringMap(Map<K, ? extends V> map) {
        String strValueOf;
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<K, ? extends V> entry : map.entrySet()) {
            K key = entry.getKey();
            V value = entry.getValue();
            if ((key instanceof PanelActionEnum) && (value instanceof CancelPanelActionConfigEnum)) {
                CancelPanelActionConfigEnum cancelPanelActionConfigEnum = (CancelPanelActionConfigEnum) value;
                cancelPanelActionConfigEnum.getAction();
                Intrinsics.reifiedOperationMarker(3, "T");
                strValueOf = String.valueOf(((PanelActionEnum) key).getAction());
                value = (V) Integer.valueOf(cancelPanelActionConfigEnum.getAction());
            } else if (key instanceof SeedlingHostEnum) {
                Intrinsics.reifiedOperationMarker(3, "T");
                if (value instanceof Object) {
                    strValueOf = String.valueOf(((SeedlingHostEnum) key).getHostId());
                }
            }
            map2.put(strValueOf, value);
        }
        return map2;
    }

    private final /* synthetic */ <T, K, V> Map<K, V> stringToEnumMap(Map<String, ? extends T> map) throws NumberFormatException {
        Enum enumLIZ;
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, ? extends T> entry : map.entrySet()) {
            T value = entry.getValue();
            if (value instanceof Integer) {
                PanelActionEnum.a aVar = PanelActionEnum.Companion;
                int i = Integer.parseInt(entry.getKey());
                aVar.getClass();
                enumLIZ = PanelActionEnum.a.LIZ(i);
                CancelPanelActionConfigEnum.a aVar2 = CancelPanelActionConfigEnum.Companion;
                int iIntValue = ((Number) value).intValue();
                aVar2.getClass();
                value = (T) CancelPanelActionConfigEnum.a.LIZ(iIntValue);
                Intrinsics.reifiedOperationMarker(3, "K");
                if (enumLIZ instanceof Object) {
                    Intrinsics.reifiedOperationMarker(3, "V");
                    if (value instanceof Object) {
                        map2.put(enumLIZ, value);
                    }
                }
            } else if (value instanceof Boolean) {
                enumLIZ = SeedlingHostEnum.Companion.create(Integer.parseInt(entry.getKey()));
                Intrinsics.reifiedOperationMarker(3, "K");
                if (enumLIZ instanceof Object) {
                    Intrinsics.reifiedOperationMarker(3, "V");
                    if (value instanceof Object) {
                        map2.put(enumLIZ, value);
                    }
                }
            }
        }
        return map2;
    }

    @Override // com.oplus.pantanal.seedling.convertor.IConvertor
    public JSONObject from(SeedlingCardOptions data) throws JSONException {
        String strValueOf;
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObject = new JSONObject();
        String pageId = data.getPageId();
        if (pageId != null) {
            jSONObject.put("pageId", pageId);
        }
        jSONObject.put("isMilestone", data.isMilestone());
        Boolean requestShowPanel = data.getRequestShowPanel();
        if (requestShowPanel != null) {
            jSONObject.put("requestShowPanel", requestShowPanel.booleanValue());
        }
        jSONObject.put("requestHideStatusBar", data.getRequestHideStatusBar());
        Integer grade = data.getGrade();
        if (grade != null) {
            jSONObject.put("importance", grade.intValue());
        }
        String dataSourcePkgName = data.getDataSourcePkgName();
        if (dataSourcePkgName != null) {
            jSONObject.put("dataSourcePkgName", dataSourcePkgName);
        }
        List<Integer> notificationIdList = data.getNotificationIdList();
        if (notificationIdList != null) {
            jSONObject.put("notificationIdList", notificationIdList);
        }
        Map<SeedlingHostEnum, Boolean> showHostMap = data.getShowHostMap();
        if (showHostMap != null) {
            HashMap map = new HashMap();
            for (Map.Entry<SeedlingHostEnum, Boolean> entry : showHostMap.entrySet()) {
                Enum key = entry.getKey();
                Comparable value = entry.getValue();
                if ((key instanceof PanelActionEnum) && (value instanceof CancelPanelActionConfigEnum)) {
                    CancelPanelActionConfigEnum cancelPanelActionConfigEnum = (CancelPanelActionConfigEnum) value;
                    if (Integer.valueOf(cancelPanelActionConfigEnum.getAction()) instanceof Boolean) {
                        map.put(String.valueOf(((PanelActionEnum) key).getAction()), Integer.valueOf(cancelPanelActionConfigEnum.getAction()));
                    }
                }
                if ((key instanceof SeedlingHostEnum) && (value instanceof Boolean)) {
                    map.put(String.valueOf(((SeedlingHostEnum) key).getHostId()), value);
                }
            }
            jSONObject.put("showHostMap", new JSONObject(map));
        }
        Map<SeedlingHostEnum, Boolean> lockScreenShowHostMap = data.getLockScreenShowHostMap();
        if (lockScreenShowHostMap != null) {
            HashMap map2 = new HashMap();
            for (Map.Entry<SeedlingHostEnum, Boolean> entry2 : lockScreenShowHostMap.entrySet()) {
                Enum key2 = entry2.getKey();
                Comparable value2 = entry2.getValue();
                if ((key2 instanceof PanelActionEnum) && (value2 instanceof CancelPanelActionConfigEnum)) {
                    CancelPanelActionConfigEnum cancelPanelActionConfigEnum2 = (CancelPanelActionConfigEnum) value2;
                    if (Integer.valueOf(cancelPanelActionConfigEnum2.getAction()) instanceof Boolean) {
                        map2.put(String.valueOf(((PanelActionEnum) key2).getAction()), Integer.valueOf(cancelPanelActionConfigEnum2.getAction()));
                    }
                }
                if ((key2 instanceof SeedlingHostEnum) && (value2 instanceof Boolean)) {
                    map2.put(String.valueOf(((SeedlingHostEnum) key2).getHostId()), value2);
                }
            }
            jSONObject.put("lockScreenShowHostMap", new JSONObject(map2));
        }
        CancelPanelActionConfigEnum cancelPanelActionConfig = data.getCancelPanelActionConfig();
        if (cancelPanelActionConfig != null) {
            jSONObject.put("cancelPanelActionConfig", cancelPanelActionConfig.getAction());
        }
        Map<PanelActionEnum, CancelPanelActionConfigEnum> panelActionConfigMap = data.getPanelActionConfigMap();
        if (panelActionConfigMap != null) {
            HashMap map3 = new HashMap();
            for (Map.Entry<PanelActionEnum, CancelPanelActionConfigEnum> entry3 : panelActionConfigMap.entrySet()) {
                Enum key3 = entry3.getKey();
                Comparable value3 = entry3.getValue();
                if ((key3 instanceof PanelActionEnum) && (value3 instanceof CancelPanelActionConfigEnum)) {
                    CancelPanelActionConfigEnum cancelPanelActionConfigEnum3 = (CancelPanelActionConfigEnum) value3;
                    cancelPanelActionConfigEnum3.getAction();
                    strValueOf = String.valueOf(((PanelActionEnum) key3).getAction());
                    value3 = Integer.valueOf(cancelPanelActionConfigEnum3.getAction());
                } else if ((key3 instanceof SeedlingHostEnum) && (value3 instanceof Integer)) {
                    strValueOf = String.valueOf(((SeedlingHostEnum) key3).getHostId());
                }
                map3.put(strValueOf, value3);
            }
            jSONObject.put("panelActionConfigMap", new JSONObject(map3));
        }
        Integer controlAction = data.getControlAction();
        if (controlAction != null) {
            jSONObject.put("controlAction", controlAction.intValue());
        }
        jSONObject.put("remind_type", data.getRemindType());
        jSONObject.put("should_focus", data.getShouldFocus());
        Long focusTimestamp = data.getFocusTimestamp();
        jSONObject.put("focus_timestamp", focusTimestamp == null ? System.currentTimeMillis() : focusTimestamp.longValue());
        Map<String, Object> extensibleActionMap = data.getExtensibleActionMap();
        if (extensibleActionMap != null) {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, Object> entry4 : extensibleActionMap.entrySet()) {
                jSONObject2.put(entry4.getKey(), entry4.getValue());
            }
            jSONObject.put("extensibleAction", jSONObject2);
        }
        return jSONObject;
    }

    @Override // com.oplus.pantanal.seedling.convertor.IConvertor
    public SeedlingCardOptions to(JSONObject data) throws NumberFormatException {
        List<Integer> list;
        Map map;
        Enum enumLIZ;
        String str;
        Map map2;
        Enum enumLIZ2;
        Map map3;
        Enum enumLIZ3;
        Intrinsics.checkNotNullParameter(data, "data");
        Map<String, ? extends Object> map4 = null;
        SeedlingCardOptions seedlingCardOptions = new SeedlingCardOptions(null, null, false, null, false, null, null, null, null, null, null, null, 0, false, null, null);
        seedlingCardOptions.setPageId(data.optString("pageId"));
        seedlingCardOptions.setMilestone(data.optBoolean("isMilestone"));
        seedlingCardOptions.setRequestShowPanel(Boolean.valueOf(data.optBoolean("requestShowPanel")));
        seedlingCardOptions.setRequestHideStatusBar(data.optBoolean("requestHideStatusBar"));
        seedlingCardOptions.setGrade(Integer.valueOf(data.optInt("importance")));
        seedlingCardOptions.setDataSourcePkgName(data.optString("dataSourcePkgName"));
        Object objOpt = data.opt("notificationIdList");
        if (objOpt instanceof List) {
            list = (List) objOpt;
        } else {
            list = null;
        }
        seedlingCardOptions.setNotificationIdList(list);
        Object objOpt2 = data.opt("showHostMap");
        if ((objOpt2 instanceof Map) && (map3 = (Map) objOpt2) != null) {
            HashMap map5 = new HashMap();
            for (Map.Entry entry : map3.entrySet()) {
                Object value = entry.getValue();
                if (value instanceof Integer) {
                    PanelActionEnum.a aVar = PanelActionEnum.Companion;
                    int i = Integer.parseInt((String) entry.getKey());
                    aVar.getClass();
                    enumLIZ3 = PanelActionEnum.a.LIZ(i);
                    CancelPanelActionConfigEnum.a aVar2 = CancelPanelActionConfigEnum.Companion;
                    int iIntValue = ((Number) value).intValue();
                    aVar2.getClass();
                    value = CancelPanelActionConfigEnum.a.LIZ(iIntValue);
                    if ((enumLIZ3 instanceof SeedlingHostEnum) && (value instanceof Boolean)) {
                        map5.put(enumLIZ3, value);
                    }
                } else if (value instanceof Boolean) {
                    enumLIZ3 = SeedlingHostEnum.Companion.create(Integer.parseInt((String) entry.getKey()));
                    if (enumLIZ3 instanceof SeedlingHostEnum) {
                        map5.put(enumLIZ3, value);
                    }
                }
            }
            seedlingCardOptions.setShowHostMap(map5);
        }
        Object objOpt3 = data.opt("lockScreenShowHostMap");
        if ((objOpt3 instanceof Map) && (map2 = (Map) objOpt3) != null) {
            HashMap map6 = new HashMap();
            for (Map.Entry entry2 : map2.entrySet()) {
                Object value2 = entry2.getValue();
                if (value2 instanceof Integer) {
                    PanelActionEnum.a aVar3 = PanelActionEnum.Companion;
                    int i2 = Integer.parseInt((String) entry2.getKey());
                    aVar3.getClass();
                    enumLIZ2 = PanelActionEnum.a.LIZ(i2);
                    CancelPanelActionConfigEnum.a aVar4 = CancelPanelActionConfigEnum.Companion;
                    int iIntValue2 = ((Number) value2).intValue();
                    aVar4.getClass();
                    value2 = CancelPanelActionConfigEnum.a.LIZ(iIntValue2);
                    if ((enumLIZ2 instanceof SeedlingHostEnum) && (value2 instanceof Boolean)) {
                        map6.put(enumLIZ2, value2);
                    }
                } else if (value2 instanceof Boolean) {
                    enumLIZ2 = SeedlingHostEnum.Companion.create(Integer.parseInt((String) entry2.getKey()));
                    if (enumLIZ2 instanceof SeedlingHostEnum) {
                        map6.put(enumLIZ2, value2);
                    }
                }
            }
            seedlingCardOptions.setLockScreenShowHostMap(map6);
        }
        Object objOpt4 = data.opt("cancelPanelActionConfig");
        if ((objOpt4 instanceof String) && (str = (String) objOpt4) != null) {
            CancelPanelActionConfigEnum.a aVar5 = CancelPanelActionConfigEnum.Companion;
            int i3 = Integer.parseInt(str);
            aVar5.getClass();
            seedlingCardOptions.setCancelPanelActionConfig(CancelPanelActionConfigEnum.a.LIZ(i3));
        }
        Object objOpt5 = data.opt("panelActionConfigMap");
        if ((objOpt5 instanceof Map) && (map = (Map) objOpt5) != null) {
            HashMap map7 = new HashMap();
            for (Map.Entry entry3 : map.entrySet()) {
                Object value3 = entry3.getValue();
                if (value3 instanceof Integer) {
                    PanelActionEnum.a aVar6 = PanelActionEnum.Companion;
                    int i4 = Integer.parseInt((String) entry3.getKey());
                    aVar6.getClass();
                    enumLIZ = PanelActionEnum.a.LIZ(i4);
                    CancelPanelActionConfigEnum.a aVar7 = CancelPanelActionConfigEnum.Companion;
                    int iIntValue3 = ((Number) value3).intValue();
                    aVar7.getClass();
                    value3 = CancelPanelActionConfigEnum.a.LIZ(iIntValue3);
                    if ((enumLIZ instanceof PanelActionEnum) && (value3 instanceof CancelPanelActionConfigEnum)) {
                        map7.put(enumLIZ, value3);
                    }
                } else if (value3 instanceof Boolean) {
                    enumLIZ = SeedlingHostEnum.Companion.create(Integer.parseInt((String) entry3.getKey()));
                    if ((enumLIZ instanceof PanelActionEnum) && (value3 instanceof CancelPanelActionConfigEnum)) {
                        map7.put(enumLIZ, value3);
                    }
                }
            }
            seedlingCardOptions.setPanelActionConfigMap(map7);
        }
        if (data.has("controlAction")) {
            seedlingCardOptions.setControlAction(Integer.valueOf(data.optInt("controlAction")));
        }
        seedlingCardOptions.setRemindType(data.optInt("remind_type", 0));
        seedlingCardOptions.setShouldFocus(data.optBoolean("should_focus", false));
        seedlingCardOptions.setFocusTimestamp(Long.valueOf(data.optLong("focus_timestamp", System.currentTimeMillis())));
        Object objOpt6 = data.opt("extensibleAction");
        if (objOpt6 instanceof Map) {
            map4 = (Map) objOpt6;
        }
        seedlingCardOptions.setExtensibleActionMap(map4);
        return seedlingCardOptions;
    }

    public final SeedlingCardOptions upkJsToOptions(JSONObject data) throws JSONException, NumberFormatException {
        Intrinsics.checkNotNullParameter(data, "data");
        SeedlingCardOptions seedlingCardOptions = new SeedlingCardOptions(null, null, false, null, false, null, null, null, null, null, null, null, 0, false, null, null);
        if (data.has("pageId")) {
            seedlingCardOptions.setPageId(data.optString("pageId"));
        }
        if (data.has("dataSourcePkgName")) {
            seedlingCardOptions.setDataSourcePkgName(data.optString("dataSourcePkgName"));
        }
        if (data.has("isMilestone")) {
            seedlingCardOptions.setMilestone(data.optBoolean("isMilestone"));
        }
        if (data.has("requestShowPanel")) {
            seedlingCardOptions.setRequestShowPanel(Boolean.valueOf(data.optBoolean("requestShowPanel")));
        }
        if (data.has("requestHideStatusBar")) {
            seedlingCardOptions.setRequestHideStatusBar(data.optBoolean("requestHideStatusBar"));
        }
        if (data.has("grade")) {
            seedlingCardOptions.setGrade(Integer.valueOf(data.optInt("grade")));
        }
        if (data.has("notificationIdList")) {
            try {
                Object objOpt = data.opt("notificationIdList");
                if (objOpt != null) {
                    JSONArray jSONArray = (JSONArray) objOpt;
                    ArrayList arrayList = new ArrayList();
                    int length = jSONArray.length();
                    if (length > 0) {
                        int i = 0;
                        while (true) {
                            int i2 = i + 1;
                            Object obj = jSONArray.get(i);
                            if (obj != null) {
                                arrayList.add(Integer.valueOf(((Integer) obj).intValue()));
                                if (i2 >= length) {
                                    break;
                                }
                                i = i2;
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                            }
                        }
                    }
                    seedlingCardOptions.setNotificationIdList(arrayList);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
                }
            } catch (Exception e) {
                Logger.INSTANCE.e("JsonToSeedlingCardOptionsConvertor", Intrinsics.stringPlus("upkJsToOptions KEY_NOTIFICATION_ID_LIST ", e.getMessage()));
            }
        }
        if (data.has("showHostMap")) {
            try {
                Object objOpt2 = data.opt("showHostMap");
                if (objOpt2 != null) {
                    JSONObject jSONObject = (JSONObject) objOpt2;
                    Iterator<String> itKeys = jSONObject.keys();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    while (itKeys.hasNext()) {
                        String item = itKeys.next();
                        Object objOpt3 = jSONObject.opt(item);
                        if (objOpt3 != null) {
                            boolean zBooleanValue = ((Boolean) objOpt3).booleanValue();
                            Intrinsics.checkNotNullExpressionValue(item, "item");
                            linkedHashMap.put(SeedlingHostEnum.Companion.create(Integer.parseInt(item)), Boolean.valueOf(zBooleanValue));
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    }
                    seedlingCardOptions.setShowHostMap(linkedHashMap);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                }
            } catch (Exception e2) {
                Logger.INSTANCE.e("JsonToSeedlingCardOptionsConvertor", Intrinsics.stringPlus("upkJsToOptions KEY_SHOW_HOST_MAP ", e2.getMessage()));
            }
        }
        if (data.has("lockScreenShowHostMap")) {
            try {
                Object objOpt4 = data.opt("lockScreenShowHostMap");
                if (objOpt4 != null) {
                    JSONObject jSONObject2 = (JSONObject) objOpt4;
                    Iterator<String> itKeys2 = jSONObject2.keys();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    while (itKeys2.hasNext()) {
                        String item2 = itKeys2.next();
                        Object objOpt5 = jSONObject2.opt(item2);
                        if (objOpt5 != null) {
                            boolean zBooleanValue2 = ((Boolean) objOpt5).booleanValue();
                            Intrinsics.checkNotNullExpressionValue(item2, "item");
                            linkedHashMap2.put(SeedlingHostEnum.Companion.create(Integer.parseInt(item2)), Boolean.valueOf(zBooleanValue2));
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    }
                    seedlingCardOptions.setLockScreenShowHostMap(linkedHashMap2);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                }
            } catch (Exception e3) {
                Logger.INSTANCE.e("JsonToSeedlingCardOptionsConvertor", Intrinsics.stringPlus("upkJsToOptions KEY_LOCK_SCREEN_SHOW_HOST_MAP ", e3.getMessage()));
            }
        }
        if (data.has("panelActionConfigMap")) {
            try {
                Object objOpt6 = data.opt("panelActionConfigMap");
                if (objOpt6 != null) {
                    JSONObject jSONObject3 = (JSONObject) objOpt6;
                    Iterator<String> itKeys3 = jSONObject3.keys();
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    while (itKeys3.hasNext()) {
                        String item3 = itKeys3.next();
                        Object objOpt7 = jSONObject3.opt(item3);
                        if (objOpt7 != null) {
                            int iIntValue = ((Integer) objOpt7).intValue();
                            Intrinsics.checkNotNullExpressionValue(item3, "item");
                            int i3 = Integer.parseInt(item3);
                            PanelActionEnum.Companion.getClass();
                            PanelActionEnum panelActionEnumLIZ = PanelActionEnum.a.LIZ(i3);
                            CancelPanelActionConfigEnum.Companion.getClass();
                            linkedHashMap3.put(panelActionEnumLIZ, CancelPanelActionConfigEnum.a.LIZ(iIntValue));
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                        }
                    }
                    seedlingCardOptions.setPanelActionConfigMap(linkedHashMap3);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
                }
            } catch (Exception e4) {
                Logger.INSTANCE.e("JsonToSeedlingCardOptionsConvertor", Intrinsics.stringPlus("upkJsToOptions KEY_PANEL_ACTION_CONFIG_MAP ", e4.getMessage()));
            }
        }
        if (data.has("controlAction")) {
            seedlingCardOptions.setControlAction(Integer.valueOf(data.optInt("controlAction")));
        }
        if (data.has("remindType")) {
            seedlingCardOptions.setRemindType(data.optInt("remindType", 0));
        }
        if (data.has("shouldFocus")) {
            seedlingCardOptions.setShouldFocus(data.optBoolean("shouldFocus", false));
        }
        if (data.has("focusTimestamp")) {
            seedlingCardOptions.setFocusTimestamp(Long.valueOf(data.optLong("focusTimestamp", System.currentTimeMillis())));
        }
        if (data.has("extensibleActionMap")) {
            try {
                Object objOpt8 = data.opt("extensibleActionMap");
                if (objOpt8 != null) {
                    JSONObject jSONObject4 = (JSONObject) objOpt8;
                    Iterator<String> itKeys4 = jSONObject4.keys();
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                    while (itKeys4.hasNext()) {
                        String key = itKeys4.next();
                        Object objOpt9 = jSONObject4.opt(key);
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        if (objOpt9 != null) {
                            linkedHashMap4.put(key, objOpt9);
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
                        }
                    }
                    seedlingCardOptions.setExtensibleActionMap(linkedHashMap4);
                    return seedlingCardOptions;
                }
                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONObject");
            } catch (Exception e5) {
                Logger.INSTANCE.e("JsonToSeedlingCardOptionsConvertor", Intrinsics.stringPlus("upkJsToOptions KEY_EXTENSIBLE_ACTION_IN_UPK ", e5.getMessage()));
            }
        }
        return seedlingCardOptions;
    }
}
