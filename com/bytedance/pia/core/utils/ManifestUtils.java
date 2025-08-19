package com.bytedance.pia.core.utils;

import X.C19854212fR;
import X.C1GBB;
import X.InterfaceC19854112fQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pia.core.setting.Settings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.Sequence;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class ManifestUtils {

    public enum State {
        Start,
        ManifestStartLeft,
        ManifestStartRight,
        End
    }

    @JvmStatic
    public static final JsonObject LIZJ(String str) {
        if (str == null) {
            str = "";
        }
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return LIZLLL(new ByteArrayInputStream(bytes), null, 3);
    }

    public static JsonObject LIZ(String str) {
        int iIndexOf$default;
        int iIndexOf$default2;
        JsonObject jsonObject = new JsonObject();
        int i = 0;
        while (true) {
            int iIndexOf$default3 = StringsKt__StringsKt.indexOf$default((CharSequence) str, "<link", i, false, 4, (Object) null);
            if (iIndexOf$default3 == -1 || (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, ">", iIndexOf$default3, false, 4, (Object) null)) == -1) {
                break;
            }
            String strSubstring = str.substring(iIndexOf$default3, iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) strSubstring, (CharSequence) "rel=\"preload\"", false, 2, (Object) null) && (iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, "as=\"", 0, false, 6, (Object) null)) != -1) {
                int i2 = iIndexOf$default2 + 4;
                int iIndexOf$default4 = StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, '\"', i2, false, 4, (Object) null);
                if (iIndexOf$default4 != -1) {
                    String strSubstring2 = str.substring(i2 + iIndexOf$default3, iIndexOf$default4 + iIndexOf$default3);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    if (StringsKt__StringsJVMKt.equals(strSubstring2, "style", true)) {
                        strSubstring2 = "css";
                    }
                    int iIndexOf$default5 = StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, "href=\"", 0, false, 6, (Object) null);
                    if (iIndexOf$default5 != -1) {
                        int i3 = iIndexOf$default5 + 6;
                        int iIndexOf$default6 = StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, '\"', i3, false, 4, (Object) null);
                        if (iIndexOf$default6 != -1) {
                            String strSubstring3 = str.substring(i3 + iIndexOf$default3, iIndexOf$default6 + iIndexOf$default3);
                            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                            if (!jsonObject.has(strSubstring2)) {
                                jsonObject.add(strSubstring2, new JsonArray());
                            }
                            JsonObject jsonObject2 = new JsonObject();
                            jsonObject2.addProperty("url", strSubstring3);
                            jsonObject.getAsJsonArray(strSubstring2).add(jsonObject2);
                        }
                    }
                }
            }
            i = iIndexOf$default3 + 1;
        }
        return jsonObject;
    }

    public static JsonObject LIZIZ(JsonObject jsonObject, JsonObject jsonObject2) {
        JsonElement jsonElement;
        String asString;
        JsonElement jsonElement2;
        String asString2;
        JsonObject jsonObject3 = new JsonObject();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Set<String> setKeySet = jsonObject.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "target.keySet()");
        linkedHashSet.addAll(setKeySet);
        Set<String> setKeySet2 = jsonObject2.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet2, "source.keySet()");
        linkedHashSet.addAll(setKeySet2);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            JsonArray asJsonArray = jsonObject.getAsJsonArray(str);
            if (asJsonArray == null) {
                asJsonArray = new JsonArray();
            }
            JsonArray asJsonArray2 = jsonObject2.getAsJsonArray(str);
            if (asJsonArray2 == null) {
                asJsonArray2 = new JsonArray();
            }
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            JsonArray jsonArray = new JsonArray();
            Iterator<JsonElement> it2 = asJsonArray.iterator();
            while (it2.hasNext()) {
                JsonElement next = it2.next();
                JsonObject asJsonObject = next.getAsJsonObject();
                if (asJsonObject != null && (jsonElement2 = asJsonObject.get("url")) != null && (asString2 = jsonElement2.getAsString()) != null && !linkedHashSet2.contains(asString2)) {
                    jsonArray.add(next);
                    linkedHashSet2.add(asString2);
                }
            }
            Iterator<JsonElement> it3 = asJsonArray2.iterator();
            while (it3.hasNext()) {
                JsonElement next2 = it3.next();
                JsonObject asJsonObject2 = next2.getAsJsonObject();
                if (asJsonObject2 != null && (jsonElement = asJsonObject2.get("url")) != null && (asString = jsonElement.getAsString()) != null && !linkedHashSet2.contains(asString)) {
                    jsonArray.add(next2);
                    linkedHashSet2.add(asString);
                }
            }
            jsonObject3.add(str, jsonArray);
        }
        return jsonObject3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, com.google.gson.JsonObject, java.lang.Object] */
    public static JsonObject LIZLLL(InputStream inputStream, String str, int i) {
        int i2;
        boolean zBooleanValue;
        Object obj;
        Object objCreateFailure;
        C19854212fR pIAConfig;
        Boolean boolLJIIIIZZ;
        String str2 = str;
        if ((i & 1) != 0) {
            str2 = "";
        }
        int i3 = 0;
        if ((i & 2) != 0) {
            i2 = 1024;
        } else {
            i2 = 0;
        }
        Lazy<Settings> lazy = Settings.LJJIII;
        InterfaceC19854112fQ interfaceC19854112fQ = C1GBB.LIZJ;
        if (interfaceC19854112fQ != null && (pIAConfig = interfaceC19854112fQ.getPIAConfig()) != null && (boolLJIIIIZZ = pIAConfig.LJIIIIZZ()) != null) {
            zBooleanValue = boolLJIIIIZZ.booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (!zBooleanValue) {
            State state = State.Start;
            try {
                Sequence<char[]> sequenceAsSequence = StreamUtils.asSequence(inputStream, i2, str2);
                StringBuilder sb = new StringBuilder();
                for (char[] cArr : sequenceAsSequence) {
                    int iMax = Math.max(0, sb.length() - 32);
                    sb.append(cArr);
                    if (State.Start == state) {
                        Integer numValueOf = Integer.valueOf(sb.indexOf("<script pia-manifest", iMax));
                        if (numValueOf.intValue() != -1) {
                            int iIntValue = numValueOf.intValue();
                            state = State.ManifestStartLeft;
                            sb.delete(0, iIntValue + 20);
                            iMax = 0;
                        }
                    }
                    if (State.ManifestStartLeft == state) {
                        Integer numValueOf2 = Integer.valueOf(sb.indexOf("type=\"application/json\">", iMax));
                        if (numValueOf2.intValue() != -1) {
                            int iIntValue2 = numValueOf2.intValue();
                            state = State.ManifestStartRight;
                            sb.delete(0, iIntValue2 + 24);
                            iMax = 0;
                        }
                    }
                    if (State.ManifestStartRight == state) {
                        Integer numValueOf3 = Integer.valueOf(sb.indexOf("</script>", iMax));
                        if (numValueOf3.intValue() != -1) {
                            sb.delete(numValueOf3.intValue(), sb.length());
                            try {
                                objCreateFailure = GsonUtils.LIZIZ.parse(sb.toString()).getAsJsonObject();
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.pi.co.ut.ManifestUtils", "parseManifest", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = null;
                            }
                            return (JsonObject) objCreateFailure;
                        }
                    }
                    if (sb.indexOf("</head>", iMax) != -1) {
                        return null;
                    }
                }
                Result.m1866constructorimpl(sb);
                return null;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.pi.co.ut.ManifestUtils", "parseManifest", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
                return null;
            }
        }
        State state2 = State.Start;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        StringBuilder sb2 = new StringBuilder();
        try {
            Sequence<char[]> sequenceAsSequence2 = StreamUtils.asSequence(inputStream, i2, str2);
            StringBuilder sb3 = new StringBuilder();
            for (char[] cArr2 : sequenceAsSequence2) {
                int iMax2 = Math.max(i3, sb3.length() - 32);
                sb3.append(cArr2);
                sb2.append(cArr2);
                if (State.Start == state2) {
                    Integer numValueOf4 = Integer.valueOf(sb3.indexOf("<script pia-manifest", iMax2));
                    if (numValueOf4.intValue() != -1) {
                        int iIntValue3 = numValueOf4.intValue();
                        state2 = State.ManifestStartLeft;
                        sb3.delete(0, iIntValue3 + 20);
                        iMax2 = 0;
                    }
                }
                if (State.ManifestStartLeft == state2) {
                    Integer numValueOf5 = Integer.valueOf(sb3.indexOf("type=\"application/json\">", iMax2));
                    if (numValueOf5.intValue() != -1) {
                        int iIntValue4 = numValueOf5.intValue();
                        state2 = State.ManifestStartRight;
                        sb3.delete(0, iIntValue4 + 24);
                        iMax2 = 0;
                    }
                }
                if (State.ManifestStartRight == state2) {
                    Integer numValueOf6 = Integer.valueOf(sb3.indexOf("</script>", iMax2));
                    if (numValueOf6.intValue() != -1) {
                        sb3.delete(numValueOf6.intValue(), sb3.length());
                        try {
                            JsonObject asJsonObject = GsonUtils.LIZIZ.parse(sb3.toString()).getAsJsonObject();
                            Result.m1866constructorimpl(asJsonObject);
                            obj = asJsonObject;
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.pi.co.ut.ManifestUtils", "parseManifestWithLink", "java/lang/Throwable", ProfileManager.VERSION);
                            Object objCreateFailure2 = ResultKt.createFailure(th3);
                            Result.m1866constructorimpl(objCreateFailure2);
                            obj = objCreateFailure2;
                        }
                        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
                        T t2 = obj;
                        if (zM1872isFailureimpl) {
                            t2 = 0;
                        }
                        objectRef.element = t2;
                        state2 = State.End;
                    }
                }
                if (sb2.indexOf("</head>", iMax2) != -1) {
                    String string = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "headBuilder.toString()");
                    JsonObject jsonObjectLIZ = LIZ(string);
                    if (objectRef.element == 0) {
                        if (jsonObjectLIZ.size() > 0) {
                            ?? jsonObject = new JsonObject();
                            objectRef.element = jsonObject;
                            Intrinsics.checkNotNull(jsonObject);
                            jsonObject.add("resources", jsonObjectLIZ);
                            return (JsonObject) objectRef.element;
                        }
                        return null;
                    }
                    if (jsonObjectLIZ.size() > 0) {
                        T t3 = objectRef.element;
                        Intrinsics.checkNotNull(t3);
                        JsonElement jsonElement = ((JsonObject) t3).get("resources");
                        T t4 = objectRef.element;
                        Intrinsics.checkNotNull(t4);
                        JsonObject jsonObject2 = (JsonObject) t4;
                        if (jsonElement != null && jsonElement.isJsonObject()) {
                            JsonObject asJsonObject2 = jsonElement.getAsJsonObject();
                            Intrinsics.checkNotNullExpressionValue(asJsonObject2, "resources.asJsonObject");
                            jsonObjectLIZ = LIZIZ(asJsonObject2, jsonObjectLIZ);
                        }
                        jsonObject2.add("resources", jsonObjectLIZ);
                    }
                    return (JsonObject) objectRef.element;
                }
                i3 = 0;
            }
            Result.m1866constructorimpl(sb3);
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.b.pi.co.ut.ManifestUtils", "parseManifestWithLink", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th4));
        }
        return (JsonObject) objectRef.element;
    }
}
