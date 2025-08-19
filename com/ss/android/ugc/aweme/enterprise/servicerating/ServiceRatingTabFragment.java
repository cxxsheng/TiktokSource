package com.ss.android.ugc.aweme.enterprise.servicerating;

import X.AbstractC1060640db9;
import X.C0GZF;
import X.C14FG;
import X.C20553415Nx;
import X.InterfaceC1512505pI;
import Y.ACListenerS46S0100000_9;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.util.CommentDisplayHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.model.RawCommentData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ServiceRatingTabFragment extends AbstractC1060640db9 implements InterfaceC1512505pI {
    public static final /* synthetic */ int p = 0;
    public long j;
    public long k;
    public RawCommentData l;
    public boolean n;
    public Map<Integer, View> h = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9719m = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 56));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 55));

    @Override // X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/enterprise/servicerating/ServiceRatingTabFragment";
    }

    @Override // X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ServiceRatingTabFragment";
    }

    @Override // X.AbstractC1060640db9
    public final int uV() {
        return 13;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        zV().Zk1(this.c, LoadType.LOAD_MORE);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.h.clear();
    }

    @Override // X.InterfaceC1057810dWa
    public final RecyclerView provideScrollView() {
        return (RecyclerView) _$_findCachedViewById(R.id.xu8);
    }

    @Override // X.AbstractC1060640db9
    public final void refresh() {
        zV().Zk1(this.c, LoadType.REFRESH);
    }

    public final C20553415Nx xV() {
        return (C20553415Nx) this.o.getValue();
    }

    public final ServiceRatingViewModel zV() {
        return (ServiceRatingViewModel) this.f9719m.getValue();
    }

    @Override // X.AbstractC1060640db9
    public final void onTabUnSelected() {
        String aid;
        String authorUid;
        if (this.k == 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.k;
        long componentCount = this.j;
        if (componentCount == 0) {
            RawCommentData rawCommentData = this.l;
            if (rawCommentData != null) {
                componentCount = rawCommentData.getComponentCount();
            } else {
                componentCount = 0;
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme = this.c;
        Long lValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.c;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        RawCommentData rawCommentData2 = this.l;
        if (rawCommentData2 != null) {
            lValueOf = Long.valueOf(rawCommentData2.getComponentId());
        }
        eventMapBuilderNewBuilder.appendParam("component_id", lValueOf);
        eventMapBuilderNewBuilder.appendParam("appraisal_num", componentCount);
        eventMapBuilderNewBuilder.appendParam("duration_time", jElapsedRealtime);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("appraisal_tab_disappear", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingTabFragment", "com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingTabFragment", "onTabUnSelected", "()V", "0");
        this.k = 0L;
    }

    @Override // X.InterfaceC1057810dWa
    public final String getTabDisplayTitle() {
        String str;
        Object objCreateFailure;
        boolean z;
        Aweme aweme = this.c;
        String str2 = "服务评价";
        long j = 0;
        if (aweme != null && (str = aweme.rawCommentData) != null) {
            try {
                objCreateFailure = (RawCommentData) GsonUtil.getGson().fromJson(str, RawCommentData.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.en.ser8.ser9", "gtabdis1tit", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            String str3 = null;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            RawCommentData rawCommentData = (RawCommentData) objCreateFailure;
            if (rawCommentData != null) {
                String commentTagName = rawCommentData.getCommentTagName();
                if (commentTagName != null) {
                    if (commentTagName.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str3 = commentTagName;
                    }
                    if (str3 != null) {
                        str2 = str3;
                    }
                }
                long componentCount = rawCommentData.getComponentCount();
                long j2 = this.j;
                if (j2 != 0) {
                    componentCount = j2;
                }
                j = componentCount;
            }
        }
        if (!AccountProxyService.userService().isLogin()) {
            return str2;
        }
        return str2 + ' ' + CommentDisplayHelper.getDisplayCount(Long.valueOf(j));
    }

    public final View _$_findCachedViewById(int i) {
        if (this.h == null) {
            this.h = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.h.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.h.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public final void onTabSelected(String str) {
        String aid;
        String authorUid;
        this.k = SystemClock.elapsedRealtime();
        long componentCount = this.j;
        if (componentCount == 0) {
            RawCommentData rawCommentData = this.l;
            if (rawCommentData != null) {
                componentCount = rawCommentData.getComponentCount();
            } else {
                componentCount = 0;
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme = this.c;
        Long lValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.c;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        RawCommentData rawCommentData2 = this.l;
        if (rawCommentData2 != null) {
            lValueOf = Long.valueOf(rawCommentData2.getComponentId());
        }
        eventMapBuilderNewBuilder.appendParam("component_id", lValueOf);
        eventMapBuilderNewBuilder.appendParam("appraisal_num", componentCount);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("appraisal_tab_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingTabFragment", "com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingTabFragment", "onTabSelected", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1060640db9, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        RecyclerView.LayoutManager layoutManager;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        super.setUserVisibleHint(z);
        if (z && xV().getItemCount() != 0) {
            RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.xu8);
            if (recyclerView != null) {
                layoutManager = recyclerView.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if (!(layoutManager instanceof LinearLayoutManager)) {
                return;
            }
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition != -1 && iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
                if (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
                    while (true) {
                        try {
                            RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.xu8);
                            if (recyclerView2 != null) {
                                viewHolderFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
                            } else {
                                viewHolderFindViewHolderForAdapterPosition = null;
                            }
                            if ((viewHolderFindViewHolderForAdapterPosition instanceof ServiceRatingItemViewHolder) && ((ServiceRatingItemViewHolder) viewHolderFindViewHolderForAdapterPosition) != null) {
                                Function1<ServiceRatingCommentInfo, Unit> function1 = xV().y;
                                Object obj = xV().mItems.get(iFindFirstVisibleItemPosition);
                                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                                function1.invoke(obj);
                            }
                            if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                                break;
                            } else {
                                iFindFirstVisibleItemPosition++;
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.en.ser8.ser9", "seusvishin", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                            return;
                        }
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            }
        }
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public final void onCommentPageDismiss(Activity activity, String clickType) {
        long jElapsedRealtime;
        String aid;
        String authorUid;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        long componentCount = this.j;
        if (componentCount == 0) {
            RawCommentData rawCommentData = this.l;
            if (rawCommentData != null) {
                componentCount = rawCommentData.getComponentCount();
            } else {
                componentCount = 0;
            }
        }
        if (this.k == 0) {
            jElapsedRealtime = 0;
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime() - this.k;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme = this.c;
        Long lValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.c;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        RawCommentData rawCommentData2 = this.l;
        if (rawCommentData2 != null) {
            lValueOf = Long.valueOf(rawCommentData2.getComponentId());
        }
        eventMapBuilderNewBuilder.appendParam("component_id", lValueOf);
        eventMapBuilderNewBuilder.appendParam("appraisal_num", componentCount);
        eventMapBuilderNewBuilder.appendParam("duration_time", jElapsedRealtime);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("appraisal_tab_disappear", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingTabFragment", "com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingTabFragment", "onCommentPageDismiss", "(Landroid/app/Activity;Ljava/lang/String;)V", "0");
        this.k = 0L;
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public final void onCommentPageShow(Activity activity, Integer num) {
        Object objCreateFailure;
        String aid;
        String authorUid;
        String str;
        Long lValueOf = null;
        try {
            Gson gson = GsonUtil.getGson();
            Aweme aweme = this.c;
            if (aweme != null) {
                str = aweme.rawCommentData;
            } else {
                str = null;
            }
            objCreateFailure = (RawCommentData) gson.fromJson(str, RawCommentData.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.en.ser8.ser9", "ocom1pags", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        RawCommentData rawCommentData = (RawCommentData) objCreateFailure;
        long componentCount = this.j;
        if (componentCount == 0) {
            if (rawCommentData != null) {
                componentCount = rawCommentData.getComponentCount();
            } else {
                componentCount = 0;
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme2 = this.c;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme3 = this.c;
        if (aweme3 != null) {
            authorUid = aweme3.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (rawCommentData != null) {
            lValueOf = Long.valueOf(rawCommentData.getComponentId());
        }
        eventMapBuilderNewBuilder.appendParam("component_id", lValueOf);
        eventMapBuilderNewBuilder.appendParam("appraisal_num", componentCount);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("appraisal_tab_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingTabFragment", "com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingTabFragment", "onCommentPageShow", "(Landroid/app/Activity;Ljava/lang/Integer;)V", "0");
    }

    @Override // X.AbstractC1060640db9, X.InterfaceC1057810dWa
    public final void onPageParamChange(VideoCommentPageParam videoCommentPageParam, boolean z) {
        Object objCreateFailure;
        String str;
        super.onPageParamChange(videoCommentPageParam, z);
        if (z) {
            DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.xu__res_0x7f0a9bd3);
            if (dmtStatusView != null) {
                dmtStatusView.reset();
            }
            if (this.e && isAdded()) {
                ServiceRatingViewModel serviceRatingViewModelZV = zV();
                serviceRatingViewModelZV.b = 0;
                serviceRatingViewModelZV.c = false;
                serviceRatingViewModelZV.f = CollectionsKt__CollectionsKt.emptyList();
                serviceRatingViewModelZV.d.setValue(LoadStatus.INITIAL);
            }
            xV().clearData();
            this.j = 0L;
            ICommentListPageContainer iCommentListPageContainer = this.g;
            if (iCommentListPageContainer != null) {
                iCommentListPageContainer.Lo(this);
            }
            ServiceRatingViewModel.g.clear();
            Object obj = null;
            try {
                Gson gson = GsonUtil.getGson();
                Aweme aweme = this.c;
                if (aweme != null) {
                    str = aweme.rawCommentData;
                } else {
                    str = null;
                }
                objCreateFailure = (RawCommentData) gson.fromJson(str, RawCommentData.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.en.ser8.ser9", "opagparcha", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            this.l = (RawCommentData) obj;
        }
    }

    @Override // X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        View view_$_findCachedViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            CommentService.LIZ.getClass();
            this.n = CommentServiceImpl.LLLL().LJJIJIL(activity);
        }
        Context context = getContext();
        if (context != null && (view_$_findCachedViewById = _$_findCachedViewById(R.id.xva)) != null) {
            view_$_findCachedViewById.setBackgroundColor(C14FG.LIZ(R.color.__res_0x7f060004, context, this.n));
        }
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.xu8);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            C20553415Nx c20553415NxXV = xV();
            Context context2 = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            c20553415NxXV.b = C14FG.LIZ(R.color.__res_0x7f060198, context2, this.n);
            Context context3 = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            c20553415NxXV.c = C14FG.LIZ(R.color.__res_0x7f060198, context3, this.n);
            c20553415NxXV.LLLLLIL("暂时没有更多评价了");
            c20553415NxXV.o = this;
            recyclerView.setAdapter(c20553415NxXV);
        }
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.xu__res_0x7f0a9bd3);
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            builderCreateDefaultBuilder.setColorMode(this.n ? 1 : 0);
            DuxTextView duxTextView = new DuxTextView(new ContextThemeWrapper(getContext(), R.style.__res_0x7f120720), null, 0);
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.__res_0x7f060198));
            duxTextView.setText("暂无评价");
            builderCreateDefaultBuilder.setEmptyView(duxTextView);
            DuxTextView duxTextView2 = new DuxTextView(new ContextThemeWrapper(getContext(), R.style.__res_0x7f120720), null, 0);
            duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView2.getContext(), R.color.__res_0x7f060198));
            duxTextView2.setText("加载失败，点击重试");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS46S0100000_9(this, 4));
            builderCreateDefaultBuilder.setErrorView(duxTextView2);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        zV().e.observe(getViewLifecycleOwner(), new C0GZF(new ALambdaS893S0100000_9(this, BalanceExecutionNormalLow.ID)));
        zV().d.observe(getViewLifecycleOwner(), new C0GZF(new ALambdaS893S0100000_9(this, 161)));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12bc, viewGroup, false);
    }
}
