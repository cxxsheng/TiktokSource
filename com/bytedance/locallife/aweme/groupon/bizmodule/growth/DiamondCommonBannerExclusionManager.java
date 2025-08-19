package com.bytedance.locallife.aweme.groupon.bizmodule.growth;

import X.C507010Jnk;
import X.C779802uP;
import X.C981060bWn;
import X.C983130ba8;
import X.C984700bcf;
import X.C988970bjY;
import X.InterfaceC973680bKt;
import X.InterfaceC980030bV8;
import X.InterfaceC980900bWX;
import X.InterfaceC981070bWo;
import X.InterfaceC981130bWu;
import X.InterfaceC981650bXk;
import X.InterfaceC988490bim;
import android.graphics.Rect;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.bytedance.locallife.aweme.groupon.bizmodule.growth.DiamondCommonBannerExclusionManager;
import com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener;
import com.bytedance.locallife.aweme.groupon.container.api.NearbyC2HomepageScrollListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceAbility;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DiamondCommonBannerExclusionManager {
    public final InterfaceC973680bKt LIZ;
    public final InterfaceC981130bWu LIZIZ;
    public boolean LIZJ;
    public final C981060bWn LIZLLL;

    public final List<Integer> LIZ() {
        CommonResourceAbility commonResourceAbility;
        List<Integer> list;
        InterfaceC980030bV8 interfaceC980030bV8LJFF = this.LIZ.LJFF();
        if (!(interfaceC980030bV8LJFF instanceof CommonResourceAbility) || (commonResourceAbility = (CommonResourceAbility) interfaceC980030bV8LJFF) == null || (list = commonResourceAbility.LJIIJ) == null) {
            return new ArrayList();
        }
        return list;
    }

    public final boolean LIZJ() {
        NearbyExtensionUtils nearbyExtensionUtils = NearbyExtensionUtils.LIZ;
        NearbyPageType pageType = this.LIZ.getPageType();
        nearbyExtensionUtils.getClass();
        if (NearbyExtensionUtils.LJIILJJIL(pageType)) {
            Iterator<T> it = LIZ().iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                InterfaceC980900bWX interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(this.LIZ);
                if (interfaceC980900bWXLIZ != null && interfaceC980900bWXLIZ.kk(iIntValue) >= 0) {
                    return true;
                }
            }
            return false;
        }
        return !((ArrayList) LIZIZ(null)).isEmpty();
    }

    public final List<View> LIZIZ(List<Integer> list) {
        View viewHh0;
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            list = LIZ();
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            InterfaceC988490bim interfaceC988490bimLIZ = C988970bjY.LIZIZ.LIZ(this.LIZ);
            if (interfaceC988490bimLIZ != null && (viewHh0 = interfaceC988490bimLIZ.Hh0(iIntValue)) != null) {
                arrayList.add(viewHh0);
            }
        }
        return arrayList;
    }

    public static void LJ(DiamondCommonBannerExclusionManager diamondCommonBannerExclusionManager) {
        FeedSwipeRefreshLayout feedSwipeRefreshLayoutLJIIIIZZ = diamondCommonBannerExclusionManager.LIZIZ.LJIIIIZZ();
        List<Integer> listLIZ = diamondCommonBannerExclusionManager.LIZ();
        if (listLIZ.isEmpty()) {
            diamondCommonBannerExclusionManager.LIZLLL(0, true, false, new C779802uP(listLIZ));
            return;
        }
        List<View> listLIZIZ = diamondCommonBannerExclusionManager.LIZIZ(null);
        if (((ArrayList) listLIZIZ).isEmpty() && !diamondCommonBannerExclusionManager.LIZJ()) {
            return;
        }
        try {
            Rect rect = new Rect();
            feedSwipeRefreshLayoutLJIIIIZZ.getGlobalVisibleRect(rect);
            Iterator it = ((ArrayList) listLIZIZ).iterator();
            boolean z = false;
            while (it.hasNext()) {
                View view = (View) it.next();
                Rect rect2 = new Rect();
                view.getGlobalVisibleRect(rect2);
                if (rect.intersect(rect2) && view.isAttachedToWindow()) {
                    z = true;
                }
            }
            if (!z) {
                diamondCommonBannerExclusionManager.LIZLLL(0, true, false, new C779802uP(listLIZ));
            } else {
                diamondCommonBannerExclusionManager.LIZLLL(4, true, false, new C779802uP(listLIZ));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.gro3.dia26", "seicou1banorbar", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0bWn, X.0bXh, com.bytedance.locallife.aweme.groupon.container.api.NearbyC2HomepageScrollListener] */
    public DiamondCommonBannerExclusionManager(InterfaceC973680bKt c2Context, InterfaceC981130bWu c2Container) {
        MutableLiveData<Pair<Integer, Integer>> mutableLiveData;
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(c2Container, "c2Container");
        this.LIZ = c2Context;
        this.LIZIZ = c2Container;
        final NearbyC2HomepageScrollListener.ScrollType scrollType = NearbyC2HomepageScrollListener.ScrollType.PAGE_SCROLL;
        ?? r2 = new NearbyC2HomepageScrollListener(scrollType) { // from class: X.0bWn
            @Override // com.bytedance.locallife.aweme.groupon.container.api.NearbyC2HomepageScrollListener
            public final void LLJJJIL(RecyclerView recyclerView, int i) {
            }

            @Override // com.bytedance.locallife.aweme.groupon.container.api.NearbyC2HomepageScrollListener
            public final void LLJJIJIL(AppBarStateChangeListener.State state) {
                Intrinsics.checkNotNullParameter(state, "state");
                this.c = state;
                if ((state == AppBarStateChangeListener.State.EXPANDED || state == AppBarStateChangeListener.State.COLLAPSED) && (!this.e.LIZ().isEmpty()) && this.e.LIZJ()) {
                    DiamondCommonBannerExclusionManager.LJ(this.e);
                }
            }

            @Override // com.bytedance.locallife.aweme.groupon.container.api.NearbyC2HomepageScrollListener, X.C981620bXh, androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrollStateChanged(recyclerView, i);
                if (i == 0 && (!this.e.LIZ().isEmpty()) && this.e.LIZJ()) {
                    DiamondCommonBannerExclusionManager.LJ(this.e);
                }
            }

            @Override // com.bytedance.locallife.aweme.groupon.container.api.NearbyC2HomepageScrollListener, X.C981620bXh, androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, i, i2);
                if (this.e.LIZJ) {
                    if (i2 == 0) {
                        if (!recyclerView.canScrollVertically(-1)) {
                            if ((!this.e.LIZ().isEmpty()) && this.e.LIZJ()) {
                                DiamondCommonBannerExclusionManager.LJ(this.e);
                            }
                            this.e.LIZJ = false;
                            return;
                        }
                        return;
                    }
                } else if (i2 == 0) {
                    return;
                }
                DiamondCommonBannerExclusionManager diamondCommonBannerExclusionManager = this.e;
                if (diamondCommonBannerExclusionManager.LIZJ) {
                    return;
                }
                diamondCommonBannerExclusionManager.LIZJ = true;
            }
        };
        this.LIZLLL = r2;
        InterfaceC981650bXk interfaceC981650bXkLIZ = c2Context.LIZ();
        if (interfaceC981650bXkLIZ != null) {
            interfaceC981650bXkLIZ.LJIIIIZZ(r2.d);
        }
        InterfaceC981650bXk interfaceC981650bXkLIZ2 = c2Context.LIZ();
        if (interfaceC981650bXkLIZ2 != 0) {
            interfaceC981650bXkLIZ2.LIZLLL(r2);
        }
        C983130ba8 c983130ba8 = (C983130ba8) c2Context.LIZJ(C983130ba8.class);
        if (c983130ba8 != null && (mutableLiveData = c983130ba8.f) != null) {
            mutableLiveData.observe(c2Context.getFragment(), new C507010Jnk(new ALambdaS907S0100000_23(this, 53)));
        }
    }

    public final void LIZLLL(int i, boolean z, boolean z2, C779802uP c779802uP) {
        CommonResourceAbility commonResourceAbility;
        InterfaceC981070bWo interfaceC981070bWo;
        InterfaceC980030bV8 interfaceC980030bV8LJFF = this.LIZ.LJFF();
        if ((interfaceC980030bV8LJFF instanceof CommonResourceAbility) && (commonResourceAbility = (CommonResourceAbility) interfaceC980030bV8LJFF) != null && (interfaceC981070bWo = commonResourceAbility.LJIILJJIL) != null) {
            interfaceC981070bWo.LIZIZ(i, z, z2, c779802uP);
        }
    }
}
