package com.ss.android.ugc.aweme.profile.tab2.item_show;

import X.C10UV;
import X.InterfaceC1323930kRo;
import Y.ASListenerS14S0100000_23;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.ProfileVisibleItemSettings;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes17.dex */
public final class ScrollVisibleObserver {
    public final C10UV LIZ;
    public final RecyclerView LIZIZ;
    public final ItemVisibleObserver LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public final int[] LJI;

    static {
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        eCDensityUtil.getDp(60);
        eCDensityUtil.getDp(150);
    }

    public final void LIZ() {
        if (ProfileVisibleItemSettings.LIZ()) {
            LIZIZ();
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new ScrollVisibleObserver$handleCurrentVisibleItems$1(this, null), 3, null);
        }
    }

    public final void LIZIZ() {
        try {
            this.LIZJ.LIZIZ.LIZ(new ALambdaS854S0100000_23(this, 432));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.ite1.scr38", "innhcuvisite", "java/lang/Exception", ProfileManager.VERSION);
            PandaLog.LIZJ("RecyclerViewItemVisibleObserver", "handleCurrentVisibleItems", e);
        }
    }

    public ScrollVisibleObserver(C10UV dampScrollLayout, RecyclerView recyclerView, ItemVisibleObserver itemVisibleObserver) {
        Intrinsics.checkNotNullParameter(dampScrollLayout, "dampScrollLayout");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(itemVisibleObserver, "itemVisibleObserver");
        this.LIZ = dampScrollLayout;
        this.LIZIZ = recyclerView;
        this.LIZJ = itemVisibleObserver;
        this.LIZLLL = -1;
        this.LJ = -1;
        this.LJI = new int[2];
        ASListenerS14S0100000_23 aSListenerS14S0100000_23 = new ASListenerS14S0100000_23(this, 19);
        dampScrollLayout.Yk(new InterfaceC1323930kRo() { // from class: X.0bgJ
            @Override // X.InterfaceC1323930kRo
            public final void onScroll(int i, int i2) {
            }

            @Override // X.InterfaceC1323930kRo
            public final void onScrolled(float f, float f2) {
            }

            @Override // X.InterfaceC1323930kRo
            public final boolean onScrollEnd() {
                this.a.LIZ();
                return false;
            }
        });
        recyclerView.addOnScrollListener(aSListenerS14S0100000_23);
    }
}
