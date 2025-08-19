package com.ss.android.ugc.aweme.dsp.bridge.music.chart;

import X.C1288004uB;
import X.C1339190kqQ;
import X.C1900440zRf;
import X.C1EDE;
import X.C1EDR;
import X.C508970Jqu;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes46.dex */
public final class MusicChartListPanel extends DuxBasicPanel {
    public final Lazy chartListAdapter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 215));
    public IDetailFeedContext<DetailFeedParam> feedContext;
    public RecyclerView rvChart;
    public static final C1EDR Companion = new Object() { // from class: X.1EDR
    };
    public static final int DEFAULT_DIALOG_HEIGHT = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 672, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int DEFAULT_RECYCLER_VIEW_HEIGHT = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 620, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int CLOSE_BUTTON_AREA_SIDE = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    private final MusicChartBottomChartAdapter getChartListAdapter() {
        return (MusicChartBottomChartAdapter) this.chartListAdapter$delegate.getValue();
    }

    public static final class MusicChartListDialog extends DuxBasePanelDialog {
        @Override // com.bytedance.dux.panel.DuxBasePanelDialog, com.bytedance.dux.panel.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
        public void onStart() {
            GradientDrawable gradientDrawable;
            INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_bridge_music_chart_MusicChartListPanel$MusicChartListDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
            getBehavior().setPeekHeight(MusicChartListPanel.DEFAULT_DIALOG_HEIGHT);
            Drawable background = getBottomSheet().getBackground();
            if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                gradientDrawable.setColor(C1900440zRf.LIZ(R.color.__res_0x7f0612d2, getContext()));
            }
        }

        public static void INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_bridge_music_chart_MusicChartListPanel$MusicChartListDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(DuxBasePanelDialog duxBasePanelDialog) {
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.callStartDialog(duxBasePanelDialog);
            }
            super.onStart();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MusicChartListDialog(Context context, int i) {
            super(context, i);
            Intrinsics.checkNotNullParameter(context, "context");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.dux.panel.DuxBasicPanel, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Lazy lazy;
        MusicChartDetailViewModel musicChartDetailViewModel;
        MutableLiveData mutableLiveData;
        C1339190kqQ c1339190kqQ;
        Integer num;
        super.onStart();
        IDetailFeedContext<DetailFeedParam> iDetailFeedContext = this.feedContext;
        if (iDetailFeedContext != null && (lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(iDetailFeedContext, 217))) != null && (musicChartDetailViewModel = (MusicChartDetailViewModel) lazy.getValue()) != null && (mutableLiveData = musicChartDetailViewModel.l) != null && (c1339190kqQ = (C1339190kqQ) mutableLiveData.getValue()) != null && (num = c1339190kqQ.LIZJ) != null) {
            int iIntValue = num.intValue();
            RecyclerView recyclerView = this.rvChart;
            if (recyclerView != null) {
                recyclerView.scrollToPosition(iIntValue - 1);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        FragmentActivity fragmentActivity;
        MusicChartDetailViewModel musicChartDetailViewModel;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        IDetailFeedContext<DetailFeedParam> iDetailFeedContext = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (musicChartDetailViewModel = (MusicChartDetailViewModel) ViewModelProviders.of(fragmentActivity).get(MusicChartDetailViewModel.class)) != null) {
            iDetailFeedContext = musicChartDetailViewModel.r;
        }
        this.feedContext = iDetailFeedContext;
        buildDialog(context);
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        MusicChartDetailViewModel musicChartDetailViewModel;
        FragmentActivity activity;
        Lazy lazy;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        IDetailFeedContext<DetailFeedParam> iDetailFeedContext = this.feedContext;
        if (iDetailFeedContext != null && (lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(iDetailFeedContext, 216))) != null) {
            musicChartDetailViewModel = (MusicChartDetailViewModel) lazy.getValue();
        } else {
            musicChartDetailViewModel = null;
        }
        IDetailFeedContext<DetailFeedParam> iDetailFeedContext2 = this.feedContext;
        if (iDetailFeedContext2 != null && (activity = iDetailFeedContext2.getActivity()) != null) {
            if (musicChartDetailViewModel != null) {
                MutableLiveData mutableLiveData = musicChartDetailViewModel.p;
                if (mutableLiveData != null) {
                    mutableLiveData.removeObservers(activity);
                }
            } else {
                return;
            }
        } else if (musicChartDetailViewModel == null) {
            return;
        }
        musicChartDetailViewModel.o.setValue(null);
    }

    private final void buildDialog(Context context) {
        RecyclerView recyclerView = new RecyclerView(context);
        this.rvChart = recyclerView;
        recyclerView.setAdapter(getChartListAdapter());
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new ViewGroup.LayoutParams(-1, DEFAULT_RECYCLER_VIEW_HEIGHT));
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        builder.content(recyclerView);
        setPanelConfig(builder);
        setNavBarColor(Integer.valueOf(C1900440zRf.LIZ(R.color.__res_0x7f0612d2, context)));
        setPanelHeader(new C1288004uB(context, this));
        setExpandable(false);
        setMaxPanelHeight(-1);
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        List<C1EDE> bottomSheetCallbacks;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        MusicChartListDialog musicChartListDialog = new MusicChartListDialog(contextRequireContext, getStyleId());
        musicChartListDialog.setMaxPanelHeight(getMaxPanelHeight());
        musicChartListDialog.setUseToneBg(getUseToneBg());
        musicChartListDialog.setExpandable(isExpandable());
        musicChartListDialog.setFloatHeader(getFloatHeader());
        musicChartListDialog.setBackgroundDimEnable(getBackgroundDimEnable());
        musicChartListDialog.setAdaptNavBarColor(getAdaptNavBarColor());
        musicChartListDialog.setPanelHeader(getPanelHeader());
        musicChartListDialog.setNavBarColor(getNavBarColor());
        musicChartListDialog.setOnDialogBackPressCallback(getOnDialogBackPressCallback());
        musicChartListDialog.setClipTopCorner(getClipTopCorner());
        musicChartListDialog.setAutoSwitchDayNight(getAutoSwitchDayNight());
        musicChartListDialog.setDispatchTouchEvent(getDispatchTouchEvent());
        musicChartListDialog.setRemoveMinHeight(getRemoveMinHeight());
        musicChartListDialog.setPadCompatConfig(getPadCompatConfig());
        musicChartListDialog.setFixedHeight(getFixedPanelHeight());
        musicChartListDialog.setOutsideClickListener(getOutsideClickListener());
        musicChartListDialog.setCollapsedHeight(getCollapsedHeight());
        musicChartListDialog.setExpandedHeight(getExpandedHeight());
        musicChartListDialog.setFitsSystemWindows(getFitsSystemWindows());
        musicChartListDialog.setAdaptRLSlide(getAdaptRLSlide());
        musicChartListDialog.setDisableAutoAdaptHeight(getDisableAutoAdaptHeight());
        if (getBottomSheetCallbacks() != null && (bottomSheetCallbacks = getBottomSheetCallbacks()) != null) {
            Iterator<T> it = bottomSheetCallbacks.iterator();
            while (it.hasNext()) {
                musicChartListDialog.addBottomSheetCallback((C1EDE) it.next());
            }
        }
        return musicChartListDialog;
    }

    private final void observeLiveData(MusicChartDetailViewModel musicChartDetailViewModel, FragmentActivity fragmentActivity) {
        if (musicChartDetailViewModel == null || fragmentActivity == null) {
            return;
        }
        C508970Jqu.LIZ(fragmentActivity, musicChartDetailViewModel.p, new ALambdaS912S0100000_28(this, 100));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c7 A[PHI: r8
      0x00c7: PHI (r8v1 com.ss.android.ugc.aweme.music.model.Music) = (r8v0 com.ss.android.ugc.aweme.music.model.Music), (r8v6 com.ss.android.ugc.aweme.music.model.Music) binds: [B:44:0x00c4, B:22:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cb A[PHI: r7 r8
      0x00cb: PHI (r7v1 com.ss.android.ugc.aweme.feed.model.Aweme) = 
      (r7v0 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r7v4 com.ss.android.ugc.aweme.feed.model.Aweme)
      (r7v4 com.ss.android.ugc.aweme.feed.model.Aweme)
     binds: [B:47:0x00c8, B:25:0x0055, B:27:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x00cb: PHI (r8v2 com.ss.android.ugc.aweme.music.model.Music) = 
      (r8v1 com.ss.android.ugc.aweme.music.model.Music)
      (r8v5 com.ss.android.ugc.aweme.music.model.Music)
      (r8v5 com.ss.android.ugc.aweme.music.model.Music)
     binds: [B:47:0x00c8, B:25:0x0055, B:27:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ce  */
    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r10, android.os.Bundle r11) {
        /*
            r9 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            super.onViewCreated(r10, r11)
            com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext<com.ss.android.ugc.aweme.detail.param.DetailFeedParam> r2 = r9.feedContext
            r6 = 0
            if (r2 == 0) goto Ld6
            kotlin.jvm.internal.ALambdaS859S0100000_28 r1 = new kotlin.jvm.internal.ALambdaS859S0100000_28
            r0 = 218(0xda, float:3.05E-43)
            r1.<init>(r2, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            if (r0 == 0) goto Ld6
            java.lang.Object r1 = r0.getValue()
            com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartDetailViewModel r1 = (com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartDetailViewModel) r1
        L20:
            com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext<com.ss.android.ugc.aweme.detail.param.DetailFeedParam> r0 = r9.feedContext
            if (r0 == 0) goto Ld3
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
        L28:
            r9.observeLiveData(r1, r0)
            com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext<com.ss.android.ugc.aweme.detail.param.DetailFeedParam> r0 = r9.feedContext
            if (r0 == 0) goto Ld0
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJIL()
            if (r0 == 0) goto Ld0
            java.lang.String r3 = r0.getEnterFrom()
        L39:
            if (r1 == 0) goto Lc3
            androidx.lifecycle.MutableLiveData r0 = r1.l
            if (r0 == 0) goto Lc3
            java.lang.Object r0 = r0.getValue()
            X.0kqQ r0 = (X.C1339190kqQ) r0
            if (r0 == 0) goto Lc3
            com.ss.android.ugc.aweme.music.model.Music r8 = r0.LIZ
        L49:
            androidx.lifecycle.MutableLiveData r0 = r1.j
            if (r0 == 0) goto Lc7
            java.lang.Object r7 = r0.getValue()
            com.ss.android.ugc.aweme.feed.model.Aweme r7 = (com.ss.android.ugc.aweme.feed.model.Aweme) r7
        L53:
            androidx.lifecycle.MutableLiveData r0 = r1.l
            if (r0 == 0) goto Lcb
            java.lang.Object r0 = r0.getValue()
            X.0kqQ r0 = (X.C1339190kqQ) r0
            if (r0 == 0) goto Lcb
            java.lang.Integer r5 = r0.LIZJ
        L61:
            java.lang.Integer r4 = r1.Yk1()
        L65:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "page"
            java.lang.String r0 = "hot_music_list"
            r2.appendParam(r1, r0)
            java.lang.String r1 = "previous_page"
            java.lang.String r0 = "hot_music_video"
            r2.appendParam(r1, r0)
            if (r8 == 0) goto Lc1
            long r0 = r8.getId()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L81:
            java.lang.String r0 = "music_id"
            r2.appendParam(r0, r1)
            if (r8 == 0) goto Lbf
            java.lang.String r1 = r8.getMusicName()
        L8c:
            java.lang.String r0 = "music_name"
            r2.appendParam(r0, r1)
            if (r7 == 0) goto L97
            java.lang.String r6 = r7.getAid()
        L97:
            java.lang.String r0 = "group_id"
            r2.appendParam(r0, r6)
            java.lang.String r0 = "song_order"
            r2.appendParam(r0, r5)
            java.lang.String r0 = "video_order"
            r2.appendParam(r0, r4)
            java.lang.String r0 = "enter_from"
            r2.appendParam(r0, r3)
            java.lang.String r0 = "show_music_list_page"
            java.util.Map r1 = r2.builder()
            java.lang.String r2 = "com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartLogUtil"
            java.lang.String r3 = "com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartLogUtil"
            java.lang.String r4 = "logShowMusicListPage"
            java.lang.String r5 = "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/music/model/Music;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Integer;Ljava/lang/Integer;)V"
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
            return
        Lbf:
            r1 = r6
            goto L8c
        Lc1:
            r1 = r6
            goto L81
        Lc3:
            r8 = r6
            if (r1 == 0) goto Lc7
            goto L49
        Lc7:
            r7 = r6
            if (r1 == 0) goto Lcb
            goto L53
        Lcb:
            r5 = r6
            if (r1 != 0) goto L61
            r4 = r6
            goto L65
        Ld0:
            r3 = r6
            goto L39
        Ld3:
            r0 = r6
            goto L28
        Ld6:
            r1 = r6
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartListPanel.onViewCreated(android.view.View, android.os.Bundle):void");
    }
}
