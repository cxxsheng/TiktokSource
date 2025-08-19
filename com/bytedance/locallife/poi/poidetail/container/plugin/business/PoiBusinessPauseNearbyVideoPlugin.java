package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.C1906380zbF;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PoiBusinessPauseNearbyVideoPlugin extends PoiDetailBizContainerPlugin {
    public final long d = System.currentTimeMillis();

    public final String LJJIIJZLJL() {
        Object obj = LJI().A.get("schema_url");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        String strLJJIIJZLJL = LJJIIJZLJL();
        if (strLJJIIJZLJL != null && strLJJIIJZLJL.length() > 0) {
            try {
                if (Intrinsics.areEqual(Uri.parse(LJJIIJZLJL()).getQueryParameter("need_pause_nearby_video"), ProfileManager.VERSION)) {
                    HostServiceUtilsKt.LJJIJL().N6(this.d, false);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.p.poi.con.plu.bu.poi69", "ofrc", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        String strLJJIIJZLJL = LJJIIJZLJL();
        if (strLJJIIJZLJL != null && strLJJIIJZLJL.length() > 0) {
            try {
                if (Intrinsics.areEqual(Uri.parse(LJJIIJZLJL()).getQueryParameter("need_pause_nearby_video"), ProfileManager.VERSION)) {
                    HostServiceUtilsKt.LJJIJL().N6(this.d, false);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.p.poi.con.plu.bu.poi69", "ofrdes", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
