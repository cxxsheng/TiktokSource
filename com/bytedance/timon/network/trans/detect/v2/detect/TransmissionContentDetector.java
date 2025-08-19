package com.bytedance.timon.network.trans.detect.v2.detect;

import X.C345950DaY;
import X.C903940ZRl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.ruler.adapter.RulerBusinessServiceImpl;
import com.bytedance.timon.ruler.adapter.impl.IRulerBusinessService;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class TransmissionContentDetector {
    public static final Gson LIZ = new Gson();
    public static final IRulerBusinessService LIZIZ = RulerBusinessServiceImpl.LIZ();
    public static final Map<Integer, Integer> LIZJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(-1, 3), TuplesKt.to(0, 4));

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0464 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0128 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONArray LIZ(com.bytedance.timon.network.trans.detect.v2.detect.TransDetectInputItems r21) throws org.json.JSONException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 1168
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.network.trans.detect.v2.detect.TransmissionContentDetector.LIZ(com.bytedance.timon.network.trans.detect.v2.detect.TransDetectInputItems):org.json.JSONArray");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C903940ZRl LIZJ(String str, String str2, Map map) throws UnsupportedEncodingException {
        JsonElement jsonElement;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        if (((Boolean) new Function1<String, Boolean>() { // from class: com.bytedance.timon.network.trans.detect.v2.detect.TransmissionContentDetector$detectJsonString$isJsonValid$1
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(String str3) {
                boolean z;
                String str4 = str3;
                boolean z2 = true;
                boolean z3 = false;
                if (str4.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && ((StringsKt__StringsKt.startsWith$default((CharSequence) str4, '{', false, 2, (Object) null) && StringsKt__StringsKt.endsWith$default((CharSequence) str4, '}', false, 2, (Object) null)) || (StringsKt__StringsKt.startsWith$default((CharSequence) str4, '[', false, 2, (Object) null) && StringsKt__StringsKt.endsWith$default((CharSequence) str4, ']', false, 2, (Object) null)))) {
                    try {
                        Ref.ObjectRef objectRef2 = objectRef;
                        Gson gson = TransmissionContentDetector.LIZ;
                        objectRef2.element = GsonProtectorUtils.fromJson(TransmissionContentDetector.LIZ, str4, JsonElement.class);
                    } catch (JsonParseException e) {
                        CatcherTrace.reportThrowable(e, "c.b.tim.n.trans.detect.v2.detect.TransmissionContentDetector$detectJsonString$isJsonValid$1", "inv1", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                        z2 = false;
                    }
                    z3 = z2;
                }
                return Boolean.valueOf(z3);
            }
        }.invoke(str)).booleanValue() && (jsonElement = (JsonElement) objectRef.element) != null) {
            return LIZIZ(str2, jsonElement, map);
        }
        Map mapEmptyMap = (Map) ((HashMap) map).get(str2);
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        try {
            String strDecode = URLDecoder.decode(str, "UTF-8");
            if (strDecode != null) {
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) C345950DaY.LIZJ(strDecode), str2, 0, false, 6, (Object) null);
                if (iIndexOf$default >= 0) {
                    return new C903940ZRl("", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(iIndexOf$default), Integer.valueOf((iIndexOf$default + str2.length()) - 1)}), !Intrinsics.areEqual(r7, str2), mapEmptyMap);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.n.trans.detect.v2.detect.TransmissionContentDetector", "detectJsonString", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    public static C903940ZRl LIZIZ(String str, JsonElement jsonElement, Map map) {
        if (jsonElement instanceof JsonObject) {
            JsonObject jsonObject = (JsonObject) jsonElement;
            Set<String> setKeySet = jsonObject.keySet();
            Intrinsics.checkExpressionValueIsNotNull(setKeySet, "jsonObject.keySet()");
            for (String str2 : setKeySet) {
                JsonElement element = jsonObject.get(str2);
                Intrinsics.checkExpressionValueIsNotNull(element, "element");
                C903940ZRl c903940ZRlLIZIZ = LIZIZ(str, element, map);
                if (c903940ZRlLIZIZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("::");
                    sb.append(str2);
                    sb.append(c903940ZRlLIZIZ.LIZLLL());
                    return C903940ZRl.LIZ(c903940ZRlLIZIZ, StringBuilderCache.release(sb));
                }
            }
            return null;
        }
        if (jsonElement instanceof JsonArray) {
            Iterator<JsonElement> it = ((JsonArray) jsonElement).iterator();
            int i = 0;
            while (it.hasNext()) {
                JsonElement next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                JsonElement jsonElement2 = next;
                Intrinsics.checkExpressionValueIsNotNull(jsonElement2, "jsonElement");
                C903940ZRl c903940ZRlLIZIZ2 = LIZIZ(str, jsonElement2, map);
                if (c903940ZRlLIZIZ2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('<');
                    sb2.append(i);
                    sb2.append('>');
                    sb2.append(c903940ZRlLIZIZ2.LIZLLL());
                    return C903940ZRl.LIZ(c903940ZRlLIZIZ2, StringBuilderCache.release(sb2));
                }
                i = i2;
            }
            return null;
        }
        if (!(jsonElement instanceof JsonPrimitive)) {
            return null;
        }
        String asString = jsonElement.getAsString();
        Intrinsics.checkExpressionValueIsNotNull(asString, "jsonElement.asString");
        return LIZJ(asString, str, map);
    }

    public static List LIZLLL(String str, List list, Map map, Map map2) throws UnsupportedEncodingException {
        String strLIZJ;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                List<String> list2 = (List) entry.getValue();
                if (list2 != null) {
                    for (String str4 : list2) {
                        if (str4 == null || (strLIZJ = C345950DaY.LIZJ(str4)) == null) {
                            strLIZJ = "";
                        }
                        C903940ZRl c903940ZRlLIZJ = LIZJ(strLIZJ, str2, map2);
                        if (c903940ZRlLIZJ != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append('[');
                            sb.append(str);
                            sb.append(']');
                            sb.append(str3);
                            sb.append(c903940ZRlLIZJ.LIZLLL());
                            arrayList.add(C903940ZRl.LIZ(c903940ZRlLIZJ, StringBuilderCache.release(sb)));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public static List LJ(String str, String str2, List list, Map map) {
        Object objCreateFailure;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            try {
                Object objFromJson = LIZ.fromJson(str, JsonElement.class);
                Intrinsics.checkExpressionValueIsNotNull(objFromJson, "gson.fromJson(content, JsonElement::class.java)");
                C903940ZRl c903940ZRlLIZIZ = LIZIZ(str3, (JsonElement) objFromJson, map);
                if (c903940ZRlLIZIZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('[');
                    sb.append(str2);
                    sb.append(']');
                    sb.append(c903940ZRlLIZIZ.LIZLLL());
                    objCreateFailure = Boolean.valueOf(arrayList.add(C903940ZRl.LIZ(c903940ZRlLIZIZ, StringBuilderCache.release(sb))));
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.tim.n.trans.detect.v2.detect.TransmissionContentDetector", "detectString", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1869exceptionOrNullimpl(objCreateFailure);
        }
        return arrayList;
    }
}
