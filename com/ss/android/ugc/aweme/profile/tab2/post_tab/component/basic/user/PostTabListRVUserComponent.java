package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.user;

import X.C039G;
import X.C098S;
import X.C0O4K;
import X.C10ME;
import X.C10NH;
import X.C10UV;
import X.C1100704Cc;
import X.C14F5;
import X.C19288310Ri;
import X.C19291410Sn;
import X.C19293210Tf;
import X.C19348710g6;
import X.C19361310i8;
import X.C19408010pf;
import X.C19408410pj;
import X.C1DZ7;
import X.C214800lT;
import X.C21629419e5;
import X.C2261961DYp;
import X.C2262381Da5;
import X.C2262431DaA;
import X.C2262741Daf;
import X.C2262751Dag;
import X.C2262761Dah;
import X.C2262931Day;
import X.InterfaceC19288210Rh;
import X.InterfaceC2262711Dac;
import X.InterfaceC2262811Dam;
import X.InterfaceC2262851Daq;
import X.InterfaceC2262951Db0;
import X.InterfaceC2263131DbI;
import X.InterfaceC2263171DbM;
import X.InterfaceC2263271DbW;
import X.InterfaceC2263351Dbe;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Objects;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.cardentry.CardEntryManager;
import com.ss.android.ugc.aweme.profile.experiment.ProfileCoverDiggTintExp;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNestedScrollOptExp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.settings.ProfilePostEmptyLoadMoreLoadingFix;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab.locateaweme.PostLocateAwemePresenter;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab.presenter.RecyclerViewPresenter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListActionComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent;
import com.ss.android.ugc.aweme.profile.util.SmartPostLoadCntHelper;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;

/* loaded from: classes44.dex */
public final class PostTabListRVUserComponent extends PostTabListRVComponent {
    public static final /* synthetic */ Collection x;
    public boolean w;

    static {
        ArrayList arrayList = new ArrayList(1);
        x = arrayList;
        arrayList.add(new C0O4K(301, 100, TabPageState.CLEAR_DATA, false, "onClearData"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent, com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, tabPageState, bundle, c039g, z);
        if (i == 301) {
            LJJIIJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostTabListRVUserComponent";
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent, com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return C1100704Cc.LIZ(PostTabListRVComponent.v, x);
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent
    public final void initAdapter() {
        super.initAdapter();
        PostLocateAwemePresenter postLocateAwemePresenterCe1 = ce1();
        if (postLocateAwemePresenterCe1 != null) {
            postLocateAwemePresenterCe1.LJII = this.k;
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent
    public final void initListView() {
        super.initListView();
        PostLocateAwemePresenter postLocateAwemePresenterCe1 = ce1();
        if (postLocateAwemePresenterCe1 != null) {
            postLocateAwemePresenterCe1.LJIIIIZZ = this.j;
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent, X.InterfaceC2262521DaJ
    public final void Ax0() {
        PostAwemeAdapter postAwemeAdapter;
        super.Ax0();
        if (LJIIZILJ() != null && (postAwemeAdapter = this.k) != null && !Objects.equal(postAwemeAdapter.C1, null)) {
            postAwemeAdapter.y2 = true;
            postAwemeAdapter.C1 = null;
            postAwemeAdapter.setShowFooter(true);
            postAwemeAdapter.LLZZZZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent, X.InterfaceC2262521DaJ
    public final void Yg() {
        boolean z;
        DmtStatusView dmtStatusView;
        PostAwemeAdapter postAwemeAdapter = this.k;
        if (postAwemeAdapter != null) {
            Room room = postAwemeAdapter.Q;
            if (room != null) {
                z = true;
            } else {
                z = false;
            }
            if (room != null) {
                postAwemeAdapter.y2 = true;
                postAwemeAdapter.Q = null;
                postAwemeAdapter.LLZZZZ();
            }
            C10NH c10nh = this.f11874m;
            if (c10nh != null && (dmtStatusView = c10nh.LIZ) != null && dmtStatusView.hasLoadSuccess() && z && isEmpty()) {
                showLoadEmpty();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent, X.InterfaceC2262521DaJ
    public final void showLoadMoreLoading() {
        Boolean boolValueOf;
        InterfaceC2262711Dac interfaceC2262711DacIM0;
        if (((Boolean) ProfilePostEmptyLoadMoreLoadingFix.LIZ.getValue()).booleanValue()) {
            AbsPostAwemeModel absPostAwemeModelOT = oT();
            if (absPostAwemeModelOT != null) {
                boolValueOf = Boolean.valueOf(absPostAwemeModelOT.isDataEmpty());
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZIZ(boolValueOf)) {
                if (isViewValid() && (interfaceC2262711DacIM0 = IM0()) != null) {
                    interfaceC2262711DacIM0.showLoading();
                    return;
                }
                return;
            }
        }
        super.showLoadMoreLoading();
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent, X.InterfaceC2262521DaJ
    public final void showLoadEmpty() {
        Collection collection;
        super.showLoadEmpty();
        PostAwemeAdapter postAwemeAdapter = this.k;
        User user = null;
        if (postAwemeAdapter != null) {
            collection = postAwemeAdapter.mItems;
        } else {
            collection = null;
        }
        if (!CollectionUtils.isEmpty(collection)) {
            PandaLog.LIZLLL("PostTabFragment2TAG", "showLoadEmpty() clearData()");
            PostAwemeAdapter postAwemeAdapter2 = this.k;
            if (postAwemeAdapter2 != null) {
                postAwemeAdapter2.clearData();
            }
        }
        AbsPostAwemeModel absPostAwemeModelOT = oT();
        InterfaceC2263271DbW interfaceC2263271DbW = (InterfaceC2263271DbW) LIZJ(InterfaceC2263271DbW.class);
        if (interfaceC2263271DbW != null && interfaceC2263271DbW.Bk()) {
            C10NH c10nh = this.f11874m;
            if (c10nh != null) {
                c10nh.LIZIZ();
            }
            interfaceC2263271DbW.X1();
            return;
        }
        PostAwemeAdapter postAwemeAdapter3 = this.k;
        if (postAwemeAdapter3 != null && postAwemeAdapter3.Q != null) {
            PandaLog.LIZLLL("PostTabFragment2TAG", "showLoadEmpty() hideAllStatusView() 2");
            C10NH c10nh2 = this.f11874m;
            if (c10nh2 == null) {
                return;
            }
            c10nh2.LIZIZ();
            return;
        }
        if (absPostAwemeModelOT == null || absPostAwemeModelOT.isHasMore()) {
            return;
        }
        showEmptyView();
        InterfaceC19288210Rh interfaceC19288210RhIZ0 = iZ0();
        if (interfaceC19288210RhIZ0 != null) {
            C2262741Daf c2262741DafLJJIFFI = LJJIFFI();
            if (c2262741DafLJJIFFI != null) {
                user = c2262741DafLJJIFFI.LIZ;
            }
            interfaceC19288210RhIZ0.LJFF(user);
        }
        PostAwemeAdapter postAwemeAdapter4 = this.k;
        if (postAwemeAdapter4 != null) {
            postAwemeAdapter4.setShowFooter(false);
        }
        PostAwemeAdapter postAwemeAdapter5 = this.k;
        if (postAwemeAdapter5 != null) {
            postAwemeAdapter5.notifyDataSetChanged();
        }
        InterfaceC19288210Rh interfaceC19288210RhIZ02 = iZ0();
        if (interfaceC19288210RhIZ02 == null) {
            return;
        }
        interfaceC19288210RhIZ02.LJ(LJJJ(), 0, true);
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent
    public final void LJJIIJ() {
        boolean z;
        boolean z2;
        ViewGroup.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        C10UV c10uv;
        int iLLZLLLL;
        Aweme aweme;
        this.w = false;
        PostAwemeAdapter postAwemeAdapter = this.k;
        if (postAwemeAdapter != null) {
            int iLLLZL = postAwemeAdapter.C2 - postAwemeAdapter.LLLZL();
            int iFindFirstVisibleItemPosition = this.j.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = this.j.findLastVisibleItemPosition();
            PostAwemeAdapter postAwemeAdapter2 = this.k;
            if (postAwemeAdapter2 != null) {
                iLLZLLLL = postAwemeAdapter2.LLZLLLL();
            } else {
                iLLZLLLL = 0;
            }
            C2262381Da5 c2262381Da5LJIIJ = LJIIJ();
            if (c2262381Da5LJIIJ != null) {
                aweme = c2262381Da5LJIIJ.LJII;
            } else {
                aweme = null;
            }
            SmartPostLoadCntHelper.LIZLLL(iLLZLLLL, iLLLZL, false, aweme, iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearData(), type is ");
        sb.append(LJJJ());
        sb.append(", mAwemeAdapter null is ");
        if (this.k == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1DZ7.LIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("clearData(), type is ");
        sb2.append(LJJJ());
        sb2.append(", mAwemeAdapter null is ");
        if (this.k == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb2.append(z2);
        PandaLog.LIZLLL("PostTabFragment2TAG", StringBuilderCache.release(sb2));
        InterfaceC2263131DbI interfaceC2263131DbI = (InterfaceC2263131DbI) LIZJ(InterfaceC2263131DbI.class);
        if (interfaceC2263131DbI != null) {
            interfaceC2263131DbI.BK0(null);
        }
        if (this.k == null) {
            return;
        }
        C2262381Da5 c2262381Da5LJIIJ2 = LJIIJ();
        if (c2262381Da5LJIIJ2 != null) {
            c2262381Da5LJIIJ2.LJJIJIIJI = -1L;
        }
        AbsPostAwemeModel absPostAwemeModelOT = oT();
        if (absPostAwemeModelOT != null) {
            absPostAwemeModelOT.LJIILIIL();
        }
        PostAwemeAdapter postAwemeAdapter3 = this.k;
        if (postAwemeAdapter3 != null) {
            postAwemeAdapter3.resetLoadMoreState();
        }
        PostAwemeAdapter postAwemeAdapter4 = this.k;
        if (postAwemeAdapter4 != null) {
            postAwemeAdapter4.clearData();
        }
        C10NH c10nh = this.f11874m;
        if (c10nh != null) {
            c10nh.LJI = false;
        }
        C2262381Da5 c2262381Da5LJIIJ3 = LJIIJ();
        if (c2262381Da5LJIIJ3 != null) {
            c2262381Da5LJIIJ3.LIZJ = true;
        }
        InterfaceC2262851Daq interfaceC2262851DaqLJJ = LJJ();
        if (interfaceC2262851DaqLJJ != null) {
            interfaceC2262851DaqLJJ.y4(0, false);
        }
        InterfaceC2263351Dbe interfaceC2263351Dbe = (InterfaceC2263351Dbe) LIZJ(InterfaceC2263351Dbe.class);
        if (interfaceC2263351Dbe != null) {
            interfaceC2263351Dbe.U60();
        }
        InterfaceC2262811Dam interfaceC2262811DamQK0 = QK0();
        if (interfaceC2262811DamQK0 != null) {
            interfaceC2262811DamQK0.tr0(null);
        }
        C10NH c10nh2 = this.f11874m;
        if (c10nh2 != null) {
            c10nh2.LIZIZ();
        }
        C2262761Dah c2262761DahLJIL = LJIL();
        if (c2262761DahLJIL != null && (c10uv = c2262761DahLJIL.LIZ) != null) {
            c10uv.setPinOnSticked(false);
        }
        RecyclerViewPresenter recyclerViewPresenter = this.j;
        if (recyclerViewPresenter.LIZLLL()) {
            ((StaggeredGridLayoutManager) recyclerViewPresenter.LJIJ.getValue()).setGapStrategy(2);
            RecyclerView recyclerView = recyclerViewPresenter.LIZIZ;
            if (recyclerView != null) {
                layoutParams = recyclerView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                if (layoutParams2 != null) {
                    layoutParams2.height = -2;
                }
            } else {
                layoutParams2 = null;
            }
            RecyclerView recyclerView2 = recyclerViewPresenter.LIZIZ;
            if (recyclerView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView2, layoutParams2);
            }
        }
        PostLocateAwemePresenter postLocateAwemePresenterCe1 = ce1();
        if (postLocateAwemePresenterCe1 != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("LocateAweme reset visibleState:");
            sb3.append(postLocateAwemePresenterCe1.LJIL);
            ALog.d("LocateAwemePresenter", StringBuilderCache.release(sb3));
            postLocateAwemePresenterCe1.LJJI = false;
            postLocateAwemePresenterCe1.LIZ();
            postLocateAwemePresenterCe1.LJJII = -1L;
            postLocateAwemePresenterCe1.LJJIIJZLJL = -1L;
            postLocateAwemePresenterCe1.LJJIII = false;
            postLocateAwemePresenterCe1.LJJIIJ(-1);
            postLocateAwemePresenterCe1.LJJIII(false);
            InterfaceC2262951Db0 interfaceC2262951Db0LJIIIZ = postLocateAwemePresenterCe1.LJIIIZ();
            if (interfaceC2262951Db0LJIIIZ != null) {
                interfaceC2262951Db0LJIIIZ.setOnClickListener(null);
            }
            postLocateAwemePresenterCe1.LJFF = null;
            postLocateAwemePresenterCe1.LJIILJJIL = false;
            postLocateAwemePresenterCe1.LJJIFFI = false;
            postLocateAwemePresenterCe1.LJIJI = false;
            postLocateAwemePresenterCe1.LJIIL = false;
            postLocateAwemePresenterCe1.LJJ = false;
            C2262381Da5 c2262381Da5LIZLLL = postLocateAwemePresenterCe1.LIZLLL();
            if (c2262381Da5LIZLLL != null) {
                c2262381Da5LIZLLL.LJJJJIZL = -1L;
            }
        }
        RecyclerView recyclerView3 = this.g;
        if (recyclerView3 != null) {
            recyclerView3.scrollToPosition(-1);
        }
        C2261961DYp c2261961DYp = this.r;
        if (c2261961DYp != null) {
            c2261961DYp.LJ.LIZLLL = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent, X.InterfaceC2263231DbS, X.InterfaceC2262521DaJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJILJILJ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.user.PostTabListRVUserComponent.LLJILJILJ():void");
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent
    public final void LJJIII(List<Aweme> list) {
        PostAwemeAdapter postAwemeAdapter = this.k;
        if (postAwemeAdapter != null) {
            postAwemeAdapter.setData(list);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent
    public final void LJJIIZI(C21629419e5 c21629419e5) {
        PostAwemeAdapter postAwemeAdapter;
        Collection collection;
        PostAwemeAdapter postAwemeAdapter2;
        List<T> list;
        Aweme aweme;
        C19408010pf c19408010pf;
        C19408410pj c19408410pjLIZIZ;
        Map<String, Object> map;
        if (c21629419e5 != null) {
            int i = c21629419e5.LIZ;
            String aid = null;
            if (i != 13) {
                if (i == 21) {
                    Object obj = c21629419e5.LIZIZ;
                    if (obj instanceof Aweme) {
                        aweme = (Aweme) obj;
                    } else {
                        aweme = null;
                    }
                    C19291410Sn c19291410SnLIZLLL = C19288310Ri.LIZLLL(this.b);
                    if (c19291410SnLIZLLL != null && (c19408010pf = (C19408010pf) c19291410SnLIZLLL.LIZIZ(C19408010pf.class)) != null) {
                        Pair[] pairArr = new Pair[2];
                        pairArr[0] = TuplesKt.to("PARAM_AWEME", aweme);
                        if (aweme != null) {
                            aid = aweme.getAid();
                        }
                        pairArr[1] = TuplesKt.to("PARAM_AWEME_ID", aid);
                        Map<? extends String, ? extends Object> params = MapsKt__MapsKt.mapOf(pairArr);
                        Intrinsics.checkNotNullParameter(params, "params");
                        CardEntryManager cardEntryManager = c19408010pf.h;
                        if (cardEntryManager != null && (c19408410pjLIZIZ = cardEntryManager.LIZIZ(1)) != null && (map = c19408410pjLIZIZ.LJ) != null) {
                            map.putAll(params);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (!ProfileCoverDiggTintExp.LIZ()) {
                return;
            }
            Object obj2 = c21629419e5.LIZIZ;
            if (!(obj2 instanceof String) || obj2 == null || (postAwemeAdapter = this.k) == null || (collection = postAwemeAdapter.mItems) == null) {
                return;
            }
            for (Object obj3 : collection) {
                if (Intrinsics.areEqual(((Aweme) obj3).getAid(), obj2)) {
                    if (obj3 == null || (postAwemeAdapter2 = this.k) == null || (list = postAwemeAdapter2.mItems) == 0) {
                        return;
                    }
                    int iIndexOf = list.indexOf(obj3);
                    PostAwemeAdapter postAwemeAdapter3 = this.k;
                    if (postAwemeAdapter3 == null) {
                        return;
                    }
                    postAwemeAdapter3.notifyItemChanged(iIndexOf + postAwemeAdapter3.LLLZL());
                    return;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent, X.InterfaceC2262521DaJ
    public final void gi1(List<? extends Aweme> list) {
        Aweme aweme;
        Boolean boolValueOf;
        Aweme aweme2;
        Aweme aweme3;
        Aweme aweme4;
        if (list != null && list.size() > 0) {
            C2262381Da5 c2262381Da5LJIIJ = LJIIJ();
            C19348710g6 c19348710g6 = null;
            if (c2262381Da5LJIIJ != null) {
                aweme = c2262381Da5LJIIJ.LJII;
            } else {
                aweme = null;
            }
            if (aweme != null) {
                C2262381Da5 c2262381Da5LJIIJ2 = LJIIJ();
                if (c2262381Da5LJIIJ2 != null && (aweme2 = c2262381Da5LJIIJ2.LJII) != null) {
                    if (aweme2.getMobParams() != null && TextUtils.equals(aweme2.getMobParams().get("is_outer_push"), ProfileManager.VERSION)) {
                        if (list != null) {
                            for (Aweme aweme5 : list) {
                                aweme5.appendMobParam("is_push_familiar_publishment", ProfileManager.VERSION);
                                aweme5.appendMobParam("gd_label", aweme2.getMobParams().get("gd_label"));
                                aweme5.appendMobParam("push_id", aweme2.getMobParams().get("push_id"));
                                LJJIJIIJI("push_familiar_video", aweme5, 39);
                            }
                            return;
                        }
                        return;
                    }
                    C2262381Da5 c2262381Da5LJIIJ3 = LJIIJ();
                    if (c2262381Da5LJIIJ3 != null && (aweme4 = c2262381Da5LJIIJ3.LJII) != null && aweme4.isFamiliar()) {
                        if (list != null) {
                            for (Aweme aweme6 : list) {
                                aweme6.appendMobParam("is_feed_familiar_publishment", ProfileManager.VERSION);
                                LJJIJIIJI("normal_familiar_video", aweme6, 20);
                            }
                            return;
                        }
                        return;
                    }
                    C2262381Da5 c2262381Da5LJIIJ4 = LJIIJ();
                    if (c2262381Da5LJIIJ4 != null && (aweme3 = c2262381Da5LJIIJ4.LJII) != null && aweme3.getAid() != null && RelationService.INSTANCE.isRecUserBigCard(aweme3) && list != null) {
                        for (Aweme aweme7 : list) {
                            aweme7.appendMobParam("is_from_recommend_card_publishment", ProfileManager.VERSION);
                            aweme7.appendMobParam("is_from_recommend_feed_large_card_publishment", ProfileManager.VERSION);
                            LJJIJIIJI("feed_rec_user_large_card", aweme7, 12);
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            C2262381Da5 c2262381Da5LJIIJ5 = LJIIJ();
            if (c2262381Da5LJIIJ5 != null) {
                boolValueOf = Boolean.valueOf(c2262381Da5LJIIJ5.LJJIJIL);
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZIZ(boolValueOf)) {
                C2262931Day c2262931DayLJIIL = LJIIL();
                if (c2262931DayLJIIL != null && c2262931DayLJIIL.LIZ != null) {
                    C2262931Day c2262931DayLJIIL2 = LJIIL();
                    if (c2262931DayLJIIL2 != null) {
                        c19348710g6 = c2262931DayLJIIL2.LIZ;
                    }
                    Intrinsics.checkNotNull(c19348710g6);
                    if (TextUtils.equals(c19348710g6.LJJI, "big_card")) {
                        Intrinsics.checkNotNull(list);
                        for (Aweme aweme8 : list) {
                            aweme8.appendMobParam("is_from_recommend_card_publishment", ProfileManager.VERSION);
                            aweme8.appendMobParam("is_from_recommend_feed_large_card_publishment", ProfileManager.VERSION);
                            LJJIJIIJI("feed_rec_user_large_card", aweme8, 12);
                        }
                        return;
                    }
                }
                Intrinsics.checkNotNull(list);
                for (Aweme aweme9 : list) {
                    aweme9.appendMobParam("is_from_recommend_card_publishment", ProfileManager.VERSION);
                    LJJIJIIJI("rec_user_card", aweme9, 12);
                }
            }
        }
    }

    public final void LJJIJIIJIL(int i, boolean z) {
        int iLJI;
        int spanCount = this.j.getSpanCount();
        int i2 = i % spanCount;
        PostLocateAwemePresenter postLocateAwemePresenterCe1 = ce1();
        if (postLocateAwemePresenterCe1 != null) {
            iLJI = postLocateAwemePresenterCe1.LJI();
            if (iLJI < 0) {
                return;
            }
        } else {
            iLJI = 0;
        }
        int i3 = (((spanCount * 2) - ((iLJI + 1) % spanCount)) - (spanCount - (i2 + 1))) % spanCount;
        if (z) {
            PostAwemeAdapter postAwemeAdapter = this.k;
            if (postAwemeAdapter != null) {
                postAwemeAdapter.h(i3);
                return;
            }
            return;
        }
        PostAwemeAdapter postAwemeAdapter2 = this.k;
        if (postAwemeAdapter2 == null) {
            return;
        }
        postAwemeAdapter2.p2 = i3;
        postAwemeAdapter2.y2 = true;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent, X.InterfaceC2262521DaJ
    public final void Zb(FeedItemList feedItemList, int i) {
        InterfaceC19288210Rh interfaceC19288210RhIZ0;
        boolean zIsEmpty;
        super.Zb(feedItemList, i);
        if (feedItemList != null) {
            PostLocateAwemePresenter postLocateAwemePresenterCe1 = ce1();
            if (postLocateAwemePresenterCe1 != null) {
                postLocateAwemePresenterCe1.LJJIIJ(postLocateAwemePresenterCe1.LIZIZ(postLocateAwemePresenterCe1.LJIIJJI()));
            }
            if (isViewValid() && this.k != null) {
                gi1(feedItemList.getItems());
            }
            if (ProfileNestedScrollOptExp.LIZ() && (interfaceC19288210RhIZ0 = iZ0()) != null) {
                int iLJJJ = LJJJ();
                List<Aweme> items = feedItemList.getItems();
                if (items != null) {
                    zIsEmpty = items.isEmpty();
                } else {
                    zIsEmpty = true;
                }
                interfaceC19288210RhIZ0.LJ(iLJJJ, 0, zIsEmpty);
            }
        }
    }

    public final void LJJIJIIJI(String str, Aweme aweme, int i) {
        int i2;
        String strRelease;
        Bundle arguments;
        if (!TextUtils.equals(str, "push_familiar_video") && !TextUtils.equals(str, "normal_familiar_video")) {
            if (TextUtils.equals(str, "feed_rec_user_large_card")) {
                if (TextUtils.equals(LJIILL(), "homepage_familiar")) {
                    strRelease = "122403";
                } else {
                    strRelease = "1213";
                }
            } else {
                Fragment fragment = this.b;
                Integer numValueOf = null;
                if (fragment != null && fragment.getArguments() != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    Fragment fragment2 = this.b;
                    if (fragment2 != null && (arguments = fragment2.getArguments()) != null) {
                        numValueOf = Integer.valueOf(arguments.getInt("follow_from_type_pre", 12));
                    }
                    sb.append(numValueOf);
                    sb.append("");
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = "0";
                }
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            if (TextUtils.equals(LJIILL(), "homepage_hot")) {
                i2 = 13;
            } else if (TextUtils.equals(LJIILL(), "homepage_familiar")) {
                i2 = 24;
            } else {
                if (TextUtils.equals(LJIILL(), "others_homepage")) {
                    i2 = 18;
                }
                sb2.append(i);
                sb2.append("");
                strRelease = StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(i);
            sb3.append(i2);
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(StringBuilderCache.release(sb3));
            if (intOrNull != null) {
                i = intOrNull.intValue();
            }
            sb2.append(i);
            sb2.append("");
            strRelease = StringBuilderCache.release(sb2);
        }
        aweme.appendMobParam("follow_from_type_pre", strRelease);
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent, X.InterfaceC2262521DaJ
    public final void uc(FeedItemList feedItemList, FeedItemList feedItemList2, int i) {
        int size;
        System.currentTimeMillis();
        super.uc(feedItemList, feedItemList2, i);
        PostLocateAwemePresenter postLocateAwemePresenterCe1 = ce1();
        if (postLocateAwemePresenterCe1 != null) {
            postLocateAwemePresenterCe1.LJJIIJ(postLocateAwemePresenterCe1.LIZIZ(postLocateAwemePresenterCe1.LJIIJJI()));
        }
        Intrinsics.checkNotNull(feedItemList);
        int locateFrom = feedItemList.getLocateFrom();
        if (locateFrom != 1) {
            if (locateFrom == 2) {
                LJJIJIIJIL(this.j.getSpanCount() / 2, true);
            }
        } else {
            if (feedItemList2 != null && feedItemList2.getItems() != null) {
                List<Aweme> items = feedItemList2.getItems();
                Intrinsics.checkNotNull(items);
                size = items.size();
            } else {
                size = 0;
            }
            LJJIJIIJIL((size + feedItemList.getLocateOffset()) - 1, true);
        }
        AbsPostAwemeModel absPostAwemeModelOT = oT();
        if (absPostAwemeModelOT != null && absPostAwemeModelOT.getListQueryType() == Integer.MAX_VALUE) {
            if (feedItemList.getLocateFrom() != 0 && feedItemList.isForwardHasMore()) {
                C2262381Da5 c2262381Da5LJIIJ = LJIIJ();
                if (c2262381Da5LJIIJ != null) {
                    c2262381Da5LJIIJ.LJJIJIIJIL = true;
                }
            } else {
                InterfaceC2262711Dac interfaceC2262711DacIM0 = IM0();
                if (interfaceC2262711DacIM0 != null) {
                    interfaceC2262711DacIM0.If();
                }
            }
        }
        List<Aweme> items2 = feedItemList.getItems();
        if (items2 != null) {
            gi1(items2);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListRVComponent, X.InterfaceC2262521DaJ
    public final void Mc(FeedItemList feedItemList, FeedItemList feedItemList2, FeedItemList feedItemList3) throws JSONException {
        final int i;
        int size;
        List<Aweme> items;
        final int i2;
        int iLJJ;
        int iLJJI;
        C10UV c10uv;
        int iPl;
        C10UV c10uv2;
        C10UV c10uv3;
        C10UV c10uv4;
        int iLLZLLLL;
        PostTabListActionComponent postTabListActionComponentWR0;
        PostAwemeAdapter postAwemeAdapter;
        boolean z = C214800lT.LIZ;
        boolean z2 = true;
        if ((z && (postAwemeAdapter = this.k) != null && !postAwemeAdapter.f11872Y) || feedItemList == null || feedItemList2 == null) {
            return;
        }
        int size2 = feedItemList2.size();
        final List items2 = feedItemList.getItems();
        final ArrayList arrayList = new ArrayList(items2);
        List<Aweme> listLJJJJL = C2262431DaA.LJJJJL(feedItemList2.getItems(), items2);
        boolean zIsForwardHasMore = feedItemList2.isForwardHasMore();
        feedItemList.setForwardHasMore(feedItemList2.getForwardHasMore());
        feedItemList.setMinCursor(feedItemList2.getMinCursor());
        if (z && size2 == 0 && zIsForwardHasMore) {
            qf();
            InterfaceC2263171DbM interfaceC2263171DbMLJIIIZ = LJIIIZ();
            if (interfaceC2263171DbMLJIIIZ != null && (postTabListActionComponentWR0 = interfaceC2263171DbMLJIIIZ.WR0()) != null) {
                postTabListActionComponentWR0.ow(0);
                return;
            }
            return;
        }
        PostAwemeAdapter postAwemeAdapter2 = this.k;
        if (postAwemeAdapter2 != null) {
            C10ME c10me = postAwemeAdapter2.g2;
            if (c10me != null) {
                c10me.a.reset();
                c10me.a.setWeakInfoShow(false, "", c10me.c);
            }
            postAwemeAdapter2.o3 = -1;
        }
        if (isViewValid()) {
            PostAwemeAdapter postAwemeAdapter3 = this.k;
            if (postAwemeAdapter3 != null) {
                postAwemeAdapter3.i(zIsForwardHasMore);
            }
            if (listLJJJJL != null && !listLJJJJL.isEmpty() && items2 != null) {
                items2.addAll(0, listLJJJJL);
            }
            PostAwemeAdapter postAwemeAdapter4 = this.k;
            if (postAwemeAdapter4 != null) {
                i = postAwemeAdapter4.p2;
            } else {
                i = 0;
            }
            PostLocateAwemePresenter postLocateAwemePresenterCe1 = ce1();
            if (postLocateAwemePresenterCe1 != null) {
                postLocateAwemePresenterCe1.LJJIIJ(postLocateAwemePresenterCe1.LIZIZ(postLocateAwemePresenterCe1.LJIIJJI()));
            }
            if (!zIsForwardHasMore) {
                if (feedItemList3 != null && feedItemList3.getItems() != null) {
                    if (items2 != null) {
                        List<Aweme> items3 = feedItemList3.getItems();
                        Intrinsics.checkNotNull(items3);
                        items2.addAll(0, items3);
                    }
                    feedItemList.setMinCursor(feedItemList3.getMinCursor());
                }
                C2262381Da5 c2262381Da5LJIIJ = LJIIJ();
                if (c2262381Da5LJIIJ != null) {
                    c2262381Da5LJIIJ.LJJIIZI = true;
                }
                i2 = 0;
            } else {
                int locateFrom = feedItemList.getLocateFrom();
                if (locateFrom != 1) {
                    if (locateFrom == 2) {
                        LJJIJIIJIL(this.j.getSpanCount() / 2, false);
                    }
                } else {
                    if (feedItemList3 != null && feedItemList3.getItems() != null && (items = feedItemList3.getItems()) != null) {
                        size = items.size();
                    } else {
                        size = 0;
                    }
                    LJJIJIIJIL((size + feedItemList.getLocateOffset()) - 1, false);
                }
                PostAwemeAdapter postAwemeAdapter5 = this.k;
                Intrinsics.checkNotNull(postAwemeAdapter5);
                i2 = postAwemeAdapter5.p2;
            }
            PostAwemeAdapter postAwemeAdapter6 = this.k;
            if (postAwemeAdapter6 != null) {
                postAwemeAdapter6.mItems = items2;
                postAwemeAdapter6.p2 = i2;
                postAwemeAdapter6.y2 = true;
            }
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: X.1Dbs
                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areContentsTheSame(int i3, int i4) {
                    return true;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areItemsTheSame(int i3, int i4) {
                    return true;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getNewListSize() {
                    return i2;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getOldListSize() {
                    return i;
                }
            });
            Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
            PostAwemeAdapter postAwemeAdapter7 = this.k;
            Intrinsics.checkNotNull(postAwemeAdapter7);
            diffResultCalculateDiff.dispatchUpdatesTo(postAwemeAdapter7);
            DiffUtil.DiffResult diffResultCalculateDiff2 = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: X.08j1
                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getOldListSize() {
                    return arrayList.size();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getNewListSize() {
                    List<Aweme> list = items2;
                    if (list != null) {
                        return list.size();
                    }
                    return 0;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areContentsTheSame(int i3, int i4) {
                    return LIZ(i3, i4);
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areItemsTheSame(int i3, int i4) {
                    return LIZ(i3, i4);
                }

                public final boolean LIZ(int i3, int i4) {
                    Aweme aweme = arrayList.get(i3);
                    List<Aweme> list = items2;
                    Intrinsics.checkNotNull(list);
                    Aweme aweme2 = list.get(i4);
                    if (!TextUtils.isEmpty(aweme.getAid()) && !TextUtils.isEmpty(aweme2.getAid()) && Intrinsics.areEqual(aweme.getAid(), aweme2.getAid())) {
                        return true;
                    }
                    return false;
                }
            });
            Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff2, "calculateDiff(...)");
            PostAwemeAdapter postAwemeAdapter8 = this.k;
            Intrinsics.checkNotNull(postAwemeAdapter8);
            diffResultCalculateDiff2.dispatchUpdatesTo(postAwemeAdapter8);
            InterfaceC2262851Daq interfaceC2262851DaqLJJ = LJJ();
            if (interfaceC2262851DaqLJJ != null) {
                interfaceC2262851DaqLJJ.m4(zIsForwardHasMore);
            }
            C2262381Da5 c2262381Da5LJIIJ2 = LJIIJ();
            if (c2262381Da5LJIIJ2 != null) {
                PostAwemeAdapter postAwemeAdapter9 = this.k;
                if (postAwemeAdapter9 != null) {
                    iLLZLLLL = postAwemeAdapter9.LLZLLLL();
                } else {
                    iLLZLLLL = 0;
                }
                c2262381Da5LJIIJ2.LJJIIZ = iLLZLLLL;
            }
            if (z) {
                C2262761Dah c2262761DahLJIL = LJIL();
                if (c2262761DahLJIL != null && (c10uv4 = c2262761DahLJIL.LIZ) != null) {
                    c10uv4.setPinOnSticked(true);
                }
                C2262761Dah c2262761DahLJIL2 = LJIL();
                if (c2262761DahLJIL2 != null && (c10uv3 = c2262761DahLJIL2.LIZ) != null) {
                    c10uv3.setCanScrollUp(true);
                }
                C2262761Dah c2262761DahLJIL3 = LJIL();
                if (c2262761DahLJIL3 != null && (c10uv = c2262761DahLJIL3.LIZ) != null) {
                    C2262761Dah c2262761DahLJIL4 = LJIL();
                    if (c2262761DahLJIL4 != null && (c10uv2 = c2262761DahLJIL4.LIZ) != null) {
                        iPl = c10uv2.Pl(0, 10000);
                    } else {
                        iPl = 0;
                    }
                    c10uv.scrollBy(0, iPl);
                }
            }
            gi1(feedItemList.getItems());
            C14F5.LIZLLL(LJJJ(), LJIJJLI());
            C2262751Dag c2262751Dag = new C2262751Dag();
            c2262751Dag.LIZ = LJJJ();
            c2262751Dag.LIZIZ = 2;
            c2262751Dag.LJ = size2;
            PostAwemeAdapter postAwemeAdapter10 = this.k;
            Intrinsics.checkNotNull(postAwemeAdapter10);
            long j = postAwemeAdapter10.k4;
            postAwemeAdapter10.k4 = 0L;
            c2262751Dag.LJFF = j;
            AbsPostAwemeModel absPostAwemeModelOT = oT();
            if (absPostAwemeModelOT != null) {
                iLJJ = absPostAwemeModelOT.LJJ();
            } else {
                iLJJ = 0;
            }
            c2262751Dag.LJIIIZ = iLJJ;
            AbsPostAwemeModel absPostAwemeModelOT2 = oT();
            if (absPostAwemeModelOT2 != null) {
                iLJJI = absPostAwemeModelOT2.LJJI();
            } else {
                iLJJI = 0;
            }
            c2262751Dag.LJIIJ = iLJJI;
            c2262751Dag.LJIIIIZZ = true;
            C2262381Da5 c2262381Da5LJIIJ3 = LJIIJ();
            if (c2262381Da5LJIIJ3 == null || c2262381Da5LJIIJ3.LJIIIIZZ != 1) {
                z2 = false;
            }
            c2262751Dag.LJIIJJI = z2;
            C19361310i8 c19361310i8LIZ = c2262751Dag.LIZ();
            Fragment fragment = this.b;
            if (fragment != null) {
                C19293210Tf.LIZ(fragment, LJIJJLI()).LJII(c19361310i8LIZ);
            }
        }
    }
}
