package com.ss.android.ugc.aweme;

import X.C833860Wgf;
import android.app.Application;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timonbase.TMEnv;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class GetPackageWrapperSystem implements TimonSystem {
    public static final GetPackageWrapperSystem LIZ = new GetPackageWrapperSystem();
    public static volatile List<? extends TimonSystem> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "GetPackageWrapperSystem";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        return true;
    }

    public final void LIZ(C833860Wgf setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        ArrayList arrayList = new ArrayList();
        if (setting.LJFF() == 1) {
            final Application application = TMEnv.LJ;
            if (application != null) {
                final ArrayList arrayList2 = new ArrayList();
                final AFLambdaS318S0000000_20 aFLambdaS318S0000000_20 = AFLambdaS318S0000000_20.get$arr$(166);
                arrayList.add(new TimonSystem(application, arrayList2, aFLambdaS318S0000000_20) { // from class: X.0Wfe
                    public final ArrayList<String> LIZ;
                    public final Function0<Boolean> LIZIZ;

                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final String name() {
                        return "GetPackageInfoFuseSystem";
                    }

                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final boolean postInvoke(TimonEntity timonEntity) {
                        return true;
                    }

                    @Override // com.bytedance.timon.pipeline.TimonSystem
                    public final boolean preInvoke(TimonEntity timonEntity) {
                        Object obj;
                        Map linkedHashMap;
                        Object obj2;
                        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
                        if (c0itfLIZLLL != null) {
                            C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
                            if (c1246130iQK.LIZ() == 101312 && !this.LIZIZ.invoke().booleanValue()) {
                                if (c1246130iQK.h) {
                                    Object[] objArr = c1246130iQK.f;
                                    if (objArr != null) {
                                        obj2 = objArr[1];
                                    } else {
                                        obj2 = null;
                                    }
                                    if (!(obj2 instanceof Object[])) {
                                        obj2 = null;
                                    }
                                    Object[] objArr2 = (Object[]) obj2;
                                    if (objArr2 == null || (obj = objArr2[0]) == null) {
                                        obj = "";
                                    }
                                } else {
                                    Object[] objArr3 = c1246130iQK.f;
                                    if (objArr3 != null && (obj = objArr3[0]) != null) {
                                    }
                                }
                                if (!CollectionsKt___CollectionsKt.contains(this.LIZ, obj)) {
                                    timonEntity.LIZ(C833220Wfd.class, new C833220Wfd("GetPackageInfoFuseSystem"));
                                    C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C0ITN.class);
                                    if (!(c0itfLIZIZ instanceof C0ITN)) {
                                        c0itfLIZIZ = null;
                                    }
                                    C0ITN c0itn = (C0ITN) c0itfLIZIZ;
                                    if (c0itn == null || (linkedHashMap = c0itn.a) == null) {
                                        linkedHashMap = new LinkedHashMap();
                                    }
                                    linkedHashMap.put(Constants.PACKAGE_NAME, obj);
                                    timonEntity.LIZ(C0ITN.class, new C0ITN(linkedHashMap));
                                    timonEntity.LIZ(C1245210iOq.class, new C1245210iOq(null, true, true));
                                    return false;
                                }
                            }
                            return true;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
                    }

                    {
                        this.LIZ = arrayList2;
                        this.LIZIZ = aFLambdaS318S0000000_20;
                        arrayList2.add(application.getPackageName());
                    }
                });
            }
        } else {
            arrayList.clear();
        }
        LIZIZ = arrayList;
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        while (true) {
            boolean z = true;
            for (TimonSystem timonSystem : LIZIZ) {
                if (!z || !timonSystem.preInvoke(entity)) {
                    z = false;
                }
            }
            return z;
        }
    }
}
