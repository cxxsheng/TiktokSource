package com.bytedance.locallife.aweme.groupon.container.impl.components;

import X.AbstractC981210bX2;
import X.C507210Jo4;
import X.C976310bP8;
import X.C980760bWJ;
import X.C981590bXe;
import X.C981610bXg;
import X.C981620bXh;
import X.C981910bYA;
import X.C984610bcW;
import X.InterfaceC1001020c2z;
import X.InterfaceC973680bKt;
import X.InterfaceC980940bWb;
import X.InterfaceC981650bXk;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basic.ui.AppCompatAppBarBehavior;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2MultiTabComponent;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.NearbyC2HomepageRequestViewModel;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.c2feed.monitor.NearbyFeedDurationMgr;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2MultiTabComponent extends AbstractC981210bX2 {
    public AppBarLayout i;
    public ViewGroup j;
    public FeedSwipeRefreshLayout k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public NearbyC2HomepageRequestViewModel f7948m;
    public AppBarStateChangeListener.State n;
    public boolean o;
    public final C984610bcW p;
    public int q;
    public final C981590bXe r;
    public final C981610bXg s;

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroyView() {
        InterfaceC981650bXk interfaceC981650bXkLIZ;
        super.onDestroyView();
        AppBarLayout appBarLayout = this.i;
        if (appBarLayout != null) {
            appBarLayout.removeOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this.r);
        }
        InterfaceC973680bKt interfaceC973680bKt = this.a;
        if (interfaceC973680bKt != null && (interfaceC981650bXkLIZ = interfaceC973680bKt.LIZ()) != null) {
            interfaceC981650bXkLIZ.LIZIZ(this.s);
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC989880bl1
    public final void LJI(View view) {
        InterfaceC981650bXk interfaceC981650bXkLIZ;
        InterfaceC973680bKt interfaceC973680bKt = this.a;
        if (interfaceC973680bKt != null && (interfaceC981650bXkLIZ = interfaceC973680bKt.LIZ()) != null) {
            interfaceC981650bXkLIZ.LIZLLL(this.s);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0bXe] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0bXg] */
    public NearbyC2MultiTabComponent(final InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.n = AppBarStateChangeListener.State.EXPANDED;
        this.p = C976310bP8.LIZ(this.c);
        this.r = new AppBarStateChangeListener() { // from class: X.0bXe
            @Override // com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener, com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                boolean z;
                InterfaceC973680bKt interfaceC973680bKt;
                NearbyContainerViewModel nearbyContainerViewModelLJII;
                MutableLiveData<Boolean> mutableLiveDataIsAppbarLayoutNotCollapsed;
                Boolean value;
                InterfaceC981650bXk interfaceC981650bXkLIZ;
                AppBarStateChangeListener appBarStateChangeListenerLJII;
                NearbyContainerViewModel nearbyContainerViewModelLJII2;
                MutableLiveData<Boolean> mutableLiveDataIsAppbarLayoutNotCollapsed2;
                NearbyContainerViewModel nearbyContainerViewModelLJII3;
                MutableLiveData<Boolean> mutableLiveDataIsAppbarLayoutNotCollapsed3;
                NearbyContainerViewModel nearbyContainerViewModelLJII4;
                MutableLiveData<Integer> appBarVerticalOffset;
                Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
                super.onOffsetChanged(appBarLayout, i);
                this.b.q = Math.abs(i);
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                InterfaceC973680bKt interfaceC973680bKt2 = nearbyC2Context;
                if (interfaceC973680bKt2 != null && (nearbyContainerViewModelLJII4 = interfaceC973680bKt2.LJII()) != null && (appBarVerticalOffset = nearbyContainerViewModelLJII4.getAppBarVerticalOffset()) != null) {
                    C635702Tg.LIZ(appBarVerticalOffset, Integer.valueOf(i));
                }
                if (Math.abs(i) < totalScrollRange) {
                    z = true;
                } else {
                    z = false;
                }
                InterfaceC973680bKt interfaceC973680bKt3 = nearbyC2Context;
                if ((interfaceC973680bKt3 == null || (nearbyContainerViewModelLJII3 = interfaceC973680bKt3.LJII()) == null || (mutableLiveDataIsAppbarLayoutNotCollapsed3 = nearbyContainerViewModelLJII3.isAppbarLayoutNotCollapsed()) == null || !Intrinsics.areEqual(mutableLiveDataIsAppbarLayoutNotCollapsed3.getValue(), Boolean.valueOf(z))) && (interfaceC973680bKt = nearbyC2Context) != null && (nearbyContainerViewModelLJII = interfaceC973680bKt.LJII()) != null && (mutableLiveDataIsAppbarLayoutNotCollapsed = nearbyContainerViewModelLJII.isAppbarLayoutNotCollapsed()) != null) {
                    mutableLiveDataIsAppbarLayoutNotCollapsed.setValue(Boolean.valueOf(z));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" verticalOffset: ");
                sb.append(i);
                sb.append("  isAppbarLayoutNotCollapsed: ");
                InterfaceC973680bKt interfaceC973680bKt4 = nearbyC2Context;
                if (interfaceC973680bKt4 != null && (nearbyContainerViewModelLJII2 = interfaceC973680bKt4.LJII()) != null && (mutableLiveDataIsAppbarLayoutNotCollapsed2 = nearbyContainerViewModelLJII2.isAppbarLayoutNotCollapsed()) != null) {
                    value = mutableLiveDataIsAppbarLayoutNotCollapsed2.getValue();
                } else {
                    value = null;
                }
                sb.append(value);
                CrashlyticsWrapper.log("MultiTabComponent", StringBuilderCache.release(sb));
                InterfaceC973680bKt interfaceC973680bKt5 = nearbyC2Context;
                if (interfaceC973680bKt5 != null && (interfaceC981650bXkLIZ = interfaceC973680bKt5.LIZ()) != null && (appBarStateChangeListenerLJII = interfaceC981650bXkLIZ.LJII()) != null) {
                    appBarStateChangeListenerLJII.onOffsetChanged(appBarLayout, i);
                }
            }

            @Override // com.bytedance.locallife.aweme.groupon.container.api.AppBarStateChangeListener
            public final void LIZ(AppBarLayout appBarLayout, AppBarStateChangeListener.State state, int i) throws Resources.NotFoundException {
                Resources resources;
                InterfaceC981650bXk interfaceC981650bXkLIZ;
                InterfaceC981130bWu interfaceC981130bWuLJ;
                Resources resources2;
                InterfaceC981650bXk interfaceC981650bXkLIZ2;
                InterfaceC981130bWu interfaceC981130bWuLJ2;
                boolean z;
                Resources resources3;
                InterfaceC981650bXk interfaceC981650bXkLIZ3;
                InterfaceC981130bWu interfaceC981130bWuLJ3;
                Intrinsics.checkNotNullParameter(state, "state");
                int i2 = C981600bXf.LIZ[state.ordinal()];
                int totalScrollRange = 0;
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.b.k;
                            if (feedSwipeRefreshLayout != null) {
                                feedSwipeRefreshLayout.setCanTouch(false);
                            }
                            InterfaceC973680bKt interfaceC973680bKt = nearbyC2Context;
                            if (interfaceC973680bKt != null && (interfaceC981650bXkLIZ3 = interfaceC973680bKt.LIZ()) != null && (interfaceC981130bWuLJ3 = interfaceC981650bXkLIZ3.LJ()) != null) {
                                interfaceC981130bWuLJ3.LJIIIZ(-i, true, false);
                            }
                            C972830bJW<NearbyFeedDurationMgr> c972830bJW = NearbyFeedDurationMgr.LJIILL;
                            NearbyFeedDurationMgr nearbyFeedDurationMgrLIZ = C979890bUu.LIZ(this.b.e);
                            if (nearbyFeedDurationMgrLIZ != null) {
                                nearbyFeedDurationMgrLIZ.LJIILIIL = Math.abs(i);
                            }
                            NearbyC2MultiTabComponent nearbyC2MultiTabComponent = this.b;
                            if (nearbyC2MultiTabComponent.n != AppBarStateChangeListener.State.IDLE) {
                                Context contextLJIILIIL = nearbyC2MultiTabComponent.LJIILIIL();
                                if (contextLJIILIIL != null && (resources3 = contextLJIILIIL.getResources()) != null) {
                                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources3, R.color.transparent);
                                    ViewGroup viewGroup = this.b.j;
                                    if (viewGroup != null) {
                                        viewGroup.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                                    }
                                }
                                this.b.n = state;
                                return;
                            }
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    NearbyC2MultiTabComponent nearbyC2MultiTabComponent2 = this.b;
                    nearbyC2MultiTabComponent2.n = state;
                    FeedSwipeRefreshLayout feedSwipeRefreshLayout2 = nearbyC2MultiTabComponent2.k;
                    if (feedSwipeRefreshLayout2 != null) {
                        feedSwipeRefreshLayout2.setCanTouch(false);
                    }
                    InterfaceC973680bKt interfaceC973680bKt2 = nearbyC2Context;
                    if (interfaceC973680bKt2 != null && (interfaceC981650bXkLIZ2 = interfaceC973680bKt2.LIZ()) != null && (interfaceC981130bWuLJ2 = interfaceC981650bXkLIZ2.LJ()) != null) {
                        int i3 = -i;
                        NearbyC2HomepageRequestViewModel nearbyC2HomepageRequestViewModel = this.b.f7948m;
                        if (nearbyC2HomepageRequestViewModel != null && nearbyC2HomepageRequestViewModel.q == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        interfaceC981130bWuLJ2.LJIIIZ(i3, true, !z);
                    }
                    Context contextLJIILIIL2 = this.b.LJIILIIL();
                    if (contextLJIILIIL2 != null && (resources2 = contextLJIILIIL2.getResources()) != null) {
                        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources2, R.color.white);
                        ViewGroup viewGroup2 = this.b.j;
                        if (viewGroup2 != null) {
                            viewGroup2.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                        }
                    }
                    C972830bJW<NearbyFeedDurationMgr> c972830bJW2 = NearbyFeedDurationMgr.LJIILL;
                    NearbyFeedDurationMgr nearbyFeedDurationMgrLIZ2 = C979890bUu.LIZ(this.b.e);
                    if (nearbyFeedDurationMgrLIZ2 == null) {
                        return;
                    }
                    if (appBarLayout != null) {
                        totalScrollRange = appBarLayout.getTotalScrollRange();
                    }
                    nearbyFeedDurationMgrLIZ2.LJIILIIL = totalScrollRange;
                    return;
                }
                NearbyC2MultiTabComponent nearbyC2MultiTabComponent3 = this.b;
                nearbyC2MultiTabComponent3.n = state;
                FeedSwipeRefreshLayout feedSwipeRefreshLayout3 = nearbyC2MultiTabComponent3.k;
                if (feedSwipeRefreshLayout3 != null) {
                    feedSwipeRefreshLayout3.setCanTouch(true);
                }
                InterfaceC973680bKt interfaceC973680bKt3 = nearbyC2Context;
                if (interfaceC973680bKt3 != null && (interfaceC981650bXkLIZ = interfaceC973680bKt3.LIZ()) != null && (interfaceC981130bWuLJ = interfaceC981650bXkLIZ.LJ()) != null) {
                    interfaceC981130bWuLJ.LJIIIZ(0, true, false);
                }
                Context contextLJIILIIL3 = this.b.LJIILIIL();
                if (contextLJIILIIL3 != null && (resources = contextLJIILIIL3.getResources()) != null) {
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.transparent);
                    ViewGroup viewGroup3 = this.b.j;
                    if (viewGroup3 != null) {
                        viewGroup3.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor3);
                    }
                }
                C972830bJW<NearbyFeedDurationMgr> c972830bJW3 = NearbyFeedDurationMgr.LJIILL;
                NearbyFeedDurationMgr nearbyFeedDurationMgrLIZ3 = C979890bUu.LIZ(this.b.e);
                if (nearbyFeedDurationMgrLIZ3 == null) {
                    return;
                }
                nearbyFeedDurationMgrLIZ3.LJIILIIL = 0;
            }
        };
        this.s = new C981620bXh() { // from class: X.0bXg
            @Override // X.C981620bXh, androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                InterfaceC973680bKt interfaceC973680bKt;
                InterfaceC981650bXk interfaceC981650bXkLIZ;
                InterfaceC981130bWu interfaceC981130bWuLJ;
                InterfaceC973680bKt interfaceC973680bKt2;
                NearbyContainerViewModel nearbyContainerViewModelLJII;
                MutableLiveData<Boolean> mutableLiveDataIsAppbarLayoutNotCollapsed;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, i, i2);
                if ((this.a.n == AppBarStateChangeListener.State.COLLAPSED || ((interfaceC973680bKt2 = nearbyC2Context) != null && (nearbyContainerViewModelLJII = interfaceC973680bKt2.LJII()) != null && (mutableLiveDataIsAppbarLayoutNotCollapsed = nearbyContainerViewModelLJII.isAppbarLayoutNotCollapsed()) != null && Intrinsics.areEqual(mutableLiveDataIsAppbarLayoutNotCollapsed.getValue(), Boolean.FALSE))) && (interfaceC973680bKt = nearbyC2Context) != null && (interfaceC981650bXkLIZ = interfaceC973680bKt.LIZ()) != null && (interfaceC981130bWuLJ = interfaceC981650bXkLIZ.LJ()) != null) {
                    interfaceC981130bWuLJ.LJIIIZ(recyclerView.computeVerticalScrollOffset() + this.a.q, false, false);
                }
            }
        };
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        MutableLiveData mutableLiveData;
        NearbyContainerViewModel nearbyContainerViewModelLJII;
        MutableLiveData<Integer> setAppbarLayoutOffset;
        AppCompatAppBarBehavior appCompatAppBarBehavior;
        CoordinatorLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AppBarLayout appBarLayout = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a06);
        this.i = appBarLayout;
        CoordinatorLayout.Behavior behavior = null;
        if (appBarLayout != null) {
            layoutParams = appBarLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
            behavior = layoutParams2.getBehavior();
        }
        if ((behavior instanceof AppCompatAppBarBehavior) && (appCompatAppBarBehavior = (AppCompatAppBarBehavior) behavior) != null) {
            ((ArrayList) appCompatAppBarBehavior.d).add(new InterfaceC1001020c2z() { // from class: X.0bXm
                @Override // X.InterfaceC1001020c2z
                public final void LIZ(boolean z) {
                    NearbyContainerViewModel nearbyContainerViewModelLJII2;
                    MutableLiveData<Boolean> mutableLiveDataIsAppBarHeaderTouchScrolling;
                    InterfaceC973680bKt interfaceC973680bKt = this.LIZ.a;
                    if (interfaceC973680bKt != null && (nearbyContainerViewModelLJII2 = interfaceC973680bKt.LJII()) != null && (mutableLiveDataIsAppBarHeaderTouchScrolling = nearbyContainerViewModelLJII2.isAppBarHeaderTouchScrolling()) != null) {
                        C635702Tg.LIZ(mutableLiveDataIsAppBarHeaderTouchScrolling, Boolean.valueOf(z));
                    }
                }

                @Override // X.InterfaceC1001020c2z
                public final void LIZJ(float f, int i) {
                    String str;
                    String str2;
                    String str3;
                    String str4;
                    Map<String, String> mapJe;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" direction ");
                    sb.append(i);
                    sb.append(" distance ");
                    sb.append(f);
                    CrashlyticsWrapper.log("MultiTabComponent", StringBuilderCache.release(sb));
                    Pair[] pairArr = new Pair[9];
                    pairArr[0] = TuplesKt.to("enter_from", C979750bUg.LJIIJ(this.LIZ.e));
                    pairArr[1] = TuplesKt.to("life_homepage_fresh_type", C997300bwz.LIZIZ(this.LIZ.e));
                    pairArr[2] = TuplesKt.to("sliding_distance", String.valueOf((int) Math.ceil(Math.abs(f))));
                    if (i == 1) {
                        str = "up";
                    } else {
                        str = "down";
                    }
                    pairArr[3] = TuplesKt.to("slide_action_type", str);
                    if (this.LIZ.o) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    pairArr[4] = TuplesKt.to("is_tip_show", str2);
                    pairArr[5] = TuplesKt.to("area", "diamond");
                    C980760bWJ c980760bWJ = (C980760bWJ) this.LIZ.a.LIZJ(C980760bWJ.class);
                    String strLJIIIIZZ = null;
                    if (c980760bWJ != null) {
                        str3 = c980760bWJ.b;
                    } else {
                        str3 = null;
                    }
                    pairArr[6] = TuplesKt.to("groupon_session_id", str3);
                    C980760bWJ c980760bWJ2 = (C980760bWJ) this.LIZ.a.LIZJ(C980760bWJ.class);
                    if (c980760bWJ2 != null) {
                        str4 = c980760bWJ2.c;
                    } else {
                        str4 = null;
                    }
                    pairArr[7] = TuplesKt.to("fresh_session_id", str4);
                    C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
                    NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.LIZ.e);
                    if (nearbyC2FmpManagerLIZIZ != null) {
                        strLJIIIIZZ = nearbyC2FmpManagerLIZIZ.LJIIIIZZ();
                    }
                    pairArr[8] = TuplesKt.to("cache_mode", strLJIIIIZZ);
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    NearbyC2MultiTabComponent nearbyC2MultiTabComponent = this.LIZ;
                    InterfaceC980900bWX interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(nearbyC2MultiTabComponent.a);
                    if (interfaceC980900bWXLIZ != null && (mapJe = interfaceC980900bWXLIZ.Je()) != null) {
                        mapMutableMapOf.putAll(mapJe);
                    }
                    HashMap map = new HashMap();
                    C975230bNO.LIZ(map, nearbyC2MultiTabComponent.e);
                    mapMutableMapOf.putAll(map);
                    mapMutableMapOf.put("life_extra_info", C987290bgq.LIZIZ(nearbyC2MultiTabComponent.e));
                    C1002310c54.LIZJ("life_fresh_dual_slide", mapMutableMapOf);
                    this.LIZ.o = false;
                }

                @Override // X.InterfaceC1001020c2z
                public final void LIZIZ(CoordinatorLayout coordinatorLayout, AppBarLayout abl, View target) {
                    MutableLiveData<Boolean> mutableLiveData2;
                    Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
                    Intrinsics.checkNotNullParameter(abl, "abl");
                    Intrinsics.checkNotNullParameter(target, "target");
                    C984610bcW c984610bcW = this.LIZ.p;
                    if (c984610bcW != null && (mutableLiveData2 = c984610bcW.c) != null) {
                        mutableLiveData2.setValue(Boolean.TRUE);
                    }
                }
            });
        }
        this.j = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wn6);
        AppBarLayout appBarLayout2 = this.i;
        if (appBarLayout2 != null) {
            appBarLayout2.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this.r);
        }
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pmx);
        this.k = (FeedSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i25);
        InterfaceC973680bKt interfaceC973680bKt = this.a;
        if (interfaceC973680bKt != null && (nearbyContainerViewModelLJII = interfaceC973680bKt.LJII()) != null && (setAppbarLayoutOffset = nearbyContainerViewModelLJII.getSetAppbarLayoutOffset()) != null) {
            setAppbarLayoutOffset.observe(this.c, new C507210Jo4(new ALambdaS907S0100000_23(this, 132)));
        }
        this.f7948m = C981910bYA.LIZ(this.c, this.e);
        C980760bWJ c980760bWJ = (C980760bWJ) this.a.LIZJ(C980760bWJ.class);
        if (c980760bWJ != null && (mutableLiveData = c980760bWJ.g) != null) {
            mutableLiveData.observe(this.c, new C507210Jo4(new ALambdaS907S0100000_23(this, 133)));
        }
    }
}
