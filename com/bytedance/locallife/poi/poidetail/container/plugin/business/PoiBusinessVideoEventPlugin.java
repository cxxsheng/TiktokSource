package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.AnonymousClass0968;
import X.C096R;
import X.C1001440c3f;
import X.C1906380zbF;
import X.C1910330zhc;
import X.C1911500zjV;
import X.C1912220zkf;
import X.InterfaceC20787516Fy;
import android.view.View;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.baseview.DitoStickLayout;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.interact.AbstractInteractBehavior;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.vivo.push.BuildConfig;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class PoiBusinessVideoEventPlugin extends PoiDetailBizContainerPlugin implements InterfaceC20787516Fy {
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
    public void onAwemeVideoEvent(int i, String str, Object event) {
        String str2;
        C1910330zhc c1910330zhc;
        int height;
        DitoStickLayout ditoStickLayoutDW;
        Intrinsics.checkNotNullParameter(event, "event");
        if (i != 2) {
            if (i != 13) {
                if (i == 21) {
                    BaseDitoModel<?> baseDitoModelLJIILJJIL = HostServiceUtilsKt.LJJLIIIIJ().LJIILJJIL(LJI(), str);
                    AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = LJI().a.gW();
                    if (abstractInteractBehaviorGW != null) {
                        abstractInteractBehaviorGW.LJIIIZ();
                    }
                    DitoFragment ditoFragmentLJFF = LJFF();
                    if (ditoFragmentLJFF != null && (ditoStickLayoutDW = ditoFragmentLJFF.dW()) != null) {
                        height = ditoStickLayoutDW.getHeight();
                    } else {
                        height = 0;
                    }
                    LJI().g.LJLIL().setValue(new C1911500zjV(baseDitoModelLJIILJJIL, height, true, 0.0f, 0, false, false, false, null, BuildConfig.VERSION_CODE));
                    HostServiceUtilsKt.LJJLIIIIJ().LJJJJI(event);
                    return;
                }
                return;
            }
            BaseDitoModel<?> baseDitoModelLJIILJJIL2 = HostServiceUtilsKt.LJJLIIIIJ().LJIILJJIL(LJI(), str);
            HostServiceUtilsKt.LJJLIIIIJ().LJJJJZ(baseDitoModelLJIILJJIL2, str);
            LJI().g.LJLZ().setValue(baseDitoModelLJIILJJIL2);
            return;
        }
        BaseDitoModel<?> baseDitoModelLJIILJJIL3 = HostServiceUtilsKt.LJJLIIIIJ().LJIILJJIL(LJI(), str);
        DitoViewModel ditoViewModelLJI = LJI();
        if (baseDitoModelLJIILJJIL3 != null && (c1910330zhc = baseDitoModelLJIILJJIL3.LIZIZ) != null) {
            str2 = c1910330zhc.LIZIZ;
        } else {
            str2 = null;
        }
        C1912220zkf.LJIILIIL(ditoViewModelLJI, str2);
    }

    @Override // X.InterfaceC20787516Fy
    public void onCollectEvent(String str, int i, boolean z, boolean z2, String str2, int i2) {
        C096R.onCollectEvent(this, str, i, z, z2, str2, i2);
    }
}
