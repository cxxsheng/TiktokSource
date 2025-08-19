package com.ss.android.ugc.aweme.feed.feature.provider;

import X.C030A;
import X.C030B;
import X.InterfaceC803402yD;
import android.os.PowerManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.portrait.api.PortraitCenterService;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.controller.FeedVolumeMocHelper;
import com.ss.android.ugc.aweme.feed.experiment.SkipFeedCacheDowngradeConfig;
import com.ss.android.ugc.aweme.feed.service.IFeatureProviderService;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.Collection;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class CommonFeatureProvider implements IFeatureProviderService {
    public static CommonFeatureProvider LIZIZ() {
        return new CommonFeatureProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.IFeatureProviderService
    public final Collection<C030B> LIZ() {
        return C030A.LIZ(TuplesKt.to("network_speed", new InterfaceC803402yD() { // from class: X.12ts
            @Override // X.InterfaceC803402yD
            public final Object LIZ(String name, C02FP c02fp) {
                Intrinsics.checkNotNullParameter(name, "name");
                C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL("static");
                if (c19948612ufLJIIL == null) {
                    return null;
                }
                return c19948612ufLJIIL.LJFF("cur_speed", null);
            }
        }), TuplesKt.to("headphones", new InterfaceC803402yD() { // from class: X.0jei
            @Override // X.InterfaceC803402yD
            public final Object LIZ(String name, C02FP c02fp) {
                Intrinsics.checkNotNullParameter(name, "name");
                String str = FeedVolumeMocHelper.LIZ;
                return Integer.valueOf(FeedVolumeMocHelper.LIZIZ());
            }
        }), TuplesKt.to("font_category", new InterfaceC803402yD() { // from class: X.0jec
            @Override // X.InterfaceC803402yD
            public final Object LIZ(String name, C02FP c02fp) {
                Intrinsics.checkNotNullParameter(name, "name");
                Map<String, C1IJ0> map = C1IJ0.LJFF;
                return Integer.valueOf(Integer.parseInt(C20123113hi.LIZ(AppContextManager.INSTANCE.getApplicationContext())));
            }
        }), TuplesKt.to("font_app_setting", new InterfaceC803402yD() { // from class: X.0jek
            @Override // X.InterfaceC803402yD
            public final Object LIZ(String name, C02FP c02fp) {
                int i;
                Intrinsics.checkNotNullParameter(name, "name");
                int i2 = C19306010Yd.LIZ[LargeFontModeService.LIZ().getFontMode().ordinal()];
                if (i2 != 3 && i2 != 4) {
                    if (i2 != 5 && i2 != 6) {
                        i = 0;
                    } else {
                        i = 2;
                    }
                } else {
                    i = 1;
                }
                return Integer.valueOf(i);
            }
        }), TuplesKt.to("is_low_power_mode", new InterfaceC803402yD() { // from class: X.0ZtZ
            @Override // X.InterfaceC803402yD
            public final Object LIZ(String name, C02FP c02fp) {
                Intrinsics.checkNotNullParameter(name, "name");
                PowerManager powerManager = (PowerManager) AppContextManager.INSTANCE.getApplicationContext().getSystemService("power");
                if (powerManager != null) {
                    return Integer.valueOf(powerManager.isPowerSaveMode() ? 1 : 0);
                }
                return -1;
            }
        }), TuplesKt.to("client_ai_har", new InterfaceC803402yD() { // from class: X.12vU
            @Override // X.InterfaceC803402yD
            public final Object LIZ(String name, C02FP c02fp) {
                Intrinsics.checkNotNullParameter(name, "name");
                SmartHARService.Companion.getClass();
                Map<String, Float> lastResult = C135L.LIZ.getLastResult();
                if (lastResult == null) {
                    return null;
                }
                return new JSONObject(lastResult);
            }
        }), TuplesKt.to("ntp_time_gap", new InterfaceC803402yD() { // from class: X.0Zgx
            @Override // X.InterfaceC803402yD
            public final Object LIZ(String name, C02FP c02fp) {
                Intrinsics.checkNotNullParameter(name, "name");
                C630990OiE.LIZ.getClass();
                return Long.valueOf(C630990OiE.LIZIZ);
            }
        }), TuplesKt.to("power_mode", new InterfaceC803402yD() { // from class: X.0jef
            @Override // X.InterfaceC803402yD
            public final Object LIZ(String name, C02FP c02fp) {
                Intrinsics.checkNotNullParameter(name, "name");
                return Integer.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJII());
            }
        }), TuplesKt.to("thermal_status", new InterfaceC803402yD() { // from class: X.0jeg
            @Override // X.InterfaceC803402yD
            public final Object LIZ(String name, C02FP c02fp) {
                Intrinsics.checkNotNullParameter(name, "name");
                return Integer.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIIZZ());
            }
        }), TuplesKt.to("test_feature", new InterfaceC803402yD() { // from class: X.0jeh
            @Override // X.InterfaceC803402yD
            public final Object LIZ(String name, C02FP c02fp) {
                Intrinsics.checkNotNullParameter(name, "name");
                return "test_feature_result";
            }
        }), TuplesKt.to("launch_mode", new InterfaceC803402yD() { // from class: X.0jeQ
            @Override // X.InterfaceC803402yD
            public final Object LIZ(String name, C02FP c02fp) {
                C1251100iYL c1251100iYL;
                Intrinsics.checkNotNullParameter(name, "name");
                C1251120iYN c1251120iYN = C1251150iYQ.LIZLLL;
                if (c1251120iYN != null && (c1251100iYL = c1251120iYN.LIZ) != null) {
                    return c1251100iYL.LIZ;
                }
                return null;
            }
        }), TuplesKt.to("skip_feed_cache_downgrade", new InterfaceC803402yD() { // from class: X.12rZ
            @Override // X.InterfaceC803402yD
            public final Object LIZ(String name, C02FP c02fp) {
                Intrinsics.checkNotNullParameter(name, "name");
                C671280QEp[] c671280QEpArr = (C671280QEp[]) SkipFeedCacheDowngradeConfig.LIZ.getValue();
                int i = 0;
                if (c671280QEpArr != null) {
                    int length = c671280QEpArr.length;
                    int i2 = 0;
                    while (i < length) {
                        C671280QEp c671280QEp = c671280QEpArr[i];
                        String[] strArrLIZJ = c671280QEp.LIZJ();
                        PortraitCenterService.LJIIJ.getClass();
                        i2 += ArraysKt___ArraysKt.contains(strArrLIZJ, C19929112rW.LIZ().LJI(c671280QEp.LIZIZ(), c671280QEp.LIZ())) ? 1 : 0;
                        i++;
                    }
                    i = i2;
                }
                return Integer.valueOf(i);
            }
        }));
    }
}
