package com.ss.android.ugc.aweme.music.adapter.performance.detail;

import X.AbstractC1023460cdB;
import X.C0BGU;
import X.C0BGW;
import X.C0XH9;
import X.C1349800l7X;
import X.C1349860l7d;
import X.C1349870l7e;
import X.C1349890l7g;
import X.C1349920l7j;
import X.C2258008mF;
import X.InterfaceC1349820l7Z;
import X.InterfaceC1349930l7k;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.adapter.performance.MusicPerformanceCommonLogger;
import com.ss.android.ugc.aweme.music.model.MusicPerformanceResponse;
import com.ss.android.ugc.aweme.music.model.MusicPerformanceStruct;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class MusicPerformanceListFragment extends AmeBaseFragment implements C0XH9<MusicPerformanceStruct>, InterfaceC1512505pI {
    public static final /* synthetic */ int l = 0;
    public BaseListPresenter<C1349800l7X> c;
    public DmtStatusView f;
    public FpsRecyclerView g;
    public C1349920l7j k;
    public String d = "";
    public String e = "";
    public final C1349860l7d h = new C0BGW() { // from class: X.0l7d
        @Override // X.C0BGW
        public final void bf() {
        }

        @Override // X.C0BGW
        public final void ur() {
        }

        @Override // X.C0BGW
        public final void jG(MusicPerformanceStruct musicPerformanceStruct) {
            Intrinsics.checkNotNullParameter(musicPerformanceStruct, "musicPerformanceStruct");
        }

        @Override // X.C0BGW
        public final void BF(String id, String schema) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(schema, "schema");
            C1316470kFm.LIZ(schema);
            C1349910l7i.LIZJ(this.a.d, "musician_activity_page", id);
        }
    };
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 433));

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/music/adapter/performance/detail/MusicPerformanceListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MusicPerformanceListFragment";
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<MusicPerformanceStruct> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        if (!isViewValid()) {
            return;
        }
        wV().showLoadMoreLoading();
    }

    @Override // X.C0XH9
    public final void showLoading() {
        DmtStatusView dmtStatusView;
        if (isViewValid() && (dmtStatusView = this.f) != null) {
            dmtStatusView.showLoading();
        }
    }

    public final C0BGU wV() {
        return (C0BGU) this.j.getValue();
    }

    public final boolean uV() {
        Context contextVV = vV();
        if (contextVV == null) {
            contextVV = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (!NetworkUtils.isNetworkAvailable(contextVV)) {
            DmtToast.makeNegativeToast(contextVV, R.string.network_unavailable).show();
            return false;
        }
        return true;
    }

    public final FragmentActivity vV() {
        FragmentActivity activity = getActivity();
        if (activity != null && (!activity.isFinishing())) {
            return activity;
        }
        return null;
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() throws JSONException {
        C1349800l7X model;
        if (!isViewValid()) {
            return;
        }
        BaseListPresenter<C1349800l7X> baseListPresenter = this.c;
        if (baseListPresenter != null && (model = baseListPresenter.getModel()) != null && model.isHasMore()) {
            loadMore();
            return;
        }
        DmtStatusView dmtStatusView = this.f;
        if (dmtStatusView == null) {
            return;
        }
        dmtStatusView.showEmpty();
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() throws JSONException {
        boolean z;
        boolean z2;
        BaseListPresenter<C1349800l7X> baseListPresenter;
        C1349800l7X model;
        BaseListPresenter<C1349800l7X> baseListPresenter2 = this.c;
        if (baseListPresenter2 != null && baseListPresenter2.isLoading()) {
            z = true;
        } else {
            z = false;
        }
        BaseListPresenter<C1349800l7X> baseListPresenter3 = this.c;
        if (baseListPresenter3 != null && (model = baseListPresenter3.getModel()) != null && model.isHasMore()) {
            z2 = true;
        } else {
            z2 = false;
        }
        InterfaceC1349820l7Z interfaceC1349820l7Z = (InterfaceC1349820l7Z) MusicPerformanceCommonLogger.LIZ.getValue();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("user_id", this.d);
        jSONObject.put("sec_user_id", this.e);
        jSONObject.put("network_usable", uV());
        jSONObject.put("has_more", z2);
        jSONObject.put("is_loading", z);
        interfaceC1349820l7Z.d("MusicPerformanceListFragment#loadMore", jSONObject);
        if (!z && z2 && this.d.length() != 0 && (baseListPresenter = this.c) != null) {
            baseListPresenter.sendRequest(4, this.d, this.e);
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        wV().LLLLLLZZ();
    }

    public final void setData(List<MusicPerformanceStruct> list) {
        if (list == null) {
            return;
        }
        FpsRecyclerView fpsRecyclerView = this.g;
        if (fpsRecyclerView != null) {
            fpsRecyclerView.setVisibility(0);
        }
        C0BGU c0bguWV = wV();
        c0bguWV.getClass();
        c0bguWV.w.clear();
        c0bguWV.w.addAll(list);
        c0bguWV.notifyDataSetChanged();
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        DmtStatusView dmtStatusView = this.f;
        if (dmtStatusView != null) {
            dmtStatusView.showError();
        }
        FpsRecyclerView fpsRecyclerView = this.g;
        if (fpsRecyclerView != null) {
            fpsRecyclerView.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onAttach(activity);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("user_id", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.d = string;
            String string2 = arguments.getString("sec_user_id", "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.e = string2;
        }
    }

    public final void xV(boolean z) {
        InterfaceC1349820l7Z interfaceC1349820l7Z = (InterfaceC1349820l7Z) MusicPerformanceCommonLogger.LIZ.getValue();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("user_id", this.d);
        jSONObject.put("sec_user_id", this.e);
        jSONObject.put("is_first", z);
        jSONObject.put("network_usable", uV());
        interfaceC1349820l7Z.d("MusicPerformanceListFragment#checkRequestValid", jSONObject);
        BaseListPresenter<C1349800l7X> baseListPresenter = this.c;
        if (baseListPresenter != null) {
            baseListPresenter.sendRequest(1, this.d, this.e);
        }
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<MusicPerformanceStruct> list, boolean z) {
        if (!isViewValid()) {
            return;
        }
        if (z) {
            wV().resetLoadMoreState();
        } else {
            wV().LLLLLLLLLL();
        }
        setData(list);
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<MusicPerformanceStruct> list, boolean z) {
        if (!isViewValid()) {
            return;
        }
        C1349920l7j c1349920l7j = this.k;
        if (c1349920l7j != null) {
            c1349920l7j.LIZJ.clear();
            c1349920l7j.LIZLLL.clear();
        }
        DmtStatusView dmtStatusView = this.f;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        DmtStatusView dmtStatusView2 = this.f;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setLoadSucceed();
        }
        if (z) {
            wV().resetLoadMoreState();
        } else {
            wV().LLLLLLLLLL();
        }
        setData(list);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        DmtDefaultStatus dmtDefaultStatusLIZ;
        DmtDefaultStatus dmtDefaultStatusLIZIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        BaseListPresenter<C1349800l7X> baseListPresenter = new BaseListPresenter<>();
        baseListPresenter.bindModel(new AbstractC1023460cdB<MusicPerformanceStruct, MusicPerformanceResponse>() { // from class: X.0l7X
            @Override // X.AbstractC1023460cdB
            public final List<MusicPerformanceStruct> getItems() {
                MusicPerformanceResponse data = getData();
                if (data != null) {
                    return data.getList();
                }
                return null;
            }

            @Override // X.AbstractC1023460cdB
            public final boolean isHasMore() {
                MusicPerformanceResponse data = getData();
                if (data == null || !data.hasMore()) {
                    return false;
                }
                return true;
            }

            @Override // X.C0G80
            public final boolean checkParams(Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.length == 3) {
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC1023460cdB
            public final void loadMoreList(Object... params) {
                String strLJJLIIIJLJLI;
                Intrinsics.checkNotNullParameter(params, "params");
                Object obj = params[1];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj;
                Object obj2 = params[2];
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) obj2;
                MusicPerformanceResponse data = getData();
                if (data == null || (strLJJLIIIJLJLI = data.LJJLIIIJLJLI()) == null) {
                    strLJJLIIIJLJLI = "0";
                }
                C1008460cEz.LIZIZ().LIZ(this.mHandler, new CallableC1337750ko6(str, str2, strLJJLIIIJLJLI), 0);
            }

            @Override // X.AbstractC1023460cdB
            public final void refreshList(Object... params) {
                String strLJJLIIIJLJLI;
                MusicPerformanceResponse data;
                Intrinsics.checkNotNullParameter(params, "params");
                Object obj = params[1];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj;
                Object obj2 = params[2];
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) obj2;
                List<MusicPerformanceStruct> items = getItems();
                if (items == null || !items.isEmpty() || (data = getData()) == null || (strLJJLIIIJLJLI = data.LJJLIIIJLJLI()) == null) {
                    strLJJLIIIJLJLI = "0";
                }
                C1008460cEz.LIZIZ().LIZ(this.mHandler, new CallableC1337750ko6(str, str2, strLJJLIIIJLJLI), 0);
            }

            /* JADX WARN: Type inference failed for: r6v1, types: [T, com.ss.android.ugc.aweme.music.model.MusicPerformanceResponse] */
            @Override // X.C0G80
            public final void handleData(Object obj) throws JSONException {
                Object list;
                String strLJJLIIIJLJLI;
                boolean z;
                MusicPerformanceResponse data;
                MusicPerformanceResponse data2;
                List<MusicPerformanceStruct> list2;
                Integer hasMore;
                ?? r6 = (MusicPerformanceResponse) obj;
                InterfaceC1349820l7Z interfaceC1349820l7Z = (InterfaceC1349820l7Z) MusicPerformanceCommonLogger.LIZ.getValue();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Scene.SCENE_SERVICE, this.mListQueryType);
                int iIntValue = -1;
                if (r6 == 0 || (list = r6.getList()) == null) {
                    list = -1;
                }
                jSONObject.put("list_size", list);
                if (r6 == 0 || (strLJJLIIIJLJLI = r6.LJJLIIIJLJLI()) == null) {
                    strLJJLIIIJLJLI = "";
                }
                jSONObject.put("cursor", strLJJLIIIJLJLI);
                if (r6 != 0 && (hasMore = r6.getHasMore()) != null) {
                    iIntValue = hasMore.intValue();
                }
                jSONObject.put("has_more", iIntValue);
                interfaceC1349820l7Z.d("MusicPerformanceViewModel#handleData", jSONObject);
                boolean z2 = false;
                if (r6 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.mIsNewDataEmpty = z;
                if (!z) {
                    int i = this.mListQueryType;
                    if (i != 1) {
                        if (i == 4 && r6 != 0) {
                            List<MusicPerformanceStruct> list3 = r6.getList();
                            if (list3 != null && (!list3.isEmpty()) && (data2 = getData()) != null && (list2 = data2.getList()) != null) {
                                list2.addAll(list3);
                            }
                            MusicPerformanceResponse data3 = getData();
                            if (data3 != null) {
                                data3.LJJLIIIJLLLLLLLZ(r6.LJJLIIIJLJLI());
                            }
                            MusicPerformanceResponse data4 = getData();
                            if (data4 != null) {
                                if (r6.hasMore() && (data = getData()) != null && data.hasMore()) {
                                    z2 = true;
                                }
                                data4.setHasMore(z2);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    this.mData = r6;
                    return;
                }
                MusicPerformanceResponse data5 = getData();
                if (data5 == null) {
                    return;
                }
                data5.setHasMore(false);
            }
        });
        baseListPresenter.LJJ(this);
        this.c = baseListPresenter;
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(view.getContext());
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        FragmentActivity fragmentActivityVV = vV();
        if (fragmentActivityVV != null && (dmtDefaultStatusLIZIZ = C2258008mF.LIZIZ(fragmentActivityVV, new ACListenerS40S0100000_2(this, 3216))) != null) {
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusLIZIZ);
        }
        FragmentActivity fragmentActivityVV2 = vV();
        if (fragmentActivityVV2 != null && (dmtDefaultStatusLIZ = C2258008mF.LIZ(fragmentActivityVV2, new View.OnClickListener() { // from class: X.04h9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1207204h9.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1207204h9 viewOnClickListenerC1207204h9, View view2) {
                String simpleName;
                viewOnClickListenerC1207204h9.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1207204h9.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.ada.pe.de.MusicPerformanceListFragment$createEmptyStatus$1", "com_ss_android_ugc_aweme_music_adapter_performance_detail_MusicPerformanceListFragment$createEmptyStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        })) != null) {
            builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusLIZ);
        }
        DmtStatusView dmtStatusView = this.f;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        FpsRecyclerView fpsRecyclerView = this.g;
        if (fpsRecyclerView != null) {
            WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(getActivity());
            wrapLinearLayoutManager.setOrientation(1);
            fpsRecyclerView.setLayoutManager(wrapLinearLayoutManager);
            fpsRecyclerView.setAdapter(wV());
            C1349890l7g c1349890l7g = new C1349890l7g();
            C1349920l7j c1349920l7j = new C1349920l7j(new InterfaceC1349930l7k() { // from class: X.0l7c
                @Override // X.InterfaceC1349930l7k
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1349930l7k
                public final void LIZ(int i) {
                    MusicPerformanceStruct musicPerformanceStruct = (MusicPerformanceStruct) CollectionsKt___CollectionsKt.getOrNull(this.LIZ.wV().w, i);
                    if (musicPerformanceStruct != null) {
                        String str = this.LIZ.d;
                        String id = musicPerformanceStruct.getId();
                        if (id == null) {
                            id = "";
                        }
                        C1349910l7i.LIZLLL(str, "musician_activity_page", id);
                    }
                }
            });
            c1349920l7j.LIZIZ = new C1349870l7e();
            c1349890l7g.a = c1349920l7j;
            this.k = c1349920l7j;
            fpsRecyclerView.addItemDecoration(c1349890l7g);
        }
        xV(true);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ab4, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.f = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uje);
        this.g = (FpsRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.spn);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
