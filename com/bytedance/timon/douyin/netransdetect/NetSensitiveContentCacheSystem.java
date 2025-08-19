package com.bytedance.timon.douyin.netransdetect;

import X.C0ITF;
import X.C0WGJ;
import X.C1242840iL1;
import X.C1245210iOq;
import X.C1246130iQK;
import X.C959170axU;
import android.app.Application;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.location.Location;
import android.location.LocationManager;
import android.net.DhcpInfo;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.RemoteException;
import android.telephony.emergency.EmergencyNumber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.network.trans.detect.v2.cache.DetectDataCacheProcessor;
import com.bytedance.timon.network.trans.detect.v2.config.TransDetectConfigManagerV2;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.sensitive.detect.cacher.ISensitiveContentCache;
import com.bytedance.timonbase.sensitive.detect.cacher.TMSensitiveContentCacheManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS500S0200000_27;
import kotlin.jvm.internal.ALambdaS52S1000000_1;
import kotlin.jvm.internal.ALambdaS603S0200000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class NetSensitiveContentCacheSystem implements TimonSystem {
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"pm list package", "pm list packages"});
    public final String LIZ;

    public NetSensitiveContentCacheSystem() {
        this(0);
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return this.LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x024d A[PHI: r1 r14
      0x024d: PHI (r1v162 java.lang.Double) = (r1v157 java.lang.Double), (r1v156 java.lang.Double) binds: [B:121:0x024b, B:85:0x01cb] A[DONT_GENERATE, DONT_INLINE]
      0x024d: PHI (r14v10 java.lang.Double) = (r14v5 java.lang.Double), (r14v4 java.lang.Double) binds: [B:121:0x024b, B:85:0x01cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0885  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x088f  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0894  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x08bc  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x090c  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x0916  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x091b  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x095c  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0966  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x096b  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0997  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x09fb  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x0a05  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0a0a  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0a6d  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0a77  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x0a83  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x018a  */
    @Override // com.bytedance.timon.pipeline.TimonSystem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean postInvoke(com.bytedance.timon.pipeline.TimonEntity r24) {
        /*
            Method dump skipped, instructions count: 2873
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.douyin.netransdetect.NetSensitiveContentCacheSystem.postInvoke(com.bytedance.timon.pipeline.TimonEntity):boolean");
    }

    public /* synthetic */ NetSensitiveContentCacheSystem(int i) {
        this("NetSensitiveContentCacheSystem");
    }

    public NetSensitiveContentCacheSystem(String str) {
        this.LIZ = str;
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) {
        Object[] objArr;
        C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1246130iQK.class);
        if (!(c0itfLIZIZ instanceof C1246130iQK)) {
            c0itfLIZIZ = null;
        }
        final C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZIZ;
        if (c1246130iQK != null && c1246130iQK.LIZ() == 100004 && (objArr = c1246130iQK.f) != null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    final Object obj = objArr[i];
                    if (obj instanceof Consumer) {
                        objArr[i] = new Consumer<Location>() { // from class: X.0iOp
                            @Override // java.util.function.Consumer
                            public final void accept(Location location) {
                                Location location2 = location;
                                Object obj2 = obj;
                                if (obj2 != null) {
                                    ((Consumer) obj2).accept(location2);
                                    if (location2 != null) {
                                        this.LIZJ(location2.getLatitude(), location2.getLongitude(), c1246130iQK.LIZ());
                                        return;
                                    }
                                    return;
                                }
                                throw new TypeCastException("null cannot be cast to non-null type java.util.function.Consumer<android.location.Location?>");
                            }
                        };
                    }
                    if (i == length) {
                        break;
                    }
                    i++;
                }
            }
            Application application = TMEnv.LJ;
            if (application == null) {
                return false;
            }
            Object systemService = application.getApplicationContext().getSystemService("location");
            if (systemService != null) {
                LocationManager locationManager = (LocationManager) systemService;
                String str = null;
                Executor executor = null;
                Consumer<Location> consumer = null;
                CancellationSignal cancellationSignal = null;
                for (Object obj2 : objArr) {
                    if (obj2 instanceof String) {
                        str = (String) obj2;
                    } else if (obj2 instanceof Executor) {
                        executor = (Executor) obj2;
                    } else if (obj2 instanceof Consumer) {
                        if (obj2 != null) {
                            consumer = (Consumer) obj2;
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type java.util.function.Consumer<android.location.Location>");
                        }
                    } else if (obj2 == null || (obj2 instanceof CancellationSignal)) {
                        cancellationSignal = (CancellationSignal) obj2;
                    }
                }
                if (str != null && executor != null && consumer != null) {
                    String str2 = C0WGJ.LIZ;
                    Context baseContext = application.getBaseContext();
                    Intrinsics.checkExpressionValueIsNotNull(baseContext, "application.baseContext");
                    if (baseContext.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        locationManager.getCurrentLocation(str, cancellationSignal, executor, consumer);
                    }
                }
                timonEntity.LIZ(C1245210iOq.class, new C1245210iOq(null, true, false));
            } else {
                throw new TypeCastException("null cannot be cast to non-null type android.location.LocationManager");
            }
        }
        return true;
    }

    public static void LJI(C1246130iQK c1246130iQK, TimonEntity timonEntity) {
        boolean z;
        if (c1246130iQK != null && c1246130iQK.LIZ() == 101500) {
            C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1245210iOq.class);
            if (!(c0itfLIZIZ instanceof C1245210iOq)) {
                c0itfLIZIZ = null;
            }
            C1245210iOq c1245210iOq = (C1245210iOq) c0itfLIZIZ;
            if (c1245210iOq != null) {
                Object obj = c1245210iOq.b;
                if (obj instanceof String) {
                    if (((CharSequence) obj).length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z && !(!Intrinsics.areEqual(StringsKt__StringsKt.trim((CharSequence) obj).toString(), ""))) {
                        LIZIZ("iccid", "empty", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("apiId", String.valueOf(c1246130iQK.LIZ()))));
                    } else {
                        LIZIZ("iccid", (String) obj, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("apiId", String.valueOf(c1246130iQK.LIZ()))));
                    }
                }
            }
        }
    }

    public static void LJII(C1246130iQK c1246130iQK, TimonEntity timonEntity) {
        if (c1246130iQK != null && c1246130iQK.LIZ() == 101601) {
            C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1245210iOq.class);
            if (!(c0itfLIZIZ instanceof C1245210iOq)) {
                c0itfLIZIZ = null;
            }
            C1245210iOq c1245210iOq = (C1245210iOq) c0itfLIZIZ;
            if (c1245210iOq != null) {
                Object obj = c1245210iOq.b;
                if (obj instanceof String) {
                    LIZIZ("imei", (String) obj, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("apiId", String.valueOf(c1246130iQK.LIZ()))));
                } else {
                    if (obj != null) {
                        return;
                    }
                    LIZIZ("imei", "null", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("apiId", String.valueOf(c1246130iQK.LIZ()))));
                }
            }
        }
    }

    public static void LJIIIZ(C1246130iQK c1246130iQK, TimonEntity timonEntity) {
        if (c1246130iQK != null && c1246130iQK.LIZ() == 101602) {
            C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1245210iOq.class);
            if (!(c0itfLIZIZ instanceof C1245210iOq)) {
                c0itfLIZIZ = null;
            }
            C1245210iOq c1245210iOq = (C1245210iOq) c0itfLIZIZ;
            if (c1245210iOq != null) {
                Object obj = c1245210iOq.b;
                if (obj instanceof String) {
                    LIZIZ("meid", (String) obj, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("apiId", String.valueOf(c1246130iQK.LIZ()))));
                } else {
                    if (obj != null) {
                        return;
                    }
                    LIZIZ("meid", "null", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("apiId", String.valueOf(c1246130iQK.LIZ()))));
                }
            }
        }
    }

    public static void LJIILJJIL(C1246130iQK c1246130iQK, TimonEntity timonEntity) {
        if (c1246130iQK != null) {
            if (c1246130iQK.LIZ() == 101200 || c1246130iQK.LIZ() == 102002) {
                C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1245210iOq.class);
                if (!(c0itfLIZIZ instanceof C1245210iOq)) {
                    c0itfLIZIZ = null;
                }
                C1245210iOq c1245210iOq = (C1245210iOq) c0itfLIZIZ;
                if (c1245210iOq != null) {
                    Object obj = c1245210iOq.b;
                    if (obj instanceof String) {
                        LIZIZ("serial", (String) obj, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("apiId", String.valueOf(c1246130iQK.LIZ()))));
                    }
                }
            }
        }
    }

    public static void LJIILL(C1246130iQK c1246130iQK, TimonEntity timonEntity) {
        if (c1246130iQK != null && c1246130iQK.LIZ() == 101400) {
            C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1245210iOq.class);
            if (!(c0itfLIZIZ instanceof C1245210iOq)) {
                c0itfLIZIZ = null;
            }
            C1245210iOq c1245210iOq = (C1245210iOq) c0itfLIZIZ;
            if (c1245210iOq != null) {
                Object obj = c1245210iOq.b;
                if (obj instanceof String) {
                    LIZIZ("sim", (String) obj, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("apiId", String.valueOf(c1246130iQK.LIZ()))));
                } else {
                    if (obj != null) {
                        return;
                    }
                    LIZIZ("sim", "null", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("apiId", String.valueOf(c1246130iQK.LIZ()))));
                }
            }
        }
    }

    public static void LJIIIIZZ(C1246130iQK c1246130iQK, TimonEntity timonEntity) {
        Integer numValueOf;
        String strValueOf;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102304, 102400, 100029, 100028, 100050, 102312});
        Integer numValueOf2 = null;
        if (c1246130iQK != null) {
            numValueOf = Integer.valueOf(c1246130iQK.LIZ());
        } else {
            numValueOf = null;
        }
        if (CollectionsKt___CollectionsKt.contains(listListOf, numValueOf)) {
            C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1245210iOq.class);
            if (!(c0itfLIZIZ instanceof C1245210iOq)) {
                c0itfLIZIZ = null;
            }
            C1245210iOq c1245210iOq = (C1245210iOq) c0itfLIZIZ;
            if (c1245210iOq != null) {
                Object obj = c1245210iOq.b;
                if (obj instanceof Integer) {
                    strValueOf = obj.toString();
                } else if (obj instanceof String) {
                    strValueOf = (String) obj;
                } else if (obj instanceof byte[]) {
                    strValueOf = obj.toString();
                } else if (obj instanceof DhcpInfo) {
                    if (obj != null) {
                        strValueOf = String.valueOf(((DhcpInfo) obj).ipAddress);
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type android.net.DhcpInfo");
                    }
                } else {
                    strValueOf = "";
                }
                if (c1246130iQK != null) {
                    numValueOf2 = Integer.valueOf(c1246130iQK.LIZ());
                }
                LIZIZ("ip", strValueOf, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("apiId", String.valueOf(numValueOf2))));
            }
        }
    }

    public static void LJIIJJI(C1246130iQK c1246130iQK, TimonEntity timonEntity) {
        Object[] objArr;
        C0ITF c0itf = null;
        if (c1246130iQK != null) {
            if (c1246130iQK.LIZ() == 102027) {
                C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1245210iOq.class);
                if (c0itfLIZIZ instanceof C1245210iOq) {
                    c0itf = c0itfLIZIZ;
                }
                C1245210iOq c1245210iOq = (C1245210iOq) c0itf;
                if (c1245210iOq != null && (objArr = c1246130iQK.f) != null) {
                    for (Object obj : objArr) {
                        if ((obj instanceof String) && Intrinsics.areEqual(obj, "pps_oaid")) {
                            Object obj2 = c1245210iOq.b;
                            if (obj2 instanceof String) {
                                LIZIZ("oaid", (String) obj2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("apiId", String.valueOf(Integer.valueOf(c1246130iQK.LIZ()).intValue()))));
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (c1246130iQK.LIZ() == 101603 || (c1246130iQK.LIZ() == 110000 && Intrinsics.areEqual(String.valueOf(c1246130iQK.e), "public java.lang.String com.android.id.impl.IdProviderImpl.getOAID(android.content.Context)"))) {
                C0ITF c0itfLIZIZ2 = timonEntity.LIZIZ(C1245210iOq.class);
                if (c0itfLIZIZ2 instanceof C1245210iOq) {
                    c0itf = c0itfLIZIZ2;
                }
                C1245210iOq c1245210iOq2 = (C1245210iOq) c0itf;
                if (c1245210iOq2 != null) {
                    Object obj3 = c1245210iOq2.b;
                    if (obj3 instanceof String) {
                        LIZIZ("oaid", (String) obj3, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("apiId", "101603")));
                        return;
                    }
                    return;
                }
                return;
            }
            if (c1246130iQK.LIZ() != 9000001 && c1246130iQK.LIZ() != 9000002) {
                return;
            }
            C0ITF c0itfLIZIZ3 = timonEntity.LIZIZ(C1245210iOq.class);
            if (c0itfLIZIZ3 instanceof C1245210iOq) {
                c0itf = c0itfLIZIZ3;
            }
            C1245210iOq c1245210iOq3 = (C1245210iOq) c0itf;
            if (c1245210iOq3 == null) {
                return;
            }
            Object obj4 = c1245210iOq3.b;
            if (!(obj4 instanceof String)) {
                return;
            }
            LIZIZ("oaid", (String) obj4, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("apiId", String.valueOf(c1246130iQK.LIZ()))));
        }
    }

    public static void LJIILIIL(C1246130iQK c1246130iQK, TimonEntity timonEntity) {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 4, 20});
        if (c1246130iQK != null && c1246130iQK.LIZ() == 100716) {
            C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1245210iOq.class);
            if (!(c0itfLIZIZ instanceof C1245210iOq)) {
                c0itfLIZIZ = null;
            }
            C1245210iOq c1245210iOq = (C1245210iOq) c0itfLIZIZ;
            if (c1245210iOq != null) {
                Object obj = c1245210iOq.b;
                if (obj instanceof float[]) {
                    Object obj2 = c1246130iQK.e;
                    if (obj2 instanceof SensorEvent) {
                        if (obj2 != null) {
                            Sensor sensor = ((SensorEvent) obj2).sensor;
                            Intrinsics.checkExpressionValueIsNotNull(sensor, "(apiInfo.thisOrClass as SensorEvent).sensor");
                            if (listListOf.contains(Integer.valueOf(sensor.getType()))) {
                                LIZIZ("sensor", ArraysKt___ArraysKt.joinToString$default((float[]) obj, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) new ALambdaS52S1000000_1(".*", 3), 31, (Object) null), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("apiId", String.valueOf(c1246130iQK.LIZ()))));
                                return;
                            }
                            return;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type android.hardware.SensorEvent");
                    }
                }
            }
        }
    }

    public final void LIZLLL(C1246130iQK c1246130iQK, TimonEntity timonEntity) throws RemoteException {
        Object[] objArr;
        Object obj;
        String string;
        String string2;
        Object[] objArr2;
        Object obj2;
        String string3;
        String string4;
        ALambdaS603S0200000_27 aLambdaS603S0200000_27 = new ALambdaS603S0200000_27(this, c1246130iQK, 0);
        if (c1246130iQK != null) {
            if (c1246130iQK.LIZ() == 240004) {
                C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1245210iOq.class);
                if (!(c0itfLIZIZ instanceof C1245210iOq)) {
                    c0itfLIZIZ = null;
                }
                C1245210iOq c1245210iOq = (C1245210iOq) c0itfLIZIZ;
                if (c1245210iOq != null && (objArr2 = c1246130iQK.f) != null) {
                    for (Object obj3 : objArr2) {
                        String strValueOf = String.valueOf(obj3);
                        if (StringsKt__StringsJVMKt.startsWith(strValueOf, "content://com.android.calendar/events", false) && (obj2 = c1245210iOq.b) != null && (obj2 instanceof Cursor)) {
                            Cursor cursor = (Cursor) obj2;
                            if (cursor.getCount() > 0) {
                                while (cursor.moveToNext()) {
                                    Integer numValueOf = Integer.valueOf(cursor.getColumnIndex(MiPushMessage.KEY_TITLE));
                                    if (numValueOf.intValue() >= 0 && (string4 = cursor.getString(numValueOf.intValue())) != null) {
                                        aLambdaS603S0200000_27.invoke(string4, strValueOf);
                                    }
                                    Integer numValueOf2 = Integer.valueOf(cursor.getColumnIndex(MiPushMessage.KEY_DESC));
                                    if (numValueOf2.intValue() >= 0 && (string3 = cursor.getString(numValueOf2.intValue())) != null) {
                                        aLambdaS603S0200000_27.invoke(string3, strValueOf);
                                    }
                                }
                                cursor.moveToFirst();
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (c1246130iQK.LIZ() == 240016 && (objArr = c1246130iQK.f) != null) {
                for (Object obj4 : objArr) {
                    String strValueOf2 = String.valueOf(obj4);
                    if (StringsKt__StringsJVMKt.startsWith(strValueOf2, "content://com.android.calendar/events", false)) {
                        C0ITF c0itfLIZIZ2 = timonEntity.LIZIZ(C1245210iOq.class);
                        if (!(c0itfLIZIZ2 instanceof C1245210iOq)) {
                            c0itfLIZIZ2 = null;
                        }
                        C1245210iOq c1245210iOq2 = (C1245210iOq) c0itfLIZIZ2;
                        if (c1245210iOq2 != null && (obj = c1245210iOq2.b) != null) {
                            if (obj instanceof ContentProviderClient) {
                                ContentProviderClient contentProviderClient = (ContentProviderClient) obj;
                                if (obj4 != null) {
                                    Cursor cursorQuery = contentProviderClient.query((Uri) obj4, null, null, null);
                                    if (cursorQuery != null) {
                                        while (cursorQuery.moveToNext()) {
                                            Integer numValueOf3 = Integer.valueOf(cursorQuery.getColumnIndex(MiPushMessage.KEY_TITLE));
                                            if (numValueOf3.intValue() >= 0 && (string2 = cursorQuery.getString(numValueOf3.intValue())) != null) {
                                                aLambdaS603S0200000_27.invoke(string2, strValueOf2);
                                            }
                                            Integer numValueOf4 = Integer.valueOf(cursorQuery.getColumnIndex(MiPushMessage.KEY_DESC));
                                            if (numValueOf4.intValue() >= 0 && (string = cursorQuery.getString(numValueOf4.intValue())) != null) {
                                                aLambdaS603S0200000_27.invoke(string, strValueOf2);
                                            }
                                        }
                                    }
                                } else {
                                    throw new TypeCastException("null cannot be cast to non-null type android.net.Uri");
                                }
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type android.content.ContentProviderClient");
                            }
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void LJ(C1246130iQK c1246130iQK, TimonEntity timonEntity) throws RemoteException {
        Object[] objArr;
        Object obj;
        String string;
        String string2;
        String string3;
        Object[] objArr2;
        Object obj2;
        String string4;
        String string5;
        String string6;
        ALambdaS603S0200000_27 aLambdaS603S0200000_27 = new ALambdaS603S0200000_27(this, c1246130iQK, 1);
        C0ITF c0itf = null;
        if (c1246130iQK != null) {
            if (c1246130iQK.LIZ() == 240004) {
                C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1245210iOq.class);
                if (c0itfLIZIZ instanceof C1245210iOq) {
                    c0itf = c0itfLIZIZ;
                }
                C1245210iOq c1245210iOq = (C1245210iOq) c0itf;
                if (c1245210iOq != null && (objArr2 = c1246130iQK.f) != null) {
                    for (Object obj3 : objArr2) {
                        String strValueOf = String.valueOf(obj3);
                        if (StringsKt__StringsJVMKt.startsWith(strValueOf, "content://call_log/calls", false) && (obj2 = c1245210iOq.b) != null && (obj2 instanceof Cursor)) {
                            Cursor cursor = (Cursor) obj2;
                            if (cursor.getCount() > 0) {
                                while (cursor.moveToNext()) {
                                    int columnIndex = cursor.getColumnIndex("name");
                                    if (columnIndex >= 0 && (string6 = cursor.getString(columnIndex)) != null) {
                                        aLambdaS603S0200000_27.invoke(string6, strValueOf);
                                    }
                                    int columnIndex2 = cursor.getColumnIndex("number");
                                    if (columnIndex2 >= 0 && (string5 = cursor.getString(columnIndex2)) != null) {
                                        aLambdaS603S0200000_27.invoke(string5, strValueOf);
                                    }
                                    int columnIndex3 = cursor.getColumnIndex("via_number");
                                    if (columnIndex3 >= 0 && (string4 = cursor.getString(columnIndex3)) != null) {
                                        aLambdaS603S0200000_27.invoke(string4, strValueOf);
                                    }
                                }
                                cursor.moveToFirst();
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (c1246130iQK.LIZ() == 240016 && (objArr = c1246130iQK.f) != null) {
                for (Object obj4 : objArr) {
                    String strValueOf2 = String.valueOf(obj4);
                    if (StringsKt__StringsJVMKt.startsWith(strValueOf2, "content://call_log/calls", false)) {
                        C0ITF c0itfLIZIZ2 = timonEntity.LIZIZ(C1245210iOq.class);
                        if (!(c0itfLIZIZ2 instanceof C1245210iOq)) {
                            c0itfLIZIZ2 = null;
                        }
                        C1245210iOq c1245210iOq2 = (C1245210iOq) c0itfLIZIZ2;
                        if (c1245210iOq2 != null && (obj = c1245210iOq2.b) != null) {
                            if (obj instanceof ContentProviderClient) {
                                ContentProviderClient contentProviderClient = (ContentProviderClient) obj;
                                if (obj4 != null) {
                                    Cursor cursorQuery = contentProviderClient.query((Uri) obj4, null, null, null);
                                    if (cursorQuery != null) {
                                        while (cursorQuery.moveToNext()) {
                                            Integer numValueOf = Integer.valueOf(cursorQuery.getColumnIndex("name"));
                                            if (numValueOf.intValue() >= 0 && (string3 = cursorQuery.getString(numValueOf.intValue())) != null) {
                                                aLambdaS603S0200000_27.invoke(string3, strValueOf2);
                                            }
                                            Integer numValueOf2 = Integer.valueOf(cursorQuery.getColumnIndex("number"));
                                            if (numValueOf2.intValue() >= 0 && (string2 = cursorQuery.getString(numValueOf2.intValue())) != null) {
                                                aLambdaS603S0200000_27.invoke(string2, strValueOf2);
                                            }
                                            Integer numValueOf3 = Integer.valueOf(cursorQuery.getColumnIndex("via_number"));
                                            if (numValueOf3.intValue() >= 0 && (string = cursorQuery.getString(numValueOf3.intValue())) != null) {
                                                aLambdaS603S0200000_27.invoke(string, strValueOf2);
                                            }
                                        }
                                    }
                                } else {
                                    throw new TypeCastException("null cannot be cast to non-null type android.net.Uri");
                                }
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type android.content.ContentProviderClient");
                            }
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void LJFF(C1246130iQK c1246130iQK, TimonEntity timonEntity) throws RemoteException {
        Object[] objArr;
        Object obj;
        String string;
        String string2;
        Object obj2;
        String string3;
        String string4;
        Object[] objArr2;
        Object obj3;
        String string5;
        String string6;
        String string7;
        String string8;
        ALambdaS603S0200000_27 aLambdaS603S0200000_27 = new ALambdaS603S0200000_27(this, c1246130iQK, 2);
        int i = 2;
        boolean z = false;
        Object obj4 = null;
        if (c1246130iQK != null) {
            if (c1246130iQK.LIZ() == 240004) {
                C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1245210iOq.class);
                if (!(c0itfLIZIZ instanceof C1245210iOq)) {
                    c0itfLIZIZ = null;
                }
                C1245210iOq c1245210iOq = (C1245210iOq) c0itfLIZIZ;
                if (c1245210iOq != null && (objArr2 = c1246130iQK.f) != null) {
                    for (Object obj5 : objArr2) {
                        String strValueOf = String.valueOf(obj5);
                        if (StringsKt__StringsJVMKt.startsWith(strValueOf, "content://com.android.contacts/contacts", false)) {
                            Object obj6 = c1245210iOq.b;
                            if (obj6 != null && (obj6 instanceof Cursor)) {
                                Cursor cursor = (Cursor) obj6;
                                if (cursor.getCount() > 0) {
                                    while (cursor.moveToNext()) {
                                        int columnIndex = cursor.getColumnIndex("display_name");
                                        if (columnIndex >= 0 && (string8 = cursor.getString(columnIndex)) != null) {
                                            aLambdaS603S0200000_27.invoke(string8, strValueOf);
                                        }
                                        int columnIndex2 = cursor.getColumnIndex("display_name_alt");
                                        if (columnIndex2 >= 0 && (string7 = cursor.getString(columnIndex2)) != null) {
                                            aLambdaS603S0200000_27.invoke(string7, strValueOf);
                                        }
                                    }
                                    cursor.moveToFirst();
                                }
                            }
                        } else if (StringsKt__StringsJVMKt.startsWith$default(strValueOf, "content://com.android.contacts/raw_contacts", false, 2, null) && (obj3 = c1245210iOq.b) != null && (obj3 instanceof Cursor)) {
                            Cursor cursor2 = (Cursor) obj3;
                            if (cursor2.getCount() > 0) {
                                while (cursor2.moveToNext()) {
                                    int columnIndex3 = cursor2.getColumnIndex("display_name");
                                    if (columnIndex3 >= 0 && (string6 = cursor2.getString(columnIndex3)) != null) {
                                        aLambdaS603S0200000_27.invoke(string6, strValueOf);
                                    }
                                    int columnIndex4 = cursor2.getColumnIndex("display_name_alt");
                                    if (columnIndex4 >= 0 && (string5 = cursor2.getString(columnIndex4)) != null) {
                                        aLambdaS603S0200000_27.invoke(string5, strValueOf);
                                    }
                                }
                                cursor2.moveToFirst();
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (c1246130iQK.LIZ() == 240016 && (objArr = c1246130iQK.f) != null) {
                int length = objArr.length;
                int i2 = 0;
                while (i2 < length) {
                    Object obj7 = objArr[i2];
                    String strValueOf2 = String.valueOf(obj7);
                    if (StringsKt__StringsJVMKt.startsWith$default(strValueOf2, "content://com.android.contacts/contacts", z, i, obj4)) {
                        C0ITF c0itfLIZIZ2 = timonEntity.LIZIZ(C1245210iOq.class);
                        if (!(c0itfLIZIZ2 instanceof C1245210iOq)) {
                            c0itfLIZIZ2 = null;
                        }
                        C1245210iOq c1245210iOq2 = (C1245210iOq) c0itfLIZIZ2;
                        if (c1245210iOq2 != null && (obj2 = c1245210iOq2.b) != null) {
                            if (obj2 instanceof ContentProviderClient) {
                                ContentProviderClient contentProviderClient = (ContentProviderClient) obj2;
                                if (obj7 != null) {
                                    Cursor cursorQuery = contentProviderClient.query((Uri) obj7, null, null, null);
                                    if (cursorQuery != null) {
                                        while (cursorQuery.moveToNext()) {
                                            Integer numValueOf = Integer.valueOf(cursorQuery.getColumnIndex("display_name"));
                                            if (numValueOf.intValue() >= 0 && (string4 = cursorQuery.getString(numValueOf.intValue())) != null) {
                                                aLambdaS603S0200000_27.invoke(string4, strValueOf2);
                                            }
                                            Integer numValueOf2 = Integer.valueOf(cursorQuery.getColumnIndex("display_name_alt"));
                                            if (numValueOf2.intValue() >= 0 && (string3 = cursorQuery.getString(numValueOf2.intValue())) != null) {
                                                aLambdaS603S0200000_27.invoke(string3, strValueOf2);
                                            }
                                        }
                                    }
                                    obj4 = null;
                                } else {
                                    throw new TypeCastException("null cannot be cast to non-null type android.net.Uri");
                                }
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type android.content.ContentProviderClient");
                            }
                        } else {
                            return;
                        }
                    } else if (StringsKt__StringsJVMKt.startsWith$default(strValueOf2, "content://com.android.contacts/raw_contacts", false, 2, obj4)) {
                        C0ITF c0itfLIZIZ3 = timonEntity.LIZIZ(C1245210iOq.class);
                        if (!(c0itfLIZIZ3 instanceof C1245210iOq)) {
                            c0itfLIZIZ3 = null;
                        }
                        C1245210iOq c1245210iOq3 = (C1245210iOq) c0itfLIZIZ3;
                        if (c1245210iOq3 != null && (obj = c1245210iOq3.b) != null) {
                            if (obj instanceof ContentProviderClient) {
                                ContentProviderClient contentProviderClient2 = (ContentProviderClient) obj;
                                if (obj7 != null) {
                                    obj4 = null;
                                    Cursor cursorQuery2 = contentProviderClient2.query((Uri) obj7, null, null, null);
                                    if (cursorQuery2 != null) {
                                        while (cursorQuery2.moveToNext()) {
                                            Integer numValueOf3 = Integer.valueOf(cursorQuery2.getColumnIndex("display_name"));
                                            if (numValueOf3.intValue() >= 0 && (string2 = cursorQuery2.getString(numValueOf3.intValue())) != null) {
                                                aLambdaS603S0200000_27.invoke(string2, strValueOf2);
                                            }
                                            Integer numValueOf4 = Integer.valueOf(cursorQuery2.getColumnIndex("display_name_alt"));
                                            if (numValueOf4.intValue() >= 0 && (string = cursorQuery2.getString(numValueOf4.intValue())) != null) {
                                                aLambdaS603S0200000_27.invoke(string, strValueOf2);
                                            }
                                        }
                                    }
                                } else {
                                    throw new TypeCastException("null cannot be cast to non-null type android.net.Uri");
                                }
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type android.content.ContentProviderClient");
                            }
                        } else {
                            return;
                        }
                    } else {
                        obj4 = null;
                    }
                    i2++;
                    z = false;
                    i = 2;
                }
            }
        }
    }

    public final void LJIIL(C1246130iQK c1246130iQK, TimonEntity timonEntity) {
        Integer numValueOf;
        Object obj;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102000, 102001, 102012, 102062, 102019, 102125, 102126, 102059, 102061, 102034});
        ALambdaS500S0200000_27 aLambdaS500S0200000_27 = new ALambdaS500S0200000_27(this, c1246130iQK, 7);
        C0ITF c0itf = null;
        if (c1246130iQK != null) {
            numValueOf = Integer.valueOf(c1246130iQK.LIZ());
        } else {
            numValueOf = null;
        }
        if (CollectionsKt___CollectionsKt.contains(listListOf, numValueOf)) {
            C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1245210iOq.class);
            if (c0itfLIZIZ instanceof C1245210iOq) {
                c0itf = c0itfLIZIZ;
            }
            C1245210iOq c1245210iOq = (C1245210iOq) c0itf;
            if (c1245210iOq != null) {
                Object obj2 = c1245210iOq.b;
                if (obj2 instanceof String) {
                    aLambdaS500S0200000_27.invoke(obj2);
                    return;
                }
                if (obj2 instanceof Uri) {
                    if (obj2 != null) {
                        String strDecode = Uri.decode(((Uri) obj2).toString());
                        Intrinsics.checkExpressionValueIsNotNull(strDecode, "Uri.decode((resultContent as Uri).toString())");
                        aLambdaS500S0200000_27.invoke(StringsKt__StringsKt.split$default((CharSequence) strDecode, new char[]{'+'}, false, 0, 6, (Object) null).get(1));
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type android.net.Uri");
                }
                if (!(obj2 instanceof Map)) {
                    return;
                }
                for (Object obj3 : ((Map) obj2).values()) {
                    if (obj3 instanceof List) {
                        for (Object obj4 : (List) obj3) {
                            if (obj4 instanceof EmergencyNumber) {
                                String number = ((EmergencyNumber) obj4).getNumber();
                                number.toString();
                                aLambdaS500S0200000_27.invoke(number);
                            }
                        }
                    }
                }
                return;
            }
            return;
        }
        if (c1246130iQK == null) {
            return;
        }
        if (c1246130iQK.LIZ() != 102126 && (c1246130iQK.LIZ() != 110000 || !Intrinsics.areEqual(String.valueOf(c1246130iQK.e), "public java.lang.String android.telephony.TelephonyManager.getMsisdn()"))) {
            return;
        }
        C0ITF c0itfLIZIZ2 = timonEntity.LIZIZ(C1245210iOq.class);
        if (c0itfLIZIZ2 instanceof C1245210iOq) {
            c0itf = c0itfLIZIZ2;
        }
        C1245210iOq c1245210iOq2 = (C1245210iOq) c0itf;
        if (c1245210iOq2 == null || (obj = c1245210iOq2.b) == null) {
            return;
        }
        LIZIZ("phone_number", obj.toString(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("apiId", "102126")));
    }

    public final void LJIIJ(C1246130iQK c1246130iQK, TimonEntity timonEntity) throws RemoteException {
        Object obj;
        Object[] objArr;
        Object string;
        Object string2;
        Object string3;
        Object string4;
        Object string5;
        Object string6;
        Object string7;
        Object string8;
        Object obj2;
        Object[] objArr2;
        Cursor cursor;
        Object string9;
        Object string10;
        Cursor cursor2;
        Object string11;
        Object string12;
        Object string13;
        Cursor cursor3;
        Object string14;
        Object string15;
        ALambdaS603S0200000_27 aLambdaS603S0200000_27 = new ALambdaS603S0200000_27(this, c1246130iQK, 3);
        int i = 2;
        boolean z = false;
        Object obj3 = null;
        if (c1246130iQK != null) {
            if (c1246130iQK.LIZ() == 240004) {
                C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1245210iOq.class);
                if (!(c0itfLIZIZ instanceof C1245210iOq)) {
                    c0itfLIZIZ = null;
                }
                C1245210iOq c1245210iOq = (C1245210iOq) c0itfLIZIZ;
                if (c1245210iOq != null && (obj2 = c1245210iOq.b) != null && (objArr2 = c1246130iQK.f) != null) {
                    int length = objArr2.length;
                    int i2 = 0;
                    while (i2 < length) {
                        String strValueOf = String.valueOf(objArr2[i2]);
                        if (StringsKt__StringsJVMKt.startsWith$default(strValueOf, "content://sms", z, i, obj3)) {
                            if (obj2 instanceof Cursor) {
                                while (true) {
                                    cursor3 = (Cursor) obj2;
                                    if (!cursor3.moveToNext()) {
                                        break;
                                    }
                                    int columnIndex = cursor3.getColumnIndex("address");
                                    if (columnIndex >= 0) {
                                        Object value = cursor3.getString(columnIndex);
                                        Intrinsics.checkExpressionValueIsNotNull(value, "value");
                                        aLambdaS603S0200000_27.invoke(value, strValueOf);
                                    }
                                    int columnIndex2 = cursor3.getColumnIndex("subject");
                                    if (columnIndex2 >= 0 && (string15 = cursor3.getString(columnIndex2)) != null) {
                                        aLambdaS603S0200000_27.invoke(string15, strValueOf);
                                    }
                                    int columnIndex3 = cursor3.getColumnIndex("body");
                                    if (columnIndex3 >= 0 && (string14 = cursor3.getString(columnIndex3)) != null) {
                                        aLambdaS603S0200000_27.invoke(string14, strValueOf);
                                    }
                                }
                                cursor3.moveToFirst();
                            }
                        } else if (StringsKt__StringsJVMKt.startsWith$default(strValueOf, "content://mms-sms/conversations", z, i, obj3)) {
                            if (obj2 instanceof Cursor) {
                                while (true) {
                                    cursor2 = (Cursor) obj2;
                                    if (!cursor2.moveToNext()) {
                                        break;
                                    }
                                    int columnIndex4 = cursor2.getColumnIndex("address");
                                    if (columnIndex4 >= 0 && (string13 = cursor2.getString(columnIndex4)) != null) {
                                        aLambdaS603S0200000_27.invoke(string13, strValueOf);
                                    }
                                    int columnIndex5 = cursor2.getColumnIndex("subject");
                                    if (columnIndex5 >= 0 && (string12 = cursor2.getString(columnIndex5)) != null) {
                                        aLambdaS603S0200000_27.invoke(string12, strValueOf);
                                    }
                                    int columnIndex6 = cursor2.getColumnIndex("body");
                                    if (columnIndex6 >= 0 && (string11 = cursor2.getString(columnIndex6)) != null) {
                                        aLambdaS603S0200000_27.invoke(string11, strValueOf);
                                    }
                                }
                                cursor2.moveToFirst();
                            }
                        } else if (StringsKt__StringsJVMKt.startsWith$default(strValueOf, "content://mms", z, i, null) && (obj2 instanceof Cursor)) {
                            while (true) {
                                cursor = (Cursor) obj2;
                                if (!cursor.moveToNext()) {
                                    break;
                                }
                                Integer numValueOf = Integer.valueOf(cursor.getColumnIndex("sub"));
                                if (numValueOf.intValue() >= 0 && (string10 = cursor.getString(numValueOf.intValue())) != null) {
                                    aLambdaS603S0200000_27.invoke(string10, strValueOf);
                                }
                                Integer numValueOf2 = Integer.valueOf(cursor.getColumnIndex("address"));
                                if (numValueOf2.intValue() >= 0 && (string9 = cursor.getString(numValueOf2.intValue())) != null) {
                                    aLambdaS603S0200000_27.invoke(string9, strValueOf);
                                }
                            }
                            cursor.moveToFirst();
                        }
                        i2++;
                        i = 2;
                        z = false;
                        obj3 = null;
                    }
                    return;
                }
                return;
            }
            if (c1246130iQK.LIZ() == 240016) {
                C0ITF c0itfLIZIZ2 = timonEntity.LIZIZ(C1245210iOq.class);
                if (!(c0itfLIZIZ2 instanceof C1245210iOq)) {
                    c0itfLIZIZ2 = null;
                }
                C1245210iOq c1245210iOq2 = (C1245210iOq) c0itfLIZIZ2;
                if (c1245210iOq2 != null && (obj = c1245210iOq2.b) != null && (objArr = c1246130iQK.f) != null) {
                    for (Object obj4 : objArr) {
                        String strValueOf2 = String.valueOf(obj4);
                        if (StringsKt__StringsJVMKt.startsWith$default(strValueOf2, "content://sms", false, 2, null)) {
                            if (obj instanceof ContentProviderClient) {
                                ContentProviderClient contentProviderClient = (ContentProviderClient) obj;
                                if (obj4 != null) {
                                    Cursor cursorQuery = contentProviderClient.query((Uri) obj4, null, null, null);
                                    if (cursorQuery != null) {
                                        while (cursorQuery.moveToNext()) {
                                            Integer numValueOf3 = Integer.valueOf(cursorQuery.getColumnIndex("address"));
                                            if (numValueOf3.intValue() >= 0 && (string8 = cursorQuery.getString(numValueOf3.intValue())) != null) {
                                                aLambdaS603S0200000_27.invoke(string8, strValueOf2);
                                            }
                                            Integer numValueOf4 = Integer.valueOf(cursorQuery.getColumnIndex("subject"));
                                            if (numValueOf4.intValue() >= 0 && (string7 = cursorQuery.getString(numValueOf4.intValue())) != null) {
                                                aLambdaS603S0200000_27.invoke(string7, strValueOf2);
                                            }
                                            Integer numValueOf5 = Integer.valueOf(cursorQuery.getColumnIndex("body"));
                                            if (numValueOf5.intValue() >= 0 && (string6 = cursorQuery.getString(numValueOf5.intValue())) != null) {
                                                aLambdaS603S0200000_27.invoke(string6, strValueOf2);
                                            }
                                        }
                                    }
                                } else {
                                    throw new TypeCastException("null cannot be cast to non-null type android.net.Uri");
                                }
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type android.content.ContentProviderClient");
                            }
                        } else if (StringsKt__StringsJVMKt.startsWith$default(strValueOf2, "content://mms-sms/conversations", false, 2, null)) {
                            if (obj instanceof ContentProviderClient) {
                                ContentProviderClient contentProviderClient2 = (ContentProviderClient) obj;
                                if (obj4 != null) {
                                    Cursor cursorQuery2 = contentProviderClient2.query((Uri) obj4, null, null, null);
                                    if (cursorQuery2 != null) {
                                        while (cursorQuery2.moveToNext()) {
                                            Integer numValueOf6 = Integer.valueOf(cursorQuery2.getColumnIndex("address"));
                                            if (numValueOf6.intValue() >= 0 && (string5 = cursorQuery2.getString(numValueOf6.intValue())) != null) {
                                                aLambdaS603S0200000_27.invoke(string5, strValueOf2);
                                            }
                                            Integer numValueOf7 = Integer.valueOf(cursorQuery2.getColumnIndex("subject"));
                                            if (numValueOf7.intValue() >= 0 && (string4 = cursorQuery2.getString(numValueOf7.intValue())) != null) {
                                                aLambdaS603S0200000_27.invoke(string4, strValueOf2);
                                            }
                                            Integer numValueOf8 = Integer.valueOf(cursorQuery2.getColumnIndex("body"));
                                            if (numValueOf8.intValue() >= 0 && (string3 = cursorQuery2.getString(numValueOf8.intValue())) != null) {
                                                aLambdaS603S0200000_27.invoke(string3, strValueOf2);
                                            }
                                        }
                                    }
                                } else {
                                    throw new TypeCastException("null cannot be cast to non-null type android.net.Uri");
                                }
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type android.content.ContentProviderClient");
                            }
                        } else if (!StringsKt__StringsJVMKt.startsWith$default(strValueOf2, "content://mms", false, 2, null)) {
                            continue;
                        } else if (obj instanceof ContentProviderClient) {
                            ContentProviderClient contentProviderClient3 = (ContentProviderClient) obj;
                            if (obj4 != null) {
                                Cursor cursorQuery3 = contentProviderClient3.query((Uri) obj4, null, null, null);
                                if (cursorQuery3 != null) {
                                    while (cursorQuery3.moveToNext()) {
                                        Integer numValueOf9 = Integer.valueOf(cursorQuery3.getColumnIndex("sub"));
                                        if (numValueOf9.intValue() >= 0 && (string2 = cursorQuery3.getString(numValueOf9.intValue())) != null) {
                                            aLambdaS603S0200000_27.invoke(string2, strValueOf2);
                                        }
                                        Integer numValueOf10 = Integer.valueOf(cursorQuery3.getColumnIndex("address"));
                                        if (numValueOf10.intValue() >= 0 && (string = cursorQuery3.getString(numValueOf10.intValue())) != null) {
                                            aLambdaS603S0200000_27.invoke(string, strValueOf2);
                                        }
                                    }
                                }
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type android.net.Uri");
                            }
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type android.content.ContentProviderClient");
                        }
                    }
                }
            }
        }
    }

    public static void LIZ(ISensitiveContentCache.Type type, String str, Map map) {
        if (((Boolean) TransDetectConfigManagerV2.LJFF.getValue()).booleanValue()) {
            Lazy lazy = DetectDataCacheProcessor.LIZ;
            String str2 = C1242840iL1.LIZJ.get(type);
            if (str2 == null) {
                str2 = "";
            }
            DetectDataCacheProcessor.LIZ(str2, str, map);
            return;
        }
        Lazy lazy2 = TMSensitiveContentCacheManager.LIZ;
        ISensitiveContentCache iSensitiveContentCacheLIZIZ = TMSensitiveContentCacheManager.LIZIZ(type);
        if (iSensitiveContentCacheLIZIZ == null) {
            return;
        }
        iSensitiveContentCacheLIZIZ.LIZJ(new C959170axU(str, map));
    }

    public static void LIZIZ(String str, String str2, Map map) {
        if (((Boolean) TransDetectConfigManagerV2.LJFF.getValue()).booleanValue()) {
            Lazy lazy = DetectDataCacheProcessor.LIZ;
            String lowerCase = str.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            DetectDataCacheProcessor.LIZ(lowerCase, str2, map);
            return;
        }
        Lazy lazy2 = TMSensitiveContentCacheManager.LIZ;
        ISensitiveContentCache iSensitiveContentCache = (ISensitiveContentCache) ((ConcurrentHashMap) TMSensitiveContentCacheManager.LIZ.getValue()).get(str);
        if (iSensitiveContentCache == null) {
            return;
        }
        iSensitiveContentCache.LIZJ(new C959170axU(str2, map));
    }

    public final void LIZJ(double d, double d2, final int i) {
        String string = new BigDecimal(d).setScale(1, 1).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "BigDecimal(latitude!!).s…)\n            .toString()");
        String string2 = new BigDecimal(d2).setScale(1, 1).toString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "BigDecimal(longtitude!!)…)\n            .toString()");
        String string3 = new BigDecimal(d).setScale(1, RoundingMode.HALF_UP).toString();
        Intrinsics.checkExpressionValueIsNotNull(string3, "BigDecimal(latitude!!).s…)\n            .toString()");
        String string4 = new BigDecimal(d2).setScale(1, RoundingMode.HALF_UP).toString();
        Intrinsics.checkExpressionValueIsNotNull(string4, "BigDecimal(longtitude!!)…)\n            .toString()");
        Function2<String, String, Unit> function2 = new Function2<String, String, Unit>() { // from class: com.bytedance.timon.douyin.netransdetect.NetSensitiveContentCacheSystem$cacheLocationUtilFunc$cacheLoaction$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                Map mapMapOf;
                String str3 = str;
                String str4 = str2;
                if ((!Intrinsics.areEqual(str3, "0.0")) || (!Intrinsics.areEqual(str4, "0.0"))) {
                    Lazy lazy = TMSensitiveContentCacheManager.LIZ;
                    ISensitiveContentCache iSensitiveContentCacheLIZIZ = TMSensitiveContentCacheManager.LIZIZ(ISensitiveContentCache.Type.LOCATION);
                    if (iSensitiveContentCacheLIZIZ != null) {
                        iSensitiveContentCacheLIZIZ.LIZIZ(new String[]{str3, str4});
                    }
                }
                String strReplace$default = StringsKt__StringsJVMKt.replace$default(str3, ".", "\\.", false, 4, (Object) null);
                String strReplace$default2 = StringsKt__StringsJVMKt.replace$default(str4, ".", "\\.", false, 4, (Object) null);
                NetSensitiveContentCacheSystem netSensitiveContentCacheSystem = this.this$0;
                ISensitiveContentCache.Type type = ISensitiveContentCache.Type.LOCATION;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(".*");
                sb.append(strReplace$default);
                sb.append(".*");
                sb.append(strReplace$default2);
                sb.append(".*");
                sb.append("|");
                sb.append(".*");
                sb.append(strReplace$default2);
                sb.append(".*");
                sb.append(strReplace$default);
                sb.append(".*");
                String strRelease = StringBuilderCache.release(sb);
                if (((Boolean) TransDetectConfigManagerV2.LJFF.getValue()).booleanValue()) {
                    mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("apiId", String.valueOf(i)), TuplesKt.to("longitude", str3), TuplesKt.to("latitude", str4));
                } else {
                    mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("apiId", String.valueOf(i)));
                }
                netSensitiveContentCacheSystem.getClass();
                NetSensitiveContentCacheSystem.LIZ(type, strRelease, mapMapOf);
                return Unit.INSTANCE;
            }
        };
        function2.invoke(string, string2);
        function2.invoke(string3, string4);
    }
}
