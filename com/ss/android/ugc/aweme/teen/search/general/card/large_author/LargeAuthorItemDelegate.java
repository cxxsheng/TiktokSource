package com.ss.android.ugc.aweme.teen.search.general.card.large_author;

import X.AbstractC1309930k5E;
import X.C1310220k5h;
import X.C1310240k5j;
import X.C2203208dP;
import X.C2224908gu;
import X.InterfaceC1067450dm8;
import X.InterfaceC1220630hlC;
import X.InterfaceC1309980k5J;
import X.InterfaceC1310170k5c;
import X.InterfaceC1310180k5d;
import X.ViewOnLayoutChangeListenerC1310190k5e;
import Y.AObjectS83S0200000_28;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.alading.ScrollToOpenLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.base.model.TeenUserLargeCard;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.track.TeenTrackMobHelper;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.DiggChangeEvent;
import com.ss.android.ugc.aweme.teen.search.general.TeenSearchGeneralViewModel;
import com.ss.android.ugc.aweme.teen.search.general.card.large_author.LargeAuthorItemDelegate;
import com.ss.android.ugc.aweme.teen.search.general.ui.util.RecyclerViewExKt;
import com.ss.android.ugc.aweme.teen.search.general.ui.widget.TeenSearchAuthorItemView;
import com.ss.android.ugc.aweme.teen.search.general.ui.widget.snappager.PagerSnapAlignHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class LargeAuthorItemDelegate extends AbstractC1309930k5E<TeenUserLargeCard> implements InterfaceC1310180k5d, InterfaceC1310170k5c {
    public ViewOnLayoutChangeListenerC1310190k5e c;
    public final Lazy d;
    public TeenUserLargeCard e;
    public User f;
    public final AObjectS83S0200000_28 g;
    public final C1310240k5j h;

    @Override // X.InterfaceC1310180k5d
    public final InterfaceC1309980k5J W() {
        return this.c;
    }

    @Override // X.InterfaceC1310170k5c
    public final void a0() {
        C2224908gu.LIZLLL(this.a);
    }

    @Override // X.AbstractC1309930k5E
    public final void LJFF() {
        this.c = new ViewOnLayoutChangeListenerC1310190k5e(this.b);
    }

    @Override // X.AbstractC1309930k5E
    public final void LIZ() {
        MutableLiveData mutableLiveData;
        TeenSearchGeneralViewModel teenSearchGeneralViewModel = (TeenSearchGeneralViewModel) this.d.getValue();
        if (teenSearchGeneralViewModel != null && (mutableLiveData = teenSearchGeneralViewModel.p) != null) {
            mutableLiveData.observeForever(this.g);
        }
        EventBusWrapper.register(this);
    }

    @Override // X.InterfaceC1310170k5c
    public final List<View> getMobShowDetectViews() {
        List<View> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(this.a);
        listMutableListOf.addAll(RecyclerViewExKt.LIZJ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.a_k_res_0x7f0a0ccc)));
        return listMutableListOf;
    }

    @Override // X.InterfaceC1310180k5d
    public final View getVideoPlayerView() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.a_k_res_0x7f0a0ccc), 0);
    }

    @Override // X.AbstractC1309930k5E
    public final void LIZJ() {
        MutableLiveData mutableLiveData;
        if (this.c != null) {
            RecyclerView rv = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.a_k_res_0x7f0a0ccc);
            Intrinsics.checkNotNullParameter(rv, "rv");
            rv.stopScroll();
        }
        TeenSearchGeneralViewModel teenSearchGeneralViewModel = (TeenSearchGeneralViewModel) this.d.getValue();
        if (teenSearchGeneralViewModel != null && (mutableLiveData = teenSearchGeneralViewModel.p) != null) {
            mutableLiveData.removeObserver(this.g);
        }
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC1309930k5E
    public final void LIZLLL() {
        C2203208dP.LIZIZ(this.a, this.h);
        C2203208dP.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.z9x), C2203208dP.LIZJ(new ALambdaS912S0100000_28(this, 585)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.rjd).setVisibility(8);
        ViewOnLayoutChangeListenerC1310190k5e viewOnLayoutChangeListenerC1310190k5e = this.c;
        if (viewOnLayoutChangeListenerC1310190k5e != null) {
            Context context = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            RecyclerView rv = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.a_k_res_0x7f0a0ccc);
            Intrinsics.checkNotNullParameter(rv, "rv");
            rv.setAdapter(viewOnLayoutChangeListenerC1310190k5e.c);
            viewOnLayoutChangeListenerC1310190k5e.b = rv;
            rv.addOnScrollListener(viewOnLayoutChangeListenerC1310190k5e);
            rv.setLayoutManager(new LinearLayoutManager(context, 0, false));
            rv.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Vw
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    int itemCount;
                    int iDp2px;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    int iDp2px2 = 0;
                    if (adapter != null) {
                        itemCount = adapter.getItemCount();
                    } else {
                        itemCount = 0;
                    }
                    outRect.top = UnitUtils.dp2px(4);
                    double d = 16;
                    outRect.bottom = UnitUtils.dp2px(d);
                    if (childAdapterPosition == 0) {
                        iDp2px = UnitUtils.dp2px(d);
                    } else {
                        iDp2px = UnitUtils.dp2px(8);
                    }
                    outRect.left = iDp2px;
                    if (childAdapterPosition == itemCount - 1) {
                        iDp2px2 = UnitUtils.dp2px(d);
                    }
                    outRect.right = iDp2px2;
                }
            });
            PagerSnapAlignHelper pagerSnapAlignHelper = new PagerSnapAlignHelper();
            pagerSnapAlignHelper.LIZJ(0);
            pagerSnapAlignHelper.LIZIZ(8);
            pagerSnapAlignHelper.attachToRecyclerView(rv);
            rv.setItemAnimator(null);
            rv.setHasFixedSize(true);
        }
        View view = this.a;
        view.setTag(R.id.z92, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_k_res_0x7f0a0ccc));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0k5j] */
    public LargeAuthorItemDelegate(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        new ArrayList();
        this.d = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 926));
        this.g = new AObjectS83S0200000_28(this, itemView, 27);
        this.h = new InterfaceC1067450dm8() { // from class: X.0k5j
            @Override // X.InterfaceC1067450dm8
            public final ITrackContext mh() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 referrerTrackNode() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 parentTrackNode() {
                TeenAmeBaseFragment teenAmeBaseFragment;
                C1310450k64 c1310450k64 = this.a.b;
                if (c1310450k64 != null) {
                    teenAmeBaseFragment = c1310450k64.LIZ;
                } else {
                    teenAmeBaseFragment = null;
                }
                if (!(teenAmeBaseFragment instanceof InterfaceC1067450dm8)) {
                    return null;
                }
                return (InterfaceC1067450dm8) teenAmeBaseFragment;
            }

            @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
            public final void w9(C03B7 params) {
                String strOptString;
                JSONObject mobData;
                Intrinsics.checkNotNullParameter(params, "params");
                LargeAuthorItemDelegate largeAuthorItemDelegate = this.a;
                params.LIZJ("author_with_video", "show_type", false, "default");
                params.LIZJ(UGCMonitor.TYPE_VIDEO, "click_type", false, "default");
                TeenUserLargeCard teenUserLargeCard = largeAuthorItemDelegate.e;
                if (teenUserLargeCard != null && (mobData = teenUserLargeCard.getMobData()) != null) {
                    strOptString = mobData.optString("search_attach_info");
                } else {
                    strOptString = null;
                }
                params.LIZJ(strOptString, "search_attach_info", false, "default");
                User user = largeAuthorItemDelegate.f;
                if (user != null) {
                    TeenTrackMobHelper.LIZ.fillTrackParams(params, user);
                }
                params.LIZJ(1, "can_auto_play", false, "default");
            }
        };
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onChangeDiggEvent(DiggChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ViewOnLayoutChangeListenerC1310190k5e viewOnLayoutChangeListenerC1310190k5e = this.c;
        if (viewOnLayoutChangeListenerC1310190k5e != null) {
            Aweme aweme = event.getAweme();
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            C1310220k5h c1310220k5h = viewOnLayoutChangeListenerC1310190k5e.c;
            c1310220k5h.getClass();
            Iterator it = ((ArrayList) c1310220k5h.b).iterator();
            int i = 0;
            int i2 = -1;
            while (it.hasNext()) {
                Object next = it.next();
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(aweme.getAid(), ((Aweme) next).getAid())) {
                    i2 = i;
                }
                i = i3;
            }
            if (i2 != -1) {
                c1310220k5h.notifyItemChanged(i2, aweme);
            }
        }
    }

    @Override // X.AbstractC1309930k5E
    public final void LIZIZ(int i, Object obj) {
        boolean z;
        LinearLayoutManager linearLayoutManager;
        TeenUserLargeCard teenUserLargeCard = (TeenUserLargeCard) obj;
        if (teenUserLargeCard != null) {
            this.e = teenUserLargeCard;
            this.f = teenUserLargeCard.getUserInfo();
            ((TeenSearchAuthorItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.z9x)).E1(teenUserLargeCard.getUserInfo());
            List<Aweme> awemeList = teenUserLargeCard.getAwemeList();
            if (awemeList != null && !awemeList.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.v5k).setVisibility(8);
                return;
            }
            ViewOnLayoutChangeListenerC1310190k5e viewOnLayoutChangeListenerC1310190k5e = this.c;
            if (viewOnLayoutChangeListenerC1310190k5e != null) {
                RecyclerView rv = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.a_k_res_0x7f0a0ccc);
                Intrinsics.checkNotNullParameter(rv, "rv");
                viewOnLayoutChangeListenerC1310190k5e.d = i;
                C1310220k5h c1310220k5h = viewOnLayoutChangeListenerC1310190k5e.c;
                int size = ((ArrayList) c1310220k5h.b).size();
                ((ArrayList) c1310220k5h.b).clear();
                c1310220k5h.notifyItemRangeRemoved(0, size);
                c1310220k5h.notifyItemRangeChanged(0, size);
                if (awemeList != null) {
                    ((ArrayList) c1310220k5h.b).addAll(awemeList);
                }
                c1310220k5h.notifyItemRangeInserted(0, size);
                c1310220k5h.c = i;
                RecyclerView.LayoutManager layoutManager = rv.getLayoutManager();
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    linearLayoutManager.scrollToPositionWithOffset(0, 0);
                }
            }
            final ScrollToOpenLayout scrollToOpenLayout = (ScrollToOpenLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.v5k);
            C2203208dP.LIZ(scrollToOpenLayout, C2203208dP.LIZJ(AFLambdaS356S0000000_4.get$arr$(604)));
            scrollToOpenLayout.setVisibility(0);
            final User userInfo = teenUserLargeCard.getUserInfo();
            if (userInfo == null) {
                return;
            }
            scrollToOpenLayout.setOnScrollToEndListener(new InterfaceC1220630hlC() { // from class: X.0k5k
                @Override // X.InterfaceC1220630hlC
                public final void LJII() {
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(scrollToOpenLayout.getContext(), "//teen_mode_only/author_profile");
                    smartRouteBuildRoute.withParam("sec_user_id", userInfo.getSecUid());
                    smartRouteBuildRoute.withParam("enter_from", "general_search");
                    smartRouteBuildRoute.withParam("user", (Serializable) userInfo);
                    smartRouteBuildRoute.withParam("mob_map", new HashMap(TeenTrackMobHelper.LIZ.read(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.v5k), null)));
                    smartRouteBuildRoute.open();
                }
            });
        }
    }
}
