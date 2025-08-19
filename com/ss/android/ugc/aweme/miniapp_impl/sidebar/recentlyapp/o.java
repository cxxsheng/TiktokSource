package com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp;

import X.C0XGO;
import X.C849740XEz;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public final class o implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RecentlyUseAppsComponent a;
    public final /* synthetic */ List<C0XGO> b;

    public o(RecentlyUseAppsComponent recentlyUseAppsComponent, List<C0XGO> list) {
        this.a = recentlyUseAppsComponent;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView.Adapter adapter;
        ViewPager2 viewPager2;
        ViewPager2 viewPager22;
        RecentlyUseAppsComponent recentlyUseAppsComponent = this.a;
        C849740XEz c849740XEz = recentlyUseAppsComponent.M;
        if (c849740XEz != null) {
            c849740XEz.a = this.b;
        }
        ViewPager2 viewPager23 = recentlyUseAppsComponent.f11259J;
        if (viewPager23 != null && (adapter = viewPager23.getAdapter()) != null && adapter.getItemCount() >= 2) {
            h hVar = recentlyUseAppsComponent.K;
            if (hVar != null) {
                ViewPager2 viewPager24 = recentlyUseAppsComponent.f11259J;
                if (viewPager24 != null) {
                    viewPager24.unregisterOnPageChangeCallback(hVar);
                }
                C849740XEz c849740XEz2 = recentlyUseAppsComponent.M;
                List<?> list = null;
                if (c849740XEz2 != null) {
                    list = c849740XEz2.a;
                }
                if ((list instanceof List) && list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((C0XGO) next).LJII()) {
                            if (next != null) {
                                C849740XEz c849740XEz3 = recentlyUseAppsComponent.M;
                                if (c849740XEz3 != null) {
                                    c849740XEz3.notifyDataSetChanged();
                                }
                                ViewPager2 viewPager25 = recentlyUseAppsComponent.f11259J;
                                if (viewPager25 != null) {
                                    RecentlyUseAppsComponent.LJJLIL(viewPager25, 1);
                                }
                            }
                        }
                    }
                }
                h hVar2 = recentlyUseAppsComponent.K;
                if (hVar2 != null && (viewPager22 = recentlyUseAppsComponent.f11259J) != null) {
                    viewPager22.registerOnPageChangeCallback(hVar2);
                }
            } else {
                recentlyUseAppsComponent.K = new h(recentlyUseAppsComponent);
                ViewPager2 viewPager26 = recentlyUseAppsComponent.f11259J;
                if (viewPager26 != null) {
                    RecentlyUseAppsComponent.LJJLIL(viewPager26, 1);
                }
                h hVar3 = recentlyUseAppsComponent.K;
                if (hVar3 != null && (viewPager2 = recentlyUseAppsComponent.f11259J) != null) {
                    viewPager2.registerOnPageChangeCallback(hVar3);
                }
            }
        }
        this.a.LJJLJLI();
    }
}
