package com.minigame.merge.miniapp.titlemenu.more;

import X.C0IZ9;
import X.C0J0F;
import X.C0J0G;
import X.C0J0H;
import X.C0J0I;
import X.C0J0J;
import X.C0J0K;
import X.C0J0O;
import X.C0J0P;
import X.C0J0Q;
import X.C0J0U;
import X.C0J0W;
import X.C0J0X;
import X.C0J0Z;
import X.C0XNL;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C472780IZd;
import X.C482310Ip0;
import X.C489140J0b;
import X.C489160J0d;
import X.C489170J0e;
import X.C489220J0j;
import X.C489270J0o;
import X.C491220J8b;
import X.C491240J8d;
import X.C491300J8j;
import X.C496360JRv;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS48S0100000_11;
import Y.AComparatorS65S0000000_11;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.OnScreenOrientationChangedListener;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.ScreenOrientationService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.minigame.merge.miniapp.game.live.IGameLiveService;
import com.minigame.merge.miniapp.game.live.IGameLiveServiceV2;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.minigame.merge.miniapp.titlemenu.BdpMenuItem;
import com.minigame.merge.miniapp.titlemenu.BdpMenuService;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS234S0300000_11;
import kotlin.jvm.internal.ALambdaS38S0310000_11;
import kotlin.jvm.internal.ALambdaS40S0210000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MoreMenuV2Dialog extends AbsMoreMenuDialog {
    public static final C491300J8j Companion = new Object() { // from class: X.0J8j
    };
    public final BdpAppContext appContext;
    public final String companyName;
    public TextView companyNameTv;
    public C491240J8d contactShareLayout;
    public RoundedImageView douyinIv;
    public Button followViewButton;
    public C491220J8b functionAdapter;
    public RoundedImageView gameHeadIv;
    public TextView gameNameTv;
    public boolean hasFillFollowInfo;
    public C491220J8b interactAdapter;
    public boolean isShowAllBtn;
    public ImageView landscapeCloseIv;
    public final List<BdpMenuItem<?>> menuList;
    public ViewGroup operationContainer;

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.minigame.merge.miniapp.titlemenu.more.MoreMenuV2Dialog.initView()");
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final String getCompanyName() {
        return this.companyName;
    }

    public final List<BdpMenuItem<?>> getMenuList() {
        return this.menuList;
    }

    @Override // com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog, com.minigame.merge.miniapp.titlemenu.more.AbsDialog
    public MenuItemStyle getMenuStyle() {
        return MenuItemStyle.LIST_STYLE;
    }

    public final boolean isShowAllBtn() {
        return this.isShowAllBtn;
    }

    @Override // com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog, com.minigame.merge.miniapp.titlemenu.more.AbsDialog
    public boolean getShowAllBtn() {
        return getMShowAllBtn();
    }

    private final void fillFollowViewInfo() {
        getAccountInfo(new ALambdaS895S0100000_11(this, 79));
    }

    @Override // com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog
    public int configCancelBtnHeight() {
        getContext();
        return (int) C496360JRv.LIZIZ(46.0f);
    }

    @Override // com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog
    public RelativeLayout initMenuItemsView() {
        return new RelativeLayout(getMAppContext().getApplicationContext());
    }

    @Override // com.minigame.merge.miniapp.titlemenu.more.AbsDialog
    public void notifyDataSetChanged() {
        BdpPool.postMain(new ALambdaS842S0100000_11(this, 468));
    }

    private final void hideFriendListShareView() {
        C491240J8d c491240J8d = this.contactShareLayout;
        if (c491240J8d != null) {
            c491240J8d.LIZIZ();
        }
        ViewGroup viewGroup = this.operationContainer;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        C491240J8d c491240J8d2 = this.contactShareLayout;
        if (c491240J8d2 != null) {
            c491240J8d2.LIZLLL();
        }
    }

    private final boolean isActivityLandscape() {
        if (getContext().getResources().getConfiguration().orientation == 2) {
            return true;
        }
        return false;
    }

    @Override // com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        ViewGroup viewGroup = this.operationContainer;
        if (viewGroup != null && viewGroup.getVisibility() == 8) {
            switchFriendListShareStatus();
        } else {
            dismissDirectly();
        }
    }

    @Override // com.minigame.merge.miniapp.titlemenu.more.AbsDialog
    public void dismissDirectly() {
        super.dismiss();
        hideFriendListShareView();
        C491240J8d c491240J8d = this.contactShareLayout;
        if (c491240J8d != null) {
            AppCompatEditText appCompatEditText = c491240J8d.LJIIIIZZ;
            if (appCompatEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("editText");
                appCompatEditText = null;
            }
            appCompatEditText.setText((CharSequence) null);
        }
    }

    private final boolean getShouldShowContactListShare() {
        if (((HostInfoService) getMAppContext().getService(HostInfoService.class)).getHostAppUserInfo().isLogin() && getMAppContext().getAppInfo().getShareLevel() != 3) {
            return true;
        }
        return false;
    }

    private final List<BdpMenuItem<?>> getSortedMenuItems() {
        List<BdpMenuItem<?>> listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(getViewItems());
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.MGL_MORE_PANEL_OPT_CONFIG.toString());
        if (jSONObjectLIZIZ != null && jSONObjectLIZIZ.optBoolean("enable_new_item_order", false)) {
            return CollectionsKt___CollectionsKt.sortedWith(listFilterNotNull, new AComparatorS65S0000000_11(4));
        }
        return listFilterNotNull;
    }

    @Override // com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV2Dialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (getMShowAwemeInfoView() && !this.hasFillFollowInfo) {
            fillFollowViewInfo();
        }
        if (getShouldShowContactListShare()) {
            BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS842S0100000_11(this, 470));
        }
        BdpAppContext mAppContext = getMAppContext();
        int i = C482310Ip0.LIZIZ;
        C0IZ9.LIZ("mp_more_selected_page_show", mAppContext, null, null).LIZ();
    }

    public final boolean notifyAdapterDataSetChanged() {
        List<BdpMenuItem<?>> sortedMenuItems = getSortedMenuItems();
        if (isActivityLandscape()) {
            notifyAdapterDataSetChanged(this.interactAdapter, sortedMenuItems);
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : sortedMenuItems) {
                if (((BdpMenuItem) obj).isInteractOperation()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : sortedMenuItems) {
                if (!((BdpMenuItem) obj2).isInteractOperation()) {
                    arrayList2.add(obj2);
                }
            }
            notifyAdapterDataSetChanged(this.interactAdapter, arrayList);
            notifyAdapterDataSetChanged(this.functionAdapter, arrayList2);
        }
        if (this.interactAdapter != null || this.functionAdapter != null) {
            return true;
        }
        return false;
    }

    public final void switchFriendListShareStatus() {
        boolean z;
        if (this.contactShareLayout != null) {
            ViewGroup viewGroup = this.operationContainer;
            if (viewGroup != null && viewGroup.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ViewGroup viewGroup2 = this.operationContainer;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(8);
                }
                C491240J8d c491240J8d = this.contactShareLayout;
                if (c491240J8d != null) {
                    LinearLayout linearLayout = c491240J8d.LJII;
                    View view = null;
                    if (linearLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shareEditContainer");
                        linearLayout = null;
                    }
                    linearLayout.setVisibility(0);
                    View view2 = c491240J8d.LJIIJJI;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("keyboardPlaceholder");
                    } else {
                        view = view2;
                    }
                    view.setVisibility(0);
                    return;
                }
                return;
            }
            ViewGroup viewGroup3 = this.operationContainer;
            if (viewGroup3 == null || viewGroup3.getVisibility() != 8) {
                return;
            }
            C491240J8d c491240J8d2 = this.contactShareLayout;
            if (c491240J8d2 != null) {
                c491240J8d2.LIZIZ();
            }
            ViewGroup viewGroup4 = this.operationContainer;
            if (viewGroup4 != null) {
                viewGroup4.setVisibility(0);
            }
            C491240J8d c491240J8d3 = this.contactShareLayout;
            if (c491240J8d3 != null) {
                c491240J8d3.LIZLLL();
            }
            C482310Ip0.LJJIZ(getMAppContext(), "friend_list", "quick_share", "friend_list", "douyin", "cancel", "", "", 0);
            return;
        }
        ViewGroup viewGroup5 = this.operationContainer;
        if (viewGroup5 == null) {
            return;
        }
        viewGroup5.setVisibility(0);
    }

    private final void setDialogAttributes() {
        WindowManager.LayoutParams attributes;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        WindowManager.LayoutParams attributes2;
        int iDp2px = -1;
        if (isActivityLandscape()) {
            boolean zIsPad = ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).isPad();
            Window window = getWindow();
            if (window != null && (attributes2 = window.getAttributes()) != null) {
                attributes2.width = DuxUnitExtensionKt.dp2px(375);
                if (zIsPad) {
                    iDp2px = DuxUnitExtensionKt.dp2px(390);
                }
                attributes2.height = iDp2px;
                attributes2.gravity = 8388693;
            }
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setWindowAnimations(R.style.__res_0x7f120960);
            }
        } else {
            Window window3 = getWindow();
            if (window3 != null && (attributes = window3.getAttributes()) != null) {
                attributes.width = -1;
                attributes.height = -2;
                attributes.gravity = 80;
            }
            Window window4 = getWindow();
            if (window4 != null) {
                window4.setWindowAnimations(R.style.mgl_i_anim_dialog_bottom);
            }
        }
        Window window5 = getWindow();
        if (window5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window5, 1024, 1024);
        }
        Window window6 = getWindow();
        if (window6 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window6)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 2822);
        }
    }

    @Override // com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog
    public void initView() {
        String mCompanyName;
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        RelativeLayout relativeLayoutSecrecyTipView = secrecyTipView(relativeLayout);
        if (!TextUtils.isEmpty(getMCompanyName())) {
            mCompanyName = getMCompanyName();
        } else {
            SuffixMetaEntity mSuffixMetaEntity = getMSuffixMetaEntity();
            if (mSuffixMetaEntity == null || (mCompanyName = mSuffixMetaEntity.f8313m) == null) {
                mCompanyName = "";
            }
        }
        if (!TextUtils.isEmpty(mCompanyName)) {
            initDouyinAccountView(relativeLayoutSecrecyTipView);
        } else {
            relativeLayoutSecrecyTipView.setVisibility(8);
        }
        setAwemeInfoView(relativeLayoutSecrecyTipView);
        relativeLayout.addView(relativeLayoutSecrecyTipView);
        View viewCreateContactShareView = createContactShareView(getMAppContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, relativeLayoutSecrecyTipView.getId());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCreateContactShareView, layoutParams);
        android_view_View_fork_by_sceneContext_setId(viewCreateContactShareView, View.generateViewId());
        relativeLayout.addView(viewCreateContactShareView);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        ViewGroup viewGroupCreateOperationContainer = createOperationContainer(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(3, viewCreateContactShareView.getId());
        if (isActivityLandscape()) {
            layoutParams2.addRule(12);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroupCreateOperationContainer, layoutParams2);
        relativeLayout.addView(viewGroupCreateOperationContainer);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        relativeLayout.setBackground(generateMenuBackground(context2));
        adaptLandscapeSpace(relativeLayoutSecrecyTipView, viewCreateContactShareView);
        setContentView(relativeLayout);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        setDialogAttributes();
    }

    @Override // com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog
    public List<BdpMenuItem<?>> initMenuItem() {
        BdpMenuItem<BdpAppContext> menuItem;
        ArrayList arrayList = new ArrayList();
        if (getMShowAllBtn()) {
            arrayList.add(new C0J0W(getMAppContext(), getMenuStyle()));
            if (getMShowOwnGame()) {
                arrayList.add(new C0J0U(getMAppContext(), getMenuStyle()));
            }
            arrayList.add(new C0J0Z(getMAppContext(), getMenuStyle()));
            arrayList.add(new C489140J0b(getMAppContext(), getMenuStyle()));
            arrayList.add(new C489270J0o(getMAppContext(), getMenuStyle()));
            if (!getMAppContext().getAppInfo().isCloudNormalGame()) {
                arrayList.add(new C0J0X(getMAppContext(), getMenuStyle()));
            }
            if (getMShowGameCommunity()) {
                arrayList.add(new C0J0P(getMAppContext(), getMenuStyle()));
            }
            arrayList.add(new C489170J0e(getMAppContext(), getMenuStyle()));
            arrayList.add(new C489220J0j(getMAppContext(), getMenuStyle()));
            arrayList.add(new C0J0H(getMAppContext(), getMenuStyle()));
            arrayList.add(new C0J0I(getMAppContext(), getMenuStyle()));
            arrayList.add(new C0J0O(getMAppContext(), getMenuStyle()));
            arrayList.add(new C0J0F(getMAppContext(), getMenuStyle()));
            arrayList.add(new C0J0Q(getMAppContext(), getMenuStyle()));
            arrayList.add(new C0J0J(getMAppContext(), getMenuStyle()));
            arrayList.add(new C0J0K(getMAppContext(), getMenuStyle()));
            arrayList.add(new C489160J0d(getMAppContext(), getMenuStyle()));
            arrayList.add(new C0J0G(getMAppContext(), getMenuStyle()));
            if (getMAppContext().getCurrentActivity() != null) {
                IGameLiveServiceV2 iGameLiveServiceV2 = (IGameLiveServiceV2) getMAppContext().getService(IGameLiveServiceV2.class);
                if (iGameLiveServiceV2.shouldUseNewGameLiveService()) {
                    menuItem = iGameLiveServiceV2.getMenuItem(this, getMenuStyle());
                } else {
                    IGameLiveService iGameLiveService = (IGameLiveService) getMAppContext().getService(IGameLiveService.class);
                    Application hostApplication = HostAppInfoUtil.getHostApplication();
                    Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication()");
                    menuItem = iGameLiveService.getMenuItem(hostApplication, this, getMenuStyle());
                }
                if (menuItem != null) {
                    arrayList.add(menuItem);
                }
            }
        } else {
            if (!getMAppContext().getAppInfo().isCloudNormalGame()) {
                BdpLogger.d("MoreMenuV2Dialog", "open in local , add restart...");
                arrayList.add(new C0J0X(getMAppContext(), getMenuStyle(), 0));
            }
            if (getMShowGameCommunity()) {
                arrayList.add(new C0J0P(getMAppContext(), getMenuStyle(), 0));
            }
            arrayList.add(new C489170J0e(getMAppContext(), getMenuStyle(), 0));
            arrayList.add(new C489220J0j(getMAppContext(), getMenuStyle(), 0));
            arrayList.add(new C0J0H(getMAppContext(), getMenuStyle(), 0));
            arrayList.add(new C0J0O(getMAppContext(), getMenuStyle(), 0));
            arrayList.add(new C0J0J(getMAppContext(), getMenuStyle(), 0));
        }
        List<BdpMenuItem<?>> listCreateMenuItems = ((BdpMenuService) BdpManager.getInst().getService(BdpMenuService.class)).createMenuItems(getMAppContext(), getMenuStyle(), arrayList, Boolean.valueOf(getMShowAllBtn()));
        Intrinsics.checkNotNullExpressionValue(listCreateMenuItems, "getInst().getService(Bdp… innerItems, mShowAllBtn)");
        return listCreateMenuItems;
    }

    public final void setShowAllBtn(boolean z) {
        this.isShowAllBtn = z;
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV2Dialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AbsMoreMenuDialog absMoreMenuDialog) {
        super.show();
        DialogLancet.injectIfEnable(absMoreMenuDialog);
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV2Dialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AbsMoreMenuDialog absMoreMenuDialog) {
        INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV2Dialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(absMoreMenuDialog);
        C1254790ieI.LIZ(absMoreMenuDialog);
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV2Dialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AbsMoreMenuDialog absMoreMenuDialog) {
        Intrinsics.checkNotNull(absMoreMenuDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(absMoreMenuDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(absMoreMenuDialog);
        }
        INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV2Dialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(absMoreMenuDialog);
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV2Dialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AbsMoreMenuDialog absMoreMenuDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV2Dialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(absMoreMenuDialog);
        } else {
            ModalEventMonitor.record(3, absMoreMenuDialog.getClass().getName());
            INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV2Dialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(absMoreMenuDialog);
        }
    }

    @Override // com.minigame.merge.miniapp.titlemenu.more.AbsDialog
    public void notifyDataSetChanged(List<? extends BdpMenuItem<?>> list) {
        BdpPool.postMain(new ALambdaS536S0200000_11(this, (MoreMenuV2Dialog) list, (List<? extends BdpMenuItem<?>>) 99));
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV2Dialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AbsMoreMenuDialog absMoreMenuDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV2Dialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(absMoreMenuDialog);
        if (absMoreMenuDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((absMoreMenuDialog instanceof BottomSheetDialog) || (absMoreMenuDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (absMoreMenuDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(absMoreMenuDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(absMoreMenuDialog);
    }

    private final RelativeLayout createLandscapeOperationContainer(Context context) {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        List<BdpMenuItem<?>> sortedMenuItems = getSortedMenuItems();
        int iDp2px = DuxUnitExtensionKt.dp2px(8);
        C491220J8b c491220J8b = new C491220J8b(context, sortedMenuItems);
        this.interactAdapter = c491220J8b;
        RecyclerView recyclerViewCreateMenuItemRecyclerView = createMenuItemRecyclerView(context, sortedMenuItems, c491220J8b, iDp2px);
        if (recyclerViewCreateMenuItemRecyclerView != null) {
            relativeLayout.addView(recyclerViewCreateMenuItemRecyclerView);
        }
        View bottomView = getBottomView(context);
        ViewGroup.LayoutParams layoutParams2 = bottomView.getLayoutParams();
        if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.addRule(12);
        }
        relativeLayout.addView(bottomView);
        this.operationContainer = relativeLayout;
        return relativeLayout;
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV2Dialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AbsMoreMenuDialog absMoreMenuDialog) {
        INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV2Dialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(absMoreMenuDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((absMoreMenuDialog instanceof Dialog) && absMoreMenuDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(absMoreMenuDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (absMoreMenuDialog instanceof Dialog) && absMoreMenuDialog != null) {
                c2252541CzJ.LJIIIIZZ(absMoreMenuDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (absMoreMenuDialog instanceof Dialog) && absMoreMenuDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(absMoreMenuDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (absMoreMenuDialog instanceof Dialog) && absMoreMenuDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(absMoreMenuDialog));
        }
    }

    private final void fillGameAccountView(View view) {
        String mCompanyName;
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 467));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qvx);
        this.gameNameTv = textView;
        if (textView != null) {
            textView.setText(getMAppContext().getAppInfo().getAppName());
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qvw);
        this.companyNameTv = textView2;
        if (textView2 != null) {
            if (!TextUtils.isEmpty(getMCompanyName())) {
                mCompanyName = getMCompanyName();
            } else {
                SuffixMetaEntity mSuffixMetaEntity = getMSuffixMetaEntity();
                if (mSuffixMetaEntity == null || (mCompanyName = mSuffixMetaEntity.f8313m) == null) {
                    mCompanyName = "";
                }
            }
            textView2.setText(mCompanyName);
        }
        ACListenerS48S0100000_11 aCListenerS48S0100000_11 = new ACListenerS48S0100000_11(this, 24);
        RoundedImageView roundedImageView = this.gameHeadIv;
        if (roundedImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(roundedImageView, aCListenerS48S0100000_11);
        }
        TextView textView3 = this.gameNameTv;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, aCListenerS48S0100000_11);
        }
        TextView textView4 = this.companyNameTv;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, aCListenerS48S0100000_11);
        }
        this.followViewButton = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qvv);
        fillFollowViewInfo();
    }

    private final View getBottomView(Context context) {
        int iDp2px;
        TextView textView = new TextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, (int) C496360JRv.LIZIZ(56.0f));
        if (!isActivityLandscape()) {
            iDp2px = DuxUnitExtensionKt.dp2px(16);
        } else {
            iDp2px = 0;
        }
        layoutParams.topMargin = iDp2px;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        textView.setTextColor(ResUtils.getColor(R.color.__res_0x7f0602ad));
        textView.setTextSize(17.0f);
        textView.setText(context.getString(R.string.__res_0x7f115a29));
        textView.setGravity(17);
        textView.setBackgroundColor(-1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS48S0100000_11(this, 25));
        return textView;
    }

    public final GradientDrawable generateMenuBackground(Context context) {
        float fLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (isActivityLandscape()) {
            fLIZIZ = 0.0f;
        } else {
            fLIZIZ = C496360JRv.LIZIZ(20.0f);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadii(new float[]{fLIZIZ, fLIZIZ, fLIZIZ, fLIZIZ, 0.0f, 0.0f, 0.0f, 0.0f});
        gradientDrawable.setColor(ResUtils.getColor(R.color.__res_0x7f061331));
        return gradientDrawable;
    }

    private final View createContactShareView(BdpAppContext bdpAppContext) {
        if (getShouldShowContactListShare()) {
            C491240J8d c491240J8d = this.contactShareLayout;
            if (c491240J8d != null) {
                if (DebugUtil.DEBUG) {
                    BdpLogger.d("MoreMenuV2Dialog", "use cache shareLayout");
                }
                ViewParent parent = c491240J8d.LIZ().getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, c491240J8d.LIZ());
                c491240J8d.LIZLLL();
                RecyclerView recyclerView = c491240J8d.LJFF;
                AppCompatEditText appCompatEditText = null;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contactRecyclerView");
                    recyclerView = null;
                }
                recyclerView.scrollToPosition(0);
                AppCompatEditText appCompatEditText2 = c491240J8d.LJIIIIZZ;
                if (appCompatEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editText");
                } else {
                    appCompatEditText = appCompatEditText2;
                }
                appCompatEditText.setText("");
                c491240J8d.LIZIZ();
                LinearLayout linearLayoutLIZ = c491240J8d.LIZ();
                if (linearLayoutLIZ != null) {
                    return linearLayoutLIZ;
                }
            }
            C491240J8d c491240J8d2 = new C491240J8d(this, bdpAppContext);
            if (DebugUtil.DEBUG) {
                BdpLogger.i("MoreMenuV2Dialog", "render shareLayout");
            }
            this.contactShareLayout = c491240J8d2;
            LayoutInflater layoutInflater = getLayoutInflater();
            Intrinsics.checkNotNullExpressionValue(layoutInflater, "layoutInflater");
            return c491240J8d2.LIZJ(layoutInflater);
        }
        View view = new View(bdpAppContext.getApplicationContext());
        view.setVisibility(8);
        return view;
    }

    private final ViewGroup createOperationContainer(Context context) {
        if (isActivityLandscape()) {
            return createLandscapeOperationContainer(context);
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setLayoutDirection(0);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        List<BdpMenuItem<?>> sortedMenuItems = getSortedMenuItems();
        ArrayList arrayList = new ArrayList();
        for (Object obj : sortedMenuItems) {
            if (((BdpMenuItem) obj).isInteractOperation()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : sortedMenuItems) {
            if (!((BdpMenuItem) obj2).isInteractOperation()) {
                arrayList2.add(obj2);
            }
        }
        int iDp2px = DuxUnitExtensionKt.dp2px(8);
        C491220J8b c491220J8b = new C491220J8b(context, arrayList);
        this.interactAdapter = c491220J8b;
        RecyclerView recyclerViewCreateMenuItemRecyclerView = createMenuItemRecyclerView(context, arrayList, c491220J8b, iDp2px);
        if (recyclerViewCreateMenuItemRecyclerView != null) {
            linearLayout.addView(recyclerViewCreateMenuItemRecyclerView);
        }
        C491220J8b c491220J8b2 = new C491220J8b(context, arrayList2);
        this.functionAdapter = c491220J8b2;
        RecyclerView recyclerViewCreateMenuItemRecyclerView2 = createMenuItemRecyclerView(context, arrayList2, c491220J8b2, iDp2px);
        if (recyclerViewCreateMenuItemRecyclerView2 != null) {
            linearLayout.addView(recyclerViewCreateMenuItemRecyclerView2);
        }
        linearLayout.addView(getBottomView(context));
        this.operationContainer = linearLayout;
        return linearLayout;
    }

    @Override // com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog
    public void initDouyinAccountView(RelativeLayout companyViewContainer) throws Throwable {
        Intrinsics.checkNotNullParameter(companyViewContainer, "companyViewContainer");
        companyViewContainer.setVisibility(8);
        if (!getMShowAwemeInfoView() || !getMShowAllBtn()) {
            return;
        }
        View gameAccountView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(companyViewContainer.getContext()), R.layout.__res_0x7f0d24a3, companyViewContainer, true);
        RoundedImageView roundedImageView = (RoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(gameAccountView, R.id.qvy);
        this.gameHeadIv = roundedImageView;
        if (roundedImageView != null) {
            getContext();
            roundedImageView.setCornerRadius((int) C496360JRv.LIZIZ(24.0f));
        }
        RoundedImageView roundedImageView2 = this.gameHeadIv;
        if (roundedImageView2 != null) {
            getContext();
            roundedImageView2.setBorderWidth(C496360JRv.LIZIZ(2.0f));
        }
        RoundedImageView roundedImageView3 = this.gameHeadIv;
        if (roundedImageView3 != null) {
            roundedImageView3.setBorderColor(-1);
        }
        RoundedImageView roundedImageView4 = (RoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(gameAccountView, R.id.qvu);
        this.douyinIv = roundedImageView4;
        if (roundedImageView4 != null) {
            getContext();
            roundedImageView4.setCornerRadius((int) C496360JRv.LIZIZ(8.0f));
        }
        Intrinsics.checkNotNullExpressionValue(gameAccountView, "gameAccountView");
        fillGameAccountView(gameAccountView);
        companyViewContainer.setVisibility(0);
    }

    private final void notifyAdapterDataSetChanged(C491220J8b c491220J8b, List<? extends BdpMenuItem<?>> menuVOList) {
        if (c491220J8b != null) {
            Intrinsics.checkNotNullParameter(menuVOList, "menuVOList");
            c491220J8b.b = menuVOList;
            c491220J8b.notifyDataSetChanged();
        }
    }

    private final void adaptLandscapeSpace(ViewGroup viewGroup, View view) {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        LinearLayout.LayoutParams layoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (isActivityLandscape()) {
            int iDp2px = DuxUnitExtensionKt.dp2px(12);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qv0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                    marginLayoutParams.topMargin = iDp2px;
                }
            }
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.qvz);
            if (imageView != null) {
                imageView.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS42S0100000_4(this, 128));
            } else {
                imageView = null;
            }
            this.landscapeCloseIv = imageView;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qrq);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                ViewGroup.LayoutParams layoutParams5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                if ((layoutParams5 instanceof LinearLayout.LayoutParams) && (layoutParams3 = (LinearLayout.LayoutParams) layoutParams5) != null) {
                    layoutParams3.topMargin = iDp2px;
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qrg);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                ViewGroup.LayoutParams layoutParams6 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
                if ((layoutParams6 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams6) != null) {
                    layoutParams2.topMargin = iDp2px;
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qrl);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                ViewGroup.LayoutParams layoutParams7 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
                if ((layoutParams7 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams7) != null) {
                    layoutParams.topMargin = iDp2px;
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qrj);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setPadding(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getPaddingLeft(), iDp2px, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getPaddingRight(), iDp2px);
            }
        }
    }

    public final void fillFollowView(Button button, boolean z, FollowAwemeModel followAwemeModel) {
        BdpPool.postMain(new ALambdaS38S0310000_11(button, z, this, followAwemeModel, 1));
    }

    public final void initFollowBtnClickListener(final Button button, final boolean z, final FollowAwemeModel followAwemeModel) {
        if (followAwemeModel != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new View.OnClickListener() { // from class: com.minigame.merge.miniapp.titlemenu.more.MoreMenuV2Dialog$initFollowBtnClickListener$1$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, MoreMenuV2Dialog$initFollowBtnClickListener$1$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(MoreMenuV2Dialog$initFollowBtnClickListener$1$1 moreMenuV2Dialog$initFollowBtnClickListener$1$1, View view) {
                    String simpleName;
                    if (z) {
                        MoreMenuV2Dialog moreMenuV2Dialog = this;
                        FollowAwemeModel followAwemeModel2 = followAwemeModel;
                        moreMenuV2Dialog.openAwemeUserProfile(followAwemeModel2, new ALambdaS234S0300000_11(moreMenuV2Dialog, button, followAwemeModel2, 13));
                    } else {
                        MoreMenuV2Dialog moreMenuV2Dialog2 = this;
                        FollowAwemeModel followAwemeModel3 = followAwemeModel;
                        moreMenuV2Dialog2.followDesignateAwemeUser(followAwemeModel3, new ALambdaS234S0300000_11(moreMenuV2Dialog2, button, followAwemeModel3, 14));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(moreMenuV2Dialog$initFollowBtnClickListener$1$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.mor.MoreMenuV2Dialog$initFollowBtnClickListener$1$1", "com_minigame_merge_miniapp_titlemenu_more_MoreMenuV2Dialog$initFollowBtnClickListener$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        getAwemeModel(new ALambdaS40S0210000_11(button, z, this, 1));
    }

    private final RecyclerView createMenuItemRecyclerView(Context context, final List<? extends BdpMenuItem<?>> list, C491220J8b c491220J8b, final int i) {
        int iDp2px;
        if (list != null && !list.isEmpty() && c491220J8b != null) {
            RecyclerView recyclerView = new RecyclerView(context);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, layoutParams);
            if (isActivityLandscape()) {
                iDp2px = DuxUnitExtensionKt.dp2px(12);
            } else {
                iDp2px = DuxUnitExtensionKt.dp2px(16);
            }
            recyclerView.setPadding(0, iDp2px, 0, 0);
            recyclerView.setAdapter(c491220J8b);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0BLb
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    int i2;
                    int i3;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    if (childAdapterPosition > 0) {
                        i2 = i / 2;
                    } else {
                        i2 = i;
                    }
                    outRect.left = i2;
                    if (childAdapterPosition < list.size() - 1) {
                        i3 = i / 2;
                    } else {
                        i3 = i;
                    }
                    outRect.right = i3;
                }
            });
            return recyclerView;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MoreMenuV2Dialog(BdpAppContext appContext, List<? extends BdpMenuItem<?>> list, String str, int i, boolean z) {
        super(appContext, list, str, i, z);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.menuList = list;
        this.companyName = str;
        this.isShowAllBtn = z;
        ((ScreenOrientationService) getMAppContext().getService(ScreenOrientationService.class)).registerOnScreenOrientationChangedListener(new OnScreenOrientationChangedListener() { // from class: X.0J8g
            @Override // com.bytedance.minigame.merge.cpapi.impl.handler.device.OnScreenOrientationChangedListener
            public final void onScreenOrientationChanged(int i2) throws Resources.NotFoundException {
                this.LIZ.initView();
                if (this.LIZ.isShowing()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.LIZ);
                }
            }
        });
    }
}
