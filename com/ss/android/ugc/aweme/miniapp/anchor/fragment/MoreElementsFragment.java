package com.ss.android.ugc.aweme.miniapp.anchor.fragment;

import X.C0XH9;
import X.C0XNL;
import X.C1017930cUG;
import X.InterfaceC1017920cUF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.discover.adapter.LoadMoreAdapter;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp.anchor.MoreElementsActivity;
import com.ss.android.ugc.aweme.miniapp.anchor.adapter.MediumElementAdapter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;

/* loaded from: classes22.dex */
public class MoreElementsFragment<E, VH extends RecyclerView.ViewHolder> extends Fragment implements C0XH9<E>, InterfaceC1017920cUF, SceneInterface {
    public DmtTextView c;
    public DmtTextView d;
    public DmtLoadingLayout e;
    public RecyclerView f;
    public MediumElementAdapter g;
    public LoadMoreAdapter h;
    public BaseListPresenter j;

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/miniapp/anchor/fragment/MoreElementsFragment";
    }

    public String getSceneSimpleName() {
        return "MoreElementsFragment";
    }

    public void initPresenter() {
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<E> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        this.h.LLLLJI(1);
    }

    @Override // X.C0XH9
    public final void showLoading() {
        this.e.setVisibility(0);
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        if (this.h.a != 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        BaseListPresenter baseListPresenter = this.j;
        if (baseListPresenter != null) {
            baseListPresenter.unBindView();
            this.j.unBindModel();
        }
        super.onDestroy();
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        this.e.setVisibility(8);
        this.h.LLLLJI(3);
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        BaseListPresenter baseListPresenter = this.j;
        if (baseListPresenter == null) {
            return;
        }
        baseListPresenter.sendRequest(4);
    }

    public void initRecyclerView() {
        this.f = (RecyclerView) findViewById(R.id.vqp);
        this.f.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView = this.f;
        recyclerView.setOnFlingListener(new C1017930cUG(recyclerView, this));
    }

    public void initView() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.bkm), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.anchor.fragment.MoreElementsFragment.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, getClass().getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                MoreElementsFragment.this.getActivity().onBackPressed();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.an.fra.MoreElementsFragment$1", "com_ss_android_ugc_aweme_miniapp_anchor_fragment_MoreElementsFragment$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.c_f_res_0x7f0a1949), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.anchor.fragment.MoreElementsFragment.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, getClass().getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                ((MoreElementsActivity) MoreElementsFragment.this.getActivity()).X3();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.an.fra.MoreElementsFragment$2", "com_ss_android_ugc_aweme_miniapp_anchor_fragment_MoreElementsFragment$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.e = (DmtLoadingLayout) findViewById(R.id.pyb);
        this.c = (DmtTextView) findViewById(R.id._0pq_res_0x7f0aadde);
        this.d = (DmtTextView) findViewById(R.id._3o5_res_0x7f0ac0bc);
        initRecyclerView();
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        this.h.LLLLJI(z ? 1 : 0);
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        this.h.LLLLJI(2);
    }

    public final <T extends View> T findViewById(int i) {
        View view = getView();
        if (view != null) {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        }
        return null;
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        this.e.setVisibility(8);
        this.h.LLLLJI(2);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        initPresenter();
        initView();
        BaseListPresenter baseListPresenter = this.j;
        if (baseListPresenter != null) {
            baseListPresenter.sendRequest(1);
        }
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<E> list, boolean z) {
        if (!CollectionUtils.isEmpty(list)) {
            this.g.setData(list);
        }
        this.h.LLLLJI(z ? 1 : 0);
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<E> list, boolean z) {
        this.e.setVisibility(8);
        this.g.setData(list);
        this.h.LLLLJI(z ? 1 : 0);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getActivity()), R.layout.__res_0x7f0d129a, viewGroup, false);
    }
}
