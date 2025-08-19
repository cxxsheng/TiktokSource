package com.ss.android.ugc.aweme.property;

import X.C1145460fnx;
import X.C1764800vut;
import X.C1764810vuu;
import X.C1G59;
import X.C2317371Fga;
import X.InterfaceC1783460wOz;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.base.Preconditions;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.property.PropertyStore;
import com.ss.android.vesdk.VEConfigCenter;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes30.dex */
public final class VESDKABManager {
    public final Lazy LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Keva LIZLLL;
    public final String LJ;
    public volatile Map<String, ? extends Object> LJFF;

    public final PropertyStore LJIIIIZZ() {
        return (PropertyStore) this.LIZ.getValue();
    }

    public final PropertyStore LJIIIZ() {
        return (PropertyStore) this.LIZIZ.getValue();
    }

    public static Map LJII() {
        HashMap map = new HashMap();
        Map<String, VEConfigCenter.ValuePkt> configs = VEConfigCenter.getInstance().getConfigs();
        Intrinsics.checkNotNullExpressionValue(configs, "getConfigs(...)");
        for (Map.Entry<String, VEConfigCenter.ValuePkt> entry : configs.entrySet()) {
            if (entry.getValue() != null && !TextUtils.isEmpty(entry.getKey())) {
                String key = entry.getKey();
                String key2 = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                VEConfigCenter.ValuePkt value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                map.put(key, new C1764810vuu(key2, value));
            }
        }
        LJIIJJI("getVESDKABPropertyMap", map);
        return map;
    }

    public final Map<String, Object> LJI() {
        int i;
        Object objValueOf;
        Object obj = "null";
        if (this.LJFF != null) {
            C1145460fnx c1145460fnx = C1145460fnx.LIZIZ;
            C1G59.LJIILIIL(c1145460fnx, "KevaVEAB use abCache");
            Map<String, ? extends Object> map = this.LJFF;
            Intrinsics.checkNotNull(map);
            Map<String, ? extends Object> map2 = this.LJFF;
            Intrinsics.checkNotNull(map2);
            LJIIJJI("getVESDKABKVMapFromToolAB", map2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("KevaVEAB use abCache, ve_streaming_edit_undertake: ");
            HashMap map3 = (HashMap) map;
            Object obj2 = map3.get("ve_streaming_edit_undertake");
            if (obj2 != null) {
                obj = obj2;
            }
            sb.append(obj);
            C1G59.LJIILIIL(c1145460fnx, StringBuilderCache.release(sb));
            return map3;
        }
        String string = this.LIZLLL.getString(this.LJ, "{}");
        if (!Intrinsics.areEqual(string, "{}")) {
            Intrinsics.checkNotNull(string);
            LJIIJ("RestoreKevaVEAB", string);
            Object objFromJson = GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, string, (Class<Object>) JsonObject.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            JsonObject jsonObject = (JsonObject) objFromJson;
            HashMap map4 = new HashMap();
            Map<String, VEConfigCenter.ValuePkt> configs = VEConfigCenter.getInstance().getConfigs();
            Intrinsics.checkNotNullExpressionValue(configs, "getConfigs(...)");
            for (Map.Entry<String, VEConfigCenter.ValuePkt> entry : configs.entrySet()) {
                if (entry.getValue() != null && !TextUtils.isEmpty(entry.getKey()) && jsonObject.has(entry.getKey())) {
                    String key = entry.getKey();
                    String key2 = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                    String str = key2;
                    VEConfigCenter.ValuePkt value = entry.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                    VEConfigCenter.ValuePkt valuePkt = value;
                    VEConfigCenter.DataType dataType = valuePkt.getDataType();
                    if (dataType == null) {
                        i = -1;
                    } else {
                        i = C1764800vut.LIZ[dataType.ordinal()];
                    }
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        objValueOf = LJ(jsonObject, str);
                                    } else {
                                        objValueOf = LJ(jsonObject, str);
                                    }
                                } else {
                                    Object value2 = valuePkt.getValue();
                                    Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.Int");
                                    objValueOf = Integer.valueOf(LIZLLL(jsonObject, str, ((Integer) value2).intValue()));
                                }
                            } else {
                                Object value3 = valuePkt.getValue();
                                Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Float");
                                float fFloatValue = ((Float) value3).floatValue();
                                try {
                                    JsonPrimitive asJsonPrimitive = jsonObject.getAsJsonPrimitive(str);
                                    if (asJsonPrimitive != null) {
                                        fFloatValue = asJsonPrimitive.getAsFloat();
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.ves", "gasfl", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                                objValueOf = Float.valueOf(fFloatValue);
                            }
                        } else {
                            Object value4 = valuePkt.getValue();
                            Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type kotlin.Boolean");
                            objValueOf = Boolean.valueOf(LIZJ(jsonObject, str, ((Boolean) value4).booleanValue()));
                        }
                    } else {
                        Object value5 = valuePkt.getValue();
                        Intrinsics.checkNotNull(value5, "null cannot be cast to non-null type kotlin.Long");
                        long jLongValue = ((Long) value5).longValue();
                        try {
                            JsonPrimitive asJsonPrimitive2 = jsonObject.getAsJsonPrimitive(str);
                            if (asJsonPrimitive2 != null) {
                                jLongValue = asJsonPrimitive2.getAsLong();
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pro.ves", "gaslon", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                        objValueOf = Long.valueOf(jLongValue);
                    }
                    map4.put(key, objValueOf);
                }
            }
            C1145460fnx c1145460fnx2 = C1145460fnx.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("KevaVEAB use keva, ve_streaming_edit_undertake: ");
            Object obj3 = map4.get("ve_streaming_edit_undertake");
            if (obj3 != null) {
                obj = obj3;
            }
            sb2.append(obj);
            C1G59.LJIILIIL(c1145460fnx2, StringBuilderCache.release(sb2));
            return map4;
        }
        C1G59.LJIILIIL(C1145460fnx.LIZIZ, "KevaVEAB no keva, use old");
        HashMap map5 = new HashMap();
        for (Map.Entry entry2 : ((HashMap) LJII()).entrySet()) {
            map5.put(entry2.getKey(), LIZ((InterfaceC1783460wOz) entry2.getValue()).getFirst());
        }
        LJIIJJI("getVESDKABKVMapFromToolAB", map5);
        C1145460fnx c1145460fnx3 = C1145460fnx.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("KevaVEAB use configs, ve_streaming_edit_undertake: ");
        Object obj4 = map5.get("ve_streaming_edit_undertake");
        if (obj4 != null) {
            obj = obj4;
        }
        sb3.append(obj);
        C1G59.LJIILIIL(c1145460fnx3, StringBuilderCache.release(sb3));
        return map5;
    }

    public VESDKABManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(context, 291));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(context, 292));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(context, 290));
        this.LIZLLL = Keva.getRepo("TOOLS_VE_AB_REPO");
        this.LJ = "VE_AB_KEY";
    }

    public final Pair<Object, Integer> LIZ(InterfaceC1783460wOz property) {
        boolean zContains;
        Intrinsics.checkNotNullParameter(property, "property");
        PropertyStore propertyStoreLJIIIIZZ = LJIIIIZZ();
        synchronized (propertyStoreLJIIIIZZ) {
            zContains = propertyStoreLJIIIIZZ.LIZ.contains(property.key());
        }
        int i = 1;
        if (zContains) {
            Object objLIZIZ = LIZIZ(LJIIIZ(), property);
            if (!LJIIIZ().LIZ(property)) {
                i = 2;
            }
            return TuplesKt.to(objLIZIZ, Integer.valueOf(i));
        }
        Object objLIZIZ2 = LIZIZ(LJIIIZ(), property);
        if (!LJIIIZ().LIZ(property)) {
            i = 2;
        }
        return TuplesKt.to(objLIZIZ2, Integer.valueOf(i));
    }

    public static String LJ(JsonObject jsonObject, String str) {
        try {
            JsonPrimitive asJsonPrimitive = jsonObject.getAsJsonPrimitive(str);
            if (asJsonPrimitive != null) {
                String asString = asJsonPrimitive.getAsString();
                Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                return asString;
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.ves", "gasstr", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public static void LJIIJ(String str, String str2) {
        int i = 0;
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, str2.length() - 1, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        if (progressionLastElement < 0) {
            return;
        }
        while (true) {
            int i2 = i + Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i2, str2.length());
            C1145460fnx c1145460fnx = C1145460fnx.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str2.substring(i, iCoerceAtMost), "substring(...)");
            C1G59.LJFF(c1145460fnx, str);
            if (i != progressionLastElement) {
                i = i2;
            } else {
                return;
            }
        }
    }

    public static void LJIIJJI(String str, Map map) {
        String string = map.toString();
        int i = 0;
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, string.length() - 1, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        if (progressionLastElement < 0) {
            return;
        }
        while (true) {
            int i2 = i + Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i2, string.length());
            C1145460fnx c1145460fnx = C1145460fnx.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(string.substring(i, iCoerceAtMost), "substring(...)");
            C1G59.LJFF(c1145460fnx, str);
            if (i != progressionLastElement) {
                i = i2;
            } else {
                return;
            }
        }
    }

    public static Object LIZIZ(PropertyStore propertyStore, InterfaceC1783460wOz interfaceC1783460wOz) {
        int i;
        boolean zBooleanValue;
        PropertyStore.PropertyType propertyTypeType = interfaceC1783460wOz.type();
        if (propertyTypeType == null) {
            i = -1;
        } else {
            i = C1764800vut.LIZIZ[propertyTypeType.ordinal()];
        }
        boolean z = true;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            return propertyStore.LJ(interfaceC1783460wOz);
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return Float.valueOf(propertyStore.LIZIZ(interfaceC1783460wOz));
                }
                return Long.valueOf(propertyStore.LIZLLL(interfaceC1783460wOz));
            }
            return Integer.valueOf(propertyStore.LIZJ(interfaceC1783460wOz));
        }
        synchronized (propertyStore) {
            if (interfaceC1783460wOz.type() != PropertyStore.PropertyType.Boolean) {
                z = false;
            }
            Preconditions.checkArgument(z);
            Boolean boolValueOf = (Boolean) propertyStore.LIZIZ.get(interfaceC1783460wOz.key());
            if (boolValueOf == null) {
                interfaceC1783460wOz.supportPersist();
                boolValueOf = Boolean.valueOf(propertyStore.LIZ.getBoolean(interfaceC1783460wOz.key(), ((Boolean) interfaceC1783460wOz.defValue()).booleanValue()));
                propertyStore.LIZIZ.put(interfaceC1783460wOz.key(), boolValueOf);
            }
            zBooleanValue = boolValueOf.booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static Object LJFF(JsonObject jsonObject, C1764810vuu c1764810vuu) {
        int i;
        PropertyStore.PropertyType propertyTypeType = c1764810vuu.type();
        if (propertyTypeType == null) {
            i = -1;
        } else {
            i = C1764800vut.LIZIZ[propertyTypeType.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            String str = c1764810vuu.LIZ;
                            Intrinsics.checkNotNullExpressionValue(str, "key(...)");
                            return LJ(jsonObject, str);
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    String str2 = c1764810vuu.LIZ;
                    Intrinsics.checkNotNullExpressionValue(str2, "key(...)");
                    Object objDefValue = c1764810vuu.defValue();
                    Intrinsics.checkNotNull(objDefValue, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue = ((Float) objDefValue).floatValue();
                    try {
                        JsonPrimitive asJsonPrimitive = jsonObject.getAsJsonPrimitive(str2);
                        if (asJsonPrimitive != null) {
                            fFloatValue = asJsonPrimitive.getAsFloat();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.ves", "gasfl", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    return Float.valueOf(fFloatValue);
                }
                String str3 = c1764810vuu.LIZ;
                Intrinsics.checkNotNullExpressionValue(str3, "key(...)");
                Object objDefValue2 = c1764810vuu.defValue();
                Intrinsics.checkNotNull(objDefValue2, "null cannot be cast to non-null type kotlin.Long");
                long jLongValue = ((Long) objDefValue2).longValue();
                try {
                    JsonPrimitive asJsonPrimitive2 = jsonObject.getAsJsonPrimitive(str3);
                    if (asJsonPrimitive2 != null) {
                        jLongValue = asJsonPrimitive2.getAsLong();
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pro.ves", "gaslon", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                return Long.valueOf(jLongValue);
            }
            String str4 = c1764810vuu.LIZ;
            Intrinsics.checkNotNullExpressionValue(str4, "key(...)");
            Object objDefValue3 = c1764810vuu.defValue();
            Intrinsics.checkNotNull(objDefValue3, "null cannot be cast to non-null type kotlin.Int");
            return Integer.valueOf(LIZLLL(jsonObject, str4, ((Integer) objDefValue3).intValue()));
        }
        String str5 = c1764810vuu.LIZ;
        Intrinsics.checkNotNullExpressionValue(str5, "key(...)");
        Object objDefValue4 = c1764810vuu.defValue();
        Intrinsics.checkNotNull(objDefValue4, "null cannot be cast to non-null type kotlin.Boolean");
        return Boolean.valueOf(LIZJ(jsonObject, str5, ((Boolean) objDefValue4).booleanValue()));
    }

    public static boolean LIZJ(JsonObject jsonObject, String str, boolean z) {
        try {
            JsonPrimitive asJsonPrimitive = jsonObject.getAsJsonPrimitive(str);
            if (asJsonPrimitive != null) {
                if (asJsonPrimitive.isNumber()) {
                    if (asJsonPrimitive.getAsNumber().intValue() == 1) {
                        return true;
                    }
                    return false;
                }
                return asJsonPrimitive.getAsBoolean();
            }
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.ves", "gasboo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return z;
        }
    }

    public static int LIZLLL(JsonObject jsonObject, String str, int i) {
        try {
            JsonPrimitive asJsonPrimitive = jsonObject.getAsJsonPrimitive(str);
            if (asJsonPrimitive != null) {
                if (asJsonPrimitive.isBoolean()) {
                    if (!asJsonPrimitive.getAsBoolean()) {
                        return 0;
                    }
                    return 1;
                }
                return asJsonPrimitive.getAsInt();
            }
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.ves", "gasint3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return i;
        }
    }
}
