package com.ss.android.ugc.aweme.feed.cache.offlinemode;

import X.AnonymousClass0137;
import X.AnonymousClass0138;
import X.C049I;
import X.C1072340du1;
import X.C20166313og;
import X.C20187213s3;
import X.C20188513sG;
import X.C20188713sI;
import X.C428901eu;
import X.C468520IIt;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS77S0100000_40;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.keyboard.MeasureLinearLayout;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.experiment.OfflineModeLiteExp;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.OfflineModeCacheVideoManager;
import com.ss.android.ugc.aweme.feed.experiment.OfflineModeParamsExp;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.ALambdaS170S0110000_40;
import kotlin.jvm.internal.ALambdaS977S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class OfflineModeSettingDialog extends BottomSheetDialogFragment {
    public static final C20188713sI Companion = new Object() { // from class: X.13sI
    };
    public long avlCacheSize;
    public long cacheSizeTotal;
    public C468520IIt deviceInfo;
    public IDetailFeedContext<FeedParam> feedDetailContext;
    public TextView mAutoCleanWarning;
    public boolean mBooleanShowDialog;
    public Button mBtnCache;
    public Button mBtnDelCache;
    public ImageView mCacheAutoDesc;
    public ImageView mCheckBox;
    public ImageView mCheckBox150;
    public ImageView mCheckBox200;
    public LinearLayout mLayout100;
    public LinearLayout mLayout150;
    public LinearLayout mLayout200;
    public LinearLayout mListLayout;
    public TextView mMemoryInfo;
    public TextView mProgressBottomText;
    public C049I mProgressDrawable;
    public ImageView mProgressImage;
    public ConstraintLayout mProgressLayout;
    public TextView mProgressText;
    public MeasureLinearLayout mRoot;
    public DuxSwitch mSwitch;
    public DmtTextView mText100;
    public DmtTextView mText150;
    public DmtTextView mText200;
    public C20188513sG settingDialogVM;
    public TextView title;
    public final int mCacheCount100 = 100;
    public final int mCacheCount150 = 150;
    public final int mCacheCount200 = CameraPositionSearchWaitTime.DEFAULT;
    public final SimpleDateFormat timeFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm", Locale.getDefault());

    public final void revertLayoutViewShowing() {
        this.mBooleanShowDialog = false;
    }

    public final C20188513sG getSettingDialogVM() {
        return this.settingDialogVM;
    }

    @JvmStatic
    public static final OfflineModeSettingDialog createSettingDialog() {
        Companion.getClass();
        return new OfflineModeSettingDialog();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.isDestroyed();
        }
    }

    public final void flowChangeToPauseView() {
        OfflineModeCacheVideoManager.LIZ().LJIIJ(4);
        C20188513sG c20188513sG = this.settingDialogVM;
        if (c20188513sG != null) {
            c20188513sG.Zk1(4);
        }
        Button button = this.mBtnCache;
        if (button != null) {
            button.setText("继续缓存");
        }
    }

    private final void reportDownload() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("download_count", OfflineKevaUtils.LIZLLL());
        eventMapBuilderNewBuilder.appendParam("enter_from", "offline_mode_management_page");
        eventMapBuilderNewBuilder.appendParam("video_type", 1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_download", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeSettingDialog", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeSettingDialog", "reportDownload", "()V", "0");
    }

    private final void reportDownSuc() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        SimpleDateFormat simpleDateFormat = C20187213s3.LJI;
        Lazy lazy = OfflineKevaUtils.LIZ;
        eventMapBuilderNewBuilder.appendParam("down_time", simpleDateFormat.format(new Date(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("offline_mode_keva", 1).getLong("cache_time", 0L))));
        eventMapBuilderNewBuilder.appendParam("download_count", OfflineKevaUtils.LIZLLL());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_down_suc", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeSettingDialog", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeSettingDialog", "reportDownSuc", "()V", "0");
    }

    public final void showDialog() {
        FragmentActivity activity;
        IDetailFeedContext<FeedParam> iDetailFeedContext = this.feedDetailContext;
        if (iDetailFeedContext != null && (activity = iDetailFeedContext.getActivity()) != null) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("清除所有视频将释放");
            String str = String.format("%s", Arrays.copyOf(new Object[]{Long.valueOf(OfflineKevaUtils.LJ() / 1048576)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
            sb.append("MB存储空间");
            duxAlertDialogBuilder.message(StringBuilderCache.release(sb));
            duxAlertDialogBuilder.title("确定清除所有视频？");
            duxAlertDialogBuilder.negativeButton("取消", AFLambdaS426S0000000_13.get$arr$(18));
            duxAlertDialogBuilder.positiveButton("确认", new ALambdaS977S0100000_40(this, 4));
            duxAlertDialogBuilder.show();
        }
    }

    public final void updateBtnCacheView() {
        Button button;
        Button button2;
        if (OfflineModeCacheVideoManager.LIZ().LJIILJJIL() == 2) {
            if (OfflineModeCacheVideoManager.LIZ().LJ()) {
                Button button3 = this.mBtnCache;
                if (button3 != null) {
                    button3.setText("暂停缓存");
                    return;
                }
                return;
            }
            if (OfflineKevaUtils.LJIIIIZZ() != OfflineKevaUtils.LJIIIZ() || (button2 = this.mBtnCache) == null) {
                return;
            }
            button2.setText("确定");
            return;
        }
        if (OfflineModeCacheVideoManager.LIZ().LJIILJJIL() == 4) {
            Button button4 = this.mBtnCache;
            if (button4 == null) {
                return;
            }
            button4.setText("继续缓存");
            return;
        }
        if (OfflineModeCacheVideoManager.LIZ().LJIILJJIL() != 1 || (button = this.mBtnCache) == null) {
            return;
        }
        button.setText("开始缓存");
    }

    public final void updateCacheButtonView() {
        if (OfflineModeCacheVideoManager.LIZ().LJ()) {
            if (OfflineModeCacheVideoManager.LIZ().LJIIL()) {
                OfflineModeCacheVideoManager.LIZ().LJIIJ(4);
                C20188513sG c20188513sG = this.settingDialogVM;
                if (c20188513sG != null) {
                    c20188513sG.Zk1(4);
                }
                Button button = this.mBtnCache;
                if (button != null) {
                    button.setText("继续缓存");
                    return;
                }
                return;
            }
            if (OfflineModeCacheVideoManager.LIZ().LJIIL()) {
                return;
            }
            C20188513sG c20188513sG2 = this.settingDialogVM;
            if (c20188513sG2 != null) {
                c20188513sG2.Zk1(1);
            }
            Button button2 = this.mBtnCache;
            if (button2 != null) {
                button2.setText("暂停缓存");
            }
            OfflineModeCacheVideoManager.LIZ().LJIIJ(2);
        }
    }

    public final void cacheClickAction2() {
        FragmentActivity activity;
        NextLiveData<Boolean> nextLiveData;
        OfflineModeCacheVideoManager.LIZ().LJIJJLI(true);
        Lazy lazy = OfflineKevaUtils.LIZ;
        Keva.getRepo("offline_mode_keva").storeBoolean("offline_auto_clean_cache", false);
        C20188513sG c20188513sG = this.settingDialogVM;
        if (c20188513sG != null && (nextLiveData = c20188513sG.f) != null) {
            nextLiveData.setValue(Boolean.FALSE);
        }
        if (OfflineModeCacheVideoManager.LIZ().LJIILJJIL() == 1) {
            C20188513sG c20188513sG2 = this.settingDialogVM;
            if (c20188513sG2 != null) {
                c20188513sG2.Zk1(2);
            }
            Button button = this.mBtnCache;
            if (button != null) {
                button.setText("暂停缓存");
            }
            updateLayoutView(0, true);
            OfflineModeCacheVideoManager.LIZ().LJIIJ(2);
            OfflineReportEvent.LJ();
            OfflineReportEvent.LJJIJL = SystemClock.uptimeMillis();
        } else if (OfflineModeCacheVideoManager.LIZ().LJIILJJIL() == 2) {
            C20188513sG c20188513sG3 = this.settingDialogVM;
            if (c20188513sG3 != null) {
                c20188513sG3.Zk1(4);
            }
            Button button2 = this.mBtnCache;
            if (button2 != null) {
                button2.setText("继续缓存");
            }
            OfflineModeCacheVideoManager.LIZ().LJIIJ(4);
            OfflineReportEvent.LJFF(1);
        } else if (OfflineModeCacheVideoManager.LIZ().LJIILJJIL() == 4) {
            C20188513sG c20188513sG4 = this.settingDialogVM;
            if (c20188513sG4 != null) {
                c20188513sG4.Zk1(1);
            }
            Button button3 = this.mBtnCache;
            if (button3 != null) {
                button3.setText("暂停缓存");
            }
            OfflineModeCacheVideoManager.LIZ().LJIIJ(2);
            OfflineReportEvent.LJI(1);
        } else {
            C20188513sG c20188513sG5 = this.settingDialogVM;
            if (c20188513sG5 != null) {
                c20188513sG5.Zk1(3);
            }
            IDetailFeedContext<FeedParam> iDetailFeedContext = this.feedDetailContext;
            if (iDetailFeedContext != null) {
                activity = iDetailFeedContext.getActivity();
            } else {
                activity = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("缓存视频已修改为");
            String str = String.format("%d", Arrays.copyOf(new Object[]{Integer.valueOf(OfflineKevaUtils.LIZLLL())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
            sb.append((char) 26465);
            DmtToast.makeNegativeToast(activity, StringBuilderCache.release(sb)).show();
            dismiss();
            OfflineReportEvent.LJJIIJZLJL = 3;
            OfflineReportEvent.LJ();
        }
        reportDownload();
        if (C428901eu.LIZ()) {
            OfflineReportEvent.LJII("offline_list_page");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void getClipboardIcon() {
        /*
            r10 = this;
            X.13sG r0 = r10.settingDialogVM
            r3 = 0
            if (r0 == 0) goto L18
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.c
            if (r1 == 0) goto L18
            com.bytedance.dux.duxswitch.DuxSwitch r0 = r10.mSwitch
            if (r0 == 0) goto La6
            boolean r0 = r0.isChecked()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L15:
            r1.setValue(r0)
        L18:
            X.13sG r0 = r10.settingDialogVM
            if (r0 == 0) goto L2f
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.c
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L2f
            boolean r0 = r0.booleanValue()
            X.C20166313og.LIZIZ(r0)
        L2f:
            com.bytedance.dux.duxswitch.DuxSwitch r0 = r10.mSwitch
            if (r0 == 0) goto La4
            boolean r0 = r0.isChecked()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L3b:
            r2 = 1
            r1 = 2
            if (r0 == 0) goto La1
            com.bytedance.dux.duxswitch.DuxSwitch r0 = r10.mSwitch
            if (r0 == 0) goto L4b
            boolean r0 = r0.isChecked()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
        L4b:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            boolean r0 = r3.booleanValue()
            if (r0 == 0) goto La1
            com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LJJIIZ = r2
        L56:
            com.ss.android.ugc.aweme.feed.model.FeedItemList r0 = X.C20187213s3.LJ
            if (r0 != 0) goto L90
            com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LJJIIJZLJL = r2
        L5c:
            java.lang.String r3 = "offline_mode_wifi_setting_click"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "order"
            int r0 = com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LIZ
            r2.appendParam(r1, r0)
            java.lang.String r1 = "wifi_setting"
            int r0 = com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LJJIIZ
            r2.appendParam(r1, r0)
            java.lang.String r1 = "cache_count_setting"
            int r0 = com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LJJIII
            r2.appendParam(r1, r0)
            java.lang.String r1 = "cache_status"
            int r0 = com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LJJIIJZLJL
            r2.appendParam(r1, r0)
            java.util.Map r4 = r2.builder()
            java.lang.String r5 = "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent"
            java.lang.String r6 = "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent"
            java.lang.String r7 = "reportWifiSettingClick"
            java.lang.String r8 = "()V"
            java.lang.String r9 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r3, r4, r5, r6, r7, r8, r9)
            return
        L90:
            int r0 = com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LJJJLZIJ
            if (r0 != r2) goto L9d
            int r0 = com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils.LJIIIIZZ()
            if (r0 <= 0) goto L9d
            com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LJJIIJZLJL = r1
            goto L5c
        L9d:
            r0 = 3
            com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LJJIIJZLJL = r0
            goto L5c
        La1:
            com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LJJIIZ = r1
            goto L56
        La4:
            r0 = r3
            goto L3b
        La6:
            r0 = r3
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeSettingDialog.getClipboardIcon():void");
    }

    public final void showCacheAutoDialog() {
        String strRelease;
        FragmentActivity activity;
        if (OfflineModeParamsExp.LIZ().LIZJ == 1) {
            if (OfflineModeParamsExp.LIZ().LIZ != 172800000) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Wi-Fi下会自动下载新视频，替换下载超过");
                sb.append(OfflineModeParamsExp.LIZ().LIZ);
                sb.append("小时的视频");
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "Wi-Fi下会自动下载新视频，替换下载超过48小时的视频";
            }
        } else if (OfflineModeParamsExp.LIZ().LIZ != 172800000) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Wi-Fi下会自动下载新视频，替换看过的视频和下载超过");
            sb2.append(OfflineModeParamsExp.LIZ().LIZ);
            sb2.append("小时的视频");
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "Wi-Fi下会自动下载新视频，替换看过的视频和下载超过48小时的视频";
        }
        IDetailFeedContext<FeedParam> iDetailFeedContext = this.feedDetailContext;
        if (iDetailFeedContext != null && (activity = iDetailFeedContext.getActivity()) != null) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity);
            duxAlertDialogBuilder.message(strRelease);
            duxAlertDialogBuilder.title("替换规则");
            duxAlertDialogBuilder.positiveButton("我知道了", AFLambdaS426S0000000_13.get$arr$(17));
            duxAlertDialogBuilder.show();
        }
    }

    public final void startDownload() {
        boolean z;
        FragmentActivity activity;
        FragmentActivity activity2;
        FragmentActivity activity3;
        if (OfflineModeCacheVideoManager.LIZ().LJIILJJIL() != 2 && OfflineModeCacheVideoManager.LIZ().LJIILJJIL() != 4) {
            z = true;
        } else {
            z = false;
        }
        FragmentActivity activity4 = null;
        if (z && this.avlCacheSize < 524288000) {
            IDetailFeedContext<FeedParam> iDetailFeedContext = this.feedDetailContext;
            if (iDetailFeedContext != null) {
                activity4 = iDetailFeedContext.getActivity();
            }
            DmtToast.makeNegativeToast(activity4, "空间不足，请清理存储空间").show();
            OfflineReportEvent.LIZIZ(1);
            return;
        }
        if (z) {
            IDetailFeedContext<FeedParam> iDetailFeedContext2 = this.feedDetailContext;
            if (iDetailFeedContext2 != null) {
                activity = iDetailFeedContext2.getActivity();
            } else {
                activity = null;
            }
            Intrinsics.checkNotNull(activity);
            if (!NetworkUtils.LJFF(activity)) {
                IDetailFeedContext<FeedParam> iDetailFeedContext3 = this.feedDetailContext;
                if (iDetailFeedContext3 != null) {
                    activity3 = iDetailFeedContext3.getActivity();
                } else {
                    activity3 = null;
                }
                Intrinsics.checkNotNull(activity3);
                if (!NetworkUtils.LJ(activity3)) {
                    IDetailFeedContext<FeedParam> iDetailFeedContext4 = this.feedDetailContext;
                    if (iDetailFeedContext4 != null) {
                        activity4 = iDetailFeedContext4.getActivity();
                    }
                    DmtToast.makeNegativeToast(activity4, "目前无网络可用").show();
                    OfflineReportEvent.LJJIIZI = 2;
                    OfflineReportEvent.LIZIZ(2);
                    return;
                }
                showNotWifiAlert(false);
                return;
            }
            IDetailFeedContext<FeedParam> iDetailFeedContext5 = this.feedDetailContext;
            if (iDetailFeedContext5 != null) {
                activity2 = iDetailFeedContext5.getActivity();
            } else {
                activity2 = null;
            }
            Intrinsics.checkNotNull(activity2);
            if (!NetworkUtils.isNetworkAvailable(activity2)) {
                IDetailFeedContext<FeedParam> iDetailFeedContext6 = this.feedDetailContext;
                if (iDetailFeedContext6 != null) {
                    activity4 = iDetailFeedContext6.getActivity();
                }
                DmtToast.makeNegativeToast(activity4, "目前无网络可用").show();
                OfflineReportEvent.LIZIZ(2);
                return;
            }
        }
        cacheClickAction2();
    }

    public final void setSettingDialogVM(C20188513sG c20188513sG) {
        this.settingDialogVM = c20188513sG;
    }

    public final void setFeedDetailContext(IDetailFeedContext<FeedParam> context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.feedDetailContext = context;
    }

    public final boolean isDialogShowing(OfflineModeSettingDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (dialog.getDialog() != null) {
            Dialog dialog2 = dialog.getDialog();
            Intrinsics.checkNotNull(dialog2);
            if (dialog2.isShowing()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void updateMemoryInfo(final long j) {
        View view;
        this.avlCacheSize = DeviceInfo.getAvailableInternalStorageSize();
        if (this.mMemoryInfo != null && (view = getView()) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.05nc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TextView textView = this.a.mMemoryInfo;
                    Intrinsics.checkNotNull(textView);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("已使用");
                    String str = String.format("%s", Arrays.copyOf(new Object[]{Long.valueOf(j / 1048576)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    sb.append(str);
                    sb.append("MB/可用");
                    String str2 = String.format("%s", Arrays.copyOf(new Object[]{Long.valueOf(this.a.avlCacheSize / 1073741824)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    sb.append(str2);
                    sb.append("GB");
                    textView.setText(StringBuilderCache.release(sb));
                }
            });
        }
        this.cacheSizeTotal = j;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        C20188513sG c20188513sG;
        FragmentActivity activity;
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f12091a);
        IDetailFeedContext<FeedParam> iDetailFeedContext = this.feedDetailContext;
        if (iDetailFeedContext != null && (activity = iDetailFeedContext.getActivity()) != null) {
            c20188513sG = (C20188513sG) ViewModelProviders.of(activity).get(C20188513sG.class);
        } else {
            c20188513sG = null;
        }
        this.settingDialogVM = c20188513sG;
    }

    public final void showNotWifiAlert(boolean z) {
        FragmentActivity activity;
        IDetailFeedContext<FeedParam> iDetailFeedContext = this.feedDetailContext;
        if (iDetailFeedContext != null && (activity = iDetailFeedContext.getActivity()) != null) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity);
            duxAlertDialogBuilder.message("处于移动数据网络，确定继续缓存？");
            duxAlertDialogBuilder.title("流量使用提醒");
            duxAlertDialogBuilder.negativeButton("取消", new ALambdaS170S0110000_40(z, this, 0));
            duxAlertDialogBuilder.positiveButton("继续缓存", new ALambdaS170S0110000_40(z, this, 1));
            duxAlertDialogBuilder.show();
        }
    }

    public final void setBtnClearView(boolean z) {
        if (z) {
            Button button = this.mBtnDelCache;
            if (button != null) {
                button.setEnabled(true);
            }
            Button button2 = this.mBtnDelCache;
            if (button2 != null) {
                button2.setClickable(true);
            }
            Button button3 = this.mBtnDelCache;
            if (button3 != null) {
                button3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.color.__res_0x7f0608e8));
                return;
            }
            return;
        }
        Button button4 = this.mBtnDelCache;
        if (button4 != null) {
            button4.setTextColor(1444288547);
        }
        Button button5 = this.mBtnDelCache;
        if (button5 != null) {
            button5.setClickable(false);
        }
        Button button6 = this.mBtnDelCache;
        if (button6 != null) {
            button6.setEnabled(false);
        }
        OfflineModeCacheVideoManager.LIZ().LJIIJ(1);
    }

    private final void initView(View view) {
        Integer value;
        MutableLiveData<Integer> mutableLiveData;
        Integer numValueOf;
        MutableLiveData<Integer> mutableLiveData2;
        Integer value2;
        this.title = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kmg);
        this.mCheckBox = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dh3);
        this.mCheckBox150 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dh4);
        this.mCheckBox200 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dh5);
        this.mLayout100 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content);
        this.mLayout150 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e20);
        this.mLayout200 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e22);
        this.mText100 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.si5);
        this.mText150 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rx__res_0x7f0a766a);
        this.mText200 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rx__res_0x7f0a766b);
        this.mSwitch = (DuxSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zoj);
        this.mCacheAutoDesc = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c0b);
        this.mRoot = (MeasureLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pl3);
        this.mBtnCache = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cc6);
        this.mBtnDelCache = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ccg);
        this.mMemoryInfo = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qqa);
        this.mAutoCleanWarning = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a_9_res_0x7f0a0ce5);
        MeasureLinearLayout measureLinearLayout = this.mRoot;
        Intrinsics.checkNotNull(measureLinearLayout);
        measureLinearLayout.setBackgroundResource(R.drawable.__res_0x7f08151a);
        this.mProgressText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xwy);
        this.mProgressImage = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kif);
        this.mProgressDrawable = new C049I();
        ImageView imageView = this.mProgressImage;
        Intrinsics.checkNotNull(imageView);
        imageView.setImageDrawable(this.mProgressDrawable);
        this.mProgressBottomText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_o_res_0x7f0a1307);
        this.mListLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p_l_res_0x7f0a6c49);
        this.mProgressLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p_x_res_0x7f0a6c55);
        if (OfflineModeLiteExp.LIZ()) {
            DmtTextView dmtTextView = this.mText100;
            if (dmtTextView != null) {
                dmtTextView.setText("50条视频");
            }
            DmtTextView dmtTextView2 = this.mText150;
            if (dmtTextView2 != null) {
                dmtTextView2.setText("100条视频");
            }
            DmtTextView dmtTextView3 = this.mText200;
            if (dmtTextView3 != null) {
                dmtTextView3.setText("150条视频");
            }
        }
        DuxSwitch duxSwitch = this.mSwitch;
        if (duxSwitch != null) {
            duxSwitch.setChecked(C20166313og.LIZ());
        }
        updateMemoryInfo(OfflineKevaUtils.LJ());
        String string = null;
        if (OfflineModeLiteExp.LIZ()) {
            C20188513sG c20188513sG = this.settingDialogVM;
            if (c20188513sG != null && (mutableLiveData2 = c20188513sG.b) != null && (value2 = mutableLiveData2.getValue()) != null) {
                numValueOf = Integer.valueOf(value2.intValue() + 50);
            } else {
                numValueOf = null;
            }
            int i = this.mCacheCount100;
            if (numValueOf != null && numValueOf.intValue() == i) {
                ImageView imageView2 = this.mCheckBox;
                Intrinsics.checkNotNull(imageView2);
                imageView2.setSelected(true);
            } else {
                int i2 = this.mCacheCount150;
                if (numValueOf != null && numValueOf.intValue() == i2) {
                    ImageView imageView3 = this.mCheckBox150;
                    Intrinsics.checkNotNull(imageView3);
                    imageView3.setSelected(true);
                } else {
                    int i3 = this.mCacheCount200;
                    if (numValueOf != null) {
                        if (numValueOf.intValue() == i3) {
                            ImageView imageView4 = this.mCheckBox200;
                            Intrinsics.checkNotNull(imageView4);
                            imageView4.setSelected(true);
                        } else if (numValueOf.intValue() == 0 || numValueOf.intValue() == 10) {
                            ImageView imageView5 = this.mCheckBox;
                            Intrinsics.checkNotNull(imageView5);
                            imageView5.setSelected(true);
                        }
                    }
                }
            }
        } else {
            C20188513sG c20188513sG2 = this.settingDialogVM;
            if (c20188513sG2 != null && (mutableLiveData = c20188513sG2.b) != null) {
                value = mutableLiveData.getValue();
            } else {
                value = null;
            }
            int i4 = this.mCacheCount100;
            if (value != null && value.intValue() == i4) {
                ImageView imageView6 = this.mCheckBox;
                Intrinsics.checkNotNull(imageView6);
                imageView6.setSelected(true);
            } else {
                int i5 = this.mCacheCount150;
                if (value != null && value.intValue() == i5) {
                    ImageView imageView7 = this.mCheckBox150;
                    Intrinsics.checkNotNull(imageView7);
                    imageView7.setSelected(true);
                } else {
                    int i6 = this.mCacheCount200;
                    if (value != null) {
                        if (value.intValue() == i6) {
                            ImageView imageView8 = this.mCheckBox200;
                            Intrinsics.checkNotNull(imageView8);
                            imageView8.setSelected(true);
                        } else if (value.intValue() == 0 || value.intValue() == 10) {
                            ImageView imageView9 = this.mCheckBox;
                            Intrinsics.checkNotNull(imageView9);
                            imageView9.setSelected(true);
                        }
                    }
                }
            }
        }
        if (OfflineModeCacheVideoManager.LIZ().LJ()) {
            if (OfflineKevaUtils.LIZLLL() != 0) {
                updateLayoutView(OfflineModeCacheVideoManager.LIZ().LJIJI(), true);
            }
        } else if (OfflineKevaUtils.LJIIIIZZ() > 0) {
            Button button = this.mBtnCache;
            Intrinsics.checkNotNull(button);
            button.setText("确定");
            OfflineModeCacheVideoManager.LIZ().LJIIJ(3);
        } else if (OfflineModeCacheVideoManager.LIZ().LJIILJJIL() == 2) {
            Button button2 = this.mBtnCache;
            Intrinsics.checkNotNull(button2);
            button2.setText("暂停缓存");
        } else if (OfflineModeCacheVideoManager.LIZ().LJIILJJIL() == 4) {
            Button button3 = this.mBtnCache;
            Intrinsics.checkNotNull(button3);
            button3.setText("继续缓存");
        } else if (OfflineModeCacheVideoManager.LIZ().LJIILJJIL() == 1) {
            Button button4 = this.mBtnCache;
            Intrinsics.checkNotNull(button4);
            button4.setText("开始缓存");
        } else if (OfflineModeCacheVideoManager.LIZ().LJIILJJIL() == -1) {
            OfflineModeCacheVideoManager.LIZ().LJIIJ(1);
        }
        if (this.mBooleanShowDialog) {
            ConstraintLayout constraintLayout = this.mProgressLayout;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            LinearLayout linearLayout = this.mListLayout;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            C049I c049i = this.mProgressDrawable;
            if (c049i != null) {
                c049i.LIZIZ = 0;
                c049i.invalidateSelf();
            }
            TextView textView = this.mProgressText;
            if (textView != null) {
                textView.setText("0%");
            }
            Button button5 = this.mBtnCache;
            Intrinsics.checkNotNull(button5);
            button5.setText("暂停缓存");
            OfflineModeCacheVideoManager.LIZ().LJIIJ(2);
            this.mBooleanShowDialog = false;
        }
        LinearLayout linearLayout2 = this.mLayout100;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS77S0100000_40(this, 1));
        }
        LinearLayout linearLayout3 = this.mLayout150;
        if (linearLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, new ACListenerS77S0100000_40(this, 2));
        }
        LinearLayout linearLayout4 = this.mLayout200;
        if (linearLayout4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout4, new ACListenerS77S0100000_40(this, 3));
        }
        ImageView imageView10 = this.mCacheAutoDesc;
        if (imageView10 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView10, new ACListenerS40S0100000_2(this, 2041));
        }
        Button button6 = this.mBtnCache;
        if (button6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button6, new ACListenerS40S0100000_2(this, 2042));
        }
        Button button7 = this.mBtnDelCache;
        if (button7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button7, new ACListenerS40S0100000_2(this, 2043));
        }
        DuxSwitch duxSwitch2 = this.mSwitch;
        if (duxSwitch2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxSwitch2, new ACListenerS40S0100000_2(this, 2044));
        }
        updateCacheButtonView();
        if (AnonymousClass0137.LIZ) {
            TextView textView2 = this.mMemoryInfo;
            if (textView2 != null) {
                C1072340du1.LIZ(textView2, 0);
            }
            TextView textView3 = this.mAutoCleanWarning;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            TextView textView4 = this.mAutoCleanWarning;
            if (textView4 != null) {
                Context context = getContext();
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f111b40, Integer.valueOf(AnonymousClass0138.LIZ));
                }
                textView4.setText(string);
                return;
            }
            return;
        }
        TextView textView5 = this.mAutoCleanWarning;
        if (textView5 == null) {
            return;
        }
        textView5.setVisibility(8);
    }

    public final void updateLayoutViewShowing(int i, boolean z) {
        this.mBooleanShowDialog = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    public final void updateLayoutView(int i, boolean z) {
        FragmentActivity activity;
        if (isDialogShowing(this)) {
            if (z && !OfflineModeCacheVideoManager.LIZ().LJJIFFI()) {
                ConstraintLayout constraintLayout = this.mProgressLayout;
                if (constraintLayout != null) {
                    constraintLayout.setVisibility(0);
                }
                LinearLayout linearLayout = this.mListLayout;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                C049I c049i = this.mProgressDrawable;
                if (c049i != null) {
                    c049i.LIZIZ = i;
                    c049i.invalidateSelf();
                }
                TextView textView = this.mProgressText;
                if (textView != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i);
                    sb.append('%');
                    textView.setText(StringBuilderCache.release(sb));
                }
                if (i == 100) {
                    ConstraintLayout constraintLayout2 = this.mProgressLayout;
                    if (constraintLayout2 != null) {
                        constraintLayout2.setVisibility(8);
                    }
                    LinearLayout linearLayout2 = this.mListLayout;
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(0);
                    }
                    Button button = this.mBtnCache;
                    if (button != null) {
                        button.setText("确定");
                    }
                    Button button2 = this.mBtnDelCache;
                    if (button2 != null) {
                        button2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(AppContextManager.INSTANCE.getApplicationContext().getResources(), R.color.__res_0x7f0608e8));
                    }
                    setBtnClearView(true);
                    OfflineModeCacheVideoManager.LIZ().LJIIJ(3);
                    OfflineModeCacheVideoManager.LIZ().LJIILLIIL();
                    IDetailFeedContext<FeedParam> iDetailFeedContext = this.feedDetailContext;
                    if (iDetailFeedContext != null) {
                        activity = iDetailFeedContext.getActivity();
                    } else {
                        activity = null;
                    }
                    DmtToast.makeNegativeToast(activity, "缓存成功").show();
                    dismiss();
                    reportDownSuc();
                    return;
                }
                return;
            }
            ConstraintLayout constraintLayout3 = this.mProgressLayout;
            if (constraintLayout3 != null) {
                constraintLayout3.setVisibility(8);
            }
            LinearLayout linearLayout3 = this.mListLayout;
            if (linearLayout3 == null) {
                return;
            }
            linearLayout3.setVisibility(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d096b, viewGroup, false);
    }
}
