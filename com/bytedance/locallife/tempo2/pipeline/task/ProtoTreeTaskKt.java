package com.bytedance.locallife.tempo2.pipeline.task;

import X.C1869800yeF;
import X.C2122108Cy;
import X.C409650Fv6;
import X.InterfaceC1869760yeB;
import android.os.SystemClock;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.locallife.tempo2.log.LogMonitor;
import com.bytedance.locallife.tempo2.node.BaseProtoNode;
import com.bytedance.locallife.tempo2.node.DynamicInfo;
import com.bytedance.locallife.tempo2.node.FontFace;
import com.bytedance.locallife.tempo2.node.ProtoComponentNode;
import com.bytedance.locallife.tempo2.node.ProtoIfNode;
import com.bytedance.locallife.tempo2.node.ProtoNode;
import com.bytedance.locallife.tempo2.node.ProtoRepeatNode;
import com.bytedance.locallife.tempo2.node.ProtoVarNode;
import com.bytedance.locallife.tempo2.tree.TreeStruct;
import com.bytedance.locallife.tempo2.view.css.Css;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS352S0300000_37;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class ProtoTreeTaskKt {
    public static final List<String> LJI(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null) {
            return arrayList;
        }
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String strOptString = jSONArray.optString(i);
            if (strOptString != null) {
                arrayList.add(strOptString);
            }
        }
        return arrayList;
    }

    public static final Pair LIZLLL(String str, JSONObject jSONObject) {
        String strOptString = jSONObject.optString(str);
        if ((strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) || ((!true) && strOptString != null)) {
            return new Pair(strOptString, Boolean.FALSE);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(':');
        sb.append(str);
        String strOptString2 = jSONObject.optString(StringBuilderCache.release(sb));
        if (strOptString2 == null || strOptString2.length() == 0) {
            return null;
        }
        return new Pair(strOptString2, Boolean.TRUE);
    }

    public static final <T> List<T> LJFF(JSONArray jSONArray, Function1<? super JSONObject, ? extends T> action) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "optJSONObject(index)");
            arrayList.add(action.invoke(jSONObjectOptJSONObject));
        }
        return arrayList;
    }

    public static final Map<String, String> LJII(JSONObject jSONObject, Function2<? super String, ? super String, Boolean> function2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jSONObject == null) {
            return linkedHashMap;
        }
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys()");
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            String strOptString = jSONObject.optString(key);
            Intrinsics.checkNotNullExpressionValue(key, "key");
            if (function2.invoke(key, strOptString).booleanValue()) {
                linkedHashMap.put(key, strOptString);
            }
        }
        return linkedHashMap;
    }

    public static final void LIZ(InterfaceC1869760yeB interfaceC1869760yeB, String str, Function1<? super Long, Unit> function1) {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        interfaceC1869760yeB.LIZ(new ProtoTreeTaskKt$compileExpression$1(interfaceC1869760yeB, str, null));
        function1.invoke(Long.valueOf(SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.locallife.tempo2.tree.ProtoTree LJ(X.InterfaceC1869760yeB r12, X.C1869190ydG r13, com.bytedance.locallife.tempo2.pipeline.task.PreCreateNodeView r14) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.pipeline.task.ProtoTreeTaskKt.LJ(X.0yeB, X.0ydG, com.bytedance.locallife.tempo2.pipeline.task.PreCreateNodeView):com.bytedance.locallife.tempo2.tree.ProtoTree");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x00ce. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    public static final TreeStruct LIZJ(InterfaceC1869760yeB tempoRuntime, JSONObject templateJson, String componentName, PreCreateNodeView preCreateNodeView, Function1<? super Long, Unit> costCallback) {
        int i;
        Pair pair;
        char c;
        int i2;
        ProtoNode protoComponentNode;
        Object objRemove;
        JSONArray jSONArray;
        Object objRemove2;
        String str;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        Map<String, Object> mapLJI;
        Css css;
        List listLJFF;
        List listLJFF2;
        Map<String, Object> mapLJI2;
        Intrinsics.checkNotNullParameter(tempoRuntime, "tempoRuntime");
        Intrinsics.checkNotNullParameter(templateJson, "templateJson");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(preCreateNodeView, "preCreateNodeView");
        Intrinsics.checkNotNullParameter(costCallback, "costCallback");
        String strOptString = templateJson.optString("root_node_id");
        int i3 = 0;
        List<String> listLJI = null;
        if (strOptString == null) {
            tempoRuntime.LJFF().logLoadError(-301, "root_node_id不存在", new android.util.Pair[0]);
            return null;
        }
        JSONArray jSONArrayOptJSONArray = templateJson.optJSONArray("nodes");
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        if (jSONArrayOptJSONArray == null) {
            pair = new Pair(linkedHashMap3, null);
            i = 1;
        } else {
            int length = jSONArrayOptJSONArray.length();
            int i4 = 0;
            while (i4 < length) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i4);
                String strOptString2 = jSONObjectOptJSONObject.optString("id");
                if (strOptString2 != null) {
                    String strOptString3 = jSONObjectOptJSONObject.optString("type");
                    String strOptString4 = jSONObjectOptJSONObject.optString("parent_id");
                    if (Intrinsics.areEqual(strOptString2, strOptString)) {
                        listLJI = LJI(jSONObjectOptJSONObject.optJSONArray("post_order"));
                    }
                    if (strOptString3 != null) {
                        switch (strOptString3.hashCode()) {
                            case -934531685:
                                i2 = 1;
                                c = 0;
                                if (strOptString3.equals("repeat")) {
                                    String repeatStr = jSONObjectOptJSONObject.optString(":for");
                                    Intrinsics.checkNotNullExpressionValue(repeatStr, "repeatStr");
                                    if ((!StringsKt__StringsKt.isBlank(repeatStr)) && repeatStr.length() > 0) {
                                        z2 = true;
                                        LIZ(tempoRuntime, repeatStr, costCallback);
                                    } else {
                                        z2 = false;
                                        repeatStr = jSONObjectOptJSONObject.optString("for");
                                    }
                                    Intrinsics.checkNotNullExpressionValue(repeatStr, "repeatStr");
                                    String str2 = "item";
                                    String strOptString5 = jSONObjectOptJSONObject.optString("item");
                                    if (strOptString5 != null) {
                                        str2 = strOptString5;
                                    }
                                    String str3 = "index";
                                    String strOptString6 = jSONObjectOptJSONObject.optString("index");
                                    if (strOptString6 != null) {
                                        str3 = strOptString6;
                                    }
                                    String strOptString7 = jSONObjectOptJSONObject.optString("body_root_id");
                                    if (strOptString7 == null) {
                                        strOptString7 = "";
                                    }
                                    protoComponentNode = new ProtoRepeatNode(strOptString2, strOptString4, repeatStr, z2, str2, str3, strOptString7, LJI(jSONObjectOptJSONObject.optJSONArray("body_post_order")));
                                    linkedHashMap3.put(protoComponentNode.getId(), protoComponentNode);
                                    break;
                                }
                                break;
                            case 3357:
                                i2 = 1;
                                c = 0;
                                if (strOptString3.equals("if")) {
                                    String conditionStr = jSONObjectOptJSONObject.optString(":condition");
                                    Intrinsics.checkNotNullExpressionValue(conditionStr, "conditionStr");
                                    if ((!StringsKt__StringsKt.isBlank(conditionStr)) && conditionStr.length() > 0) {
                                        z = true;
                                        LIZ(tempoRuntime, conditionStr, costCallback);
                                    } else {
                                        z = false;
                                        conditionStr = jSONObjectOptJSONObject.optString("condition");
                                    }
                                    Intrinsics.checkNotNullExpressionValue(conditionStr, "conditionStr");
                                    protoComponentNode = new ProtoIfNode(strOptString2, strOptString4, conditionStr, z, LJI(jSONObjectOptJSONObject.optJSONArray("consequent_post_order")), LJI(jSONObjectOptJSONObject.optJSONArray("alternate_post_order")));
                                    linkedHashMap3.put(protoComponentNode.getId(), protoComponentNode);
                                    break;
                                }
                                break;
                            case 116519:
                                i2 = 1;
                                c = 0;
                                if (strOptString3.equals("var")) {
                                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                                    protoComponentNode = new ProtoVarNode(strOptString2, strOptString4, LJII(jSONObjectOptJSONObject.optJSONObject("attrs"), new ALambdaS352S0300000_37((Map) linkedHashMap4, (Map<String, String>) tempoRuntime, (InterfaceC1869760yeB) costCallback, (Function1<? super Long, Unit>) 5)), linkedHashMap4, LJI(jSONObjectOptJSONObject.optJSONArray("body_post_order")));
                                    linkedHashMap3.put(protoComponentNode.getId(), protoComponentNode);
                                    break;
                                }
                                break;
                            case 3386882:
                                if (strOptString3.equals("node")) {
                                    LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                                    LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                                    LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                                    Map<String, String> mapLJII = LJII(jSONObjectOptJSONObject.optJSONObject("style"), new ALambdaS352S0300000_37((Map) linkedHashMap6, (Map<String, String>) tempoRuntime, (InterfaceC1869760yeB) costCallback, (Function1<? super Long, Unit>) 4));
                                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("attrs");
                                    if (jSONObjectOptJSONObject2 != null) {
                                        objRemove = jSONObjectOptJSONObject2.remove("OnExposure");
                                    } else {
                                        objRemove = null;
                                    }
                                    if (objRemove instanceof JSONArray) {
                                        jSONArray = (JSONArray) objRemove;
                                    } else {
                                        jSONArray = null;
                                    }
                                    if (jSONObjectOptJSONObject2 != null) {
                                        objRemove2 = jSONObjectOptJSONObject2.remove(":dynamic-style");
                                    } else {
                                        objRemove2 = null;
                                    }
                                    if (objRemove2 instanceof String) {
                                        str = (String) objRemove2;
                                    } else {
                                        str = null;
                                    }
                                    Map<String, String> mapLJII2 = LJII(jSONObjectOptJSONObject2, new ALambdaS352S0300000_37((Map) linkedHashMap5, (Map<String, String>) tempoRuntime, (InterfaceC1869760yeB) costCallback, (Function1<? super Long, Unit>) 1));
                                    Map<String, String> mapLJII3 = LJII(jSONObjectOptJSONObject.optJSONObject("events"), new ALambdaS352S0300000_37((Map) linkedHashMap7, (Map<String, String>) tempoRuntime, (InterfaceC1869760yeB) costCallback, (Function1<? super Long, Unit>) 2));
                                    String tagName = jSONObjectOptJSONObject.optString("tagName");
                                    SystemClock.elapsedRealtimeNanos();
                                    preCreateNodeView.preCreate(tagName, PreCreateScene.PROTO_TREE);
                                    SystemClock.elapsedRealtimeNanos();
                                    if (jSONArray != null) {
                                        arrayList = new ArrayList();
                                    } else {
                                        arrayList = null;
                                    }
                                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                    if (jSONArray != null) {
                                        ALambdaS510S0200000_37 aLambdaS510S0200000_37 = new ALambdaS510S0200000_37(arrayList, (List<C409650Fv6>) objectRef, (Ref.ObjectRef<C2122108Cy>) 49);
                                        int length2 = jSONArray.length();
                                        for (int i5 = 0; i5 < length2; i5++) {
                                            JSONObject jSONObjectOptJSONObject3 = jSONArray.optJSONObject(i5);
                                            Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject3, "optJSONObject(index)");
                                            aLambdaS510S0200000_37.invoke(jSONObjectOptJSONObject3);
                                        }
                                    }
                                    Intrinsics.checkNotNullExpressionValue(tagName, "tagName");
                                    protoComponentNode = baseProtoNode;
                                    BaseProtoNode baseProtoNode = new BaseProtoNode(strOptString2, strOptString4, componentName, tagName, mapLJII, mapLJII2, mapLJII3, arrayList, (C2122108Cy) objectRef.element, new DynamicInfo(linkedHashMap6, linkedHashMap5, linkedHashMap7, str));
                                    linkedHashMap3.put(protoComponentNode.getId(), protoComponentNode);
                                    break;
                                }
                                i2 = 1;
                                c = 0;
                                break;
                            case 1375862924:
                                if (strOptString3.equals("customComponent")) {
                                    String tagName2 = jSONObjectOptJSONObject.optString("tagName");
                                    LinkedHashMap linkedHashMap8 = new LinkedHashMap();
                                    Map<String, String> mapLJII4 = LJII(jSONObjectOptJSONObject.optJSONObject("props"), new ALambdaS352S0300000_37((Map) linkedHashMap8, (Map<String, String>) tempoRuntime, (InterfaceC1869760yeB) costCallback, (Function1<? super Long, Unit>) 3));
                                    Intrinsics.checkNotNullExpressionValue(tagName2, "tagName");
                                    protoComponentNode = new ProtoComponentNode(strOptString2, strOptString4, tagName2, mapLJII4, linkedHashMap8);
                                    linkedHashMap3.put(protoComponentNode.getId(), protoComponentNode);
                                    break;
                                }
                                i2 = 1;
                                c = 0;
                                break;
                            default:
                                i2 = 1;
                                c = 0;
                                break;
                        }
                    } else {
                        c = 0;
                        i2 = 1;
                    }
                    LogMonitor logMonitorLJFF = tempoRuntime.LJFF();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("模板中存在不支持的type类型[");
                    sb.append(strOptString3);
                    sb.append(']');
                    String strRelease = StringBuilderCache.release(sb);
                    android.util.Pair<String, String>[] pairArr = new android.util.Pair[i2];
                    pairArr[c] = new android.util.Pair<>("node_type", strOptString3);
                    logMonitorLJFF.logLoadWarn(-300, strRelease, pairArr);
                }
                i4++;
                i3 = 0;
            }
            i = 1;
            pair = new Pair(linkedHashMap3, listLJI);
        }
        Map map = (Map) pair.getFirst();
        List list = (List) pair.getSecond();
        if (list == null) {
            LogMonitor logMonitorLJFF2 = tempoRuntime.LJFF();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("id为");
            sb2.append(strOptString);
            sb2.append("的Node中缺少post_order字段");
            String strRelease2 = StringBuilderCache.release(sb2);
            android.util.Pair<String, String>[] pairArr2 = new android.util.Pair[i];
            pairArr2[i3] = new android.util.Pair<>("nodeId", strOptString);
            logMonitorLJFF2.logLoadError(-302, strRelease2, pairArr2);
            return null;
        }
        JSONObject jSONObjectOptJSONObject4 = templateJson.optJSONObject("css");
        if (jSONObjectOptJSONObject4 == null) {
            mapLJI = null;
            css = null;
        } else {
            JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject("keyframes");
            if (jSONObjectOptJSONObject5 != null) {
                linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObjectOptJSONObject5.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keyframesJsonObject.keys()");
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject5.optJSONArray(key);
                    if (jSONArrayOptJSONArray2 != null) {
                        listLJFF2 = LJFF(jSONArrayOptJSONArray2, AFLambdaS395S0000000_37.get$arr$(45));
                    } else {
                        listLJFF2 = null;
                    }
                    linkedHashMap.put(key, listLJFF2);
                }
            } else {
                linkedHashMap = null;
            }
            ArrayList arrayList2 = new ArrayList();
            JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject4.optJSONArray("font-face");
            if (jSONArrayOptJSONArray3 != null) {
                linkedHashMap2 = new LinkedHashMap();
                int length3 = jSONArrayOptJSONArray3.length();
                while (i3 < length3) {
                    JSONObject jSONObjectOptJSONObject6 = jSONArrayOptJSONArray3.optJSONObject(i3);
                    String name = jSONObjectOptJSONObject6.optString("name");
                    Intrinsics.checkNotNullExpressionValue(name, "name");
                    JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject6.optJSONArray("src");
                    if (jSONArrayOptJSONArray4 != null) {
                        listLJFF = LJFF(jSONArrayOptJSONArray4, new ALambdaS889S0100000_5(arrayList2, (List<InteractEntranceCell>) 214));
                    } else {
                        listLJFF = null;
                    }
                    linkedHashMap2.put(name, new FontFace(name, listLJFF));
                    i3++;
                }
            } else {
                linkedHashMap2 = null;
            }
            if (arrayList2.size() > 0) {
                mapLJI = null;
                tempoRuntime.LIZ(new ProtoTreeTaskKt$generateCss$1(arrayList2, tempoRuntime, null));
            } else {
                mapLJI = null;
            }
            css = new Css(linkedHashMap, linkedHashMap2);
        }
        JSONObject jSONObjectOptJSONObject7 = templateJson.optJSONObject("defaultData");
        if (jSONObjectOptJSONObject7 != null) {
            mapLJI2 = C1869800yeF.LJI(jSONObjectOptJSONObject7);
        } else {
            mapLJI2 = mapLJI;
        }
        JSONObject jSONObjectOptJSONObject8 = templateJson.optJSONObject("defaultProps");
        if (jSONObjectOptJSONObject8 != null) {
            mapLJI = C1869800yeF.LJI(jSONObjectOptJSONObject8);
        }
        return new TreeStruct(map, css, mapLJI, mapLJI2, strOptString, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004a  */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, X.0ydF] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZIZ(X.InterfaceC1869760yeB r11, byte[] r12, java.lang.String r13, com.bytedance.locallife.tempo2.pipeline.task.PreCreateNodeView r14, X.C1869810yeG r15, kotlin.coroutines.Continuation<? super com.bytedance.locallife.tempo2.tree.ProtoTree> r16) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.pipeline.task.ProtoTreeTaskKt.LIZIZ(X.0yeB, byte[], java.lang.String, com.bytedance.locallife.tempo2.pipeline.task.PreCreateNodeView, X.0yeG, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
