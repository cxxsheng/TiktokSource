package com.bytedance.ies.ugc.aweme.poi.toolkit.fps;

import X.AbstractViewTreeObserverOnWindowAttachListenerC1917200zsh;
import X.C1917210zsi;
import X.C3243017m;
import android.util.SparseArray;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.poi.toolkit.fmp.IFmpCallbackService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class FmpCallbackServiceForFps implements IFmpCallbackService {
    public final SparseArray<C1917210zsi> LIZ = new SparseArray<>();

    public static FmpCallbackServiceForFps LIZ() {
        return new FmpCallbackServiceForFps();
    }

    @Override // com.bytedance.ies.ugc.aweme.poi.toolkit.fmp.IFmpCallbackService
    public final void onFmpFinish(Window window, String page) {
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(page, "page");
        if (!C3243017m.LIZ(page)) {
            return;
        }
        C1917210zsi c1917210zsi = this.LIZ.get(window.hashCode());
        if (c1917210zsi != null) {
            c1917210zsi.LIZJ();
        }
        this.LIZ.remove(window.hashCode());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.poi.toolkit.fmp.IFmpCallbackService
    public final void onFmpStart(final Window window, final String page) {
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(page, "page");
        if (!C3243017m.LIZ(page)) {
            return;
        }
        if (this.LIZ.get(window.hashCode()) == null) {
            this.LIZ.put(window.hashCode(), new AbstractViewTreeObserverOnWindowAttachListenerC1917200zsh<View>(window, page) { // from class: X.0zsi
                /* JADX WARN: Illegal instructions before constructor call */
                {
                    Intrinsics.checkNotNullParameter(window, "window");
                    Intrinsics.checkNotNullParameter(page, "page");
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(page);
                    sb.append("_fmp");
                    super(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, StringBuilderCache.release(sb));
                    this.b.LLI(window);
                }
            });
        }
        C1917210zsi c1917210zsi = this.LIZ.get(window.hashCode());
        if (c1917210zsi != null) {
            c1917210zsi.LIZIZ();
        }
    }
}
