package com.ss.android.ugc.aweme.lazydata;

import X.C2304121F0t;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LazyDataManager {
    public static final ConcurrentHashMap<String, Pair<Keva, Keva>> LIZ = new ConcurrentHashMap<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(356));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(358));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(357));

    public static Keva LIZIZ(String str) {
        Pair<Keva, Keva> pairPutIfAbsent;
        ConcurrentHashMap<String, Pair<Keva, Keva>> concurrentHashMap = LIZ;
        Pair<Keva, Keva> pairLIZ = concurrentHashMap.get(str);
        if (pairLIZ == null && (pairPutIfAbsent = concurrentHashMap.putIfAbsent(str, (pairLIZ = LIZ(str)))) != null) {
            pairLIZ = pairPutIfAbsent;
        }
        return pairLIZ.getSecond();
    }

    public static Keva LIZJ(String key) {
        Pair<Keva, Keva> pairPutIfAbsent;
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap<String, Pair<Keva, Keva>> concurrentHashMap = LIZ;
        Pair<Keva, Keva> pairLIZ = concurrentHashMap.get(key);
        if (pairLIZ == null && (pairPutIfAbsent = concurrentHashMap.putIfAbsent(key, (pairLIZ = LIZ(key)))) != null) {
            pairLIZ = pairPutIfAbsent;
        }
        return pairLIZ.getFirst();
    }

    public static boolean LIZLLL(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Keva kevaLIZJ = LIZJ(key);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lazy_data_update_time-");
        sb.append(key);
        if (kevaLIZJ.getLong(StringBuilderCache.release(sb), 0L) > 0) {
            return true;
        }
        return false;
    }

    public static Pair LIZ(String str) {
        Lazy lazy = LIZIZ;
        Keva keva = (Keva) lazy.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lazy_data_update_time-");
        sb.append(str);
        long j = keva.getLong(StringBuilderCache.release(sb), 0L);
        Lazy lazy2 = LIZJ;
        Keva keva2 = (Keva) lazy2.getValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("lazy_data_update_time-");
        sb2.append(str);
        if (j > keva2.getLong(StringBuilderCache.release(sb2), 0L)) {
            return new Pair(lazy.getValue(), lazy2.getValue());
        }
        return new Pair(lazy2.getValue(), lazy.getValue());
    }

    public static void LJ(LazyDataBase lazyDataBase, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (lazyDataBase instanceof LazyDataBase) {
            C2304121F0t.LIZLLL(key, key, lazyDataBase, "");
        }
    }

    public static boolean LJFF(Keva keva, Object obj, String str) {
        if (obj == null) {
            if (keva.contains(str)) {
                keva.erase(str);
                return false;
            }
            return false;
        }
        return true;
    }

    public static void LJII(Class clazz, String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (str != null) {
            try {
                Object objFromJson = new Gson().fromJson(str, clazz);
                LJI(LIZIZ(key), objFromJson.getClass(), key, objFromJson);
                Keva kevaLIZIZ = LIZIZ(key);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lazy_data_update_time-");
                sb.append(key);
                kevaLIZIZ.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lazydata.LazyDataManager", "updateLazyData", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LJI(Keva keva, Class cls, String str, Object obj) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Class cls2;
        Class<?> cls3;
        Class<?> cls4;
        Class<?> cls5;
        Class<?> cls6;
        Class<?> cls7;
        Field[] declaredFields;
        Class<?> cls8;
        Class<?> cls9;
        Class<?> cls10;
        if (cls != null) {
            cls2 = cls;
        } else if (obj != null) {
            cls2 = obj.getClass();
        } else {
            cls2 = null;
        }
        if (cls2 != null) {
            if (!Intrinsics.areEqual(cls2, Integer.class) && !Intrinsics.areEqual(cls2, Integer.TYPE)) {
                if (!Intrinsics.areEqual(cls2, Float.class) && !Intrinsics.areEqual(cls2, Float.TYPE)) {
                    if (!Intrinsics.areEqual(cls2, Boolean.class) && !Intrinsics.areEqual(cls2, Boolean.TYPE)) {
                        if (!Intrinsics.areEqual(cls2, Double.class) && !Intrinsics.areEqual(cls2, Double.TYPE)) {
                            if (!Intrinsics.areEqual(cls2, byte[].class)) {
                                if (!Intrinsics.areEqual(cls2, Long.class) && !Intrinsics.areEqual(cls2, Long.TYPE)) {
                                    if (Intrinsics.areEqual(cls2, String.class)) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(str);
                                        sb.append("-string");
                                        if (LJFF(keva, obj, StringBuilderCache.release(sb))) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("store  key:");
                                            sb2.append(str);
                                            sb2.append("-string");
                                            sb2.append("; type:");
                                            if (obj != null) {
                                                cls10 = obj.getClass();
                                            } else {
                                                cls10 = null;
                                            }
                                            sb2.append(cls10);
                                            sb2.append("; value:");
                                            sb2.append(obj);
                                            StringBuilderCache.release(sb2);
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append(str);
                                            sb3.append("-string");
                                            String strRelease = StringBuilderCache.release(sb3);
                                            if (obj != null) {
                                                keva.storeString(strRelease, (String) obj);
                                                return;
                                            }
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                        }
                                        return;
                                    }
                                    if ((cls == null || (declaredFields = cls.getDeclaredFields()) == null) && (obj == null || (declaredFields = obj.getClass().getDeclaredFields()) == null)) {
                                        return;
                                    }
                                    for (Field field : declaredFields) {
                                        if (field != null) {
                                            field.setAccessible(true);
                                            SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
                                            if (serializedName != null) {
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append(str);
                                                sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                                                sb4.append(serializedName.value());
                                                String strRelease2 = StringBuilderCache.release(sb4);
                                                if (!Intrinsics.areEqual(field.getType(), Integer.TYPE) && !Intrinsics.areEqual(field.getType(), Integer.class)) {
                                                    if (!Intrinsics.areEqual(field.getType(), Float.TYPE) && !Intrinsics.areEqual(field.getType(), Float.class)) {
                                                        if (!Intrinsics.areEqual(field.getType(), Boolean.TYPE) && !Intrinsics.areEqual(field.getType(), Boolean.class)) {
                                                            if (!Intrinsics.areEqual(field.getType(), Double.TYPE) && !Intrinsics.areEqual(field.getType(), Double.class)) {
                                                                if (Intrinsics.areEqual(field.getType(), byte[].class)) {
                                                                    continue;
                                                                } else if (!Intrinsics.areEqual(field.getType(), Long.TYPE) && !Intrinsics.areEqual(field.getType(), Long.class)) {
                                                                    if (Intrinsics.areEqual(field.getType(), String.class)) {
                                                                        StringBuilder sb5 = StringBuilderCache.get();
                                                                        sb5.append(strRelease2);
                                                                        sb5.append("-string");
                                                                        if (LJFF(keva, field.get(obj), StringBuilderCache.release(sb5))) {
                                                                            StringBuilder sb6 = StringBuilderCache.get();
                                                                            sb6.append(strRelease2);
                                                                            sb6.append("-string");
                                                                            String strRelease3 = StringBuilderCache.release(sb6);
                                                                            Object obj2 = field.get(obj);
                                                                            if (obj2 != null) {
                                                                                keva.storeString(strRelease3, (String) obj2);
                                                                            } else {
                                                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                                                            }
                                                                        } else {
                                                                            continue;
                                                                        }
                                                                    } else if (Object[].class.isAssignableFrom(field.getType())) {
                                                                        StringBuilder sb7 = StringBuilderCache.get();
                                                                        sb7.append(strRelease2);
                                                                        sb7.append("-size");
                                                                        if (LJFF(keva, field.get(obj), StringBuilderCache.release(sb7))) {
                                                                            StringBuilder sb8 = StringBuilderCache.get();
                                                                            sb8.append(strRelease2);
                                                                            sb8.append("-size");
                                                                            String strRelease4 = StringBuilderCache.release(sb8);
                                                                            Object obj3 = field.get(obj);
                                                                            if (obj3 != null) {
                                                                                keva.storeInt(strRelease4, ((Object[]) obj3).length);
                                                                                Object obj4 = field.get(obj);
                                                                                if (obj4 != null) {
                                                                                    Object[] objArr = (Object[]) obj4;
                                                                                    int length = objArr.length;
                                                                                    for (int i = 0; i < length; i++) {
                                                                                        Object obj5 = objArr[i];
                                                                                        StringBuilder sb9 = StringBuilderCache.get();
                                                                                        sb9.append(strRelease2);
                                                                                        sb9.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                                                                                        sb9.append(i);
                                                                                        String strRelease5 = StringBuilderCache.release(sb9);
                                                                                        if (obj5 != null) {
                                                                                            cls9 = obj5.getClass();
                                                                                        } else {
                                                                                            cls9 = null;
                                                                                        }
                                                                                        LJI(keva, cls9, strRelease5, obj5);
                                                                                    }
                                                                                } else {
                                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<*>");
                                                                                }
                                                                            } else {
                                                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<*>");
                                                                            }
                                                                        } else {
                                                                            continue;
                                                                        }
                                                                    } else if (Map.class.isAssignableFrom(field.getType())) {
                                                                        StringBuilder sb10 = StringBuilderCache.get();
                                                                        sb10.append(strRelease2);
                                                                        sb10.append("-size");
                                                                        if (LJFF(keva, field.get(obj), StringBuilderCache.release(sb10))) {
                                                                            String json = GsonProtectorUtils.toJson((Gson) LIZLLL.getValue(), field.get(obj));
                                                                            StringBuilder sb11 = StringBuilderCache.get();
                                                                            sb11.append(strRelease2);
                                                                            sb11.append("-string");
                                                                            keva.storeString(StringBuilderCache.release(sb11), json);
                                                                        }
                                                                    } else if (Collection.class.isAssignableFrom(field.getType())) {
                                                                        StringBuilder sb12 = StringBuilderCache.get();
                                                                        sb12.append(strRelease2);
                                                                        sb12.append("-size");
                                                                        if (LJFF(keva, field.get(obj), StringBuilderCache.release(sb12))) {
                                                                            StringBuilder sb13 = StringBuilderCache.get();
                                                                            sb13.append(strRelease2);
                                                                            sb13.append("-size");
                                                                            String strRelease6 = StringBuilderCache.release(sb13);
                                                                            Object obj6 = field.get(obj);
                                                                            if (obj6 != null) {
                                                                                keva.storeInt(strRelease6, ((Collection) obj6).size());
                                                                                Object obj7 = field.get(obj);
                                                                                if (obj7 != null) {
                                                                                    int i2 = 0;
                                                                                    for (Object obj8 : (Collection) obj7) {
                                                                                        StringBuilder sb14 = StringBuilderCache.get();
                                                                                        sb14.append(strRelease2);
                                                                                        sb14.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                                                                                        sb14.append(i2);
                                                                                        String strRelease7 = StringBuilderCache.release(sb14);
                                                                                        if (obj8 != null) {
                                                                                            cls8 = obj8.getClass();
                                                                                        } else {
                                                                                            cls8 = null;
                                                                                        }
                                                                                        LJI(keva, cls8, strRelease7, obj8);
                                                                                        i2++;
                                                                                    }
                                                                                } else {
                                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Collection<*>");
                                                                                }
                                                                            } else {
                                                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Collection<*>");
                                                                            }
                                                                        } else {
                                                                            continue;
                                                                        }
                                                                    } else {
                                                                        LJI(keva, field.getType(), strRelease2, field.get(obj));
                                                                    }
                                                                } else {
                                                                    StringBuilder sb15 = StringBuilderCache.get();
                                                                    sb15.append(strRelease2);
                                                                    sb15.append("-long");
                                                                    if (LJFF(keva, field.get(obj), StringBuilderCache.release(sb15))) {
                                                                        StringBuilder sb16 = StringBuilderCache.get();
                                                                        sb16.append(strRelease2);
                                                                        sb16.append("-long");
                                                                        String strRelease8 = StringBuilderCache.release(sb16);
                                                                        Object obj9 = field.get(obj);
                                                                        if (obj9 != null) {
                                                                            keva.storeLong(strRelease8, ((Long) obj9).longValue());
                                                                        } else {
                                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                                                                        }
                                                                    } else {
                                                                        continue;
                                                                    }
                                                                }
                                                            } else {
                                                                StringBuilder sb17 = StringBuilderCache.get();
                                                                sb17.append(strRelease2);
                                                                sb17.append("-double");
                                                                if (LJFF(keva, field.get(obj), StringBuilderCache.release(sb17))) {
                                                                    StringBuilder sb18 = StringBuilderCache.get();
                                                                    sb18.append(strRelease2);
                                                                    sb18.append("-double");
                                                                    String strRelease9 = StringBuilderCache.release(sb18);
                                                                    Object obj10 = field.get(obj);
                                                                    if (obj10 != null) {
                                                                        keva.storeDouble(strRelease9, ((Double) obj10).doubleValue());
                                                                    } else {
                                                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Double");
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                            }
                                                        } else {
                                                            StringBuilder sb19 = StringBuilderCache.get();
                                                            sb19.append(strRelease2);
                                                            sb19.append("-boolean");
                                                            if (LJFF(keva, field.get(obj), StringBuilderCache.release(sb19))) {
                                                                StringBuilder sb20 = StringBuilderCache.get();
                                                                sb20.append(strRelease2);
                                                                sb20.append("-boolean");
                                                                String strRelease10 = StringBuilderCache.release(sb20);
                                                                Object obj11 = field.get(obj);
                                                                if (obj11 != null) {
                                                                    keva.storeBoolean(strRelease10, ((Boolean) obj11).booleanValue());
                                                                } else {
                                                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                                                }
                                                            } else {
                                                                continue;
                                                            }
                                                        }
                                                    } else {
                                                        StringBuilder sb21 = StringBuilderCache.get();
                                                        sb21.append(strRelease2);
                                                        sb21.append("-float");
                                                        if (LJFF(keva, field.get(obj), StringBuilderCache.release(sb21))) {
                                                            StringBuilder sb22 = StringBuilderCache.get();
                                                            sb22.append(strRelease2);
                                                            sb22.append("-float");
                                                            String strRelease11 = StringBuilderCache.release(sb22);
                                                            Object obj12 = field.get(obj);
                                                            if (obj12 != null) {
                                                                keva.storeFloat(strRelease11, ((Float) obj12).floatValue());
                                                            } else {
                                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                    }
                                                } else {
                                                    StringBuilder sb23 = StringBuilderCache.get();
                                                    sb23.append(strRelease2);
                                                    sb23.append("-int");
                                                    if (LJFF(keva, field.get(obj), StringBuilderCache.release(sb23))) {
                                                        StringBuilder sb24 = StringBuilderCache.get();
                                                        sb24.append(strRelease2);
                                                        sb24.append("-int");
                                                        String strRelease12 = StringBuilderCache.release(sb24);
                                                        Object obj13 = field.get(obj);
                                                        if (obj13 != null) {
                                                            keva.storeInt(strRelease12, ((Integer) obj13).intValue());
                                                        } else {
                                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                            } else {
                                                continue;
                                            }
                                        }
                                    }
                                    return;
                                }
                                StringBuilder sb25 = StringBuilderCache.get();
                                sb25.append(str);
                                sb25.append("-long");
                                if (!LJFF(keva, obj, StringBuilderCache.release(sb25))) {
                                    return;
                                }
                                StringBuilder sb26 = StringBuilderCache.get();
                                sb26.append("store  key:");
                                sb26.append(str);
                                sb26.append("-long");
                                sb26.append("; type:");
                                if (obj != null) {
                                    cls7 = obj.getClass();
                                } else {
                                    cls7 = null;
                                }
                                sb26.append(cls7);
                                sb26.append("; value:");
                                sb26.append(obj);
                                StringBuilderCache.release(sb26);
                                StringBuilder sb27 = StringBuilderCache.get();
                                sb27.append(str);
                                sb27.append("-long");
                                String strRelease13 = StringBuilderCache.release(sb27);
                                if (obj != null) {
                                    keva.storeLong(strRelease13, ((Long) obj).longValue());
                                    return;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                            }
                            return;
                        }
                        StringBuilder sb28 = StringBuilderCache.get();
                        sb28.append(str);
                        sb28.append("-double");
                        if (!LJFF(keva, obj, StringBuilderCache.release(sb28))) {
                            return;
                        }
                        StringBuilder sb29 = StringBuilderCache.get();
                        sb29.append("store  key:");
                        sb29.append(str);
                        sb29.append("-double");
                        sb29.append("; type:");
                        if (obj != null) {
                            cls6 = obj.getClass();
                        } else {
                            cls6 = null;
                        }
                        sb29.append(cls6);
                        sb29.append("; value:");
                        sb29.append(obj);
                        StringBuilderCache.release(sb29);
                        StringBuilder sb30 = StringBuilderCache.get();
                        sb30.append(str);
                        sb30.append("-double");
                        String strRelease14 = StringBuilderCache.release(sb30);
                        if (obj != null) {
                            keva.storeDouble(strRelease14, ((Double) obj).doubleValue());
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Double");
                    }
                    StringBuilder sb31 = StringBuilderCache.get();
                    sb31.append(str);
                    sb31.append("-boolean");
                    if (!LJFF(keva, obj, StringBuilderCache.release(sb31))) {
                        return;
                    }
                    StringBuilder sb32 = StringBuilderCache.get();
                    sb32.append("store  key:");
                    sb32.append(str);
                    sb32.append("-boolean");
                    sb32.append("; type:");
                    if (obj != null) {
                        cls5 = obj.getClass();
                    } else {
                        cls5 = null;
                    }
                    sb32.append(cls5);
                    sb32.append("; value:");
                    sb32.append(obj);
                    StringBuilderCache.release(sb32);
                    StringBuilder sb33 = StringBuilderCache.get();
                    sb33.append(str);
                    sb33.append("-boolean");
                    String strRelease15 = StringBuilderCache.release(sb33);
                    if (obj != null) {
                        keva.storeBoolean(strRelease15, ((Boolean) obj).booleanValue());
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
                StringBuilder sb34 = StringBuilderCache.get();
                sb34.append(str);
                sb34.append("-float");
                if (!LJFF(keva, obj, StringBuilderCache.release(sb34))) {
                    return;
                }
                StringBuilder sb35 = StringBuilderCache.get();
                sb35.append("store  key:");
                sb35.append(str);
                sb35.append("-float");
                sb35.append("; type:");
                if (obj != null) {
                    cls4 = obj.getClass();
                } else {
                    cls4 = null;
                }
                sb35.append(cls4);
                sb35.append("; value:");
                sb35.append(obj);
                StringBuilderCache.release(sb35);
                StringBuilder sb36 = StringBuilderCache.get();
                sb36.append(str);
                sb36.append("-float");
                String strRelease16 = StringBuilderCache.release(sb36);
                if (obj != null) {
                    keva.storeFloat(strRelease16, ((Float) obj).floatValue());
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
            }
            StringBuilder sb37 = StringBuilderCache.get();
            sb37.append(str);
            sb37.append("-int");
            if (!LJFF(keva, obj, StringBuilderCache.release(sb37))) {
                return;
            }
            StringBuilder sb38 = StringBuilderCache.get();
            sb38.append("store  key:");
            sb38.append(str);
            sb38.append("-int");
            sb38.append("; type:");
            if (obj != null) {
                cls3 = obj.getClass();
            } else {
                cls3 = null;
            }
            sb38.append(cls3);
            sb38.append("; value:");
            sb38.append(obj);
            StringBuilderCache.release(sb38);
            StringBuilder sb39 = StringBuilderCache.get();
            sb39.append(str);
            sb39.append("-int");
            String strRelease17 = StringBuilderCache.release(sb39);
            if (obj != null) {
                keva.storeInt(strRelease17, ((Integer) obj).intValue());
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
    }
}
