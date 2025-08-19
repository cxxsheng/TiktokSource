package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.C1906380zbF;
import android.widget.FrameLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiBusinessLiveFloatViewPlugin extends PoiDetailBizContainerPlugin {
    public FrameLayout d;
    public boolean e;

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILJJIL(C1906380zbF lifeData) {
        DitoFragment ditoFragmentLJFF;
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        DitoFragment ditoFragmentLJFF2 = LJFF();
        if (ditoFragmentLJFF2 != null && ditoFragmentLJFF2.isFragmentFinishing() && this.e && (ditoFragmentLJFF = LJFF()) != null && (frameLayout = this.d) != null) {
            HostServiceUtilsKt.LJJLIIIJILLIZJL().LJIIL(frameLayout, ditoFragmentLJFF);
            this.e = false;
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIJ(C1906380zbF lifeData) {
        FrameLayout frameLayoutKW;
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null) {
            frameLayoutKW = ditoFragmentLJFF.kW();
        } else {
            frameLayoutKW = null;
        }
        this.d = frameLayoutKW;
        if (!HostServiceUtilsKt.LJJLIIIJILLIZJL().isFloatWindowShowing()) {
            FrameLayout frameLayout2 = this.d;
            DitoFragment ditoFragmentLJFF2 = LJFF();
            if (ditoFragmentLJFF2 != null && (frameLayout = this.d) != null && HostServiceUtilsKt.LJJLIIIJILLIZJL().LJIILIIL() && (frameLayout2 instanceof FrameLayout)) {
                HostServiceUtilsKt.LJJLIIIJILLIZJL().LIZ(ditoFragmentLJFF2, frameLayout, MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_life", ProfileManager.VERSION)));
            }
            this.e = true;
        }
    }
}
