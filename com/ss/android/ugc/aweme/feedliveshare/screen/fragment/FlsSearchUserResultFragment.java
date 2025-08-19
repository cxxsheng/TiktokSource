package com.ss.android.ugc.aweme.feedliveshare.screen.fragment;

import X.C10LK;
import X.C19273510Lq;
import X.C2193408bp;
import X.C414110G5m;
import X.InterfaceC1512505pI;
import X.InterfaceC19264610If;
import X.InterfaceC19265010Ij;
import X.InterfaceC830090Waa;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS125S0100000_38;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.screen.api.IFeedLiveShareProfileApi;
import com.ss.android.ugc.aweme.feedliveshare.screen.widget.FlsSearchUserAdapter;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FlsSearchUserResultFragment extends AmeBaseFragment implements InterfaceC19264610If, InterfaceC19265010Ij, InterfaceC1512505pI {
    public final AwemeListPanelParams c;
    public final InterfaceC830090Waa d;
    public RecyclerView e;
    public FlsSearchUserAdapter f;
    public DmtStatusView g;
    public DmtStatusView.Builder h;
    public View j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public String f10202m;
    public String n;
    public String o;
    public String p;
    public long q;
    public boolean r;
    public final CompositeDisposable s;

    /* renamed from: t, reason: collision with root package name */
    public long f10203t;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feedliveshare/screen/fragment/FlsSearchUserResultFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FlsSearchUserResultFragment";
    }

    @Override // X.InterfaceC19265010Ij
    public final void dw() {
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.s.dispose();
    }

    @Override // X.InterfaceC19265010Ij
    public final void zw() {
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(false);
        }
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        if (!this.r) {
            return;
        }
        this.f10203t = 0L;
        FlsSearchUserAdapter flsSearchUserAdapter = this.f;
        if (flsSearchUserAdapter != null) {
            flsSearchUserAdapter.showLoadMoreLoading();
        }
        xV(this.q);
    }

    public final void uV() {
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            C2193408bp.LIZ(recyclerView);
        }
        View view = this.j;
        if (view != null) {
            C2193408bp.LIZ(view);
        }
        View view2 = this.k;
        if (view2 != null) {
            C2193408bp.LIZ(view2);
        }
        this.f10203t = System.currentTimeMillis();
        this.q = 0L;
        DmtStatusView dmtStatusView = this.g;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
        xV(this.q);
    }

    public final void vV() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String curUserId = AccountProxyService.userService().getCurUserId();
        C19273510Lq c19273510Lq = this.c.LJ;
        String str8 = null;
        if (c19273510Lq != null) {
            str = c19273510Lq.LIZJ;
        } else {
            str = null;
        }
        if (!TextUtils.equals(curUserId, str)) {
            str2 = "guest";
        } else {
            str2 = "anchor";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("function_type", "co_play_watch");
        C19273510Lq c19273510Lq2 = this.c.LJ;
        if (c19273510Lq2 != null) {
            str3 = c19273510Lq2.LIZJ;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", str3);
        C19273510Lq c19273510Lq3 = this.c.LJ;
        if (c19273510Lq3 != null) {
            str4 = c19273510Lq3.LIZLLL;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", str4);
        C19273510Lq c19273510Lq4 = this.c.LJ;
        if (c19273510Lq4 != null) {
            str5 = c19273510Lq4.LJFF;
        } else {
            str5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("privacy_status", str5);
        eventMapBuilderNewBuilder.appendParam("user_type", str2);
        eventMapBuilderNewBuilder.appendParam("search_keyword", this.f10202m);
        eventMapBuilderNewBuilder.appendParam("search_method", this.n);
        eventMapBuilderNewBuilder.appendParam("tab_name", "user");
        if (Intrinsics.areEqual(str2, "guest")) {
            C19273510Lq c19273510Lq5 = this.c.LJ;
            if (c19273510Lq5 != null) {
                str6 = c19273510Lq5.LJI;
            } else {
                str6 = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", str6);
            C19273510Lq c19273510Lq6 = this.c.LJ;
            if (c19273510Lq6 != null) {
                str7 = c19273510Lq6.LJII;
            } else {
                str7 = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", str7);
            C19273510Lq c19273510Lq7 = this.c.LJ;
            if (c19273510Lq7 != null) {
                str8 = c19273510Lq7.LJIIIIZZ;
            }
            eventMapBuilderNewBuilder.appendParam("action_type", str8);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_search_session_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsSearchUserResultFragment", "com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsSearchUserResultFragment", "reportSearchPageShow", "()V", "0");
    }

    public final void xV(long j) {
        IFeedLiveShareProfileApi iFeedLiveShareProfileApi = C414110G5m.LIZ;
        String keyword = this.f10202m;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.s.add(C414110G5m.LIZ.getAwemeSearchUserList(j, keyword, 15, 1, "friend_room_search").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 354), 64), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 355), 64)));
    }

    public final void wV(int i) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        if (this.f10203t <= 0) {
            return;
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        C19273510Lq c19273510Lq = this.c.LJ;
        String str8 = null;
        if (c19273510Lq != null) {
            str = c19273510Lq.LIZJ;
        } else {
            str = null;
        }
        if (!TextUtils.equals(curUserId, str)) {
            str2 = "guest";
        } else {
            str2 = "anchor";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f10203t;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("function_type", "co_play_watch");
        C19273510Lq c19273510Lq2 = this.c.LJ;
        if (c19273510Lq2 != null) {
            str3 = c19273510Lq2.LIZJ;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", str3);
        C19273510Lq c19273510Lq3 = this.c.LJ;
        if (c19273510Lq3 != null) {
            str4 = c19273510Lq3.LIZLLL;
        } else {
            str4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", str4);
        C19273510Lq c19273510Lq4 = this.c.LJ;
        if (c19273510Lq4 != null) {
            str5 = c19273510Lq4.LJFF;
        } else {
            str5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("privacy_status", str5);
        eventMapBuilderNewBuilder.appendParam("user_type", str2);
        eventMapBuilderNewBuilder.appendParam("search_keyword", this.f10202m);
        eventMapBuilderNewBuilder.appendParam("search_method", this.n);
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        eventMapBuilderNewBuilder.appendParam("is_success", i);
        if (Intrinsics.areEqual(str2, "guest")) {
            C19273510Lq c19273510Lq5 = this.c.LJ;
            if (c19273510Lq5 != null) {
                str6 = c19273510Lq5.LJI;
            } else {
                str6 = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", str6);
            C19273510Lq c19273510Lq6 = this.c.LJ;
            if (c19273510Lq6 != null) {
                str7 = c19273510Lq6.LJII;
            } else {
                str7 = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", str7);
            C19273510Lq c19273510Lq7 = this.c.LJ;
            if (c19273510Lq7 != null) {
                str8 = c19273510Lq7.LJIIIIZZ;
            }
            eventMapBuilderNewBuilder.appendParam("action_type", str8);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_search", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsSearchUserResultFragment", "com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsSearchUserResultFragment", "reportSearchResult", "(I)V", "0");
    }

    public FlsSearchUserResultFragment(AwemeListPanelParams params, InterfaceC830090Waa searchListener) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(searchListener, "searchListener");
        this.c = params;
        this.d = searchListener;
        this.f10202m = "";
        this.n = "";
        this.o = "";
        this.p = "";
        this.r = true;
        this.s = new CompositeDisposable();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.e = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wpt);
        Context context = getContext();
        if (context != null) {
            FlsSearchUserAdapter flsSearchUserAdapter = new FlsSearchUserAdapter(context, this.d);
            this.f = flsSearchUserAdapter;
            flsSearchUserAdapter.setShowFooter(true);
            FlsSearchUserAdapter flsSearchUserAdapter2 = this.f;
            if (flsSearchUserAdapter2 != null) {
                flsSearchUserAdapter2.o = this;
            }
        }
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            recyclerView.setOverScrollMode(2);
            recyclerView.setLayoutManager(new WrapLinearLayoutManager(getActivity(), 1));
            recyclerView.setAdapter(this.f);
        }
        this.g = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y0u);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y0z);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y00);
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2185));
        }
        Context context2 = getContext();
        if (context2 != null) {
            this.h = DmtStatusView.Builder.createDefaultBuilder(context2);
            DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(context2, R.style.__res_0x7f120720));
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context2.getResources(), R.color.TextSecondary));
            dmtTextView.setText(R.string.__res_0x7f11312b);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 2187));
            DmtStatusView.Builder builder = this.h;
            if (builder != null) {
                builder.setErrorView(dmtTextView);
            }
            DmtTextView dmtTextView2 = new DmtTextView(new ContextThemeWrapper(context2, R.style.__res_0x7f120720));
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context2.getResources(), R.color.TextSecondary));
            dmtTextView2.setText(R.string.__res_0x7f11312b);
            DmtStatusView.Builder builder2 = this.h;
            if (builder2 != null) {
                builder2.setEmptyView(dmtTextView2);
            }
            DmtStatusView dmtStatusView = this.g;
            if (dmtStatusView != null) {
                dmtStatusView.reset();
            }
            DmtStatusView dmtStatusView2 = this.g;
            if (dmtStatusView2 != null) {
                dmtStatusView2.setBuilder(this.h);
            }
        }
        An(this.o, this.p, false);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d11b5, viewGroup, false);
    }

    @Override // X.InterfaceC19264610If
    public final void An(String keyword, String source, boolean z) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.e == null) {
            this.o = keyword;
            this.p = source;
            return;
        }
        if (StringUtils.isEmpty(keyword)) {
            return;
        }
        C10LK.LJFF(getContext(), this.e);
        if (z) {
            this.n = "";
        }
        if (Intrinsics.areEqual(keyword, this.f10202m)) {
            vV();
            return;
        }
        this.f10202m = keyword;
        this.n = source;
        vV();
        uV();
    }
}
