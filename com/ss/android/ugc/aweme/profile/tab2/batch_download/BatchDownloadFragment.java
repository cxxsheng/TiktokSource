package com.ss.android.ugc.aweme.profile.tab2.batch_download;

import X.C098S;
import X.C0E5G;
import X.C0LQ1;
import X.C0LRZ;
import X.C0XNL;
import X.C10J9;
import X.C10JD;
import X.C10JE;
import X.C10JL;
import X.C1314004yN;
import X.C1500005nH;
import X.C546840LPz;
import X.C853520XTn;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.im.infra.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.BatchManageVideoViewHolder;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.LoadStatus;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS277S0300000_2;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BatchDownloadFragment extends DialogFragment implements SceneInterface {
    public final C10JE adapter = new C10JD() { // from class: X.10JE
        public final String G = "personal_homepage";

        @Override // X.C10JF
        public final boolean LLLZLL() {
            return false;
        }

        public final C1446905ei LLZIL(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.__res_0x7f0d2a9c, (ViewGroup) null);
            Intrinsics.checkNotNull(viewInflate);
            return new C1446905ei(viewInflate, this.G, this.D);
        }

        @Override // X.C10JD, X.C10JF
        public final /* bridge */ /* synthetic */ C10JG LLLZL(int i, ViewGroup viewGroup) {
            return LLZIL(viewGroup);
        }

        @Override // X.C10JD
        /* renamed from: LLZ */
        public final /* bridge */ /* synthetic */ BatchManageVideoViewHolder LLLZL(int i, ViewGroup viewGroup) {
            return LLZIL(viewGroup);
        }

        @Override // X.C10JD, X.C10JF, X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
        public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            BatchManageVideoViewHolder batchManageVideoViewHolder;
            super.onBindBasicViewHolder(viewHolder, i);
            if ((viewHolder instanceof C1446905ei) && (batchManageVideoViewHolder = (BatchManageVideoViewHolder) viewHolder) != null) {
                batchManageVideoViewHolder.H2(i, this.E, ((C10JB) this.mItems.get(i)).LIZ, this.G, ((C10JB) this.mItems.get(i)).LIZIZ);
            }
        }
    };
    public DuxButton cancelDownloadBtn;
    public DuxButton startDownloadBtn;
    public DmtStatusView statusView;
    public AppCompatTextView storageTv;
    public C10JL viewModel;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/tab2/batch_download/BatchDownloadFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BatchDownloadFragment";
    }

    public final void loadMore() {
        C10JL c10jl = this.viewModel;
        if (c10jl != null) {
            c10jl.loadMore();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C10JL c10jl = this.viewModel;
        if (c10jl != null) {
            c10jl.onDestroy();
        }
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initData() {
        List<Aweme> items;
        C10JL c10jl = this.viewModel;
        if (c10jl != null) {
            C0LRZ c0lrz = (C0LRZ) c10jl.Mz0().getValue();
            if (c0lrz != null) {
                handleData(new C0LRZ<>(LoadStatus.DEFAULT, c0lrz.LIZIZ, 12));
            }
            c10jl.Mz0().observe(this, new C1314004yN(new ALambdaS922S0100000_38(this, 732)));
            C10JL c10jl2 = this.viewModel;
            if (c10jl2 == null || (items = c10jl2.getItems()) == null || items.isEmpty()) {
                c10jl.LJJIIJZLJL();
            }
        }
        C10JE c10je = this.adapter;
        c10je.o = new InterfaceC1512505pI() { // from class: X.10JO
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                this.a.loadMore();
            }
        };
        C10J9 c10j9 = new C10J9() { // from class: X.10JM
            @Override // X.C10J9
            public final void LIZIZ() {
            }

            @Override // X.C10J9
            public final void LIZ(List<? extends Aweme> selectedData) {
                Intrinsics.checkNotNullParameter(selectedData, "selectedData");
                this.LIZ.onItemSelected(selectedData);
            }
        };
        c10je.B = c10j9;
        c10j9.LIZ(c10je.LLLZIIL());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<Aweme> filterVideos(List<? extends Aweme> list) {
        if (list == 0 || list.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    private final void setStatusBarTextColor(Window window) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) | 8192);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            setStatusBarTextColor(window);
        }
        return dialogOnCreateDialog;
    }

    private final void initRecyclerView(View view) {
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4ii_res_0x7f0ac601);
        final FragmentActivity activity = getActivity();
        WrapGridLayoutManager wrapGridLayoutManager = new WrapGridLayoutManager(activity) { // from class: com.ss.android.ugc.aweme.profile.tab2.batch_download.BatchDownloadFragment$initRecyclerView$layoutManager$1
            @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onLayoutCompleted(RecyclerView.State state) {
                Boolean boolValueOf;
                Intrinsics.checkNotNullParameter(state, "state");
                super.onLayoutCompleted(state);
                if (getBasicItemCount() > 0) {
                    C10JL c10jl = this.c.viewModel;
                    if (c10jl != null) {
                        boolValueOf = Boolean.valueOf(c10jl.hasMore());
                    } else {
                        boolValueOf = null;
                    }
                    if (C098S.LIZIZ(boolValueOf)) {
                        LLLZI();
                    }
                }
            }
        };
        if (recyclerView != null) {
            recyclerView.setOverScrollMode(2);
            recyclerView.setLayoutManager(wrapGridLayoutManager);
            recyclerView.setAdapter(this.adapter);
            recyclerView.addItemDecoration(new C0E5G((int) UIUtils.dip2Px(getContext(), 1.0f)));
        }
    }

    public final void handleHasMore(boolean z) {
        if (!z) {
            C10JE c10je = this.adapter;
            c10je.o = null;
            c10je.LLLLLJIL(R.string.__res_0x7f11226e);
            setShowFooter(true);
            LLLLLLLLLL();
            return;
        }
        resetLoadMoreState();
        this.adapter.o = new InterfaceC1512505pI() { // from class: X.10JN
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                this.a.loadMore();
            }
        };
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, R.style.__res_0x7f120a35);
        EventBusWrapper.register(this);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.viewModel = (C10JL) ViewModelProviders.of(activity).get(C546840LPz.class);
        }
    }

    private final void initView(View view) {
        Window window;
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        this.statusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        this.storageTv = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y6o);
        this.cancelDownloadBtn = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c2d);
        this.startDownloadBtn = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yyh);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3520));
        }
        DmtStatusView dmtStatusView = this.statusView;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.status_bar).getLayoutParams().height = StatusBarUtils.getStatusBarHeight(getContext());
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            C853520XTn.LJIIIIZZ(window, 0);
        }
        initRecyclerView(view);
        DuxButton duxButton = this.cancelDownloadBtn;
        if (duxButton != null) {
            duxButton.setEnabled(true);
        }
        DuxButton duxButton2 = this.cancelDownloadBtn;
        if (duxButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ACListenerS40S0100000_2(this, 3521));
        }
        DuxButton duxButton3 = this.startDownloadBtn;
        if (duxButton3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.profile.tab2.batch_download.BatchDownloadFragment.initView.4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, AnonymousClass4.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(AnonymousClass4 anonymousClass4, View view2) {
                    String simpleName;
                    anonymousClass4.getClass();
                    if (!NoDoubleClickUtils.isDoubleClick(view2)) {
                        List<Aweme> listLLLZIIL = BatchDownloadFragment.this.adapter.LLLZIIL();
                        DownLoadUtils downLoadUtils = DownLoadUtils.LIZ;
                        Context context = view2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        downLoadUtils.LIZIZ(context, listLLLZIIL, new ALambdaS277S0300000_2((List) listLLLZIIL, (List<? extends Aweme>) view2, (View) BatchDownloadFragment.this, (BatchDownloadFragment) 5));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass4.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.batch_download.BatchDownloadFragment$initView$4", "com_ss_android_ugc_aweme_profile_tab2_batch_download_BatchDownloadFragment$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final void handleData(C0LRZ<Aweme> c0lrz) {
        Boolean boolValueOf = null;
        switch (C0LQ1.LIZ[c0lrz.LIZ.ordinal()]) {
            case 1:
                DmtStatusView dmtStatusView = this.statusView;
                if (dmtStatusView != null) {
                    dmtStatusView.setVisibility(0);
                }
                DmtStatusView dmtStatusView2 = this.statusView;
                if (dmtStatusView2 != null) {
                    dmtStatusView2.showLoading();
                    break;
                }
                break;
            case 2:
                DmtStatusView dmtStatusView3 = this.statusView;
                if (dmtStatusView3 != null) {
                    dmtStatusView3.reset();
                }
                showLoadMoreLoading();
                break;
            case 3:
                DmtStatusView dmtStatusView4 = this.statusView;
                if (dmtStatusView4 != null) {
                    dmtStatusView4.setVisibility(4);
                }
                DmtStatusView dmtStatusView5 = this.statusView;
                if (dmtStatusView5 != null) {
                    dmtStatusView5.reset(true);
                }
                C10JL c10jl = this.viewModel;
                if (c10jl != null) {
                    boolValueOf = Boolean.valueOf(c10jl.hasMore());
                }
                handleHasMore(C098S.LIZIZ(boolValueOf));
                submitList(filterVideos(c0lrz.LIZIZ));
                break;
            case 4:
                resetLoadMoreState();
                C10JL c10jl2 = this.viewModel;
                if (c10jl2 != null) {
                    boolValueOf = Boolean.valueOf(c10jl2.hasMore());
                }
                handleHasMore(C098S.LIZIZ(boolValueOf));
                LLLZZ(filterVideos(c0lrz.LIZIZ));
                break;
            case 5:
                DmtStatusView dmtStatusView6 = this.statusView;
                if (dmtStatusView6 != null) {
                    dmtStatusView6.reset();
                }
                submitList(CollectionsKt__CollectionsKt.emptyList());
                break;
            case 6:
                LLLLLLLLLL();
                break;
            case 7:
                DmtStatusView dmtStatusView7 = this.statusView;
                if (dmtStatusView7 != null) {
                    dmtStatusView7.showError();
                    break;
                }
                break;
            case 8:
                LLLLLLZZ();
                break;
            default:
                submitList(filterVideos(c0lrz.LIZIZ));
                break;
        }
    }

    public final void onItemSelected(List<? extends Aweme> list) {
        long jLJIILIIL = 0;
        for (Aweme aweme : list) {
            OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
            jLJIILIIL += OfflineActiveDownloadManager.LJIILIIL(aweme);
        }
        String strLIZ = C1500005nH.LIZ(jLJIILIIL);
        String strLIZ2 = C1500005nH.LIZ(DeviceInfo.getAvailableInternalStorageSize());
        AppCompatTextView appCompatTextView = this.storageTv;
        if (appCompatTextView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("预计离线视频占 ");
            sb.append(strLIZ);
            sb.append("，剩余");
            sb.append(strLIZ2);
            sb.append(" 空间");
            appCompatTextView.setText(StringBuilderCache.release(sb));
        }
        DuxButton duxButton = this.startDownloadBtn;
        if (duxButton != null) {
            duxButton.setEnabled(!list.isEmpty());
        }
        if (list.isEmpty()) {
            DuxButton duxButton2 = this.startDownloadBtn;
            if (duxButton2 != null) {
                duxButton2.setText("开始缓存");
                return;
            }
            return;
        }
        DuxButton duxButton3 = this.startDownloadBtn;
        if (duxButton3 == null) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("开始缓存(");
        sb2.append(list.size());
        sb2.append(')');
        duxButton3.setText(StringBuilderCache.release(sb2));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        initData();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2a9a, viewGroup, false);
    }
}
