package com.ss.android.ugc.aweme.ad.base.uitools;

import X.InterfaceC1556570qV2;
import X.ViewTreeObserverOnGlobalLayoutListenerC1556580qV3;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ad.base.uitools.AdVisibleAreaChangeMonitor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdVisibleAreaChangeMonitor {
    public final Activity LIZ;
    public final Lazy LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final ViewTreeObserverOnGlobalLayoutListenerC1556580qV3 LJ;
    public InterfaceC1556570qV2 LJFF;

    public final void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(((View) this.LIZIZ.getValue()).getViewTreeObserver(), this.LJ);
    }

    public final void LIZIZ() {
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame((View) this.LIZIZ.getValue(), rect);
        int iHeight = rect.height();
        this.LIZLLL = iHeight;
        this.LIZJ = iHeight;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(((View) this.LIZIZ.getValue()).getViewTreeObserver(), this.LJ);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0qV3] */
    public AdVisibleAreaChangeMonitor(Activity mActivity) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        this.LIZ = mActivity;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 261));
        this.LJ = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0qV3
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                AdVisibleAreaChangeMonitor adVisibleAreaChangeMonitor;
                InterfaceC1556570qV2 interfaceC1556570qV2;
                AdVisibleAreaChangeMonitor adVisibleAreaChangeMonitor2 = this.a;
                adVisibleAreaChangeMonitor2.getClass();
                Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame((View) adVisibleAreaChangeMonitor2.LIZIZ.getValue(), rect);
                int iHeight = rect.height();
                AdVisibleAreaChangeMonitor adVisibleAreaChangeMonitor3 = this.a;
                int i = adVisibleAreaChangeMonitor3.LIZJ;
                if (i == 0) {
                    adVisibleAreaChangeMonitor3.LIZJ = iHeight;
                } else {
                    if (i == iHeight) {
                        return;
                    }
                    if (Math.abs(iHeight - i) > 20 && (interfaceC1556570qV2 = (adVisibleAreaChangeMonitor = this.a).LJFF) != null) {
                        interfaceC1556570qV2.LIZ(adVisibleAreaChangeMonitor.LIZJ, iHeight, adVisibleAreaChangeMonitor.LIZLLL);
                    }
                    this.a.LIZJ = iHeight;
                }
            }
        };
    }
}
