package com.bytedance.locallife.poi.poidetail.container.ability.common;

import X.InterfaceC1908420zeX;
import X.InterfaceC1914000znX;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.common.data.DitoPageStatusData;
import com.bytedance.locallife.poi.settings.IPoiSetting;
import com.ss.android.ugc.aweme.poi.bean.PoiCdnFontConfig;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.poi.ui.PoiLoadingMode;
import com.ss.android.ugc.aweme.poi.ui.PoiSkinMode;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class CommonPoiDetailUIProvider {
    public final Pair<String, Object> LIZJ() {
        return new Pair<>("shelf_page_status_view", null);
    }

    public final List<String> LIZ() {
        List<String> listLJJ;
        PoiSetting poiSettingLIZ = IPoiSetting.LIZ();
        if (poiSettingLIZ == null || (listLJJ = poiSettingLIZ.LJJ()) == null) {
            return new ArrayList();
        }
        return listLJJ;
    }

    public final Pair<String, Object> LIZIZ() {
        return new Pair<>("default_status_view", new DitoPageStatusData(false, "", "", "", "", null, PoiLoadingMode.LOCAL_LIFE_FULL_SCREEN.getMode(), PoiSkinMode.FORCE_WHITE.getMode(), true));
    }

    public final void LIZLLL() {
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        InterfaceC1914000znX interfaceC1914000znX = (InterfaceC1914000znX) LifeServiceManager.LIZ(InterfaceC1914000znX.class);
        List<PoiCdnFontConfig> listLJ = IPoiSetting.LIZ().LJ();
        if (listLJ != null) {
            for (PoiCdnFontConfig poiCdnFontConfig : listLJ) {
                if (poiCdnFontConfig.getName() != null && poiCdnFontConfig.LIZ() != null) {
                    String resName = DigestUtils.md5Hex(poiCdnFontConfig.LIZ());
                    String name = poiCdnFontConfig.getName();
                    Intrinsics.checkNotNull(name);
                    if (!interfaceC1914000znX.containsTypeface(name)) {
                        InterfaceC1908420zeX interfaceC1908420zeXLJJIJLIJ = HostServiceUtilsKt.LJJIJLIJ();
                        Intrinsics.checkNotNullExpressionValue(resName, "resName");
                        String strLIZ = poiCdnFontConfig.LIZ();
                        Intrinsics.checkNotNull(strLIZ);
                        interfaceC1908420zeXLJJIJLIJ.LJ(resName, strLIZ, new ALambdaS510S0200000_37(interfaceC1914000znX, poiCdnFontConfig, 45));
                    }
                }
            }
        }
    }
}
