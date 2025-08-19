package com.ss.android.ugc.aweme.feedliveshare.dialog;

import X.AnonymousClass0582;
import X.C0XH9;
import X.C10KT;
import X.C10LS;
import X.C148N;
import X.C19265110Ik;
import X.C19267610Jj;
import X.C359660Dwf;
import X.C817760Vvn;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.screen.model.FlsChallengeAwemeListModel;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FlsChallengeDetailListDialog extends BaseFlsDialogFragment implements C0XH9<Aweme>, AnonymousClass0582, InterfaceC1512505pI {
    public boolean isViewValid;
    public final C10KT listener;
    public C19267610Jj mChallengeAdapter;
    public FlsChallengeAwemeListModel mChallengeModel;
    public C148N mChallengePresenter;
    public View mCloseIv;
    public RecyclerView mRecyclerView;
    public DmtStatusView mStatusView;
    public DmtStatusView.Builder mStatusViewBuilder;
    public DmtTextView mTitleTv;
    public final C19265110Ik params;

    @Override // X.C0XH9
    public void onLoadLatestResult(List<Aweme> list, boolean z) {
    }

    @Override // X.AnonymousClass0582
    public void onMediaItemClick(MixStruct mixStruct) {
    }

    @Override // X.C0XH9
    public void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public void showLoadMoreError(Exception exc) {
    }

    public FlsChallengeDetailListDialog() {
        this(null, null);
    }

    private final void showEmptyView() {
        DmtStatusView dmtStatusView = this.mStatusView;
        if (dmtStatusView != null) {
            dmtStatusView.showEmpty();
        }
    }

    private final void showErrorView() {
        DmtStatusView dmtStatusView = this.mStatusView;
        if (dmtStatusView != null) {
            dmtStatusView.showError();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.isViewValid = false;
    }

    private final void initAdapter() {
        C19267610Jj c19267610Jj = new C19267610Jj();
        this.mChallengeAdapter = c19267610Jj;
        c19267610Jj.D = this;
        c19267610Jj.o = this;
    }

    private final void onShowLoading() {
        DmtStatusView dmtStatusView;
        if (shouldShowLoading() && (dmtStatusView = this.mStatusView) != null) {
            dmtStatusView.showLoading();
        }
    }

    private final boolean shouldShowLoading() {
        C19267610Jj c19267610Jj = this.mChallengeAdapter;
        if (c19267610Jj == null || c19267610Jj.getItemCount() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.C0XH9
    public void showLoadEmpty() {
        if (!this.isViewValid) {
            return;
        }
        showEmptyView();
    }

    @Override // X.C0XH9
    public void showLoadMoreLoading() {
        C19267610Jj c19267610Jj;
        if (this.isViewValid && (c19267610Jj = this.mChallengeAdapter) != null) {
            c19267610Jj.showLoadMoreLoading();
        }
    }

    @Override // X.C0XH9
    public void showLoading() {
        if (!this.isViewValid) {
            return;
        }
        onShowLoading();
    }

    private final void initPresenter() {
        C19265110Ik c19265110Ik = this.params;
        if (c19265110Ik == null) {
            return;
        }
        this.mChallengeModel = new FlsChallengeAwemeListModel(c19265110Ik);
        C148N c148n = new C148N();
        this.mChallengePresenter = c148n;
        c148n.LJJ(this);
        C148N c148n2 = this.mChallengePresenter;
        if (c148n2 != null) {
            c148n2.unBindModel();
        }
        C148N c148n3 = this.mChallengePresenter;
        if (c148n3 != null) {
            c148n3.bindModel(this.mChallengeModel);
        }
    }

    private final void initRecyclerView() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.setOverScrollMode(2);
            recyclerView.addItemDecoration(new C359660Dwf((int) UIUtils.dip2Px(getContext(), 1.5f)));
            recyclerView.setLayoutManager(new WrapGridLayoutManager(getActivity(), 3, 0));
            recyclerView.setAdapter(this.mChallengeAdapter);
        }
    }

    @Override // X.InterfaceC1512505pI
    public void loadMore() {
        FlsChallengeAwemeListModel flsChallengeAwemeListModel;
        C148N c148n;
        if (this.isViewValid && (flsChallengeAwemeListModel = this.mChallengeModel) != null && flsChallengeAwemeListModel.isHasMore() && (c148n = this.mChallengePresenter) != null) {
            c148n.sendRequest(4);
        }
    }

    public final boolean tryRefreshList() {
        boolean zIsLoading;
        if (!this.isViewValid) {
            return false;
        }
        onShowLoading();
        C148N c148n = this.mChallengePresenter;
        if (c148n != null) {
            zIsLoading = c148n.isLoading();
        } else {
            zIsLoading = false;
        }
        C148N c148n2 = this.mChallengePresenter;
        if (c148n2 != null) {
            c148n2.sendRequest(1);
        }
        return zIsLoading;
    }

    private final void initStatusView() {
        Context context = getContext();
        if (context != null) {
            this.mStatusViewBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
            DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextSecondary));
            dmtTextView.setText(R.string.__res_0x7f11312b);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 2183));
            DmtStatusView.Builder builder = this.mStatusViewBuilder;
            if (builder != null) {
                builder.setErrorView(dmtTextView);
            }
            DmtTextView dmtTextView2 = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextSecondary));
            dmtTextView2.setText(R.string.__res_0x7f11312b);
            DmtStatusView.Builder builder2 = this.mStatusViewBuilder;
            if (builder2 != null) {
                builder2.setEmptyView(dmtTextView2);
            }
            DmtStatusView dmtStatusView = this.mStatusView;
            if (dmtStatusView != null) {
                dmtStatusView.reset();
            }
            DmtStatusView dmtStatusView2 = this.mStatusView;
            if (dmtStatusView2 != null) {
                dmtStatusView2.setBuilder(this.mStatusViewBuilder);
            }
        }
    }

    @Override // X.C0XH9
    public void showLoadError(Exception exc) {
        if (!this.isViewValid) {
            return;
        }
        showErrorView();
    }

    private final void handleHasMore(boolean z) {
        if (z) {
            C19267610Jj c19267610Jj = this.mChallengeAdapter;
            if (c19267610Jj != null) {
                c19267610Jj.o = this;
                return;
            }
            return;
        }
        C19267610Jj c19267610Jj2 = this.mChallengeAdapter;
        if (c19267610Jj2 != null) {
            c19267610Jj2.o = null;
            c19267610Jj2.LLLLLIL(C817760Vvn.LJFF(R.string.__res_0x7f113111));
        }
        C19267610Jj c19267610Jj3 = this.mChallengeAdapter;
        if (c19267610Jj3 != null) {
            c19267610Jj3.LLLLLLLLLL();
        }
        C19267610Jj c19267610Jj4 = this.mChallengeAdapter;
        if (c19267610Jj4 == null) {
            return;
        }
        c19267610Jj4.setShowFooter(true);
    }

    @Override // X.AnonymousClass0582
    public void onAwemeItemClick(Aweme aweme) {
        String str;
        C10KT c10kt = this.listener;
        if (c10kt != null) {
            C10LS c10ls = new C10LS();
            c10ls.LIZJ(AwemeListPanelParams.ShareFeedStreamType.CHALLENGE_LIST);
            c10ls.LIZIZ(aweme);
            c10ls.LJ = this.mChallengeModel;
            C19265110Ik c19265110Ik = this.params;
            if (c19265110Ik != null) {
                str = c19265110Ik.LIZIZ;
            } else {
                str = null;
            }
            c10ls.LJII = str;
            c10kt.LIZIZ(c10ls);
        }
        dismissAllowingStateLoss();
    }

    private final void initView(View view) {
        this.mTitleTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        this.mCloseIv = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_close);
        this.mRecyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
        this.mStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        C19265110Ik c19265110Ik = this.params;
        boolean z = false;
        if (c19265110Ik != null && c19265110Ik.LIZJ) {
            z = true;
        }
        if (z) {
            DmtTextView dmtTextView = this.mTitleTv;
            if (dmtTextView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                sb.append(this.params.LIZ);
                dmtTextView.setText(StringBuilderCache.release(sb));
            }
        } else {
            DmtTextView dmtTextView2 = this.mTitleTv;
            if (dmtTextView2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('#');
                sb2.append(C817760Vvn.LJFF(R.string.__res_0x7f11311d));
                dmtTextView2.setText(StringBuilderCache.release(sb2));
            }
        }
        View view2 = this.mCloseIv;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 2184));
        }
    }

    public FlsChallengeDetailListDialog(C19265110Ik c19265110Ik, C10KT c10kt) {
        this.params = c19265110Ik;
        this.listener = c10kt;
    }

    @Override // X.C0XH9
    public void onRefreshResult(List<Aweme> list, boolean z) {
        DmtStatusView dmtStatusView = this.mStatusView;
        if (dmtStatusView != null) {
            dmtStatusView.reset(true);
        }
        C19267610Jj c19267610Jj = this.mChallengeAdapter;
        if (c19267610Jj != null) {
            c19267610Jj.resetLoadMoreState();
        }
        C19267610Jj c19267610Jj2 = this.mChallengeAdapter;
        if (c19267610Jj2 != null) {
            if (z && !c19267610Jj2.B) {
                c19267610Jj2.B = z;
                c19267610Jj2.notifyDataSetChanged();
            } else {
                c19267610Jj2.B = z;
            }
        }
        C19267610Jj c19267610Jj3 = this.mChallengeAdapter;
        if (c19267610Jj3 != null) {
            c19267610Jj3.setData(list);
        }
    }

    @Override // X.C0XH9
    public void onLoadMoreResult(List<Aweme> list, boolean z) {
        DmtStatusView dmtStatusView;
        DmtStatusView dmtStatusView2;
        if (!this.isViewValid) {
            return;
        }
        C19267610Jj c19267610Jj = this.mChallengeAdapter;
        if (c19267610Jj != null) {
            c19267610Jj.resetLoadMoreState();
            if (z && !c19267610Jj.B) {
                c19267610Jj.B = z;
                c19267610Jj.notifyDataSetChanged();
            } else {
                c19267610Jj.B = z;
            }
            c19267610Jj.LLLLZI(list);
            if (c19267610Jj.getBasicItemCount() == 0 && !z && (dmtStatusView2 = this.mStatusView) != null && dmtStatusView2.isLoading()) {
                showEmptyView();
            } else if (CollectionUtils.isEmpty(list) && z) {
                loadMore();
            } else if (!CollectionUtils.isEmpty(list) && (dmtStatusView = this.mStatusView) != null) {
                dmtStatusView.reset(true);
            }
        }
        handleHasMore(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bd  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r8, android.os.Bundle r9) {
        /*
            r7 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            super.onViewCreated(r8, r9)
            r0 = 1
            r7.isViewValid = r0
            X.10Ik r1 = r7.params
            r2 = 0
            if (r1 == 0) goto Lc1
            X.10Lq r0 = r1.LIZLLL
            if (r0 == 0) goto Lc1
            java.lang.String r6 = r0.LIZLLL
        L16:
            java.lang.String r4 = r1.LIZIZ
            X.10Lq r5 = r1.LIZLLL
        L1a:
            com.ss.android.ugc.aweme.feedliveshare.impl.FeedVoipShareServiceImpl r0 = com.ss.android.ugc.aweme.feedliveshare.impl.FeedVoipShareServiceImpl.LIZ
            boolean r0 = com.ss.android.ugc.aweme.feedliveshare.impl.FeedVoipShareServiceImpl.LJIJJLI()
            if (r0 != 0) goto Lbd
            boolean r0 = com.ss.android.ugc.aweme.feedliveshare.impl.FeedVoipShareServiceImpl.LJIL()
            if (r0 != 0) goto Lbd
            java.lang.String r1 = "co_play_game"
        L2a:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "function_type"
            r3.appendParam(r0, r1)
            java.lang.String r0 = "room_id"
            r3.appendParam(r0, r6)
            if (r5 == 0) goto Lbb
            java.lang.String r1 = r5.LIZJ
        L3c:
            java.lang.String r0 = "anchor_id"
            r3.appendParam(r0, r1)
            if (r5 == 0) goto Lb9
            java.lang.String r1 = r5.LJFF
        L45:
            java.lang.String r0 = "privacy_status"
            r3.appendParam(r0, r1)
            if (r5 == 0) goto Lb7
            java.lang.String r0 = r5.LIZJ
        L4e:
            java.lang.String r1 = X.C19273010Ll.LIZIZ(r0)
            java.lang.String r0 = "user_type"
            r3.appendParam(r0, r1)
            if (r5 == 0) goto Lb5
            java.lang.String r0 = r5.LIZJ
        L5b:
            java.lang.String r1 = X.C19273010Ll.LIZIZ(r0)
            java.lang.String r0 = "guest"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L81
            if (r5 == 0) goto Lb3
            java.lang.String r1 = r5.LJI
        L6b:
            java.lang.String r0 = "enter_from_merge"
            r3.appendParam(r0, r1)
            if (r5 == 0) goto L74
            java.lang.String r2 = r5.LJII
        L74:
            java.lang.String r0 = "enter_method"
            r3.appendParam(r0, r2)
            r2 = r3
            java.lang.String r1 = "action_type"
            java.lang.String r0 = "click"
            r2.appendParam(r1, r0)
        L81:
            java.lang.String r1 = "video_enter_from"
            java.lang.String r0 = "challenge"
            r3.appendParam(r1, r0)
            java.lang.String r0 = "from_tag_id"
            r3.appendParam(r0, r4)
            java.lang.String r0 = "livesdk_co_play_share_video_tab_show"
            java.util.Map r1 = r3.builder()
            java.lang.String r2 = "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper"
            java.lang.String r3 = "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper"
            java.lang.String r4 = "mobShareVideoChallengeTabShow"
            java.lang.String r5 = "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feedliveshare/api/model/FlsReportParam;)V"
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
            r7.initView(r8)
            r7.initStatusView()
            r7.initAdapter()
            r7.initRecyclerView()
            r7.initPresenter()
            r7.tryRefreshList()
            return
        Lb3:
            r1 = r2
            goto L6b
        Lb5:
            r0 = r2
            goto L5b
        Lb7:
            r0 = r2
            goto L4e
        Lb9:
            r1 = r2
            goto L45
        Lbb:
            r1 = r2
            goto L3c
        Lbd:
            java.lang.String r1 = "co_play_watch"
            goto L2a
        Lc1:
            r6 = r2
            if (r1 != 0) goto L16
            r4 = r2
            r5 = r2
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feedliveshare.dialog.FlsChallengeDetailListDialog.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.isViewValid = false;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d11b0, viewGroup, false);
    }
}
