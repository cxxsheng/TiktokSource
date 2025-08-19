package com.ss.android.ugc.aweme.discover.commodity.provider;

import X.C0ZIJ;
import X.C0ZIQ;
import X.C1174570gYu;
import X.C893090Yu0;
import X.C893100Yu1;
import X.InterfaceC1174560gYt;
import X.InterfaceC1177480gdb;
import X.InterfaceC1178390gf4;
import X.InterfaceC1181990gks;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.immersive.SearchImmersiveConfig;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.helper.ambient.ScrollBackgroundManager;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import com.ss.android.ugc.aweme.helper.ambient.config.AmbientBindParams;
import com.ss.android.ugc.aweme.helper.ambient.config.AmbientClientConfig;
import com.ss.android.ugc.aweme.helper.ambient.searchbox.SearchBoxHeaderAmbientHelper;
import com.ss.android.ugc.aweme.search.common.result.recycler.ECScrollViewController;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class HybridSearchAmbientProviderImpl implements InterfaceC1178390gf4 {
    public final SearchResultFragment LIZ;
    public C1174570gYu LIZIZ;

    @Override // X.InterfaceC1178390gf4
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1178390gf4
    public final void LIZLLL(String str, FrameLayout frameLayout, AppBarLayout appBarLayout, DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout, ECScrollViewController eCScrollViewController, InterfaceC1181990gks interfaceC1181990gks) {
    }

    @Override // X.InterfaceC1178390gf4
    public final void LJ(int i) {
    }

    public HybridSearchAmbientProviderImpl(SearchResultFragment searchFragment) {
        Intrinsics.checkNotNullParameter(searchFragment, "searchFragment");
        this.LIZ = searchFragment;
    }

    @Override // X.InterfaceC1178390gf4
    public final void LIZJ(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        FragmentActivity activity = this.LIZ.getActivity();
        if (activity != null) {
            if (SearchAmbientRefactorAB.LIZ()) {
                C893090Yu0.LIZ(activity).el1();
            } else {
                int i = ScrollHeadBgHelper.N;
                C893100Yu1.LIZ(activity).el1();
            }
        }
    }

    @Override // X.InterfaceC1178390gf4
    public final void LJFF(int i, TabFeedModel tabFeedModel, String tabType, SearchBackgroundConfig searchBackgroundConfig) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        if (searchBackgroundConfig != null) {
            searchBackgroundConfig.setECSearch(true);
        }
        try {
            if (SearchAmbientRefactorAB.LIZ()) {
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null) {
                    TabInfo tabInfo = new TabInfo(i, true, false, false);
                    tabInfo.LJ = tabFeedModel;
                    C0ZIQ.LIZ(activity, "goods").lw(new AmbientBindParams(activity, tabInfo, searchBackgroundConfig, new AmbientClientConfig(false, AFLambdaS353S0000000_1.get$arr$(133), 63), (SearchImmersiveConfig) null, false, 112));
                    return;
                }
                return;
            }
            TabInfo tabInfo2 = new TabInfo(i, true, false, false);
            FragmentActivity activity2 = this.LIZ.getActivity();
            if (activity2 != null) {
                C0ZIJ.LIZIZ(activity2).tR(activity2, null, searchBackgroundConfig, tabInfo2, false, true, null, true);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.pro4.HybridSearchAmbientProviderImpl", "bindBgConfig", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "电商搜索结果页背景氛围色 加载异常");
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0gYu] */
    @Override // X.InterfaceC1178390gf4
    public final void LIZ(boolean z, int i, SearchBackgroundConfig searchBackgroundConfig, FrameLayout frameLayout, FrameLayout frameLayout2, final InterfaceC1174560gYt interfaceC1174560gYt) {
        InterfaceC1177480gdb interfaceC1177480gdb;
        SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperTl1;
        FragmentActivity activity = this.LIZ.getActivity();
        if (activity != null && z && !SearchAmbientRefactorAB.LIZ()) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new InterfaceC1177480gdb(interfaceC1174560gYt) { // from class: X.0gYu
                    public final InterfaceC1174560gYt a;

                    @Override // X.InterfaceC1177480gdb
                    public final int A10() {
                        return 0;
                    }

                    @Override // X.InterfaceC1177480gdb
                    public final int CP(int i2) {
                        return 0;
                    }

                    @Override // X.InterfaceC1177480gdb
                    public final void Xb1(View view) {
                    }

                    @Override // X.InterfaceC1177480gdb
                    public final void ZU0() {
                    }

                    @Override // X.InterfaceC1177480gdb
                    public final void co0() {
                    }

                    @Override // X.InterfaceC1177480gdb
                    public final int ge() {
                        return 0;
                    }

                    @Override // X.InterfaceC1177480gdb
                    public final int mQ0() {
                        return 0;
                    }

                    @Override // X.InterfaceC1177480gdb
                    public final void rW0(RecyclerView recyclerView, AppBarLayout appBarLayout) {
                        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                        Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
                    }

                    @Override // X.InterfaceC1177480gdb
                    public final DoubleBallSwipeRefreshLayout refreshLayout() {
                        return null;
                    }

                    @Override // X.InterfaceC1177480gdb
                    public final boolean z20() {
                        return false;
                    }

                    @Override // X.InterfaceC1177480gdb
                    public final View zW() {
                        return null;
                    }

                    @Override // X.InterfaceC1177480gdb
                    public final void PV() {
                        Va();
                    }

                    @Override // X.InterfaceC1177480gdb
                    public final void Va() {
                        InterfaceC1174560gYt interfaceC1174560gYt2 = this.a;
                        if (interfaceC1174560gYt2 != null) {
                            interfaceC1174560gYt2.Va();
                        }
                    }

                    @Override // X.InterfaceC1177480gdb
                    public final void release() {
                        InterfaceC1174560gYt interfaceC1174560gYt2 = this.a;
                        if (interfaceC1174560gYt2 != null) {
                            interfaceC1174560gYt2.release();
                        }
                    }

                    @Override // X.InterfaceC1177480gdb
                    public final void reset() {
                        InterfaceC1174560gYt interfaceC1174560gYt2 = this.a;
                        if (interfaceC1174560gYt2 != null) {
                            interfaceC1174560gYt2.reset();
                        }
                    }

                    @Override // X.InterfaceC1177480gdb
                    public final AppBarLayout Pa() {
                        InterfaceC1174560gYt interfaceC1174560gYt2 = this.a;
                        if (interfaceC1174560gYt2 != null) {
                            return interfaceC1174560gYt2.Pa();
                        }
                        return null;
                    }

                    @Override // X.InterfaceC1177480gdb
                    public final int Zf() {
                        InterfaceC1174560gYt interfaceC1174560gYt2 = this.a;
                        if (interfaceC1174560gYt2 != null) {
                            return interfaceC1174560gYt2.Zf();
                        }
                        return 0;
                    }

                    @Override // X.InterfaceC1177480gdb
                    public final int ra() {
                        InterfaceC1174560gYt interfaceC1174560gYt2 = this.a;
                        if (interfaceC1174560gYt2 != null) {
                            return interfaceC1174560gYt2.ra();
                        }
                        return 0;
                    }

                    {
                        this.a = interfaceC1174560gYt;
                    }

                    @Override // X.InterfaceC1177480gdb
                    public final void Gg(Set<InterfaceC1177850geC> mScrollViews) {
                        Intrinsics.checkNotNullParameter(mScrollViews, "mScrollViews");
                        InterfaceC1174560gYt interfaceC1174560gYt2 = this.a;
                        if (interfaceC1174560gYt2 != null) {
                            interfaceC1174560gYt2.Gg(mScrollViews);
                        }
                    }

                    @Override // X.InterfaceC1177480gdb
                    public final void Ye(InterfaceC901630ZIo scrollListener) {
                        Intrinsics.checkNotNullParameter(scrollListener, "scrollListener");
                        InterfaceC1174560gYt interfaceC1174560gYt2 = this.a;
                        if (interfaceC1174560gYt2 != null) {
                            interfaceC1174560gYt2.Ye(scrollListener);
                        }
                    }

                    @Override // X.InterfaceC1177480gdb
                    public final void ng(InterfaceC901630ZIo scrollListener) {
                        Intrinsics.checkNotNullParameter(scrollListener, "scrollListener");
                        InterfaceC1174560gYt interfaceC1174560gYt2 = this.a;
                        if (interfaceC1174560gYt2 != null) {
                            interfaceC1174560gYt2.ng(scrollListener);
                        }
                    }

                    @Override // X.InterfaceC1177480gdb
                    public final void x6(InterfaceC1177850geC scrollViewHolder) {
                        Intrinsics.checkNotNullParameter(scrollViewHolder, "scrollViewHolder");
                        InterfaceC1174560gYt interfaceC1174560gYt2 = this.a;
                        if (interfaceC1174560gYt2 != null) {
                            interfaceC1174560gYt2.x6(scrollViewHolder);
                        }
                    }

                    @Override // X.InterfaceC1177480gdb
                    public final int oh(int i2, int i3) {
                        if (i3 > 0) {
                            i3--;
                        }
                        InterfaceC1174560gYt interfaceC1174560gYt2 = this.a;
                        if (interfaceC1174560gYt2 != null && interfaceC1174560gYt2.oF()) {
                            InterfaceC1174560gYt interfaceC1174560gYt3 = this.a;
                            if (interfaceC1174560gYt3 == null) {
                                return 0;
                            }
                            return interfaceC1174560gYt3.ie1();
                        }
                        InterfaceC1174560gYt interfaceC1174560gYt4 = this.a;
                        if (interfaceC1174560gYt4 == null) {
                            return 0;
                        }
                        return interfaceC1174560gYt4.oh(i2, i3);
                    }
                };
            }
            ScrollBackgroundManager scrollBackgroundManagerLIZIZ = C0ZIJ.LIZIZ(activity);
            C1174570gYu c1174570gYu = this.LIZIZ;
            if (c1174570gYu != null) {
                scrollBackgroundManagerLIZIZ.bl1(activity, c1174570gYu);
            }
            ScrollHeadBgHelper scrollHeadBgHelper = scrollBackgroundManagerLIZIZ.e;
            if (scrollHeadBgHelper != null && (searchBoxHeaderAmbientHelperTl1 = scrollHeadBgHelper.tl1()) != null) {
                searchBoxHeaderAmbientHelperTl1.LIZIZ = frameLayout;
                searchBoxHeaderAmbientHelperTl1.LIZJ = frameLayout2;
            }
            ScrollHeadBgHelper scrollHeadBgHelper2 = scrollBackgroundManagerLIZIZ.e;
            if (scrollHeadBgHelper2 != null) {
                scrollHeadBgHelper2.wl1(new TabInfo(i, true, false, false));
            }
            scrollBackgroundManagerLIZIZ.tR(activity, null, searchBackgroundConfig, new TabInfo(i, true, false, false), false, true, null, false);
            ScrollHeadBgHelper scrollHeadBgHelper3 = scrollBackgroundManagerLIZIZ.e;
            if (scrollHeadBgHelper3 != null && (interfaceC1177480gdb = scrollHeadBgHelper3.i) != null) {
                interfaceC1177480gdb.Va();
            }
        }
    }
}
