package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.AnonymousClass0968;
import X.C096R;
import X.C1001440c3f;
import X.C1906380zbF;
import X.C1912220zkf;
import X.InterfaceC1918030zu2;
import X.InterfaceC20787516Fy;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class PoiBusinessCollectEventPlugin extends PoiDetailBizContainerPlugin implements InterfaceC20787516Fy {
    public final AnonymousClass0968 d = HostServiceUtilsKt.LJIJI();

    @Override // X.InterfaceC20787516Fy
    public final void BJ() {
    }

    @Override // X.InterfaceC20787516Fy
    public final void L8() {
    }

    @Override // X.InterfaceC20787516Fy
    public final void kd() {
    }

    @Override // X.InterfaceC20787516Fy
    public void onImShareDialogEvent(boolean z) {
        C096R.onImShareDialogEvent(this, z);
    }

    @Override // X.InterfaceC20787516Fy
    public final void bK(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // X.InterfaceC20787516Fy
    public final void wn(C1001440c3f event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        this.d.LIZIZ(this);
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906380zbF lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        this.d.LIZ(this);
    }

    @Override // X.InterfaceC20787516Fy
    public void onJsEvent(String str, JSONObject jSONObject) {
        C096R.onJsEvent(this, str, jSONObject);
    }

    @Override // X.InterfaceC20787516Fy
    public void onPoiComboCollectEvent(String str, String str2) {
        C096R.onPoiComboCollectEvent(this, str, str2);
    }

    @Override // X.InterfaceC20787516Fy
    public void onAwemeVideoEvent(int i, String str, Object obj) {
        C096R.onAwemeVideoEvent(this, i, str, obj);
    }

    @Override // X.InterfaceC20787516Fy
    public void onCollectEvent(String str, int i, boolean z, boolean z2, String str2, int i2) {
        String str3;
        if (C1912220zkf.LJIIIZ(str)) {
            PoiBundle poiBundleLJIJJLI = LJIJJLI();
            if (poiBundleLJIJJLI != null) {
                str3 = poiBundleLJIJJLI.poiId;
            } else {
                str3 = null;
            }
            if (Intrinsics.areEqual(str, str3)) {
                InterfaceC1918030zu2 interfaceC1918030zu2LJIILLIIL = HostServiceUtilsKt.LJIILLIIL();
                Intrinsics.checkNotNull(str);
                int i3 = 1;
                if (i != 1) {
                    i3 = 0;
                }
                interfaceC1918030zu2LJIILLIIL.LJJJJ(str, i3);
            }
        }
        HostServiceUtilsKt.LJIILLIIL().LJJIIJ(LJI().A, z2, str2);
    }
}
