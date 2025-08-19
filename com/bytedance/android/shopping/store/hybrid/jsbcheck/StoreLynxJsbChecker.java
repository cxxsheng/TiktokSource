package com.bytedance.android.shopping.store.hybrid.jsbcheck;

import O.O;
import X.C01QM;
import X.C490101om;
import X.C491201ox;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.store.hybrid.entity.ComponentsWrapper;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class StoreLynxJsbChecker {
    public static final Lazy<Map<String, String>> LJFF = LazyKt__LazyJVMKt.lazy((StoreLynxJsbChecker$Companion$tabConfig$2) new Function0<Map<String, ? extends String>>() { // from class: com.bytedance.android.shopping.store.hybrid.jsbcheck.StoreLynxJsbChecker$Companion$tabConfig$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = (Map) new Gson().fromJson(ECSettingKeys.getSHOP_HYBRID_SECURITY_SWITCH(), new TypeToken<Map<String, ? extends String>>() { // from class: X.01Vg
                }.getType());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hy.jsb5.StoreLynxJsbChecker$Companion$tabConfig$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Map<String, ? extends String> map = (Map) objCreateFailure;
            if (map == null) {
                return MapsKt__MapsKt.emptyMap();
            }
            return map;
        }
    });
    public static final Lazy<Map<String, C490101om>> LJI = LazyKt__LazyJVMKt.lazy((StoreLynxJsbChecker$Companion$checker$2) new Function0<Map<String, ? extends C490101om>>() { // from class: com.bytedance.android.shopping.store.hybrid.jsbcheck.StoreLynxJsbChecker$Companion$checker$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends C490101om> invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = (Map) new Gson().fromJson(ECSettingKeys.getSHOP_HYBRID_SECURITY_CONFIG(), new TypeToken<Map<String, ? extends C490101om>>() { // from class: X.01Vh
                }.getType());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hy.jsb5.StoreLynxJsbChecker$Companion$checker$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Map<String, ? extends C490101om> map = (Map) objCreateFailure;
            if (map == null) {
                return MapsKt__MapsKt.emptyMap();
            }
            return map;
        }
    });
    public final String LIZ;
    public final ECStoreViewModel LIZIZ;
    public ComponentsWrapper LIZJ;
    public final Function3<? super String, ? super String, ? super String, Unit> LIZLLL;
    public final Lazy LJ;

    public static int LIZ(String str, C491201ox c491201ox) {
        Matcher matcher;
        if (str == null || c491201ox == null) {
            return 0;
        }
        List<String> listLIZ = c491201ox.LIZ();
        if (listLIZ != null) {
            Iterator<T> it = listLIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String str2 = (String) next;
                ECLogService.INSTANCE.tag("StoreLynxJsbChecker").d(O.C("excludeRule： ", str2));
                try {
                    matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str2).matcher(str);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hy.jsb5.sto8", "chparpol", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (matcher != null && matcher.find()) {
                    if (next != null) {
                        return -2;
                    }
                }
            }
        }
        List<String> listLIZIZ = c491201ox.LIZIZ();
        if (listLIZIZ == null || listLIZIZ.isEmpty()) {
            return 0;
        }
        for (Object obj : c491201ox.LIZIZ()) {
            String str3 = (String) obj;
            ECLogService.INSTANCE.tag("StoreLynxJsbChecker").d(O.C("includeRule： ", str3));
            try {
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.sto.hy.jsb5.sto8", "chparpol", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str3).matcher(str).find()) {
                if (obj != null) {
                    return 0;
                }
                return -3;
            }
        }
        return -3;
    }

    public final boolean LIZIZ(String str, JSONObject jSONObject, String str2) {
        C490101om c490101om;
        C01QM c01qm;
        Object objCreateFailure;
        String str3;
        C491201ox c491201ox;
        Object objCreateFailure2;
        List<String> listLIZ;
        List<String> listLIZIZ;
        if (!((Boolean) this.LJ.getValue()).booleanValue()) {
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("StoreLynxJsbChecker");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enableInvokeNoISV： ");
            sb.append(this.LIZ);
            sb.append(" - ");
            sb.append(this.LIZJ);
            eCLoggerTag.d(StringBuilderCache.release(sb));
            return true;
        }
        ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("StoreLynxJsbChecker");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enableInvoke： ");
        sb2.append(str);
        sb2.append(" - ");
        sb2.append(jSONObject);
        sb2.append(" - ");
        sb2.append(str2);
        eCLoggerTag2.d(StringBuilderCache.release(sb2));
        if (str2 == null || jSONObject == null) {
            return true;
        }
        if (str == null) {
            LJ("", str2, "", 0, null, -200, "");
            return true;
        }
        Lazy<Map<String, String>> lazy = LJFF;
        if (lazy.getValue().containsKey(this.LIZ)) {
            Lazy<Map<String, C490101om>> lazy2 = LJI;
            if (lazy2.getValue().containsKey(lazy.getValue().get(this.LIZ))) {
                String str4 = lazy.getValue().get(this.LIZ);
                if (str4 == null || (c490101om = lazy2.getValue().get(str4)) == null) {
                    return true;
                }
                Map<String, C01QM> mapLIZ = c490101om.LIZ();
                if (mapLIZ != null && (c01qm = mapLIZ.get(str)) != null) {
                    if (c01qm.LIZIZ() == 0) {
                        LIZJ(str4, str2, str, c01qm.LIZIZ(), c490101om, null, null, 0);
                        return true;
                    }
                    Map<String, String> mapLIZ2 = c01qm.LIZ();
                    if (mapLIZ2 != null) {
                        for (Map.Entry<String, String> entry : mapLIZ2.entrySet()) {
                            try {
                                Iterator it = StringsKt__StringsKt.split$default((CharSequence) entry.getKey(), new String[]{"."}, false, 0, 6, (Object) null).iterator();
                                JSONObject jSONObject2 = jSONObject;
                                int i = 0;
                                while (true) {
                                    if (it.hasNext()) {
                                        Object next = it.next();
                                        int i2 = i + 1;
                                        if (i < 0) {
                                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                                        }
                                        String str5 = (String) next;
                                        if (i == r17.size() - 1) {
                                            objCreateFailure = JSONObjectProtectorUtils.getString(jSONObject2, str5);
                                            break;
                                        }
                                        jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject2, str5);
                                        Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                                        i = i2;
                                    } else {
                                        objCreateFailure = null;
                                        break;
                                    }
                                }
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hy.jsb5.sto8", "enainv1", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = null;
                            }
                            String str6 = (String) objCreateFailure;
                            if (str6 == null) {
                                str3 = str4;
                                LJ(str4, str2, str, c01qm.LIZIZ(), c490101om, -101, "limitParamKey = " + entry.getKey());
                            } else {
                                str3 = str4;
                            }
                            Map<String, C491201ox> mapLIZIZ = c490101om.LIZIZ();
                            if (mapLIZIZ != null) {
                                c491201ox = mapLIZIZ.get(entry.getValue());
                            } else {
                                c491201ox = null;
                            }
                            if (c491201ox == null || (((listLIZ = c491201ox.LIZ()) == null || listLIZ.isEmpty()) && ((listLIZIZ = c491201ox.LIZIZ()) == null || listLIZIZ.isEmpty()))) {
                                LJ(str3, str2, str, c01qm.LIZIZ(), c490101om, -102, "limitParamKey = " + entry.getKey() + ", limitParamPolicy = " + entry.getValue());
                            }
                            try {
                                objCreateFailure2 = Integer.valueOf(LIZ(str6, c491201ox));
                                Result.m1866constructorimpl(objCreateFailure2);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.a.sh.sto.hy.jsb5.sto8", "enainv1", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure2 = ResultKt.createFailure(th2);
                                Result.m1866constructorimpl(objCreateFailure2);
                            }
                            if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null) {
                                LJ(str3, str2, str, c01qm.LIZIZ(), c490101om, -270, "limitParamKey = " + entry.getKey() + ", limitParamPolicy = " + entry.getValue());
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure2)) {
                                objCreateFailure2 = 0;
                            }
                            int iIntValue = ((Number) objCreateFailure2).intValue();
                            if (iIntValue != 0) {
                                LIZJ(str3, str2, str, c01qm.LIZIZ(), c490101om, entry.getKey(), str6, iIntValue);
                                if (c01qm.LIZIZ() != 2) {
                                    return true;
                                }
                                return false;
                            }
                            str4 = str3;
                        }
                    }
                    LIZJ(str4, str2, str, c01qm.LIZIZ(), c490101om, null, null, 0);
                    return true;
                }
                LIZJ(str4, str2, str, c490101om.LIZJ(), c490101om, null, null, -1);
                if (c490101om.LIZJ() != 2) {
                    return true;
                }
                return false;
            }
        }
        LJ("", str2, str, 0, null, -240, "");
        return true;
    }

    public StoreLynxJsbChecker(String tabId, ECStoreViewModel eCStoreViewModel, ComponentsWrapper componentsWrapper, Function3<? super String, ? super String, ? super String, Unit> function3) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.LIZ = tabId;
        this.LIZIZ = eCStoreViewModel;
        this.LIZJ = componentsWrapper;
        this.LIZLLL = function3;
        this.LJ = LazyKt__LazyJVMKt.lazy(new Function0<Boolean>() { // from class: com.bytedance.android.shopping.store.hybrid.jsbcheck.StoreLynxJsbChecker$hasISV$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                ComponentsWrapper componentsWrapper2 = this.this$0.LIZJ;
                boolean z = false;
                if (componentsWrapper2 != null && componentsWrapper2.hasISVComponent()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
    }

    public final void LJ(String str, String str2, String str3, int i, C490101om c490101om, int i2, String str4) {
        String strLIZLLL;
        Pair[] pairArr = new Pair[7];
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("policyName", str);
        if (c490101om == null || (strLIZLLL = c490101om.LIZLLL()) == null) {
            strLIZLLL = "";
        }
        pairArr[1] = TuplesKt.to("policyVersion", strLIZLLL);
        pairArr[2] = TuplesKt.to("verifyMode", String.valueOf(i));
        if (str3 == null) {
            str3 = "";
        }
        pairArr[3] = TuplesKt.to("jsbName", str3);
        pairArr[4] = TuplesKt.to("errorCode", String.valueOf(i2));
        if (str4 == null) {
            str4 = "";
        }
        pairArr[5] = TuplesKt.to("errorDesc", str4);
        if (str2 == null) {
            str2 = "";
        }
        pairArr[6] = TuplesKt.to("schema", str2);
        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("StoreLynxJsbChecker");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ec_shop_hybrid_local_error_monitor： ");
        sb.append(mapMapOf);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        ECStoreViewModel eCStoreViewModel = this.LIZIZ;
        if (eCStoreViewModel != null) {
            eCStoreViewModel.doEventAction("ec_shop_hybrid_local_error_monitor", mapMapOf, new Pair[0]);
        }
    }

    public final void LIZJ(String str, String str2, String str3, int i, C490101om c490101om, String str4, String str5, int i2) {
        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("policyName", str), TuplesKt.to("policyVersion", String.valueOf(c490101om.LIZLLL())), TuplesKt.to("verifyMode", String.valueOf(i)), TuplesKt.to("jsbName", str3), TuplesKt.to("failedCode", String.valueOf(i2)), TuplesKt.to("limitParamKey", String.valueOf(str4)), TuplesKt.to("limitParamValue", String.valueOf(str5)), TuplesKt.to("schema", str2));
        if (i2 != 0) {
            Function3<? super String, ? super String, ? super String, Unit> function3 = this.LIZLLL;
            if (function3 != null) {
                function3.invoke(str3, String.valueOf(str4), String.valueOf(str5));
            }
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("StoreLynxJsbChecker");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ec_shop_hybrid_security_intercept_monitor: ");
            sb.append(mapMapOf);
            eCLoggerTag.d(StringBuilderCache.release(sb));
            ECStoreViewModel eCStoreViewModel = this.LIZIZ;
            if (eCStoreViewModel != null) {
                eCStoreViewModel.doEventAction("ec_shop_hybrid_security_intercept_monitor", mapMapOf, new Pair[0]);
            }
        }
        ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("StoreLynxJsbChecker");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ec_shop_hybrid_security_monitor: ");
        sb2.append(mapMapOf);
        eCLoggerTag2.d(StringBuilderCache.release(sb2));
        ECStoreViewModel eCStoreViewModel2 = this.LIZIZ;
        if (eCStoreViewModel2 != null) {
            eCStoreViewModel2.doEventAction("ec_shop_hybrid_security_monitor", mapMapOf, new Pair[0]);
        }
    }
}
