package com.ss.android.ugc.aweme.hotspot.list;

import X.C0LMC;
import X.C1254790ieI;
import X.C1319610kKq;
import X.C1320190kLm;
import X.C1865307Ce;
import X.C2002107m4;
import X.C2152208On;
import X.C2252511CzG;
import X.C2252541CzJ;
import Y.ADListenerS712S0100000_28;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.services.CommerceService;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.HotSearchAdData;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.main.service.ICommerceService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class HotSpotListDialog extends BaseHotSpotListDialog {
    public final Lazy dialogShowingManager$delegate;
    public RecyclerView headerListView;
    public C2152208On hotSpotListHeaderAdapter;
    public HotSpotMainViewModel mainViewModel;
    public C0LMC panel;
    public final Lazy stateViewModel$delegate;

    public final RecyclerView getHeaderListView() {
        return this.headerListView;
    }

    public final C2152208On getHotSpotListHeaderAdapter() {
        return this.hotSpotListHeaderAdapter;
    }

    public final HotSpotMainViewModel getMainViewModel() {
        return this.mainViewModel;
    }

    public final C0LMC getPanel() {
        return this.panel;
    }

    public final DialogShowingManager getDialogShowingManager() {
        return (DialogShowingManager) this.dialogShowingManager$delegate.getValue();
    }

    public final C1319610kKq getStateViewModel() {
        return (C1319610kKq) this.stateViewModel$delegate.getValue();
    }

    public final void resetRecommendViewShow() {
        Activity activity = ViewUtils.getActivity(getContext());
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        HotSearchItem hotSearchItemLIZJ = C1320190kLm.LIZJ((FragmentActivity) activity);
        CopyOnWriteArrayList<HotSearchItem> relatedWords = null;
        if (hotSearchItemLIZJ != null) {
            relatedWords = hotSearchItemLIZJ.getRelatedWords();
        }
        if (!CollectionUtils.isEmpty(relatedWords) || (hotSearchItemLIZJ != null && hotSearchItemLIZJ.getParentWord() != null)) {
            ViewUtils.LJIILIIL(this.headerListView, 8);
        } else {
            ViewUtils.LJIILIIL(this.headerListView, 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.hotspot.list.BaseHotSpotListDialog, com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        Activity activity = ViewUtils.getActivity(getContext());
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        Aweme awemeAl1 = C2002107m4.al1(fragmentActivity);
        if (awemeAl1 != null) {
            C1320190kLm.LIZIZ(fragmentActivity).e = awemeAl1.isLive();
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_HotSpotListDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    @Override // com.ss.android.ugc.aweme.hotspot.list.BaseHotSpotListDialog
    public void initView() {
        TextView textView;
        super.initView();
        View viewFindViewById = findViewById(R.id.kk_);
        Intrinsics.checkNotNull(viewFindViewById);
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.headerListView = recyclerView;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(false);
        }
        RecyclerView recyclerView2 = this.headerListView;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new WrapLinearLayoutManager(getContext(), 0));
        }
        RecyclerView recyclerView3 = this.headerListView;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.hotSpotListHeaderAdapter);
        }
        if (this.mainViewModel.h && (textView = (TextView) findViewById(R.id.yu9)) != null) {
            textView.setText("同城热榜");
        }
    }

    public final void showMobAgain() {
        String logExtra;
        RecyclerView.LayoutManager layoutManager = getListView().getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        RecyclerView.LayoutManager layoutManager2 = getListView().getLayoutManager();
        Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager2).findLastVisibleItemPosition();
        int i = 0;
        for (Object obj : getHotSpotListAdapter().b) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            HotSearchItem hotSearchItem = (HotSearchItem) obj;
            if (iFindFirstVisibleItemPosition <= i && i <= iFindLastVisibleItemPosition) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_topic_show", (Map<String, String>) C1320190kLm.LIZLLL(context, hotSearchItem, false, Integer.valueOf(i)), "com.ss.android.ugc.aweme.hotspot.list.HotSpotListDialog", "com.ss.android.ugc.aweme.hotspot.list.HotSpotListDialog", "showMobAgain", "()V", "0");
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show", (Map<String, String>) C1320190kLm.LJI(context2, hotSearchItem, i), "com.ss.android.ugc.aweme.hotspot.list.HotSpotListDialog", "com.ss.android.ugc.aweme.hotspot.list.HotSpotListDialog", "showMobAgain", "()V", "0");
                if (hotSearchItem.isAd()) {
                    ICommerceService iCommerceServiceLJIILLIIL = CommerceService.LJIILLIIL();
                    HotSearchAdData adData = hotSearchItem.getAdData();
                    Long lValueOf = null;
                    if (adData != null) {
                        logExtra = adData.getLogExtra();
                    } else {
                        logExtra = null;
                    }
                    HotSearchAdData adData2 = hotSearchItem.getAdData();
                    if (adData2 != null) {
                        lValueOf = Long.valueOf(adData2.getCreativeId());
                    }
                    iCommerceServiceLJIILLIIL.LJIILIIL("result_ad", "show", "relate_page", logExtra, lValueOf, null, getContext());
                }
            }
            Iterator<? extends HotSearchItem> it = getHotSpotListAdapter().b.iterator();
            while (it.hasNext()) {
                it.next().setHasSentMob(false);
            }
            Iterator<? extends HotSearchItem> it2 = this.hotSpotListHeaderAdapter.b.iterator();
            while (it2.hasNext()) {
                it2.next().setHasSentMob(false);
            }
            i = i2;
        }
    }

    public final void setHeaderListView(RecyclerView recyclerView) {
        this.headerListView = recyclerView;
    }

    public final void setPanel(C0LMC c0lmc) {
        this.panel = c0lmc;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_HotSpotListDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseHotSpotListDialog baseHotSpotListDialog) {
        super.show();
        DialogLancet.injectIfEnable(baseHotSpotListDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_HotSpotListDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseHotSpotListDialog baseHotSpotListDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_HotSpotListDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseHotSpotListDialog);
        C1254790ieI.LIZ(baseHotSpotListDialog);
    }

    public final void setHotSpotListHeaderAdapter(C2152208On c2152208On) {
        Intrinsics.checkNotNullParameter(c2152208On, "<set-?>");
        this.hotSpotListHeaderAdapter = c2152208On;
    }

    public final void setMainViewModel(HotSpotMainViewModel hotSpotMainViewModel) {
        Intrinsics.checkNotNullParameter(hotSpotMainViewModel, "<set-?>");
        this.mainViewModel = hotSpotMainViewModel;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_HotSpotListDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseHotSpotListDialog baseHotSpotListDialog) {
        Intrinsics.checkNotNull(baseHotSpotListDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseHotSpotListDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(baseHotSpotListDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_HotSpotListDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseHotSpotListDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_HotSpotListDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseHotSpotListDialog baseHotSpotListDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_HotSpotListDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseHotSpotListDialog);
        } else {
            ModalEventMonitor.record(3, baseHotSpotListDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_HotSpotListDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseHotSpotListDialog);
        }
    }

    @Override // com.ss.android.ugc.aweme.hotspot.list.BaseHotSpotListDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0kBb
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.getStateViewModel().Yk1(true);
                this.a.getDialogShowingManager().setHotSpotDialogShowing(true);
                this.a.getHotSpotListAdapter().notifyDataSetChanged();
                this.a.resetRecommendViewShow();
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS712S0100000_28(this, 8));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_HotSpotListDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseHotSpotListDialog baseHotSpotListDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_HotSpotListDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseHotSpotListDialog);
        if (baseHotSpotListDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((baseHotSpotListDialog instanceof BottomSheetDialog) || (baseHotSpotListDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (baseHotSpotListDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(baseHotSpotListDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(baseHotSpotListDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_HotSpotListDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseHotSpotListDialog baseHotSpotListDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_HotSpotListDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseHotSpotListDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((baseHotSpotListDialog instanceof Dialog) && baseHotSpotListDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(baseHotSpotListDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (baseHotSpotListDialog instanceof Dialog) && baseHotSpotListDialog != null) {
                c2252541CzJ.LJIIIIZZ(baseHotSpotListDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (baseHotSpotListDialog instanceof Dialog) && baseHotSpotListDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(baseHotSpotListDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (baseHotSpotListDialog instanceof Dialog) && baseHotSpotListDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(baseHotSpotListDialog));
        }
    }

    @Override // com.ss.android.ugc.aweme.hotspot.list.BaseHotSpotListDialog
    /* renamed from: switch */
    public void mo852switch(HotSearchItem item, String visibleId) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(visibleId, "visibleId");
        getStateViewModel().Zk1(false);
        HotSpotMainViewModel hotSpotMainViewModel = this.mainViewModel;
        String word = item.getWord();
        if (word == null) {
            word = "";
        }
        HotSpotMainViewModel.ml1(hotSpotMainViewModel, word, item, visibleId, false, false, 24);
        TimonTransmit.android_view_View_postDelayed(getRootView(), new Runnable() { // from class: X.0kBT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.dismiss();
            }
        }, 100L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotListDialog(Context context, HotSpotMainViewModel mainViewModel, C0LMC c0lmc) {
        super(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mainViewModel, "mainViewModel");
        this.mainViewModel = mainViewModel;
        this.panel = c0lmc;
        this.hotSpotListHeaderAdapter = new C2152208On(this, mainViewModel);
        this.stateViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(context, 316));
        this.dialogShowingManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 315));
    }
}
