package com.ss.android.ugc.aweme.profile.tab2.post_tab;

import X.AbstractC1328450kZ6;
import X.C00DB;
import X.C08ZH;
import X.C098S;
import X.C10ME;
import X.C11ET;
import X.C1334180kiL;
import X.C143Q;
import X.C14F6;
import X.C1701890uHQ;
import X.C19293210Tf;
import X.C19305510Xy;
import X.C19348110g0;
import X.C19361010i5;
import X.C198800it;
import X.C1DXG;
import X.C1DXN;
import X.C1DXT;
import X.C1DY2;
import X.C1DYJ;
import X.C1DYP;
import X.C1DZ7;
import X.C2227308hI;
import X.C2253308lU;
import X.C2261691DXo;
import X.C2261751DXu;
import X.C2261911DYk;
import X.C2263731DcG;
import X.InterfaceC1334200kiN;
import X.InterfaceC1477705jg;
import X.InterfaceC1512505pI;
import X.InterfaceC20123613hn;
import X.InterfaceC2262711Dac;
import X.InterfaceC869940Xxl;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.experiment.ProfileDraftAndPrivateEntranceExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.ProfileUnLoginPostGuide;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesTabControlByServer;
import com.ss.android.ugc.aweme.profile.PostLayoutType;
import com.ss.android.ugc.aweme.profile.adapter.CollectionTabFolderCoverViewHolder;
import com.ss.android.ugc.aweme.profile.adapter.LiveViewHolder;
import com.ss.android.ugc.aweme.profile.adapter.UnLoginViewMoreGuideCoverHolder;
import com.ss.android.ugc.aweme.profile.model.LiveReplayCover;
import com.ss.android.ugc.aweme.profile.model.MediaMixList;
import com.ss.android.ugc.aweme.profile.model.MediaPlayletList;
import com.ss.android.ugc.aweme.profile.model.PostGuideTasks;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.DraftBoxViewHolder;
import com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.PrivateAndDraftViewHolder;
import com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.SingleDraftBoxViewHolder;
import com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaMixAdapter;
import com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaMixListViewHolder;
import com.ss.android.ugc.aweme.profile.tab.adapter.postguide.PostGuideViewHolder;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.PublishGuideCoverHolder;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.PublishGuideStripesHolder;
import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import com.ss.android.ugc.aweme.setting.OtherProfileScrollOptExperiment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.SeriesStructV2;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class PostAwemeAdapter extends AbstractC1328450kZ6 {
    public static final /* synthetic */ int l4 = 0;
    public final FragmentActivity B;
    public final boolean C;
    public PostGuideTasks C1;
    public int C2;
    public long C3;
    public final InterfaceC1477705jg D;
    public final InterfaceC869940Xxl<RecyclerView.ViewHolder> E;
    public String F;
    public String G;
    public boolean G2;
    public long G3;
    public final InterfaceC2262711Dac H;
    public String H0;
    public final ArrayList<LiveReplayCover> H1;
    public boolean H2;
    public boolean H3;
    public final Fragment I;

    /* renamed from: J, reason: collision with root package name */
    public final String f11869J;
    public String K;
    public JSONObject L;
    public String L0;
    public PostLayoutType L1;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f11870O;
    public AwemeDraft P;
    public RecyclerView P0;
    public int P1;
    public C11ET P2;
    public boolean P3;
    public Room Q;
    public C2263731DcG R;
    public MediaMixListViewHolder S;
    public MediaMixList T;
    public int T1;
    public ProfileUnLoginPostGuide T2;
    public MediaPlayletList U;
    public MediaPlayletList V;
    public final C1DYJ V0;
    public String V1;
    public boolean V2;
    public boolean V3;
    public CombineMixListResponse W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f11871X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f11872Y;
    public Aweme Z;
    public boolean b1;
    public C143Q b2;
    public long b4;
    public boolean g1;
    public C10ME g2;
    public long k4;
    public int o3;
    public boolean p1;
    public int p2;
    public boolean u1;
    public String u2;
    public boolean v1;
    public final C1DY2 v2;
    public boolean x1;
    public int x2;
    public C1334180kiL y1;
    public boolean y2;

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final List<Aweme> getData() {
        return this.mItems;
    }

    public final int LLZLLLL() {
        return super.getBasicItemCount();
    }

    public final void LLZZZZ() {
        this.y2 = true;
        notifyDataSetChanged();
    }

    public final int LLLZZ() {
        return getBasicItemCount() - (LLZ() ? 1 : 0);
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int basicItemCount = getBasicItemCount();
        if (basicItemCount == 0) {
            return 0;
        }
        if (this.mShowFooter) {
            return basicItemCount + 1;
        }
        return basicItemCount;
    }

    public final boolean j() {
        CombineMixListResponse combineMixListResponse = this.W;
        if (combineMixListResponse == null || !combineMixListResponse.hasEntranceInList()) {
            return false;
        }
        return true;
    }

    public final int LLLZLL() {
        int i;
        int i2 = 1;
        if (!LLZIL() && !j()) {
            i = 0;
        } else {
            i = 1;
        }
        if (this.Q == null) {
            i2 = 0;
        }
        int i3 = i + i2 + (LLZ() ? 1 : 0);
        k();
        return i3;
    }

    public final boolean LLZILL() {
        if (!AvOutsideServiceImpl.LIZ().publishService().appSupportPublish()) {
            return false;
        }
        return this.H2;
    }

    public final boolean LLZLI() {
        if (!LLZ() && AvOutsideServiceImpl.LIZ().publishService().appSupportPublish() && this.G2 && !this.f11872Y) {
            return true;
        }
        return false;
    }

    public final boolean LLZLL() {
        if (!AccountProxyService.userService().isLogin() && !this.C && !this.f11872Y) {
            return this.V2;
        }
        return false;
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        int i;
        int iLLLZL = LLLZL() + super.getBasicItemCount();
        if (this.C1 == null) {
            i = 0;
        } else {
            i = 1;
        }
        return iLLLZL + i;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    public final boolean k() {
        MainPageExperimentServiceImpl.LJI();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        return false;
    }

    public final int LLLZL() {
        if (!this.y2) {
            if (!this.C && OtherProfileScrollOptExperiment.isOptOpened) {
                return this.x2;
            }
        } else {
            this.y2 = false;
        }
        int iLLLZLL = LLLZLL() + this.H1.size() + (this.f11872Y ? 1 : 0) + this.p2 + (LLZLI() ? 1 : 0) + (LLZILL() ? 1 : 0) + (LLZLL() ? 1 : 0);
        this.x2 = iLLLZLL;
        return iLLLZLL;
    }

    public final boolean LLZ() {
        CombineMixListResponse combineMixListResponse;
        if (C198800it.LIZ && !this.C) {
            return this.p1;
        }
        if (!this.u1 && !this.v1 && !this.x1 && ((combineMixListResponse = this.W) == null || !combineMixListResponse.hasEntrance())) {
            return false;
        }
        return true;
    }

    public final boolean LLZIL() {
        if (!AvOutsideServiceImpl.LIZ().publishService().appSupportPublish()) {
            return false;
        }
        boolean z = this.M;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PostAwemeAdapter <get mShowDraftBox> isExpEnable=false, field=");
        sb.append(this.M);
        sb.append(", forwardHasMore=");
        sb.append(this.f11872Y);
        C19305510Xy.LIZ(StringBuilderCache.release(sb));
        return z;
    }

    public final void a() {
        RecyclerView recyclerView = this.P0;
        if (recyclerView != null) {
            for (RecyclerView.ViewHolder viewHolder : C2253308lU.LIZ(recyclerView)) {
                if (viewHolder instanceof ProfileAwemeHolder) {
                    viewHolder.getClass();
                    EventBusWrapper.unregister(viewHolder);
                }
            }
        }
    }

    public final void b() {
        C1334180kiL c1334180kiL = this.n;
        if (c1334180kiL != null) {
            C2261691DXo c2261691DXo = C2261691DXo.LIZ;
            View view = c1334180kiL.itemView;
            c2261691DXo.getClass();
            if (C2261691DXo.LJIILIIL(view)) {
                InterfaceC1512505pI interfaceC1512505pI = this.o;
                if (interfaceC1512505pI instanceof InterfaceC1334200kiN) {
                    Intrinsics.checkNotNull(interfaceC1512505pI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.adapter.LoadMoreRecyclerViewAdapter.ILoadMoreWithSource");
                    ((InterfaceC1334200kiN) interfaceC1512505pI).loadMore(0);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void clearData() {
        PandaLog.LIZLLL("PostTabFragment2TAG", "AwemeAdapter clearData()");
        this.C1 = null;
        this.T = null;
        this.V = null;
        this.W = null;
        if (C198800it.LIZ && !this.C) {
            this.p1 = false;
        }
        this.Q = null;
        this.f11872Y = false;
        this.p2 = 0;
        this.y2 = true;
        this.C2 = -1;
        this.S = null;
        this.b1 = false;
        this.g1 = false;
        this.V2 = false;
        this.T2 = null;
        super.clearData();
    }

    @Override // X.AbstractC1334170kiK
    public final void showLoadMoreLoading() {
        super.showLoadMoreLoading();
        C1334180kiL c1334180kiL = this.n;
        if (c1334180kiL != null) {
            C2261691DXo c2261691DXo = C2261691DXo.LIZ;
            View view = c1334180kiL.itemView;
            c2261691DXo.getClass();
            if (C2261691DXo.LJIILIIL(view) && this.C3 < 0) {
                this.C3 = System.currentTimeMillis();
            }
        }
    }

    public final View LLZLLIL() {
        boolean z;
        View viewFindViewByPosition;
        MediaMixListViewHolder mediaMixListViewHolder = this.S;
        if (mediaMixListViewHolder == null) {
            return null;
        }
        View view = mediaMixListViewHolder.f11846m;
        int i = 0;
        if (view != null && view.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            View view2 = mediaMixListViewHolder.f11846m;
            if (view2 == null) {
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.upi);
        }
        MediaMixAdapter mediaMixAdapter = mediaMixListViewHolder.g;
        if (mediaMixAdapter == null) {
            return null;
        }
        Iterator it = DiffableAdapter.DefaultImpls.getCurrentList(mediaMixAdapter).iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next() instanceof CombineMixListResponse) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        RecyclerView.LayoutManager layoutManager = mediaMixListViewHolder.h.getLayoutManager();
        if (layoutManager == null || (viewFindViewByPosition = layoutManager.findViewByPosition(i)) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewByPosition, R.id.upi);
    }

    public final boolean LLZZJLIL() {
        MediaPlayletList mediaPlayletList;
        MediaPlayletList mediaPlayletList2;
        Boolean boolValueOf;
        List<SeriesStructV2> listLJJLIIIJLJLI;
        List<SeriesStructV2> listLJJLIIIJLJLI2;
        List<MixStruct> listLJJLIIIJLJLI3;
        MediaMixList mediaMixList = this.T;
        if ((mediaMixList == null || (listLJJLIIIJLJLI3 = mediaMixList.LJJLIIIJLJLI()) == null || !(!listLJJLIIIJLJLI3.isEmpty())) && (((mediaPlayletList = this.U) == null || (listLJJLIIIJLJLI2 = mediaPlayletList.LJJLIIIJLJLI()) == null || !(!listLJJLIIIJLJLI2.isEmpty())) && ((mediaPlayletList2 = this.V) == null || (listLJJLIIIJLJLI = mediaPlayletList2.LJJLIIIJLJLI()) == null || !(!listLJJLIIIJLJLI.isEmpty())))) {
            CombineMixListResponse combineMixListResponse = this.W;
            if (combineMixListResponse != null) {
                boolValueOf = Boolean.valueOf(combineMixListResponse.hasEntrance());
            } else {
                boolValueOf = null;
            }
            if (!C098S.LIZIZ(boolValueOf)) {
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("profileListType: TYPE_PUBLISH_AWEME, itemCount: ");
        sb.append(getItemCount());
        sb.append(", baseCount: ");
        sb.append(getBasicItemCount());
        sb.append(", mShowDraftBox: ");
        sb.append(LLZIL());
        sb.append(", mShowFooter: ");
        sb.append(this.mShowFooter);
        sb.append(", isMyProfile: ");
        sb.append(this.C);
        sb.append(", needShowPublishGuideStripes: ");
        sb.append(LLZLI());
        sb.append(", needShowPublishGuideCover: ");
        sb.append(LLZILL());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void LLLLZI(List<? extends Aweme> list) {
        super.LLLLZI(list);
        p(list);
    }

    @Override // X.AbstractC1328450kZ6
    public final boolean LLLZI(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder.getItemViewType() == 0) {
            return true;
        }
        return false;
    }

    public final int LLZZ(String str) {
        int iLJIJ = LJIJ(str);
        if (iLJIJ < 0) {
            return iLJIJ;
        }
        int i = this.x2;
        if (i <= 0) {
            i = 0;
        }
        return iLJIJ + i;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<? extends Aweme> list) {
        super.setData(list);
        this.y2 = true;
        this.x2 = -1;
        p(list);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void setShowFooter(boolean z) {
        boolean z2;
        if (this.C1 == null && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        super.setShowFooter(z2);
    }

    public static void LLZZZIL(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PostAwemeAdapter <mobDraftEntranceActuallyShow> needMob=");
        sb.append(z);
        C19305510Xy.LIZ(StringBuilderCache.release(sb));
        if (!z) {
            return;
        }
        Task.call(PostAwemeAdapter$mobDraftEntranceActuallyShow$1.a, Task.BACKGROUND_EXECUTOR);
    }

    public final Aweme LLLZLZ(int i) {
        int iLLLZL = i - LLLZL();
        List<T> list = this.mItems;
        if (list == 0 || iLLLZL < 0 || iLLLZL >= list.size()) {
            return null;
        }
        return (Aweme) this.mItems.get(iLLLZL);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int i2 = this.v2.LIZIZ.get(i, -1);
        if (-1 == i2) {
            int itemViewType = super.getItemViewType(i);
            this.v2.LIZIZ.put(i, itemViewType);
            return itemViewType;
        }
        return i2;
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        this.y1 = (C1334180kiL) viewHolderOnCreateFooterViewHolder;
        View view = viewHolderOnCreateFooterViewHolder.itemView;
        if (view instanceof DmtStatusView) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
            ((DmtStatusView) view).setStartAnimationAfterAttach(true);
        }
        return this.y1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        a();
        this.P0 = null;
        C1DY2 c1dy2 = this.v2;
        c1dy2.LIZ();
        c1dy2.LIZ.unregisterAdapterDataObserver(c1dy2.LIZJ);
    }

    public final void h(int i) {
        int i2 = this.p2;
        if (i2 != i) {
            this.y2 = true;
            if (i > i2) {
                this.p2 = i;
                notifyItemRangeInserted((LLZ() ? 1 : 0) + (this.f11872Y ? 1 : 0) + i2, i - i2);
            } else {
                int i3 = i2 - i;
                this.p2 = i;
                notifyItemRangeRemoved((((LLZ() ? 1 : 0) + (this.f11872Y ? 1 : 0)) + i2) - i3, i3);
            }
            this.y2 = true;
        }
    }

    public final void i(boolean z) {
        boolean z2 = this.f11872Y;
        if (z2 != z) {
            final int i = z ? 1 : 0;
            final int i2 = z2 ? 1 : 0;
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: X.1DYd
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
                    return i;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getOldListSize() {
                    return i2;
                }
            });
            Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
            this.f11872Y = z;
            if (!z && this.T2 != null && !AccountProxyService.userService().isLogin() && !this.C) {
                this.V2 = true;
                this.y2 = true;
            }
            this.y2 = true;
            diffResultCalculateDiff.dispatchUpdatesTo(this);
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.P0 = recyclerView;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new C2261911DYk(this, gridLayoutManager));
        }
        C1DY2 c1dy2 = this.v2;
        c1dy2.LIZ();
        c1dy2.LIZ.registerAdapterDataObserver(c1dy2.LIZJ);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        Aweme aweme;
        Aweme aweme2;
        if (hasStableIds()) {
            if (getItemViewType(i) == 0) {
                boolean z = C00DB.LIZ;
                int iHashCode = 0;
                if (C00DB.LIZ) {
                    int i2 = this.x2;
                    if (i2 > 0) {
                        iHashCode = i2;
                    }
                    int i3 = i - iHashCode;
                    List<T> list = this.mItems;
                    if (list != 0 && (aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, i3)) != null) {
                        i = aweme2.hashCode();
                    }
                } else {
                    int i4 = i - this.x2;
                    List<T> list2 = this.mItems;
                    if (list2 != 0 && (aweme = (Aweme) list2.get(i4)) != null) {
                        iHashCode = aweme.hashCode();
                    }
                    return iHashCode;
                }
            }
            return i;
        }
        return -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l(com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse r6) {
        /*
            r5 = this;
            boolean r0 = X.C198800it.LIZ
            if (r0 == 0) goto L9
            boolean r0 = r5.C
            if (r0 != 0) goto L9
            return
        L9:
            boolean r0 = com.ss.android.ugc.aweme.experiment.ProfileDraftAndPrivateEntranceExp.LIZIZ
            if (r0 == 0) goto L11
            r5.o(r6)
            return
        L11:
            r4 = 1
            r5.y2 = r4
            r3 = 0
            int r1 = r5.getItemViewType(r3)
            r0 = 4
            if (r1 != r0) goto L75
            r2 = 1
        L1d:
            if (r6 == 0) goto L73
            boolean r1 = r6.hasEntrance()
            if (r1 != 0) goto L2f
        L25:
            com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse r0 = r5.W
            if (r0 == 0) goto L71
            boolean r0 = r0.hasEntrance()
            if (r1 == r0) goto L71
        L2f:
            r0 = 1
        L30:
            r5.W = r6
            if (r0 == 0) goto L6a
            if (r2 == 0) goto L6b
            r5.notifyItemChanged(r3)
        L39:
            X.1Dac r0 = r5.H
            if (r0 == 0) goto L51
            X.1DYp r0 = r0.R5()
            if (r0 == 0) goto L51
            com.ss.android.ugc.aweme.profile.tab2.item_show.ItemVisibleObserver r0 = r0.LIZJ
            androidx.recyclerview.widget.RecyclerView r3 = r0.LIZ
            X.0bgI r2 = new X.0bgI
            r2.<init>(r0)
            r0 = 500(0x1f4, double:2.47E-321)
            t.TimonTransmit.android_view_View_postDelayed(r3, r2, r0)
        L51:
            X.1Dac r0 = r5.H
            if (r0 == 0) goto L6a
            X.10UV r0 = r0.LLLI()
            if (r0 == 0) goto L6a
            int r1 = r0.getCurScrollY()
            int r0 = r0.getMaxY()
            if (r1 >= r0) goto L6a
            X.1Dac r0 = r5.H
            r0.LLIFFJFJJ()
        L6a:
            return
        L6b:
            r5.y2 = r4
            r5.notifyItemInserted(r3)
            goto L39
        L71:
            r0 = 0
            goto L30
        L73:
            r1 = 0
            goto L25
        L75:
            r2 = 0
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter.l(com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse):void");
    }

    public final void m(C1DXT dataComponent) {
        Intrinsics.checkNotNullParameter(dataComponent, "dataComponent");
        dataComponent.LJIIIIZZ = 0;
        dataComponent.LJIIIZ = this.C;
        PostLayoutType postLayoutType = this.L1;
        Intrinsics.checkNotNullParameter(postLayoutType, "<set-?>");
        dataComponent.LJIIJ = postLayoutType;
        dataComponent.LJIIJJI = this.P1;
        dataComponent.LJIIL = this.f11870O;
        dataComponent.LJIILIIL = this.N;
        dataComponent.LJIILJJIL = this.f11869J;
        dataComponent.LJIILL = this.V1;
        dataComponent.LJIILLIIL = this.u2;
        dataComponent.LJIIZILJ = this.Z;
        dataComponent.LJIJI = this.H0;
        dataComponent.LJIJJ = this.L0;
        dataComponent.LJIJJLI = this.L;
        dataComponent.LJIL = this;
        dataComponent.LJJ = this.I;
    }

    @Override // X.AbstractC1328450kZ6, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        InterfaceC869940Xxl<RecyclerView.ViewHolder> interfaceC869940Xxl;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (this.N && LLLZI(holder) && (interfaceC869940Xxl = this.E) != null) {
            Intrinsics.checkNotNull(interfaceC869940Xxl);
            interfaceC869940Xxl.LJFF(holder);
        }
        if (holder instanceof LiveViewHolder) {
            LiveViewHolder liveViewHolder = (LiveViewHolder) holder;
            liveViewHolder.h.a.observe(liveViewHolder.a, liveViewHolder);
        }
        if (holder instanceof CollectionTabFolderCoverViewHolder) {
            EventBusWrapper.register(holder);
        }
        if (holder instanceof C10ME) {
            ((C10ME) holder).onViewAttachedToWindow();
        }
        if (holder instanceof MediaMixListViewHolder) {
            ((MediaMixListViewHolder) holder).onViewAttachedToWindow();
        }
        if (holder instanceof PublishGuideStripesHolder) {
            ViewGroup.LayoutParams layoutParams2 = holder.itemView.getLayoutParams();
            if ((layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams2) != null) {
                layoutParams.setFullSpan(true);
            }
        }
        InterfaceC20123613hn interfaceC20123613hnLIZJ = C14F6.LIZJ(0, this.C);
        interfaceC20123613hnLIZJ.LJIILLIIL();
        if (interfaceC20123613hnLIZJ.LJI() && !(holder instanceof ProfileAwemeHolder)) {
            interfaceC20123613hnLIZJ.LJIIJJI(holder.getLayoutPosition());
        }
        if (holder instanceof ProfileAwemeHolder) {
            EventBusWrapper.register(holder);
        }
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        int i2;
        int iLLLZLL;
        if (LLZLI()) {
            if (i == 0) {
                return 21;
            }
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (LLZ()) {
            if (i2 == i) {
                return 4;
            }
            i2++;
        }
        if (LLZILL()) {
            if (i2 == i) {
                return 22;
            }
            i2++;
        }
        k();
        if (ProfileDraftAndPrivateEntranceExp.LIZIZ) {
            if (LLZIL() || j()) {
                if (i2 == i) {
                    return 23;
                }
                i2++;
            }
        } else if (LLZIL()) {
            if (i2 == i) {
                return 1;
            }
            i2++;
        }
        if (this.Q != null) {
            if (i2 == i) {
                return 3;
            }
            i2++;
        }
        if (this.f11872Y) {
            if (i2 == i) {
                return 19;
            }
            i2++;
        }
        if (LLZLL() && i2 == i) {
            return 24;
        }
        if (this.p2 > 0) {
            int i3 = (LLZ() ? 1 : 0) + (this.f11872Y ? 1 : 0);
            if (i >= i3 && i < i3 + this.p2) {
                return 18;
            }
        }
        if (this.H1.size() > 0 && i >= (iLLLZLL = LLLZLL()) && i < iLLLZLL + this.H1.size()) {
            return 6;
        }
        Aweme awemeLLLZLZ = LLLZLZ(i);
        if (awemeLLLZLZ != null && awemeLLLZLZ.getAwemeType() == 2) {
            return 2;
        }
        if (this.C1 != null && i == getBasicItemCount() - 1) {
            return 5;
        }
        return super.getBasicItemViewType(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void o(com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse r8) {
        /*
            r7 = this;
            boolean r0 = X.C198800it.LIZ
            if (r0 == 0) goto L9
            boolean r0 = r7.C
            if (r0 != 0) goto L9
            return
        L9:
            r6 = 1
            r7.y2 = r6
            int r2 = r7.LLLZL()
            r5 = 0
            if (r2 < 0) goto L84
            r4 = 0
        L14:
            int r1 = r7.getItemViewType(r4)
            r0 = 23
            if (r1 != r0) goto L7f
            if (r4 < 0) goto L85
            r3 = 1
        L1f:
            int r1 = r7.getItemViewType(r5)
            r0 = 4
            if (r1 != r0) goto L7d
            r2 = 1
        L27:
            if (r8 == 0) goto L7b
            boolean r1 = r8.hasEntranceInList()
            if (r1 != 0) goto L39
        L2f:
            com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse r0 = r7.W
            if (r0 == 0) goto L3a
            boolean r0 = r0.hasEntranceInList()
            if (r1 == r0) goto L3a
        L39:
            r5 = 1
        L3a:
            r7.W = r8
            if (r5 == 0) goto L74
            if (r3 == 0) goto L75
            r7.notifyItemChanged(r4)
        L43:
            X.1Dac r0 = r7.H
            if (r0 == 0) goto L5b
            X.1DYp r0 = r0.R5()
            if (r0 == 0) goto L5b
            com.ss.android.ugc.aweme.profile.tab2.item_show.ItemVisibleObserver r0 = r0.LIZJ
            androidx.recyclerview.widget.RecyclerView r3 = r0.LIZ
            X.0bgI r2 = new X.0bgI
            r2.<init>(r0)
            r0 = 500(0x1f4, double:2.47E-321)
            t.TimonTransmit.android_view_View_postDelayed(r3, r2, r0)
        L5b:
            X.1Dac r0 = r7.H
            if (r0 == 0) goto L74
            X.10UV r0 = r0.LLLI()
            if (r0 == 0) goto L74
            int r1 = r0.getCurScrollY()
            int r0 = r0.getMaxY()
            if (r1 >= r0) goto L74
            X.1Dac r0 = r7.H
            r0.LLIFFJFJJ()
        L74:
            return
        L75:
            r7.y2 = r6
            r7.notifyItemInserted(r2)
            goto L43
        L7b:
            r1 = 0
            goto L2f
        L7d:
            r2 = 0
            goto L27
        L7f:
            if (r4 == r2) goto L84
            int r4 = r4 + 1
            goto L14
        L84:
            r4 = -1
        L85:
            r3 = 0
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter.o(com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse):void");
    }

    @Override // X.AbstractC1328450kZ6, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof LiveViewHolder) {
            LiveViewHolder liveViewHolder = (LiveViewHolder) holder;
            liveViewHolder.h.a.removeObserver(liveViewHolder);
        } else if (holder instanceof C1334180kiL) {
            C1DXG.LIZ.getClass();
        } else if (holder instanceof CollectionTabFolderCoverViewHolder) {
            CollectionTabFolderCoverViewHolder collectionTabFolderCoverViewHolder = (CollectionTabFolderCoverViewHolder) holder;
            Disposable disposable = collectionTabFolderCoverViewHolder.a;
            if (disposable != null) {
                disposable.dispose();
            }
            EventBusWrapper.unregister(collectionTabFolderCoverViewHolder);
        } else if (holder instanceof DraftBoxViewHolder) {
            holder.getClass();
        } else if (holder instanceof PublishGuideStripesHolder) {
            Disposable disposable2 = ((PublishGuideStripesHolder) holder).k;
            if (disposable2 != null) {
                disposable2.dispose();
            }
        } else if (holder instanceof SingleDraftBoxViewHolder) {
            holder.getClass();
        } else if (holder instanceof PrivateAndDraftViewHolder) {
            PrivateAndDraftViewHolder privateAndDraftViewHolder = (PrivateAndDraftViewHolder) holder;
            privateAndDraftViewHolder.k = null;
            privateAndDraftViewHolder.l = null;
        }
        InterfaceC20123613hn interfaceC20123613hnLIZJ = C14F6.LIZJ(0, this.C);
        if (interfaceC20123613hnLIZJ.LJI() && (holder instanceof ProfileAwemeHolder)) {
            interfaceC20123613hnLIZJ.LJIIJJI(holder.getLayoutPosition());
        }
        if (holder instanceof ProfileAwemeHolder) {
            holder.getClass();
            EventBusWrapper.unregister(holder);
        }
    }

    public final void p(List<? extends Aweme> list) {
        if (this.C && list != null) {
            int size = list.size();
            int awemeCount = AccountProxyService.userService().getCurUser().getAwemeCount();
            if (size > awemeCount) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, 1);
                StringBuilder sb = new StringBuilder();
                sb.append(size);
                sb.append('-');
                sb.append(awemeCount);
                eventMapBuilderNewBuilder.appendParam("num_des", sb.toString());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("publish_num_check", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter", "com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter", "uploadCounts", "(Ljava/util/List;)V", "0");
            }
            if (size == 0 && awemeCount == 1) {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam(PushMessageHelper.ERROR_TYPE, 2);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(size);
                sb2.append('-');
                sb2.append(awemeCount);
                eventMapBuilderNewBuilder2.appendParam("num_des", sb2.toString());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("publish_num_check", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter", "com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter", "uploadCounts", "(Ljava/util/List;)V", "0");
            }
            if (!this.f11871X && size != awemeCount) {
                EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder3.appendParam(PushMessageHelper.ERROR_TYPE, 3);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(size);
                sb3.append('-');
                sb3.append(awemeCount);
                eventMapBuilderNewBuilder3.appendParam("num_des", sb3.toString());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("publish_num_check", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter", "com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter", "uploadCounts", "(Ljava/util/List;)V", "0");
            }
        }
    }

    public final void LLLZIL(int i, RecyclerView.ViewHolder viewHolder) {
        C2263731DcG c2263731DcG = this.R;
        if (c2263731DcG != null) {
            Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaMixListViewHolder");
            MediaMixListViewHolder mediaMixListViewHolder = (MediaMixListViewHolder) viewHolder;
            mediaMixListViewHolder.getClass();
            mediaMixListViewHolder.n = this.H3;
            Intrinsics.checkNotNullParameter(this.L1, "<set-?>");
            MediaMixList mediaMixList = this.T;
            MediaPlayletList mediaPlayletList = this.U;
            MediaPlayletList mediaPlayletList2 = this.V;
            CombineMixListResponse combineMixListResponse = this.W;
            String str = this.f11869J;
            String str2 = this.F;
            String str3 = this.G;
            String str4 = this.K;
            FragmentActivity fragmentActivity = this.B;
            Intrinsics.checkNotNull(fragmentActivity);
            c2263731DcG.LIZ(mediaMixListViewHolder, i, mediaMixList, mediaPlayletList, mediaPlayletList2, combineMixListResponse, str, 0, str2, str3, str4, fragmentActivity);
        }
    }

    public final void e(String str, JSONObject jSONObject) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                eventMapBuilderNewBuilder.appendParam(next, jSONObject.get(next));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.pos.pos6", "r", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_tab_loading_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter", "com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter", "report", "(Lorg/json/JSONObject;Ljava/lang/String;)V", "0");
    }

    public final void g(long j, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            C2261691DXo.LIZ.getClass();
            jSONObject.put("tab_name", C2261691DXo.LJIIJ(0));
            jSONObject.put("load_type", str);
            jSONObject.put("duration", j);
            e("profile_tab_loading_status", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.pos.pos6", "rlomor", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final boolean c(String liveId, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(liveId, "liveId");
        Iterator<LiveReplayCover> it = this.H1.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (true) {
            if (it.hasNext()) {
                LiveReplayCover next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                if (TextUtils.equals(liveId, next.LIZIZ())) {
                    it.remove();
                    z2 = true;
                    break;
                }
            } else {
                z2 = false;
                break;
            }
        }
        if (z) {
            if (z2) {
                LLZZZZ();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeLiveReplayCover, but liveId ");
                sb.append(liveId);
                sb.append(" not exist");
                C1DZ7.LIZIZ(StringBuilderCache.release(sb));
                return z2;
            }
        }
        return z2;
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        String simpleName;
        C10ME c10me;
        Intrinsics.checkNotNullParameter(holder, "holder");
        try {
            int itemViewType = getItemViewType(i);
            C1DYJ c1dyj = this.V0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onBindBasicViewHolder");
            sb.append(itemViewType);
            long jHashCode = StringBuilderCache.release(sb).hashCode();
            boolean z = this.C;
            int value = this.L1.getValue();
            FragmentActivity fragmentActivity = this.B;
            String str = "";
            if (fragmentActivity == null) {
                simpleName = "";
            } else {
                simpleName = fragmentActivity.getClass().getSimpleName();
            }
            String str2 = this.V1;
            if (str2 != null) {
                str = str2;
            }
            c1dyj.LIZJ(jHashCode, new C1DYP(itemViewType, 0, "bind_holder", value, simpleName, str, z));
            Aweme awemeLLLZLZ = LLLZLZ(i);
            if (itemViewType != 10) {
                if (itemViewType != 13) {
                    if (itemViewType != 18) {
                        if (itemViewType != 19) {
                            boolean z2 = true;
                            switch (itemViewType) {
                                case 0:
                                    LLZZLLIL((ProfileAwemeHolder) holder, awemeLLLZLZ, i);
                                    break;
                                case 1:
                                    if (holder instanceof DraftBoxViewHolder) {
                                        AwemeDraft awemeDraft = this.P;
                                        Intrinsics.checkNotNull(awemeDraft);
                                        ((DraftBoxViewHolder) holder).j2(awemeDraft, i, this.B);
                                        break;
                                    } else if (holder instanceof SingleDraftBoxViewHolder) {
                                        AwemeDraft awemeDraft2 = this.P;
                                        Intrinsics.checkNotNull(awemeDraft2);
                                        ((SingleDraftBoxViewHolder) holder).j2(awemeDraft2, i, this.B);
                                        break;
                                    }
                                    break;
                                case 2:
                                    C1DXN c1dxn = (C1DXN) holder;
                                    c1dxn.w = this.f11870O;
                                    if (this.L1 != PostLayoutType.waterfall) {
                                        z2 = false;
                                    }
                                    c1dxn.x = z2;
                                    ((C1DXN) holder).p2(awemeLLLZLZ, i, this.N, this.f11869J, this.C, 0);
                                    ((C1DXN) holder).s2(this.Z);
                                    break;
                                case 3:
                                    Room room = this.Q;
                                    Intrinsics.checkNotNull(room);
                                    ((LiveViewHolder) holder).h2(room);
                                    break;
                                case 4:
                                    LLLZIL(i, holder);
                                    break;
                                case 5:
                                    PostGuideTasks postGuideTasks = this.C1;
                                    Intrinsics.checkNotNull(postGuideTasks);
                                    ((PostGuideViewHolder) holder).h2(postGuideTasks);
                                    break;
                                case 6:
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("onBindBasicViewHolder TYPE_LIVE_REPLAY_COVER, position is ");
                                    sb2.append(i);
                                    sb2.append(", countBeforeLiveReplayCover is ");
                                    sb2.append(LLLZLL());
                                    C1DZ7.LIZ(StringBuilderCache.release(sb2));
                                    C08ZH.LIZ(holder, this.H1.get(i - LLLZLL()));
                                    break;
                                default:
                                    switch (itemViewType) {
                                        case 21:
                                            if (holder instanceof PublishGuideStripesHolder) {
                                                ((PublishGuideStripesHolder) holder).h2(i, this.P2);
                                                break;
                                            }
                                            break;
                                        case MotionEventCompat.AXIS_GAS /* 22 */:
                                            if (holder instanceof PublishGuideCoverHolder) {
                                                PublishGuideCoverHolder publishGuideCoverHolder = (PublishGuideCoverHolder) holder;
                                                C11ET c11et = this.P2;
                                                if (c11et == null) {
                                                    publishGuideCoverHolder.getClass();
                                                    break;
                                                } else {
                                                    publishGuideCoverHolder.d = i;
                                                    publishGuideCoverHolder.a.setText(c11et.LJIIZILJ());
                                                    DmtTextView dmtTextView = publishGuideCoverHolder.a;
                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                    sb3.append("主标题");
                                                    sb3.append(c11et.LJIIZILJ());
                                                    dmtTextView.setContentDescription(StringBuilderCache.release(sb3));
                                                    String strLJIILIIL = c11et.LJIILIIL();
                                                    if (strLJIILIIL != null && strLJIILIIL.length() != 0) {
                                                        publishGuideCoverHolder.b.setText(c11et.LJIILIIL());
                                                        DmtTextView dmtTextView2 = publishGuideCoverHolder.b;
                                                        StringBuilder sb4 = StringBuilderCache.get();
                                                        sb4.append("副标题");
                                                        sb4.append(c11et.LJIILIIL());
                                                        dmtTextView2.setContentDescription(StringBuilderCache.release(sb4));
                                                        DmtTextView dmtTextView3 = publishGuideCoverHolder.b;
                                                        if (dmtTextView3 != null) {
                                                            dmtTextView3.setVisibility(0);
                                                        }
                                                    } else {
                                                        DmtTextView dmtTextView4 = publishGuideCoverHolder.b;
                                                        if (dmtTextView4 != null) {
                                                            dmtTextView4.setVisibility(8);
                                                        }
                                                    }
                                                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(c11et.LIZ()));
                                                    lightenImageRequestBuilderLoad.into(publishGuideCoverHolder.c);
                                                    lightenImageRequestBuilderLoad.display();
                                                    break;
                                                }
                                            }
                                            break;
                                        case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                            if (holder instanceof PrivateAndDraftViewHolder) {
                                                ((PrivateAndDraftViewHolder) holder).j2(this.P, this.W, this.B, this.V1);
                                                break;
                                            }
                                            break;
                                        case 24:
                                            if (holder instanceof UnLoginViewMoreGuideCoverHolder) {
                                                ((UnLoginViewMoreGuideCoverHolder) holder).h2(this.T2);
                                                break;
                                            }
                                            break;
                                        default:
                                            if (this.B != null) {
                                                break;
                                            }
                                            break;
                                    }
                            }
                        } else {
                            C10ME c10me2 = (C10ME) holder;
                            this.g2 = c10me2;
                            if (c10me2 != null) {
                                c10me2.a.setStatus(this.o3);
                            }
                            InterfaceC1512505pI interfaceC1512505pI = this.o;
                            if ((interfaceC1512505pI instanceof InterfaceC1334200kiN) && (c10me = this.g2) != null) {
                                Intrinsics.checkNotNull(interfaceC1512505pI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.adapter.LoadMoreRecyclerViewAdapter.ILoadMoreWithSource");
                                c10me.b = (InterfaceC1334200kiN) interfaceC1512505pI;
                            }
                        }
                    }
                } else if (holder instanceof C2261751DXu) {
                    ((C2261751DXu) holder).h2(super.getBasicItemCount());
                }
            }
            C1DYJ c1dyj2 = this.V0;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("onBindBasicViewHolder");
            sb5.append(itemViewType);
            c1dyj2.LIZ(StringBuilderCache.release(sb5).hashCode());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.pos.pos6", "obibas3vhol", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("onBindBasicViewHolder() error: ");
            sb6.append(e.getMessage());
            PandaLog.LIZIZ("PostAwemeAdapter", StringBuilderCache.release(sb6));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0401 A[PHI: r6
      0x0401: PHI (r6v20 ??) = (r6v27 ??), (r6v28 ??), (r6v29 ??) binds: [B:128:0x03ff, B:76:0x023c, B:37:0x010e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x029c  */
    /* JADX WARN: Type inference failed for: r2v38, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r2v46, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r2v65, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.0W47] */
    /* JADX WARN: Type inference failed for: r6v10, types: [com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder] */
    /* JADX WARN: Type inference failed for: r6v11, types: [com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.DraftBoxViewHolder] */
    /* JADX WARN: Type inference failed for: r6v14, types: [com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.SingleDraftBoxViewHolder] */
    /* JADX WARN: Type inference failed for: r6v15, types: [X.1DXN] */
    /* JADX WARN: Type inference failed for: r6v16, types: [X.10xo] */
    /* JADX WARN: Type inference failed for: r6v17, types: [X.10xn] */
    /* JADX WARN: Type inference failed for: r6v18, types: [com.ss.android.ugc.aweme.profile.adapter.LiveViewHolder] */
    /* JADX WARN: Type inference failed for: r6v19, types: [com.ss.android.ugc.aweme.profile.tab.adapter.postguide.PostGuideViewHolder] */
    /* JADX WARN: Type inference failed for: r6v2, types: [androidx.recyclerview.widget.RecyclerView$ViewHolder] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v22, types: [com.ss.android.ugc.aweme.profile.tab2.vh.holders.PublishGuideStripesHolder] */
    /* JADX WARN: Type inference failed for: r6v23, types: [com.ss.android.ugc.aweme.profile.tab2.vh.holders.PublishGuideCoverHolder] */
    /* JADX WARN: Type inference failed for: r6v24, types: [com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.PrivateAndDraftViewHolder] */
    /* JADX WARN: Type inference failed for: r6v25, types: [com.ss.android.ugc.aweme.profile.adapter.UnLoginViewMoreGuideCoverHolder] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.recyclerview.widget.RecyclerView$ViewHolder] */
    /* JADX WARN: Type inference failed for: r6v4, types: [X.1DXu] */
    /* JADX WARN: Type inference failed for: r6v5, types: [X.1DYb] */
    /* JADX WARN: Type inference failed for: r6v6, types: [X.10ME] */
    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateBasicViewHolder(android.view.ViewGroup r21, int r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1186
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter.onCreateBasicViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    public final void LLZZLLIL(ProfileAwemeHolder profileAwemeHolder, Aweme aweme, int i) {
        if (!this.g1) {
            C19361010i5 c19361010i5LIZ = C19348110g0.LIZ(this.C);
            if (c19361010i5LIZ != null) {
                c19361010i5LIZ.LIZ.LIZ(null, "event_bind_first_aweme");
            }
            this.g1 = true;
        }
        int i2 = this.T1;
        profileAwemeHolder.getClass();
        C1DXT c1dxt = (C1DXT) profileAwemeHolder.h2(C1DXT.class);
        if (c1dxt != null) {
            m(c1dxt);
        }
        profileAwemeHolder.bind(aweme);
        Fragment fragment = this.I;
        if (fragment != null) {
            C19293210Tf.LIZ(fragment, this.C).LJIILJJIL(0, i, i2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<?> payloads) {
        Aweme awemeLLLZLZ;
        ProfileAwemeHolder profileAwemeHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.C2 = Math.max(this.C2, i);
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        Object obj = payloads.get(0);
        if (obj instanceof Integer) {
            if (Intrinsics.areEqual(obj, (Object) 1)) {
                if (getItemViewType(i) == 0 && (awemeLLLZLZ = LLLZLZ(i)) != null && (holder instanceof ProfileAwemeHolder) && (profileAwemeHolder = (ProfileAwemeHolder) holder) != null) {
                    profileAwemeHolder.l2(awemeLLLZLZ);
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(obj, (Object) 3) || getItemViewType(i) != 4) {
                return;
            }
            LLLZIL(i, holder);
        }
    }

    public final void n(MediaMixList mediaMixList, MediaPlayletList mediaPlayletList, MediaPlayletList mediaPlayletList2, User user) {
        List<MixStruct> listLJJLIIIJLJLI;
        List<SeriesStructV2> listLJJLIIIJLJLI2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        List<SeriesStructV2> listLJJLIIIJLJLI3;
        this.y2 = true;
        if (mediaMixList == null) {
            listLJJLIIIJLJLI = new ArrayList<>();
        } else {
            listLJJLIIIJLJLI = mediaMixList.LJJLIIIJLJLI();
        }
        if (mediaPlayletList == null) {
            listLJJLIIIJLJLI2 = new ArrayList<>();
        } else {
            listLJJLIIIJLJLI2 = mediaPlayletList.LJJLIIIJLJLI();
        }
        if ((listLJJLIIIJLJLI != null && listLJJLIIIJLJLI.size() > 0) || (!SeriesTabControlByServer.LIZ() && listLJJLIIIJLJLI2 != null && listLJJLIIIJLJLI2.size() > 0)) {
            z = true;
        } else {
            z = false;
        }
        if (mediaPlayletList2 != null && (listLJJLIIIJLJLI3 = mediaPlayletList2.LJJLIIIJLJLI()) != null && listLJJLIIIJLJLI3.size() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (getItemViewType(0) == 4) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (C198800it.LIZ && !this.C) {
            if (!LLZ() && !z && !z2) {
                z4 = false;
            } else {
                z4 = true;
            }
            this.p1 = z4;
        } else {
            boolean z5 = this.v1;
            this.u1 = z;
            this.v1 = z5;
            this.x1 = z2;
        }
        this.T = mediaMixList;
        if (!SeriesTabControlByServer.LIZ()) {
            this.U = mediaPlayletList;
            Boolean boolLJJIL = C1701890uHQ.LIZIZ.LJJIL(user);
            Intrinsics.checkNotNullExpressionValue(boolLJJIL, "hasSeriesTab(...)");
            this.H3 = boolLJJIL.booleanValue();
        }
        this.V = mediaPlayletList2;
        if (z || z2) {
            if (z3) {
                notifyItemChanged(0);
            } else {
                this.y2 = true;
                notifyItemInserted(0);
            }
            InterfaceC2262711Dac interfaceC2262711Dac = this.H;
            if (interfaceC2262711Dac != null) {
                interfaceC2262711Dac.LLIFFJFJJ();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostAwemeAdapter(FragmentActivity fragmentActivity, boolean z, InterfaceC1477705jg onAwemeClickListener, InterfaceC869940Xxl<RecyclerView.ViewHolder> onViewAttachedToWindowListener, String str, String str2, InterfaceC2262711Dac interfaceC2262711Dac, Fragment fragment) {
        String str3;
        super(true);
        Intrinsics.checkNotNullParameter(onAwemeClickListener, "onAwemeClickListener");
        Intrinsics.checkNotNullParameter(onViewAttachedToWindowListener, "onViewAttachedToWindowListener");
        this.B = fragmentActivity;
        this.C = z;
        this.D = onAwemeClickListener;
        this.E = onViewAttachedToWindowListener;
        this.F = str;
        this.G = str2;
        this.H = interfaceC2262711Dac;
        this.I = fragment;
        if (z) {
            str3 = "personal_homepage";
        } else {
            str3 = "others_homepage";
        }
        this.f11869J = str3;
        this.f11871X = true;
        this.V0 = new C1DYJ();
        this.H1 = new ArrayList<>();
        this.L1 = PostLayoutType.triplex;
        this.v2 = new C1DY2(this);
        this.x2 = -1;
        this.y2 = true;
        this.C2 = -1;
        this.o3 = -1;
        this.C3 = -1L;
        this.G3 = -1L;
    }
}
