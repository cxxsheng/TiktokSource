package com.bytedance.locallife.biz.fmp;

import X.AbstractViewTreeObserverOnWindowAttachListenerC1917280zsp;
import X.C1917300zsr;
import android.util.SparseArray;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class FmpCallbackServiceForFps implements IFmpCallbackService {
    public SparseArray<C1917300zsr> fmpFpsMonitor = new SparseArray<>();

    @Override // com.bytedance.locallife.biz.fmp.IFmpCallbackService
    public void onFmpFinish(Window window, String page) {
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(page, "page");
        if (!HostServiceUtilsKt.LJJ().LIZIZ(page)) {
            return;
        }
        C1917300zsr c1917300zsr = this.fmpFpsMonitor.get(window.hashCode());
        if (c1917300zsr != null) {
            c1917300zsr.LIZJ();
        }
        this.fmpFpsMonitor.remove(window.hashCode());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.locallife.biz.fmp.IFmpCallbackService
    public void onFmpStart(final Window window, final String page) {
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(page, "page");
        if (!HostServiceUtilsKt.LJJ().LIZIZ(page)) {
            return;
        }
        if (this.fmpFpsMonitor.get(window.hashCode()) == null) {
            this.fmpFpsMonitor.put(window.hashCode(), new AbstractViewTreeObserverOnWindowAttachListenerC1917280zsp<View>(window, page) { // from class: X.0zsr
                /* JADX WARN: Illegal instructions before constructor call */
                {
                    Intrinsics.checkNotNullParameter(window, "window");
                    Intrinsics.checkNotNullParameter(page, "page");
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "window.decorView");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(page);
                    sb.append("_fmp");
                    super(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, StringBuilderCache.release(sb));
                    this.b.LLI(window);
                }
            });
        }
        C1917300zsr c1917300zsr = this.fmpFpsMonitor.get(window.hashCode());
        if (c1917300zsr != null) {
            c1917300zsr.LIZIZ();
        }
    }
}
