package com.ss.android.ugc.aweme.hotspot.list;

import X.C1119650f8K;
import X.C1254790ieI;
import X.C1320120kLf;
import X.C1320180kLl;
import X.C1320190kLm;
import X.C1320250kLs;
import X.C1320450kMC;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2258008mF;
import X.InterfaceC1320260kLt;
import X.InterfaceC1320280kLv;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS712S0100000_28;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.challenge.ui.behavior.LockableBottomSheetBehavior;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.HotSearchAdData;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.HotSearchListResponse;
import com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.hotspot.HotSpotDetailActivity;
import com.ss.android.ugc.aweme.hotspot.data.HotSpotRepo;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.BiConsumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class LiveHotSpotListDialog extends BaseHotSpotListDialog implements InterfaceC1320260kLt {
    public Activity activity;
    public boolean isAnchor;
    public InterfaceC1320280kLv liveCallBack;
    public SmartImageView mBgCover;
    public boolean mIsAnchor;
    public String previousPage;
    public DmtStatusView statusView;
    public String title;

    @Override // com.ss.android.ugc.aweme.hotspot.list.BaseHotSpotListDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d15e1;
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final InterfaceC1320280kLv getLiveCallBack() {
        return this.liveCallBack;
    }

    public final SmartImageView getMBgCover() {
        return this.mBgCover;
    }

    public final boolean getMIsAnchor() {
        return this.mIsAnchor;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isAnchor() {
        return this.isAnchor;
    }

    private final boolean isInHotSpot() {
        return this.activity instanceof HotSpotDetailActivity;
    }

    public final DmtStatusView getStatusView() {
        DmtStatusView dmtStatusView = this.statusView;
        if (dmtStatusView != null) {
            return dmtStatusView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("statusView");
        return null;
    }

    public final boolean needLocation() {
        if (!isInHotSpot()) {
            return false;
        }
        Activity activity = this.activity;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.hotspot.HotSpotDetailActivity");
        if (!((HotSpotDetailActivity) activity).d5().q) {
            return false;
        }
        return true;
    }

    public final void refresh() {
        HotSpotRepo hotSpotRepo = C1119650f8K.LIZ;
        String str = this.title;
        Single<HotSearchListResponse> singleObserveOn = hotSpotRepo.LIZ(new C1320120kLf(str, null, null, str, null, false, null, 0, 0, 1014)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final ALambdaS965S0100000_28 aLambdaS965S0100000_28 = new ALambdaS965S0100000_28(this, 13);
        singleObserveOn.subscribe(new BiConsumer(aLambdaS965S0100000_28) { // from class: X.0kLr
            public final /* synthetic */ Function2 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS965S0100000_28, "function");
                this.a = aLambdaS965S0100000_28;
            }

            @Override // io.reactivex.functions.BiConsumer
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                this.a.invoke(obj, obj2);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.hotspot.list.BaseHotSpotListDialog, com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        String str;
        String str2;
        INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_LiveHotSpotListDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C1320190kLm.LIZIZ(this.activity).e = true;
        if (!isInHotSpot()) {
            C1320180kLl c1320180kLlLIZIZ = C1320190kLm.LIZIZ(this.activity);
            c1320180kLlLIZIZ.getClass();
            str = "live_room";
            c1320180kLlLIZIZ.f = "live_room";
            C1320180kLl c1320180kLlLIZIZ2 = C1320190kLm.LIZIZ(this.activity);
            String str3 = this.previousPage;
            c1320180kLlLIZIZ2.getClass();
            Intrinsics.checkNotNullParameter(str3, "<set-?>");
            c1320180kLlLIZIZ2.a = str3;
            C1320190kLm.LIZIZ(this.activity).b = this.isAnchor;
        } else {
            str = "trending_page";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("is_live", 1);
        if (this.isAnchor) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_anchor", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_more_trending", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.list.LiveHotSpotListDialog", "com.ss.android.ugc.aweme.hotspot.list.LiveHotSpotListDialog", "show", "()V", "0");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS712S0100000_28(this, 9));
    }

    @Override // com.ss.android.ugc.aweme.hotspot.list.BaseHotSpotListDialog
    public void initView() {
        GenericDraweeHierarchy hierarchy;
        CoordinatorLayout.LayoutParams layoutParams;
        super.initView();
        View viewFindViewById = findViewById(R.id.ehu);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
        if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
            LockableBottomSheetBehavior lockableBottomSheetBehavior = new LockableBottomSheetBehavior();
            lockableBottomSheetBehavior.a = true;
            layoutParams.setBehavior(lockableBottomSheetBehavior);
        }
        this.mBgCover = (SmartImageView) findViewById(R.id.bk_);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setStatusView((DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        DmtDefaultStatus dmtDefaultStatusLIZIZ = C2258008mF.LIZIZ(getContext(), new ACListenerS40S0100000_2(this, 2338));
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
        dmtDefaultView.setStatus(dmtDefaultStatusLIZIZ);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
        getStatusView().setBuilder(builderCreateDefaultBuilder);
        float fDip2Px = (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 8.0f);
        SmartImageView smartImageView = this.mBgCover;
        if (smartImageView != null && (hierarchy = smartImageView.getHierarchy()) != null) {
            hierarchy.setRoundingParams(RoundingParams.fromCornersRadii(fDip2Px, fDip2Px, 0.0f, 0.0f));
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0824f3);
        lightenImageRequestBuilderLoad.into(this.mBgCover);
        lightenImageRequestBuilderLoad.display();
        getListView().setClipToPadding(false);
        getListView().setPadding(getListView().getPaddingLeft(), getListView().getPaddingTop(), getListView().getPaddingRight(), UnitUtils.dp2px(24.0d));
    }

    public final void setAnchor(boolean z) {
        this.isAnchor = z;
    }

    public final void setLiveCallBack(InterfaceC1320280kLv interfaceC1320280kLv) {
        this.liveCallBack = interfaceC1320280kLv;
    }

    @Override // X.InterfaceC1320260kLt
    public void setLiveHotSpotCallback(InterfaceC1320280kLv interfaceC1320280kLv) {
        this.liveCallBack = interfaceC1320280kLv;
    }

    public final void setMBgCover(SmartImageView smartImageView) {
        this.mBgCover = smartImageView;
    }

    public final void setMIsAnchor(boolean z) {
        this.mIsAnchor = z;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_LiveHotSpotListDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseHotSpotListDialog baseHotSpotListDialog) {
        super.show();
        DialogLancet.injectIfEnable(baseHotSpotListDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_LiveHotSpotListDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseHotSpotListDialog baseHotSpotListDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_LiveHotSpotListDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseHotSpotListDialog);
        C1254790ieI.LIZ(baseHotSpotListDialog);
    }

    @Override // com.ss.android.ugc.aweme.hotspot.list.BaseHotSpotListDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        refresh();
    }

    public final void setActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<set-?>");
        this.activity = activity;
    }

    public final void setPreviousPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.previousPage = str;
    }

    public final void setStatusView(DmtStatusView dmtStatusView) {
        Intrinsics.checkNotNullParameter(dmtStatusView, "<set-?>");
        this.statusView = dmtStatusView;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_LiveHotSpotListDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseHotSpotListDialog baseHotSpotListDialog) {
        Intrinsics.checkNotNull(baseHotSpotListDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseHotSpotListDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(baseHotSpotListDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_LiveHotSpotListDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseHotSpotListDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_LiveHotSpotListDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseHotSpotListDialog baseHotSpotListDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_LiveHotSpotListDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseHotSpotListDialog);
        } else {
            ModalEventMonitor.record(3, baseHotSpotListDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_LiveHotSpotListDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseHotSpotListDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_LiveHotSpotListDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseHotSpotListDialog baseHotSpotListDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_LiveHotSpotListDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseHotSpotListDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_LiveHotSpotListDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseHotSpotListDialog baseHotSpotListDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_hotspot_list_LiveHotSpotListDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseHotSpotListDialog);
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
        Long lValueOf;
        String itemIdList;
        ILiveRoomService iLiveRoomServiceRoomService;
        Room currentRoom;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(visibleId, "visibleId");
        if (isInHotSpot()) {
            item.channelInfo = new HotSpotBoardTabStruct();
            Activity activity = this.activity;
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.hotspot.HotSpotDetailActivity");
            HotSpotDetailActivity hotSpotDetailActivity = (HotSpotDetailActivity) activity;
            hotSpotDetailActivity.getClass();
            HotSpotMainViewModel hotSpotMainViewModelD5 = hotSpotDetailActivity.d5();
            String word = item.getWord();
            Intrinsics.checkNotNullExpressionValue(word, "getWord(...)");
            HotSpotMainViewModel.ml1(hotSpotMainViewModelD5, word, item, visibleId, false, false, 24);
            TimonTransmit.android_view_View_postDelayed(getRootView(), new Runnable() { // from class: X.0kLp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.dismiss();
                }
            }, 100L);
            return;
        }
        if (!this.mIsAnchor) {
            InterfaceC1320280kLv interfaceC1320280kLv = this.liveCallBack;
            if (interfaceC1320280kLv != null && ((C1320250kLs) interfaceC1320280kLv).LIZ != null) {
                RxBus.LIZJ().LIZ(new LiveEvent(39));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            ILive live = LiveOuterService.LLLLLLIL().getLive();
            if (live != null && (iLiveRoomServiceRoomService = live.roomService()) != null && (currentRoom = iLiveRoomServiceRoomService.getCurrentRoom()) != null) {
                lValueOf = Long.valueOf(currentRoom.getId());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            String strRelease = StringBuilderCache.release(sb);
            HotSpotParam hotSpotParam = new HotSpotParam();
            hotSpotParam.setKeyword(item.getWord());
            hotSpotParam.setRealSearchWord(item.getRealSearchWord());
            hotSpotParam.setSearchFrom(2);
            HotSearchAdData adData = item.getAdData();
            if (adData != null) {
                itemIdList = adData.getItemIdList();
            } else {
                itemIdList = null;
            }
            hotSpotParam.setItemIdList(itemIdList);
            hotSpotParam.setAd(item.isAd());
            hotSpotParam.setEnterFrom("live");
            hotSpotParam.setOutAwemeId(strRelease);
            hotSpotParam.setPreviousPage(this.previousPage);
            Activity activity2 = this.activity;
            Intrinsics.checkNotNull(hotSpotParam);
            C1320450kMC.LIZJ(activity2, hotSpotParam, null, 60);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveHotSpotListDialog(Activity activity, boolean z, String title, String previousPage) {
        super(activity, 2);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        this.activity = activity;
        this.isAnchor = z;
        this.title = title;
        this.previousPage = previousPage;
        this.mIsAnchor = z;
    }
}
