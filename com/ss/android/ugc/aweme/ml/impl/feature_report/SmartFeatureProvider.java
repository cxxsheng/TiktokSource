package com.ss.android.ugc.aweme.ml.impl.feature_report;

import X.C030B;
import X.C030G;
import X.InterfaceC803402yD;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.service.IFeatureProviderService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.impl.feature_report.SmartFeatureReportExperiment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SmartFeatureProvider implements IFeatureProviderService {
    public static volatile SmartFeatureProvider LIZIZ;

    public static SmartFeatureProvider LIZIZ() {
        if (LIZIZ == null) {
            synchronized (SmartFeatureProvider.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SmartFeatureProvider();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeatureProviderService
    public final Collection<C030B> LIZ() {
        C030G[] c030gArr = (C030G[]) SmartFeatureReportExperiment.LIZIZ.getValue();
        ArrayList arrayList = new ArrayList();
        for (final C030G c030g : c030gArr) {
            if (c030g.LIZJ()) {
                arrayList.add(new C030B(c030g.LJFF(), new InterfaceC803402yD() { // from class: X.03W0
                    @Override // X.InterfaceC803402yD
                    public final Object LIZ(String name, C02FP c02fp) {
                        Intrinsics.checkNotNullParameter(name, "name");
                        String featureName = c030g.LIZ();
                        String featureProducer = c030g.LJ();
                        int iLIZIZ = c030g.LIZIZ();
                        Intrinsics.checkNotNullParameter(featureName, "featureName");
                        Intrinsics.checkNotNullParameter(featureProducer, "featureProducer");
                        if (!C03W2.LIZ) {
                            C03W2.LIZIZ = new HashSet<>();
                            MLCommonService.Companion.getClass();
                            C03W1.LIZ.addCommonEventListener("app_background", new InterfaceC19936012sd() { // from class: X.03Po
                                @Override // X.InterfaceC19936012sd
                                public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
                                    Intrinsics.checkNotNullParameter(event, "event");
                                    if (AppMonitor.INSTANCE.isAppBackground()) {
                                        for (C030G c030g2 : (C030G[]) SmartFeatureReportExperiment.LIZIZ.getValue()) {
                                            if (c030g2.LIZJ()) {
                                                String strLIZ = c030g2.LIZ();
                                                C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL(c030g2.LJ());
                                                Object objLJFF = null;
                                                if (c19948612ufLJIIL != null) {
                                                    objLJFF = c19948612ufLJIIL.LJFF(strLIZ, null);
                                                }
                                                if (objLJFF instanceof String) {
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append("client_ai_kv_");
                                                    sb.append(strLIZ);
                                                    C199926134f.LJIILIIL(StringBuilderCache.release(sb), (String) objLJFF);
                                                } else if (objLJFF instanceof Integer) {
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("client_ai_kv_");
                                                    sb2.append(strLIZ);
                                                    C199926134f.LJIIJJI(StringBuilderCache.release(sb2), ((Number) objLJFF).intValue());
                                                } else if (objLJFF instanceof Float) {
                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                    sb3.append("client_ai_kv_");
                                                    sb3.append(strLIZ);
                                                    C199926134f.LJIIJ(StringBuilderCache.release(sb3), ((Number) objLJFF).floatValue());
                                                }
                                            }
                                        }
                                    }
                                }
                            });
                            C03W2.LIZ = true;
                        }
                        HashSet<String> hashSet = C03W2.LIZIZ;
                        if (hashSet == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("featureSet");
                            hashSet = null;
                        }
                        if (hashSet.contains(featureName)) {
                            C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL(featureProducer);
                            if (c19948612ufLJIIL == null) {
                                return null;
                            }
                            return c19948612ufLJIIL.LJFF(featureName, null);
                        }
                        HashSet<String> hashSet2 = C03W2.LIZIZ;
                        if (hashSet2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("featureSet");
                            hashSet2 = null;
                        }
                        hashSet2.add(featureName);
                        if (iLIZIZ != 0) {
                            if (iLIZIZ != 1) {
                                if (iLIZIZ != 2) {
                                    return null;
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("client_ai_kv_");
                                sb.append(featureName);
                                String strLJI = C199926134f.LJI(StringBuilderCache.release(sb), "-999");
                                if (Intrinsics.areEqual(strLJI, "-999")) {
                                    return null;
                                }
                                return strLJI;
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("client_ai_kv_");
                            sb2.append(featureName);
                            int iLIZIZ2 = C199926134f.LIZIZ(StringBuilderCache.release(sb2), -999);
                            if (iLIZIZ2 == -999) {
                                return null;
                            }
                            return Integer.valueOf(iLIZIZ2);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("client_ai_kv_");
                        sb3.append(featureName);
                        float fLIZ = C199926134f.LIZ(StringBuilderCache.release(sb3), -999.0f);
                        if (fLIZ == -999.0f) {
                            return null;
                        }
                        return Float.valueOf(fLIZ);
                    }
                }));
            } else {
                arrayList.add(new C030B(c030g.LJFF(), new InterfaceC803402yD() { // from class: X.03PG
                    @Override // X.InterfaceC803402yD
                    public final Object LIZ(String name, C02FP c02fp) {
                        Intrinsics.checkNotNullParameter(name, "name");
                        C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL(c030g.LJ());
                        if (c19948612ufLJIIL == null) {
                            return null;
                        }
                        return c19948612ufLJIIL.LJFF(c030g.LIZ(), null);
                    }
                }));
            }
        }
        return arrayList;
    }
}
