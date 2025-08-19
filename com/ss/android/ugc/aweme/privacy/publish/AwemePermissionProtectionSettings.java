package com.ss.android.ugc.aweme.privacy.publish;

import X.C388901Wi;
import X.C389001Wj;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

@SettingsKey("privacy_route_downgrade")
/* loaded from: classes.dex */
public final class AwemePermissionProtectionSettings {

    @Group(isDefault = true)
    public static final Map<String, C389001Wj> LIZ = MapsKt__MapsKt.emptyMap();
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Map<String, ? extends Map<String, ? extends Double>>>() { // from class: com.ss.android.ugc.aweme.privacy.publish.AwemePermissionProtectionSettings$map$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, ? extends Map<String, ? extends Double>> invoke() {
                Map<String, ? extends Map<String, ? extends Double>> map = (Map) SettingsManager.getInstance().getValueSafely("privacy_route_downgrade", Map.class, AwemePermissionProtectionSettings.LIZ);
                if (map == null) {
                    return MapsKt__MapsKt.emptyMap();
                }
                return map;
            }
        });
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Map<String, ? extends C389001Wj>>() { // from class: com.ss.android.ugc.aweme.privacy.publish.AwemePermissionProtectionSettings$value$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, ? extends C389001Wj> invoke() {
                Object obj;
                Integer numValueOf;
                Integer numValueOf2;
                Object obj2 = null;
                try {
                    Map<String, C389001Wj> map = AwemePermissionProtectionSettings.LIZ;
                    Map map2 = (Map) AwemePermissionProtectionSettings.LIZIZ.getValue();
                    LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map2.size()));
                    for (Object obj3 : map2.entrySet()) {
                        Object key = ((Map.Entry) obj3).getKey();
                        Map.Entry entry = (Map.Entry) obj3;
                        Double d = (Double) ((Map) entry.getValue()).get("strategy");
                        if (d != null) {
                            numValueOf = Integer.valueOf((int) d.doubleValue());
                        } else {
                            numValueOf = null;
                        }
                        Double d2 = (Double) ((Map) entry.getValue()).get("value");
                        if (d2 != null) {
                            numValueOf2 = Integer.valueOf((int) d2.doubleValue());
                        } else {
                            numValueOf2 = null;
                        }
                        C388901Wi c388901Wi = new C388901Wi(numValueOf, numValueOf2);
                        String str = (String) CollectionsKt___CollectionsKt.getOrNull(StringsKt__StringsKt.split$default((CharSequence) entry.getKey(), new String[]{"->"}, false, 0, 6, (Object) null), 0);
                        String str2 = "";
                        if (str == null) {
                            str = "";
                        }
                        String str3 = (String) CollectionsKt___CollectionsKt.getOrNull(StringsKt__StringsKt.split$default((CharSequence) entry.getKey(), new String[]{"->"}, false, 0, 6, (Object) null), 1);
                        if (str3 != null) {
                            str2 = str3;
                        }
                        linkedHashMap.put(key, new C389001Wj(c388901Wi, str, str2));
                    }
                    Result.m1866constructorimpl(linkedHashMap);
                    obj = linkedHashMap;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pri.pu.AwemePermissionProtectionSettings$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    obj = objCreateFailure;
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
                if (thM1869exceptionOrNullimpl != null) {
                    EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
                }
                if (!Result.m1872isFailureimpl(obj)) {
                    obj2 = obj;
                }
                Map<String, ? extends C389001Wj> map3 = (Map) obj2;
                if (map3 == null) {
                    return AwemePermissionProtectionSettings.LIZ;
                }
                return map3;
            }
        });
    }
}
