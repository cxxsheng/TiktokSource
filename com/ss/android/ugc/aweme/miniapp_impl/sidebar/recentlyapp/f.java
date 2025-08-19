package com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp;

import X.C850000XFz;
import X.InterfaceC849980XFx;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class f extends RecyclerView.ItemDecoration {
    public final /* synthetic */ RecentlyUseAppsComponent a;

    public f(RecentlyUseAppsComponent recentlyUseAppsComponent) {
        this.a = recentlyUseAppsComponent;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        float fLJIIIIZZ;
        C850000XFz c850000XFzLJII;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
        if (homeSideBarServiceProxy.useNewStyle()) {
            if (parent.getChildAdapterPosition(view) / this.a.B <= 0) {
                outRect.top = DuxUnitExtensionKt.dp2px(16);
                return;
            }
            InterfaceC849980XFx largeModeManager = homeSideBarServiceProxy.getLargeModeManager();
            if (largeModeManager != null && (c850000XFzLJII = largeModeManager.LJII()) != null) {
                fLJIIIIZZ = c850000XFzLJII.LJIIIIZZ();
            } else {
                fLJIIIIZZ = 20.0f;
            }
            outRect.top = DuxUnitExtensionKt.dp2px(MathKt__MathJVMKt.roundToInt(fLJIIIIZZ));
            return;
        }
        if (parent.getChildAdapterPosition(view) / this.a.B <= 0) {
            return;
        }
        outRect.top = DuxUnitExtensionKt.dp2px(16);
    }
}
