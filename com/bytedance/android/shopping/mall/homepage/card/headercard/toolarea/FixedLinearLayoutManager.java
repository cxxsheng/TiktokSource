package com.bytedance.android.shopping.mall.homepage.card.headercard.toolarea;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class FixedLinearLayoutManager extends LinearLayoutManager {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FixedLinearLayoutManager(Context context) {
        super(context, 0, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.too11.FixedLinearLayoutManager", "olaychi", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return super.scrollHorizontallyBy(i, recycler, state);
        } catch (Exception e) {
            int i2 = 0;
            try {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.too11.FixedLinearLayoutManager", "com_bytedance_android_shopping_mall_homepage_card_headercard_toolarea_FixedLinearLayoutManager__scrollHorizontallyBy$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                i2 = 0;
                return 0;
            } catch (NullPointerException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.ma.ho.car.hea1.too11.FixedLinearLayoutManager", "com_bytedance_android_shopping_mall_homepage_card_headercard_toolarea_FixedLinearLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
                return i2;
            }
        }
    }
}
