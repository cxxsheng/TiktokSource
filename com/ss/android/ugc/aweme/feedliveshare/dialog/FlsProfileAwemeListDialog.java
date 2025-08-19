package com.ss.android.ugc.aweme.feedliveshare.dialog;

import X.C10KT;
import X.C10L4;
import X.C10LF;
import X.C10LY;
import X.C147P;
import X.C14BS;
import X.C19273010Ll;
import X.C19273510Lq;
import X.C2193408bp;
import X.C2256591DDy;
import X.InterfaceC2256481DDn;
import Y.ACListenerS42S0100000_4;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.dialog.FlsProfileAwemeListDialog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FlsProfileAwemeListDialog extends BaseFlsDialogFragment implements InterfaceC2256481DDn {
    public final C10KT listener;
    public View mCancelShareFeedIv;
    public FrameLayout mProfielFremeLayout;
    public final C10LY mProfileListener;
    public boolean mShowCancelShareFeedBtn;
    public boolean needDismiss;
    public final AwemeListPanelParams params;
    public C10L4 profileAwemeListFragment;

    public final boolean getNeedDismiss() {
        return this.needDismiss;
    }

    public FlsProfileAwemeListDialog() {
        this(null, null);
    }

    public final void showAwemeSearchDialog() {
        C14BS.LIZIZ.LIZ().LIZIZ(this.params);
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v0__res_0x7f0a901a)) != null) {
            C2193408bp.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.__res_0x7f06011b, false, null, null, false, true, false, false, false, false, 4062);
    }

    private final void initView() {
        if (this.params == null || this.listener == null) {
            return;
        }
        if (this.profileAwemeListFragment == null) {
            AwemeListPanelParams awemeListPanelParams = this.params;
            this.profileAwemeListFragment = new C10L4(awemeListPanelParams, this.listener, this.mProfileListener, null, awemeListPanelParams.LJIIL);
        }
        C10L4 c10l4 = this.profileAwemeListFragment;
        if (c10l4 != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.ux5, c10l4, "fls_profile_list");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        View view = this.mCancelShareFeedIv;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 292));
        }
        if (this.mShowCancelShareFeedBtn) {
            View view2 = this.mCancelShareFeedIv;
            if (view2 != null) {
                C2193408bp.LIZIZ(view2);
                return;
            }
            return;
        }
        View view3 = this.mCancelShareFeedIv;
        if (view3 == null) {
            return;
        }
        C2193408bp.LIZ(view3);
    }

    public final void reportCloseShareFeed() {
        String str;
        String str2;
        String str3;
        String str4;
        AwemeListPanelParams awemeListPanelParams = this.params;
        if (awemeListPanelParams == null) {
            return;
        }
        C19273510Lq c19273510Lq = awemeListPanelParams.LJ;
        String str5 = null;
        if (c19273510Lq != null) {
            str = c19273510Lq.LIZLLL;
            str2 = c19273510Lq.LIZJ;
            str3 = c19273510Lq.LJFF;
            str4 = c19273510Lq.LJI;
            str5 = c19273510Lq.LJII;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("function_type", "co_play_watch");
        eventMapBuilderNewBuilder.appendParam("room_id", str);
        eventMapBuilderNewBuilder.appendParam("anchor_id", str2);
        eventMapBuilderNewBuilder.appendParam("privacy_status", str3);
        eventMapBuilderNewBuilder.appendParam("user_type", C19273010Ll.LIZIZ(str2));
        eventMapBuilderNewBuilder.appendParam("video_source", "general_search");
        if (Intrinsics.areEqual(C19273010Ll.LIZIZ(str2), "guest")) {
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", str4);
            eventMapBuilderNewBuilder.appendParam("enter_method", str5);
            eventMapBuilderNewBuilder.appendParam("action_type", "click");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_share_current_video_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "com.ss.android.ugc.aweme.feedliveshare.report.FeedLiveShareReportHelper", "mobSearchFeedShareClose", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void setNeedDismiss(boolean z) {
        this.needDismiss = z;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.10LY] */
    public FlsProfileAwemeListDialog(AwemeListPanelParams awemeListPanelParams, C10KT c10kt) {
        this.params = awemeListPanelParams;
        this.listener = c10kt;
        this.needDismiss = true;
        this.mProfileListener = new C10LF() { // from class: X.10LY
            @Override // X.C10LF
            public final void LIZIZ() {
                this.LIZ.showAwemeSearchDialog();
            }

            @Override // X.C10LF
            public final void dismissAllowingStateLoss() {
                this.LIZ.dismissAllowingStateLoss();
            }

            @Override // X.C10LF
            public final void LIZ() {
                FlsProfileAwemeListDialog flsProfileAwemeListDialog = this.LIZ;
                flsProfileAwemeListDialog.mShowCancelShareFeedBtn = false;
                View view = flsProfileAwemeListDialog.mCancelShareFeedIv;
                if (view != null) {
                    C2193408bp.LIZ(view);
                }
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.mProfielFremeLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ux5);
        this.mCancelShareFeedIv = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mrp);
        initView();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            super.show(manager, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.di.fls3", "s", "java/lang/Exception", ProfileManager.VERSION);
            C147P.LIZ("FlsProfileAwemeListDialog", "show, e = " + e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d11b3, viewGroup, false);
    }
}
