package com.minigame.merge.miniapp.titlemenu.more;

import X.C08KI;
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
import X.C489140J0b;
import X.C489160J0d;
import X.C489170J0e;
import X.C489220J0j;
import X.C489270J0o;
import X.C491230J8c;
import X.C496360JRv;
import Y.AComparatorS65S0000000_11;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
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
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS234S0300000_11;
import kotlin.jvm.internal.ALambdaS38S0310000_11;
import kotlin.jvm.internal.ALambdaS40S0210000_11;
import kotlin.jvm.internal.ALambdaS484S0200000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MoreMenuV1Dialog extends AbsMoreMenuDialog {
    public final String companyName;
    public boolean isShowAllBtn;
    public Button mFollowViewBt;
    public C491230J8c mMenuPagerAdapter;
    public ViewPager mViewPager;
    public final List<BdpMenuItem<?>> menuList;

    public static void android_widget_RelativeLayout_fork_by_sceneContext_setId(RelativeLayout relativeLayout, int i) {
        relativeLayout.setId(i);
        SceneContextHookUtil.setViewInvokePoint(relativeLayout, "com.minigame.merge.miniapp.titlemenu.more.MoreMenuV1Dialog.createDouyinAccountView()");
    }

    public static void android_widget_TextView_fork_by_sceneContext_setId(TextView textView, int i) {
        textView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(textView, "com.minigame.merge.miniapp.titlemenu.more.MoreMenuV1Dialog.createCompanyNameView()");
    }

    public static void androidx_viewpager_widget_ViewPager_fork_by_sceneContext_setId(ViewPager viewPager, int i) {
        viewPager.setId(i);
        SceneContextHookUtil.setViewInvokePoint(viewPager, "com.minigame.merge.miniapp.titlemenu.more.MoreMenuV1Dialog.initMenuItemsView()");
    }

    public static void com_bytedance_minigame_merge_appbase_ui_image_RoundedImageView_fork_by_sceneContext_setId(RoundedImageView roundedImageView, int i) {
        roundedImageView.setId(i);
        SceneContextHookUtil.setViewInvokePoint(roundedImageView, "com.minigame.merge.miniapp.titlemenu.more.MoreMenuV1Dialog.createHeadIconView()");
    }

    public static void com_minigame_merge_miniapp_titlemenu_Indicator_MagicIndicator_fork_by_sceneContext_setId(C08KI c08ki, int i) {
        c08ki.setId(i);
        SceneContextHookUtil.setViewInvokePoint(c08ki, "com.minigame.merge.miniapp.titlemenu.more.MoreMenuV1Dialog.initMenuItemsView()");
    }

    @Override // com.minigame.merge.miniapp.titlemenu.more.AbsDialog
    public void dismissDirectly() {
        dismiss();
    }

    public final String getCompanyName() {
        return this.companyName;
    }

    public final List<BdpMenuItem<?>> getMenuList() {
        return this.menuList;
    }

    @Override // com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog, com.minigame.merge.miniapp.titlemenu.more.AbsDialog
    public MenuItemStyle getMenuStyle() {
        return MenuItemStyle.DEFAULT_STYLE;
    }

    public final boolean isShowAllBtn() {
        return this.isShowAllBtn;
    }

    @Override // com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog, com.minigame.merge.miniapp.titlemenu.more.AbsDialog
    public boolean getShowAllBtn() {
        return getMShowAllBtn();
    }

    @Override // com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog
    public int configCancelBtnHeight() {
        getContext();
        return (int) C496360JRv.LIZIZ(48.0f);
    }

    @Override // com.minigame.merge.miniapp.titlemenu.more.AbsDialog
    public void notifyDataSetChanged() {
        BdpPool.postMain(new ALambdaS842S0100000_11(this, 466));
    }

    @Override // com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV1Dialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (getMShowAwemeInfoView()) {
            Button button = this.mFollowViewBt;
            if (button != null) {
                showFollowView(button);
            }
            showHeadView(getMHeadView(), getMHeadContainer());
        }
    }

    private final Button createFollowView() {
        Button button = new Button(getMAppContext().getApplicationContext());
        button.setTextSize(2, 13.0f);
        button.setVisibility(4);
        button.setPadding(0, 0, 0, 0);
        this.mFollowViewBt = button;
        button.setStateListAnimator(null);
        showFollowView(button);
        return button;
    }

    @Override // com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog
    public RelativeLayout initMenuItemsView() throws Resources.NotFoundException {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        ViewPager viewPagerAddMenuItemView = addMenuItemView(relativeLayout, getViewItems());
        androidx_viewpager_widget_ViewPager_fork_by_sceneContext_setId(viewPagerAddMenuItemView, View.generateViewId());
        C08KI c08kiGenerateIndicator = generateIndicator(getMAppContext().getApplicationContext(), viewPagerAddMenuItemView);
        ViewGroup.LayoutParams layoutParams = c08kiGenerateIndicator.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        ((RelativeLayout.LayoutParams) layoutParams).addRule(3, viewPagerAddMenuItemView.getId());
        com_minigame_merge_miniapp_titlemenu_Indicator_MagicIndicator_fork_by_sceneContext_setId(c08kiGenerateIndicator, View.generateViewId());
        int i = 8;
        c08kiGenerateIndicator.setVisibility(8);
        PagerAdapter adapter = viewPagerAddMenuItemView.getAdapter();
        if (adapter != null) {
            if (adapter.getCount() > 1) {
                i = 0;
            }
            c08kiGenerateIndicator.setVisibility(i);
        }
        return relativeLayout;
    }

    private final RelativeLayout createCompanyNameView() {
        String mCompanyName;
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        TextView textView = new TextView(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new RelativeLayout.LayoutParams(-2, -2));
        textView.setVisibility(4);
        textView.setTextSize(2, 16.0f);
        textView.setTextColor(ResUtils.getColor(R.color.__res_0x7f0612e7));
        getContext();
        textView.setMaxWidth((int) C496360JRv.LIZIZ(175.0f));
        setMGameNameTv(textView);
        showGameName(textView);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        android_widget_TextView_fork_by_sceneContext_setId(textView, View.generateViewId());
        relativeLayout.addView(textView);
        TextView textView2 = new TextView(getContext());
        textView2.setTextSize(2, 12.0f);
        textView2.setTextColor(ResUtils.getColor(R.color.__res_0x7f0612e9));
        if (!TextUtils.isEmpty(getMCompanyName())) {
            mCompanyName = getMCompanyName();
        } else {
            SuffixMetaEntity mSuffixMetaEntity = getMSuffixMetaEntity();
            if (mSuffixMetaEntity == null || (mCompanyName = mSuffixMetaEntity.f8313m) == null) {
                mCompanyName = "";
            }
        }
        textView2.setText(mCompanyName);
        setMCompanyNameTv(textView2);
        getContext();
        textView2.setMaxWidth((int) C496360JRv.LIZIZ(175.0f));
        textView2.setLines(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams);
        layoutParams.addRule(3, textView.getId());
        getContext();
        layoutParams.topMargin = (int) C496360JRv.LIZIZ(4.0f);
        relativeLayout.addView(textView2);
        return relativeLayout;
    }

    private final RelativeLayout createHeadIconView() {
        RelativeLayout relativeLayout = new RelativeLayout(getMAppContext().getApplicationContext());
        setMHeadContainer(relativeLayout);
        relativeLayout.setVisibility(4);
        RoundedImageView roundedImageView = new RoundedImageView(getMAppContext().getApplicationContext());
        setMHeadView(roundedImageView);
        com_bytedance_minigame_merge_appbase_ui_image_RoundedImageView_fork_by_sceneContext_setId(roundedImageView, View.generateViewId());
        getContext();
        int iLIZIZ = (int) C496360JRv.LIZIZ(44.0f);
        getContext();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iLIZIZ, (int) C496360JRv.LIZIZ(44.0f));
        layoutParams.addRule(9);
        layoutParams.addRule(20);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(roundedImageView, layoutParams);
        getContext();
        roundedImageView.setCornerRadius((int) C496360JRv.LIZIZ(22.0f));
        relativeLayout.addView(roundedImageView);
        RoundedImageView roundedImageView2 = new RoundedImageView(getMAppContext().getApplicationContext());
        getContext();
        int iLIZIZ2 = (int) C496360JRv.LIZIZ(16.0f);
        getContext();
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iLIZIZ2, (int) C496360JRv.LIZIZ(16.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(roundedImageView2, layoutParams2);
        layoutParams2.addRule(12);
        getContext();
        layoutParams2.bottomMargin = (int) C496360JRv.LIZIZ(2.0f);
        layoutParams2.addRule(1, roundedImageView.getId());
        getContext();
        layoutParams2.leftMargin = (int) C496360JRv.LIZIZ(-14.0f);
        roundedImageView2.setImageResource(R.drawable.__res_0x7f084788);
        getContext();
        roundedImageView2.setCornerRadius((int) C496360JRv.LIZIZ(8.0f));
        relativeLayout.addView(roundedImageView2);
        showHeadView(roundedImageView, relativeLayout);
        return relativeLayout;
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
            arrayList.add(new C489270J0o(getMAppContext(), getMenuStyle()));
            arrayList.add(new C489140J0b(getMAppContext(), getMenuStyle()));
            if (!getMAppContext().getAppInfo().isCloudNormalGame()) {
                arrayList.add(new C0J0X(getMAppContext(), getMenuStyle()));
            }
            if (getMShowGameCommunity()) {
                arrayList.add(new C0J0P(getMAppContext(), getMenuStyle()));
            }
            arrayList.add(new C489220J0j(getMAppContext(), getMenuStyle()));
            arrayList.add(new C0J0H(getMAppContext(), getMenuStyle()));
            arrayList.add(new C489170J0e(getMAppContext(), getMenuStyle()));
            arrayList.add(new C0J0O(getMAppContext(), getMenuStyle()));
            arrayList.add(new C0J0F(getMAppContext(), getMenuStyle()));
            arrayList.add(new C0J0Q(getMAppContext(), getMenuStyle()));
            arrayList.add(new C0J0J(getMAppContext(), getMenuStyle()));
            arrayList.add(new C0J0K(getMAppContext(), getMenuStyle()));
            arrayList.add(new C489160J0d(getMAppContext(), getMenuStyle()));
            arrayList.add(new C0J0G(getMAppContext(), getMenuStyle()));
            arrayList.add(new C0J0I(getMAppContext(), getMenuStyle()));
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
                BdpLogger.d("TAG", "open in local , add restart...");
                arrayList.add(new C0J0X(getMAppContext(), getMenuStyle(), 0));
            }
            if (getMShowGameCommunity()) {
                arrayList.add(new C0J0P(getMAppContext(), getMenuStyle(), 0));
            }
            arrayList.add(new C489220J0j(getMAppContext(), getMenuStyle(), 0));
            arrayList.add(new C0J0H(getMAppContext(), getMenuStyle(), 0));
            arrayList.add(new C489170J0e(getMAppContext(), getMenuStyle(), 0));
            arrayList.add(new C0J0O(getMAppContext(), getMenuStyle(), 0));
            arrayList.add(new C0J0J(getMAppContext(), getMenuStyle(), 0));
        }
        List<BdpMenuItem<?>> listCreateMenuItems = ((BdpMenuService) BdpManager.getInst().getService(BdpMenuService.class)).createMenuItems(getMAppContext(), getMenuStyle(), arrayList, Boolean.valueOf(getMShowAllBtn()));
        Intrinsics.checkNotNullExpressionValue(listCreateMenuItems, "getInst().getService(Bdp… innerItems, mShowAllBtn)");
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.MGL_MORE_PANEL_OPT_CONFIG.toString());
        if (jSONObjectLIZIZ != null && jSONObjectLIZIZ.optBoolean("enable_new_item_order", false) && listCreateMenuItems.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(listCreateMenuItems, new AComparatorS65S0000000_11(3));
        }
        return listCreateMenuItems;
    }

    public final void setShowAllBtn(boolean z) {
        this.isShowAllBtn = z;
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV1Dialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AbsMoreMenuDialog absMoreMenuDialog) {
        super.show();
        DialogLancet.injectIfEnable(absMoreMenuDialog);
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV1Dialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AbsMoreMenuDialog absMoreMenuDialog) {
        INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV1Dialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(absMoreMenuDialog);
        C1254790ieI.LIZ(absMoreMenuDialog);
    }

    private final void showFollowView(Button button) {
        getAccountInfo(new ALambdaS484S0200000_11(this, button, 17));
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV1Dialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AbsMoreMenuDialog absMoreMenuDialog) {
        Intrinsics.checkNotNull(absMoreMenuDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(absMoreMenuDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(absMoreMenuDialog);
        }
        INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV1Dialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(absMoreMenuDialog);
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV1Dialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AbsMoreMenuDialog absMoreMenuDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV1Dialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(absMoreMenuDialog);
        } else {
            ModalEventMonitor.record(3, absMoreMenuDialog.getClass().getName());
            INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV1Dialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(absMoreMenuDialog);
        }
    }

    @Override // com.minigame.merge.miniapp.titlemenu.more.AbsDialog
    public void notifyDataSetChanged(List<? extends BdpMenuItem<?>> list) {
        BdpPool.postMain(new ALambdaS536S0200000_11(this, (MoreMenuV1Dialog) list, (List<? extends BdpMenuItem<?>>) 97));
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV1Dialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AbsMoreMenuDialog absMoreMenuDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV1Dialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(absMoreMenuDialog);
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

    @Override // com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog
    public void initDouyinAccountView(RelativeLayout companyViewContainer) {
        String mCompanyName;
        Intrinsics.checkNotNullParameter(companyViewContainer, "companyViewContainer");
        companyViewContainer.setVisibility(8);
        if (!TextUtils.isEmpty(getMCompanyName())) {
            mCompanyName = getMCompanyName();
        } else {
            SuffixMetaEntity mSuffixMetaEntity = getMSuffixMetaEntity();
            if (mSuffixMetaEntity == null || (mCompanyName = mSuffixMetaEntity.f8313m) == null) {
                mCompanyName = "";
            }
        }
        if (TextUtils.isEmpty(mCompanyName) || !getMShowAwemeInfoView() || !getMShowAllBtn()) {
            return;
        }
        createDouyinAccountView(companyViewContainer);
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV1Dialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AbsMoreMenuDialog absMoreMenuDialog) {
        INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_MoreMenuV1Dialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(absMoreMenuDialog);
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

    private final void createDouyinAccountView(RelativeLayout relativeLayout) {
        getContext();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new RelativeLayout.LayoutParams(-1, (int) C496360JRv.LIZIZ(66.0f)));
        RelativeLayout relativeLayoutCreateHeadIconView = createHeadIconView();
        getContext();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, (int) C496360JRv.LIZIZ(44.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayoutCreateHeadIconView, layoutParams);
        android_widget_RelativeLayout_fork_by_sceneContext_setId(relativeLayoutCreateHeadIconView, View.generateViewId());
        layoutParams.addRule(12);
        layoutParams.addRule(9);
        getContext();
        layoutParams.setMarginStart((int) C496360JRv.LIZIZ(14.0f));
        relativeLayout.addView(relativeLayoutCreateHeadIconView);
        RelativeLayout relativeLayoutCreateCompanyNameView = createCompanyNameView();
        getContext();
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, (int) C496360JRv.LIZIZ(44.0f));
        layoutParams2.addRule(12);
        layoutParams2.addRule(17, relativeLayoutCreateHeadIconView.getId());
        getContext();
        layoutParams2.setMarginStart((int) C496360JRv.LIZIZ(10.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayoutCreateCompanyNameView, layoutParams2);
        relativeLayout.addView(relativeLayoutCreateCompanyNameView);
        Button buttonCreateFollowView = createFollowView();
        getContext();
        int iLIZIZ = (int) C496360JRv.LIZIZ(80.0f);
        getContext();
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iLIZIZ, (int) C496360JRv.LIZIZ(28.0f));
        layoutParams2.addRule(13);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(buttonCreateFollowView, layoutParams3);
        layoutParams3.addRule(11);
        getContext();
        layoutParams3.setMarginEnd((int) C496360JRv.LIZIZ(14.0f));
        getContext();
        layoutParams3.topMargin = (int) C496360JRv.LIZIZ(30.0f);
        relativeLayout.addView(buttonCreateFollowView);
        setClickToOpenAwemeUserProfile(relativeLayoutCreateHeadIconView, new ALambdaS484S0200000_11(this, buttonCreateFollowView, 15));
        setClickToOpenAwemeUserProfile(relativeLayoutCreateCompanyNameView, new ALambdaS484S0200000_11(this, buttonCreateFollowView, 16));
        relativeLayout.setVisibility(8);
    }

    private final ViewPager generateMenuPanelViewPager(final Context context, C491230J8c c491230J8c) throws Resources.NotFoundException {
        ViewPager viewPager = new ViewPager(context) { // from class: X.04DY
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // androidx.viewpager.widget.ViewPager, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.mor.MoreMenuViewPager", "com_minigame_merge_miniapp_titlemenu_more_MoreMenuViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // androidx.viewpager.widget.ViewPager, android.view.View
            public final void onMeasure(int i, int i2) throws Resources.NotFoundException {
                PagerAdapter adapter = getAdapter();
                if (adapter != null) {
                    int count = adapter.getCount();
                    for (int i3 = 0; i3 < count; i3++) {
                        Object objInstantiateItem = adapter.instantiateItem((ViewGroup) this, i3);
                        Intrinsics.checkNotNull(objInstantiateItem, "null cannot be cast to non-null type com.minigame.merge.miniapp.titlemenu.view.MenuPageLayout");
                        View view = (View) objInstantiateItem;
                        view.measure(i, View.MeasureSpec.makeMeasureSpec(0, 0));
                        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824));
                    }
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                super.onMeasure(i, i2);
            }
        };
        viewPager.setOverScrollMode(2);
        viewPager.setAdapter(c491230J8c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewPager, new RelativeLayout.LayoutParams(-1, -2));
        return viewPager;
    }

    public final ViewPager addMenuItemView(RelativeLayout menuItemsRl, List<? extends BdpMenuItem<?>> menuVOList) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(menuItemsRl, "menuItemsRl");
        Intrinsics.checkNotNullParameter(menuVOList, "menuVOList");
        this.mMenuPagerAdapter = new C491230J8c(getContext(), menuVOList);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C491230J8c c491230J8c = this.mMenuPagerAdapter;
        Intrinsics.checkNotNull(c491230J8c);
        ViewPager viewPagerGenerateMenuPanelViewPager = generateMenuPanelViewPager(context, c491230J8c);
        viewPagerGenerateMenuPanelViewPager.setAdapter(this.mMenuPagerAdapter);
        menuItemsRl.addView(viewPagerGenerateMenuPanelViewPager);
        this.mViewPager = viewPagerGenerateMenuPanelViewPager;
        return viewPagerGenerateMenuPanelViewPager;
    }

    public final void fillFollowView(Button button, boolean z, FollowAwemeModel followAwemeModel) {
        BdpPool.postMain(new ALambdaS38S0310000_11(button, z, this, followAwemeModel, 0));
    }

    public final void initFollowBtnClickListener(final Button button, final boolean z, final FollowAwemeModel followAwemeModel) {
        if (followAwemeModel != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new View.OnClickListener() { // from class: com.minigame.merge.miniapp.titlemenu.more.MoreMenuV1Dialog$initFollowBtnClickListener$1$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, MoreMenuV1Dialog$initFollowBtnClickListener$1$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(MoreMenuV1Dialog$initFollowBtnClickListener$1$1 moreMenuV1Dialog$initFollowBtnClickListener$1$1, View view) {
                    String simpleName;
                    if (z) {
                        MoreMenuV1Dialog moreMenuV1Dialog = this;
                        FollowAwemeModel followAwemeModel2 = followAwemeModel;
                        moreMenuV1Dialog.openAwemeUserProfile(followAwemeModel2, new ALambdaS234S0300000_11(moreMenuV1Dialog, button, followAwemeModel2, 9));
                    } else {
                        MoreMenuV1Dialog moreMenuV1Dialog2 = this;
                        FollowAwemeModel followAwemeModel3 = followAwemeModel;
                        moreMenuV1Dialog2.followDesignateAwemeUser(followAwemeModel3, new ALambdaS234S0300000_11(moreMenuV1Dialog2, button, followAwemeModel3, 10));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(moreMenuV1Dialog$initFollowBtnClickListener$1$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.tit2.mor.MoreMenuV1Dialog$initFollowBtnClickListener$1$1", "com_minigame_merge_miniapp_titlemenu_more_MoreMenuV1Dialog$initFollowBtnClickListener$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        getAwemeModel(new ALambdaS40S0210000_11(button, z, this, 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MoreMenuV1Dialog(BdpAppContext appContext, List<? extends BdpMenuItem<?>> list, String str, int i, boolean z) {
        super(appContext, list, str, i, z);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.menuList = list;
        this.companyName = str;
        this.isShowAllBtn = z;
    }
}
