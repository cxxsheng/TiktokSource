package com.ss.android.ugc.aweme.watchlater.fragment;

import X.C1429105bq;
import X.C1499105n8;
import X.C1EDE;
import X.C559130Lpc;
import X.C564870Lys;
import X.InterfaceC1659530tB6;
import X.InterfaceC565710M0o;
import X.RunnableC564970Lz2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS7S1200000_13;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterPageOptExperiment;
import com.ss.android.ugc.aweme.watchlater.model.WatchLaterDetailFeedParams;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class WatchLaterDialogFragment extends DuxBasicPanelFragment {
    public static final C559130Lpc Companion = new Object() { // from class: X.0Lpc
    };
    public final IDetailFeedContext<FeedParam> detailFeedContext;
    public final Lazy dialogShowingManager$delegate;
    public String enterMethod;
    public WatchLaterPlayPanelFragment panelFragment;
    public final Lazy shareVM$delegate;
    public final Lazy watchLaterDataFlow$delegate;
    public final Lazy watchLaterVM$delegate;

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/watchlater/fragment/WatchLaterDialogFragment";
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "WatchLaterDialogFragment";
    }

    public final IDetailFeedContext<FeedParam> getDetailFeedContext() {
        return this.detailFeedContext;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public WatchLaterDialogFragment() {
        this(null);
    }

    private final DialogShowingManager getDialogShowingManager() {
        return (DialogShowingManager) this.dialogShowingManager$delegate.getValue();
    }

    private final WatchLaterDataFlow getWatchLaterDataFlow() {
        return (WatchLaterDataFlow) this.watchLaterDataFlow$delegate.getValue();
    }

    private final C1499105n8 getWatchLaterVM() {
        return (C1499105n8) this.watchLaterVM$delegate.getValue();
    }

    public final C564870Lys getShareVM() {
        return (C564870Lys) this.shareVM$delegate.getValue();
    }

    private final void initPanel() {
        String previousPage;
        FeedParam feedParamLJJIL;
        Context context = getContext();
        if (context != null) {
            IDetailFeedContext<FeedParam> iDetailFeedContext = this.detailFeedContext;
            if (iDetailFeedContext != null && (feedParamLJJIL = iDetailFeedContext.LJJIL()) != null) {
                previousPage = feedParamLJJIL.getPreviousPage();
            } else {
                previousPage = null;
            }
            setPanelHeader(new C1429105bq(context, previousPage, new ACListenerS7S1200000_13(this, context, previousPage, 2), new ACListenerS40S0100000_2(this, 4389)));
            setFixedPanelHeight(true);
            AhaUtil.Companion.getClass();
            setMaxPanelHeight((int) (UIUtils.getScreenHeight(context) * 0.7d));
            setAutoSwitchDayNight(true);
            setBottomSheetCallbacks(CollectionsKt__CollectionsJVMKt.listOf(new C1EDE() { // from class: X.0LzR
                @Override // X.C1EDE
                public final void LIZJ(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // X.C1EDE
                public final void LIZLLL(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }
            }));
        }
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }

    @JvmStatic
    public static final WatchLaterDialogFragment newInstance(IDetailFeedContext<FeedParam> feedDetailContext) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(feedDetailContext, "feedDetailContext");
        return new WatchLaterDialogFragment(feedDetailContext);
    }

    private final void scrollToAnchorPosition(String str) {
        WatchLaterPlayPanelFragment watchLaterPlayPanelFragment;
        if (str != null && (watchLaterPlayPanelFragment = this.panelFragment) != null) {
            watchLaterPlayPanelFragment.e = new RunnableC564970Lz2(watchLaterPlayPanelFragment, str);
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        DialogShowingManager dialogShowingManager;
        initPanel();
        if (FollowUpPlaybackSequenceExperiment.LIZIZ() && (dialogShowingManager = getDialogShowingManager()) != null) {
            dialogShowingManager.setWatchLaterDialogShowing(true);
        }
        return super.onCreateDialog(bundle);
    }

    public WatchLaterDialogFragment(IDetailFeedContext<FeedParam> iDetailFeedContext) {
        this.detailFeedContext = iDetailFeedContext;
        this.dialogShowingManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 722));
        this.watchLaterVM$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 726));
        this.shareVM$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 723));
        this.watchLaterDataFlow$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 724));
        this.enterMethod = "";
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        IDetailFeedContext<FeedParam> iDetailFeedContext;
        InterfaceC565710M0o interfaceC565710M0oLIZIZ;
        DialogShowingManager dialogShowingManager;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (FollowUpPlaybackSequenceExperiment.LIZIZ() && (dialogShowingManager = getDialogShowingManager()) != null) {
            dialogShowingManager.setWatchLaterDialogShowing(false);
        }
        if ((!FollowUpPlaybackSequenceExperiment.LIZIZ() || FollowUpPlaybackSequenceExperiment.LIZJ() == 1) && (iDetailFeedContext = this.detailFeedContext) != null && (interfaceC565710M0oLIZIZ = iDetailFeedContext.LIZIZ()) != null) {
            interfaceC565710M0oLIZIZ.LIZJ(true);
        }
    }

    private final void mobShow(long j) {
        String aid;
        WatchLaterDetailFeedParams watchLaterDetailFeedParams;
        InterfaceC1659530tB6 feedContextNullable;
        IFeedViewHolder currentViewHolderP;
        Aweme aweme;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "watch_later_play");
        eventMapBuilderNewBuilder.appendParam("enter_method", this.enterMethod);
        eventMapBuilderNewBuilder.appendParam("item_num", j);
        IDetailFeedContext<FeedParam> iDetailFeedContext = this.detailFeedContext;
        FeedParam feedParamLJJIL = null;
        if (iDetailFeedContext == null || (feedContextNullable = iDetailFeedContext.getFeedContextNullable()) == null || (currentViewHolderP = feedContextNullable.getCurrentViewHolderP()) == null || (aweme = currentViewHolderP.getAweme()) == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Lazy lazy = WatchLaterPageOptExperiment.LIZ;
        if (WatchLaterPageOptExperiment.LIZIZ) {
            IDetailFeedContext<FeedParam> iDetailFeedContext2 = this.detailFeedContext;
            if (iDetailFeedContext2 != null) {
                feedParamLJJIL = iDetailFeedContext2.LJJIL();
            }
            if ((feedParamLJJIL instanceof WatchLaterDetailFeedParams) && (watchLaterDetailFeedParams = (WatchLaterDetailFeedParams) feedParamLJJIL) != null) {
                eventMapBuilderNewBuilder.appendParam("is_finish", watchLaterDetailFeedParams.isFinish());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("watch_later_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterDialogFragment", "com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterDialogFragment", "mobShow", "(J)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0119  */
    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r8, android.os.Bundle r9) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterDialogFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12c7, viewGroup, false);
    }
}
