package com.ss.android.ugc.aweme.feed.cache.offlinemode;

import X.AnonymousClass0137;
import X.AnonymousClass0138;
import X.C1375205Jr;
import X.C20166313og;
import X.C20187213s3;
import X.C20188513sG;
import X.InterfaceC20188013sB;
import X.InterfaceC21575019Ov;
import Y.ACListenerS40S0100000_2;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderTypeConfig;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.OfflineModeCacheVideoManager;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineFeedParam;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeSettingDialog;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeUIExt;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.feed.experiment.OfflineModeParamsExp;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS170S0110000_40;
import kotlin.jvm.internal.ALambdaS263S0300000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.ALambdaS977S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class OfflineModeUIExt extends DetailFeedUIExtension<OfflineFeedParam> {
    public Button bottomBtn;
    public boolean dialogShown;
    public boolean flagHasSHowAlert;
    public int mCurpercent;
    public OfflineModeSettingDialog settingDialog;
    public TextView timeDesc;
    public TextView updateTv;

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public VideoViewHolderTypeConfig getVideoViewHolderTypeConfig() {
        return super.getVideoViewHolderTypeConfig();
    }

    public final void callBack() {
        OfflineReportEvent.LJIJI();
        OfflineReportEvent.LJIIJ();
        getActivity().finish();
    }

    public final void noAgreeLicense() {
        OfflineKevaUtils.LJIL(0);
        C20187213s3.LIZJ(false);
        callBack();
    }

    public final void refreshAuto() {
        OfflineReportEvent.LJJI = 1;
        OfflineReportEvent.LJJII = SystemClock.uptimeMillis();
        showSettingListFragment();
        PthreadTimer pthreadTimer = C20187213s3.LIZ;
        OfflineModeSettingDialog offlineModeSettingDialog = this.settingDialog;
        if (offlineModeSettingDialog != null) {
            offlineModeSettingDialog.startDownload();
        }
    }

    public final void refreshVideoList() {
        OfflineReportEvent.LJJJLZIJ = 0;
        OfflineKevaUtils.LJIIIIZZ();
        OfflineModeSettingDialog offlineModeSettingDialog = this.settingDialog;
        if (offlineModeSettingDialog == null) {
            checkDownload();
        } else {
            PthreadTimer pthreadTimer = C20187213s3.LIZ;
            offlineModeSettingDialog.startDownload();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        DetailUIConfig detailUIConfig = new DetailUIConfig();
        Boolean bool = Boolean.FALSE;
        detailUIConfig.LIZ = bool;
        detailUIConfig.LIZJ = bool;
        detailUIConfig.LIZIZ = bool;
        Boolean bool2 = Boolean.TRUE;
        detailUIConfig.setShowTitle(bool2);
        detailUIConfig.LJ = "离线模式";
        detailUIConfig.setEnablePullUp2Leave(bool2);
        return detailUIConfig;
    }

    private final void checkDownload() {
        FragmentActivity activity;
        FragmentActivity activity2;
        FragmentActivity activity3;
        FragmentActivity activity4 = null;
        if (DeviceInfo.getAvailableInternalStorageSize() < 524288000) {
            IDetailFeedContext<PARAM> detailFeedContext = getDetailFeedContext();
            if (detailFeedContext != 0) {
                activity4 = detailFeedContext.getActivity();
            }
            DmtToast.makeNegativeToast(activity4, "空间不足，请清理存储空间").show();
            OfflineReportEvent.LIZIZ(1);
            PthreadTimer pthreadTimer = C20187213s3.LIZ;
            return;
        }
        IDetailFeedContext<PARAM> detailFeedContext2 = getDetailFeedContext();
        if (detailFeedContext2 != 0) {
            activity = detailFeedContext2.getActivity();
        } else {
            activity = null;
        }
        Intrinsics.checkNotNull(activity);
        if (!NetworkUtils.LJFF(activity)) {
            IDetailFeedContext<PARAM> detailFeedContext3 = getDetailFeedContext();
            if (detailFeedContext3 != 0) {
                activity3 = detailFeedContext3.getActivity();
            } else {
                activity3 = null;
            }
            Intrinsics.checkNotNull(activity3);
            if (!NetworkUtils.LJ(activity3)) {
                IDetailFeedContext<PARAM> detailFeedContext4 = getDetailFeedContext();
                if (detailFeedContext4 != 0) {
                    activity4 = detailFeedContext4.getActivity();
                }
                DmtToast.makeNegativeToast(activity4, "目前无网络可用").show();
                OfflineReportEvent.LJJIIZI = 2;
                OfflineReportEvent.LIZIZ(2);
                PthreadTimer pthreadTimer2 = C20187213s3.LIZ;
                return;
            }
            showNotWifiAlert(true);
            return;
        }
        IDetailFeedContext<PARAM> detailFeedContext5 = getDetailFeedContext();
        if (detailFeedContext5 != 0) {
            activity2 = detailFeedContext5.getActivity();
        } else {
            activity2 = null;
        }
        Intrinsics.checkNotNull(activity2);
        if (!NetworkUtils.isNetworkAvailable(activity2)) {
            IDetailFeedContext<PARAM> detailFeedContext6 = getDetailFeedContext();
            if (detailFeedContext6 != 0) {
                activity4 = detailFeedContext6.getActivity();
            }
            DmtToast.makeNegativeToast(activity4, "目前无网络可用").show();
            OfflineReportEvent.LIZIZ(2);
            PthreadTimer pthreadTimer3 = C20187213s3.LIZ;
            return;
        }
        refreshAuto();
    }

    private final void showFirstStartAlert() {
        PthreadTimer pthreadTimer = C20187213s3.LIZ;
        if (AnonymousClass0137.LIZ) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(getDetailFeedContext().getActivity());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("功能开启后，会在Wi-Fi下自动为你下载100条视频，并定时替换看过的视频和超过48小时的视频。\n*");
            sb.append(AnonymousClass0138.LIZ);
            sb.append("天内未观看，已缓存的视频会被清理");
            duxAlertDialogBuilder.LJI(StringBuilderCache.release(sb));
            duxAlertDialogBuilder.title("开启没网看视频");
            duxAlertDialogBuilder.horizontalButton();
            duxAlertDialogBuilder.negativeButton("暂不开启", new ALambdaS977S0100000_40(this, 5));
            duxAlertDialogBuilder.positiveButton("开启", new ALambdaS977S0100000_40(this, 6));
            duxAlertDialogBuilder.forceHideCloseIcon(true);
            duxAlertDialogBuilder.show();
            return;
        }
        DuxAlertDialogBuilder duxAlertDialogBuilder2 = new DuxAlertDialogBuilder(getDetailFeedContext().getActivity());
        duxAlertDialogBuilder2.LJI("功能开启后，会在WI-FI下自动为你下载100条的视频，并定时替换看过的视频和超过48小时的视频");
        duxAlertDialogBuilder2.title("开启没网看视频");
        duxAlertDialogBuilder2.verticalButton();
        duxAlertDialogBuilder2.primaryButton();
        duxAlertDialogBuilder2.negativeButton("暂不开启", new ALambdaS977S0100000_40(this, 7));
        duxAlertDialogBuilder2.positiveButton("开启", new ALambdaS977S0100000_40(this, 8));
        duxAlertDialogBuilder2.forceHideCloseIcon(true);
        duxAlertDialogBuilder2.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showSettingListFragment() {
        OfflineModeSettingDialog offlineModeSettingDialog;
        C20188513sG settingDialogVM;
        C20188513sG settingDialogVM2;
        Fragment fragmentP;
        FragmentManager childFragmentManager;
        Fragment fragmentFindFragmentByTag;
        FragmentManager childFragmentManager2;
        if (getDetailFeedContext().getActivity().isFinishing()) {
            return;
        }
        Boolean boolValueOf = null;
        if (this.settingDialog == null) {
            Fragment fragmentP2 = getDetailFeedContext().getFeedContext().getFragmentP();
            if (fragmentP2 != null && (childFragmentManager2 = fragmentP2.getChildFragmentManager()) != null) {
                fragmentFindFragmentByTag = childFragmentManager2.findFragmentByTag("top_news_dialog");
            } else {
                fragmentFindFragmentByTag = null;
            }
            OfflineModeSettingDialog offlineModeSettingDialog2 = (OfflineModeSettingDialog) fragmentFindFragmentByTag;
            this.settingDialog = offlineModeSettingDialog2;
            if (offlineModeSettingDialog2 == null) {
                OfflineModeSettingDialog.Companion.getClass();
                this.settingDialog = new OfflineModeSettingDialog();
            }
            OfflineModeSettingDialog offlineModeSettingDialog3 = this.settingDialog;
            if (offlineModeSettingDialog3 != null) {
                IDetailFeedContext<PARAM> detailFeedContext = getDetailFeedContext();
                Intrinsics.checkNotNull(detailFeedContext, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext<com.ss.android.ugc.aweme.feed.param.FeedParam>");
                offlineModeSettingDialog3.setFeedDetailContext(detailFeedContext);
            }
        }
        OfflineModeSettingDialog offlineModeSettingDialog4 = this.settingDialog;
        if (offlineModeSettingDialog4 != null) {
            Intrinsics.checkNotNull(offlineModeSettingDialog4);
            boolValueOf = Boolean.valueOf(offlineModeSettingDialog4.isDialogShowing(offlineModeSettingDialog4));
        }
        Intrinsics.checkNotNull(boolValueOf);
        if (!boolValueOf.booleanValue() && (fragmentP = getDetailFeedContext().getFeedContext().getFragmentP()) != null && (childFragmentManager = fragmentP.getChildFragmentManager()) != null) {
            try {
                OfflineModeSettingDialog offlineModeSettingDialog5 = this.settingDialog;
                Intrinsics.checkNotNull(offlineModeSettingDialog5);
                if (!offlineModeSettingDialog5.isAdded()) {
                    OfflineModeSettingDialog offlineModeSettingDialog6 = this.settingDialog;
                    if (offlineModeSettingDialog6 != null) {
                        offlineModeSettingDialog6.showNow(childFragmentManager, "top_news_dialog");
                    }
                    OfflineReportEvent.LJJIFFI = SystemClock.uptimeMillis() - OfflineReportEvent.LJJII;
                    OfflineReportEvent.LJIIZILJ();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.off34", "ssetlifr", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        OfflineModeSettingDialog offlineModeSettingDialog7 = this.settingDialog;
        if (offlineModeSettingDialog7 != null && (settingDialogVM2 = offlineModeSettingDialog7.getSettingDialogVM()) != null) {
            settingDialogVM2.Yk1(OfflineKevaUtils.LIZLLL());
        }
        OfflineModeSettingDialog offlineModeSettingDialog8 = this.settingDialog;
        if (offlineModeSettingDialog8 != null && (settingDialogVM = offlineModeSettingDialog8.getSettingDialogVM()) != null) {
            settingDialogVM.c.setValue(Boolean.valueOf(C20166313og.LIZ()));
        }
        if (OfflineModeCacheVideoManager.LIZ().LJ() && OfflineKevaUtils.LIZLLL() != 0) {
            OfflineModeSettingDialog offlineModeSettingDialog9 = this.settingDialog;
            if (offlineModeSettingDialog9 != null) {
                offlineModeSettingDialog9.updateLayoutView(this.mCurpercent, true);
            }
            OfflineModeSettingDialog offlineModeSettingDialog10 = this.settingDialog;
            if (offlineModeSettingDialog10 != null) {
                offlineModeSettingDialog10.updateBtnCacheView();
            }
            if (((OfflineFeedParam) getFeedParam()).getEmptyList() == 1 && (offlineModeSettingDialog = this.settingDialog) != null) {
                offlineModeSettingDialog.updateLayoutViewShowing(0, true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule bottomUIModule(int i) {
        IDetailFeedContext<PARAM> detailFeedContext = getDetailFeedContext();
        Intrinsics.checkNotNull(detailFeedContext, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext<com.ss.android.ugc.aweme.feed.param.FeedParam>");
        return new OfflineModeBottomUIModule(i, detailFeedContext);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public boolean interceptOnBack(InterfaceC21575019Ov resumeAfterInterception) {
        Intrinsics.checkNotNullParameter(resumeAfterInterception, "resumeAfterInterception");
        if (C20187213s3.LJIILIIL == 1) {
            OfflineReportEvent.LJJLIIIJILLIZJL = 2;
            OfflineReportEvent.LJIILLIIL();
            C20187213s3.LJIILIIL = 0;
        }
        return super.interceptOnBack(resumeAfterInterception);
    }

    private final void showNotWifiAlert(boolean z) {
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(getDetailFeedContext().getActivity());
        duxAlertDialogBuilder.message("处于移动数据网络，确定继续缓存？");
        duxAlertDialogBuilder.title("流量使用提醒");
        duxAlertDialogBuilder.negativeButton("取消", new ALambdaS170S0110000_40(z, this, 2));
        duxAlertDialogBuilder.positiveButton("继续缓存", new ALambdaS170S0110000_40(z, this, 3));
        duxAlertDialogBuilder.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public void initStatusView(DmtStatusView statusView) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(statusView.getContext()), R.layout.__res_0x7f0d0968, statusView, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(statusView.getContext()), R.layout.__res_0x7f0d0968, statusView, false);
        FragmentActivity activity = null;
        if (AnonymousClass0137.LIZ) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0zw_res_0x7f0aaf8c)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setBackground(null);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id._0zw_res_0x7f0aaf8c)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setBackground(null);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hoe);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.c0h);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a___res_0x7f0a0ce6);
            String string = statusView.getContext().getString(R.string.__res_0x7f111b41, Integer.valueOf(AnonymousClass0138.LIZ));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
            ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8);
            ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8);
            Intrinsics.checkNotNull(textView);
            ViewExtensionsKt.LJIIIIZZ(textView);
            textView.setText(string);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.hoe);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.c0h);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.a___res_0x7f0a0ce6);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9);
            ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10);
            ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10);
            Intrinsics.checkNotNull(textView2);
            ViewExtensionsKt.LJIIIIZZ(textView2);
            textView2.setText(string);
            Lazy lazy = OfflineKevaUtils.LIZ;
            if (Keva.getRepo("offline_mode_keva").getBoolean("offline_auto_clean_cache", false)) {
                ViewExtensionsKt.LJIIIIZZ(textView);
                ViewExtensionsKt.LJIIIIZZ(textView2);
            } else {
                ViewExtensionsKt.LJII(textView);
                ViewExtensionsKt.LJII(textView2);
            }
        } else {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0zx_res_0x7f0aaf8d)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(ContextCompat.getDrawable(statusView.getContext(), R.drawable.__res_0x7f081517));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id._0zx_res_0x7f0aaf8d)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(ContextCompat.getDrawable(statusView.getContext(), R.drawable.__res_0x7f081517));
            }
        }
        IDetailFeedContext detailFeedContext = getDetailFeedContext();
        if (detailFeedContext != null) {
            activity = detailFeedContext.getActivity();
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(activity);
        builderCreateDefaultBuilder.setEmptyView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        builderCreateDefaultBuilder.setErrorView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        statusView.setBuilder(builderCreateDefaultBuilder);
        if (IPadCommonServiceDelegate.INSTANCE.LJFF()) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0zx_res_0x7f0aaf8d)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setBackgroundResource(R.drawable.__res_0x7f081518);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id._0zx_res_0x7f0aaf8d)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundResource(R.drawable.__res_0x7f081518);
            }
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initEmptyView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, getDetailFeedContext());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initEmptyView(View view, final IDetailFeedContext<OfflineFeedParam> iDetailFeedContext) {
        OfflineModeSettingDialog offlineModeSettingDialog;
        iDetailFeedContext.LJJIL().setEventType("offline_mode");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(iDetailFeedContext, 106));
        this.bottomBtn = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.elc);
        this.updateTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3xq_res_0x7f0ac21a);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.erf);
        this.timeDesc = textView;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(8);
        if (((OfflineFeedParam) getFeedParam()).getEmptyList() == 1) {
            if (OfflineKevaUtils.LJII()) {
                showFirstStartAlert();
            } else {
                OfflineReportEvent.LJJI = 1;
                OfflineReportEvent.LJJII = SystemClock.uptimeMillis();
                showSettingListFragment();
            }
        }
        if (OfflineModeParamsExp.LIZ().LIZIZ == 1) {
            TextView textView2 = this.updateTv;
            if (textView2 != null) {
                textView2.setText("正在使用离线模式，看视频不消耗流量");
            }
        } else {
            TextView textView3 = this.updateTv;
            if (textView3 != null) {
                textView3.setText("暂无缓存内容");
            }
        }
        ((C20188513sG) lazy.getValue()).b.setValue(Integer.valueOf(OfflineKevaUtils.LIZLLL()));
        ((C20188513sG) lazy.getValue()).c.setValue(Boolean.valueOf(C20166313og.LIZ()));
        if (OfflineModeCacheVideoManager.LIZ().LJ() && OfflineKevaUtils.LIZLLL() != 0 && (offlineModeSettingDialog = this.settingDialog) != null) {
            offlineModeSettingDialog.updateLayoutView(0, true);
        }
        OfflineModeSettingDialog offlineModeSettingDialog2 = this.settingDialog;
        if (offlineModeSettingDialog2 != null) {
            offlineModeSettingDialog2.updateMemoryInfo(OfflineKevaUtils.LJ());
        }
        ((C20188513sG) lazy.getValue()).b.observe(iDetailFeedContext.getActivity(), new C1375205Jr(AFLambdaS398S0000000_40.get$arr$(37)));
        ((C20188513sG) lazy.getValue()).a.observe(iDetailFeedContext.getActivity(), new C1375205Jr(new ALambdaS924S0100000_40(this, 68)));
        ((C20188513sG) lazy.getValue()).d.observe(iDetailFeedContext.getActivity(), new C1375205Jr(new ALambdaS263S0300000_40((IDetailFeedContext) iDetailFeedContext, (IDetailFeedContext<OfflineFeedParam>) this, (OfflineModeUIExt) lazy, (Lazy<C20188513sG>) 2)));
        ((C20188513sG) lazy.getValue()).c.observe(iDetailFeedContext.getActivity(), new C1375205Jr(AFLambdaS398S0000000_40.get$arr$(38)));
        ((C20188513sG) lazy.getValue()).f.observe(iDetailFeedContext.getActivity(), new C1375205Jr(new ALambdaS888S0100000_4(view, 195)));
        OfflineModeCacheVideoManager.LIZ().LJIILL(iDetailFeedContext.getActivity(), new InterfaceC20188013sB() { // from class: X.13sF
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC20188013sB
            public final void LIZ(int i) {
                long cacheSize;
                if (OfflineModeCacheVideoManager.LIZ().LJ() && OfflineKevaUtils.LIZLLL() != 0) {
                    this.LIZ.mCurpercent = i;
                    int iLJIIIIZZ = OfflineKevaUtils.LJIIIIZZ();
                    if (OfflineModeCacheVideoManager.LIZ().LJI() && iLJIIIIZZ == OfflineKevaUtils.LJIIIZ()) {
                        OfflineModeUIExt offlineModeUIExt = this.LIZ;
                        offlineModeUIExt.mCurpercent = 100;
                        if (offlineModeUIExt.settingDialog != null) {
                            OfflineModeCacheVideoManager.LIZ().LJIILLIIL();
                        }
                        if (((OfflineFeedParam) this.LIZ.getFeedParam()).getEmptyList() == 1) {
                            iDetailFeedContext.dataContext().LLILZLL();
                        }
                        OfflineModeSettingDialog offlineModeSettingDialog3 = this.LIZ.settingDialog;
                        if (offlineModeSettingDialog3 != null) {
                            offlineModeSettingDialog3.dismiss();
                        }
                        OfflineReportEvent.LJJJLZIJ = 0;
                    }
                }
                if (OfflineModeCacheVideoManager.LIZ().getCacheSize() == 0 && OfflineKevaUtils.LJ() > 0) {
                    cacheSize = OfflineKevaUtils.LJ();
                } else {
                    cacheSize = OfflineModeCacheVideoManager.LIZ().getCacheSize();
                }
                OfflineModeSettingDialog offlineModeSettingDialog4 = this.LIZ.settingDialog;
                if (offlineModeSettingDialog4 != null) {
                    offlineModeSettingDialog4.updateLayoutView(i, true);
                }
                OfflineModeSettingDialog offlineModeSettingDialog5 = this.LIZ.settingDialog;
                if (offlineModeSettingDialog5 != null) {
                    offlineModeSettingDialog5.updateMemoryInfo(cacheSize);
                }
            }
        });
        if (OfflineModeCacheVideoManager.LIZ().LJIIL() && OfflineModeCacheVideoManager.LIZ().LJ()) {
            if (NetworkStateManager.getInstance().LIZ() && !NetworkStateManager.getInstance().LIZJ()) {
                showNotWifiAlert(false);
            } else if (NetworkStateManager.getInstance().LIZJ()) {
                OfflineModeCacheVideoManager.LIZ().LJJ();
            }
        }
        Button button = this.bottomBtn;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2(this, 2045));
        }
    }
}
