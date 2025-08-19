package com.tt.miniapp.titlemenu;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.language.LanguageChangeListener;
import com.bytedance.bdp.appbase.base.language.LocaleManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.tt.miniapp.titlemenu.Indicator.CircleNavigator;
import com.tt.miniapp.titlemenu.Indicator.MagicIndicator;
import com.tt.miniapp.titlemenu.view.MenuPagerAdapter;
import com.tt.miniapp.titlemenu.view.WrapContentHeightViewPager;
import com.tt.miniapphost.util.UIUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class MenuDialog extends WindowAdapterDialog implements LanguageChangeListener {
    public List<BdpMenuItem> mAllMenuItemList;
    public BdpAppContext mAppContext;
    public List<BdpMenuItem> mMenuItemList;
    public MenuPagerAdapter mPagerAdapter;
    public FavoriteService.Type openSource;
    public boolean useNewMenuDialog;

    public abstract void addTrustView(ViewGroup viewGroup);

    public abstract List<BdpMenuItem> createDefaultItemList();

    public abstract int getBackgroundColor();

    public abstract float getBackgroundCorner();

    public abstract View getBottomView(Context context);

    public abstract List<String> getEssentialMenuItemIdList();

    public abstract View getOneLine(Context context);

    public abstract View getSecrecyTipView(Context context);

    public abstract View getTopView(Context context);

    public void dismissDirectly() {
        dismiss();
    }

    public String getOpenSource() {
        return this.openSource.getType();
    }

    public void notifyDataSetChanged() {
        MenuPagerAdapter menuPagerAdapter = this.mPagerAdapter;
        if (menuPagerAdapter != null) {
            menuPagerAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.bytedance.bdp.appbase.base.language.LanguageChangeListener
    public void onLanguageChange() {
        initMenuItemList();
        UIUtils.setProperLayoutDirection(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()));
    }

    public void setDialogLocation() {
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setWindowAnimations(R.style.microapp_i_BottomDialogAnimation);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 2304);
        }
    }

    public void setDialogSize() throws Resources.NotFoundException {
        int dimensionPixelSize;
        getContext();
        if (getWindow() == null) {
            return;
        }
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        if (ResUtils.getResources().getConfiguration().orientation == 1) {
            dimensionPixelSize = WindowAdapterUtil.getScreenAvailableWidth(getActivity());
        } else {
            dimensionPixelSize = ResUtils.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0707a2);
        }
        attributes.width = dimensionPixelSize;
        attributes.height = -2;
        getWindow().setAttributes(attributes);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Context baseContext = ((ContextWrapper) getContext()).getBaseContext();
        if (baseContext instanceof Activity) {
            Activity activity = (Activity) baseContext;
            if (activity.isFinishing() || activity.isDestroyed()) {
                BdpLogger.e("MenuDialog", "avoid Unable to add window please check mAppContext.getCurrentActivity = ");
                return;
            }
        }
        List<BdpMenuItem> list = this.mMenuItemList;
        if (list != null) {
            for (BdpMenuItem bdpMenuItem : list) {
                if (bdpMenuItem != null) {
                    bdpMenuItem.onMenuDismiss();
                }
            }
        }
        super.dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void initMenuItemList() {
        this.mAllMenuItemList.clear();
        this.mAllMenuItemList.addAll(createDefaultItemList());
        ArrayList arrayList = new ArrayList();
        for (String str : getEssentialMenuItemIdList()) {
            Iterator<BdpMenuItem> it = this.mAllMenuItemList.iterator();
            while (true) {
                if (it.hasNext()) {
                    BdpMenuItem next = it.next();
                    if (next.getId().equals(str)) {
                        arrayList.add(next);
                        break;
                    }
                }
            }
        }
        this.mMenuItemList = ((BdpMenuService) BdpManager.getInst().getService(BdpMenuService.class)).createMenuItems(this.mAppContext, new ArrayList(this.mAllMenuItemList));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (!this.mMenuItemList.contains(next2)) {
                this.mMenuItemList.add(next2);
            }
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog, android.app.Dialog
    public void show() throws Resources.NotFoundException {
        Context baseContext = ((ContextWrapper) getContext()).getBaseContext();
        if (baseContext instanceof Activity) {
            Activity activity = (Activity) baseContext;
            if (activity.isFinishing() || activity.isDestroyed()) {
                BdpLogger.e("MenuDialog", "avoid Unable to add window please check mAppContext.getCurrentActivity = ");
                return;
            }
        }
        initDebug(getContext());
        generateMenuDialogView();
        List<BdpMenuItem> list = this.mMenuItemList;
        if (list != null) {
            for (BdpMenuItem bdpMenuItem : list) {
                if (bdpMenuItem != null) {
                    bdpMenuItem.onMenuShow();
                }
            }
        }
        ((BdpMenuService) BdpManager.getInst().getService(BdpMenuService.class)).menuDialogOnShow(this.mAppContext);
        INVOKESPECIAL_com_tt_miniapp_titlemenu_MenuDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    public void generateMenuDialogView() throws Resources.NotFoundException {
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setLayoutDirection(0);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        View topView = getTopView(context);
        if (topView != null) {
            linearLayout.addView(topView);
        }
        View oneLine = getOneLine(context);
        if (oneLine != null) {
            linearLayout.addView(oneLine);
        }
        View secrecyTipView = getSecrecyTipView(context);
        if (secrecyTipView != null) {
            linearLayout.addView(secrecyTipView);
        }
        this.mPagerAdapter = new MenuPagerAdapter(context, this.mMenuItemList);
        ViewPager viewPagerGenerateMenuPanelViewPager = generateMenuPanelViewPager(context);
        viewPagerGenerateMenuPanelViewPager.setAdapter(this.mPagerAdapter);
        linearLayout.addView(viewPagerGenerateMenuPanelViewPager);
        MagicIndicator magicIndicatorGenerateIndicator = generateIndicator(this.mAppContext.getApplicationContext(), viewPagerGenerateMenuPanelViewPager);
        if (this.mPagerAdapter.getCount() > 1) {
            magicIndicatorGenerateIndicator.setVisibility(0);
        } else {
            magicIndicatorGenerateIndicator.setVisibility(8);
        }
        linearLayout.addView(magicIndicatorGenerateIndicator);
        View bottomView = getBottomView(context);
        linearLayout.addView(bottomView);
        if (bottomView.getVisibility() != 0) {
            linearLayout.setPadding(0, 0, 0, (int) com.bytedance.bdp.bdpbase.util.UIUtils.dip2Px(context, 32.0f));
        }
        linearLayout.setBackground(generateMenuBackground(context));
        setContentView(linearLayout);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        setDialogLocation();
        setDialogSize();
    }

    public void setOpenSource(FavoriteService.Type type) {
        this.openSource = type;
    }

    public static void INVOKESPECIAL_com_tt_miniapp_titlemenu_MenuDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(WindowAdapterDialog windowAdapterDialog) {
        super.show();
        DialogLancet.injectIfEnable(windowAdapterDialog);
    }

    public static void INVOKESPECIAL_com_tt_miniapp_titlemenu_MenuDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(WindowAdapterDialog windowAdapterDialog) {
        INVOKESPECIAL_com_tt_miniapp_titlemenu_MenuDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(windowAdapterDialog);
        C1254790ieI.LIZ(windowAdapterDialog);
    }

    public static void initDebug(Context context) {
        if (DebugUtil.debug()) {
            WebView.setWebContentsDebuggingEnabled(DebugUtil.debug());
        }
    }

    public static void INVOKESPECIAL_com_tt_miniapp_titlemenu_MenuDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(WindowAdapterDialog windowAdapterDialog) {
        Intrinsics.checkNotNull(windowAdapterDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(windowAdapterDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(windowAdapterDialog);
        }
        INVOKESPECIAL_com_tt_miniapp_titlemenu_MenuDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(windowAdapterDialog);
    }

    public static void INVOKESPECIAL_com_tt_miniapp_titlemenu_MenuDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(WindowAdapterDialog windowAdapterDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_tt_miniapp_titlemenu_MenuDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(windowAdapterDialog);
        } else {
            ModalEventMonitor.record(3, windowAdapterDialog.getClass().getName());
            INVOKESPECIAL_com_tt_miniapp_titlemenu_MenuDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(windowAdapterDialog);
        }
    }

    private ViewPager generateMenuPanelViewPager(Context context) {
        WrapContentHeightViewPager wrapContentHeightViewPager = new WrapContentHeightViewPager(context);
        wrapContentHeightViewPager.setOverScrollMode(2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(wrapContentHeightViewPager, new LinearLayout.LayoutParams(-1, -2));
        return wrapContentHeightViewPager;
    }

    public BdpMenuItem getMenuItemById(String str) {
        for (BdpMenuItem bdpMenuItem : this.mAllMenuItemList) {
            if (bdpMenuItem.getId().equals(str)) {
                return bdpMenuItem;
            }
        }
        return null;
    }

    public static void INVOKESPECIAL_com_tt_miniapp_titlemenu_MenuDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(WindowAdapterDialog windowAdapterDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_tt_miniapp_titlemenu_MenuDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(windowAdapterDialog);
        if (windowAdapterDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((windowAdapterDialog instanceof BottomSheetDialog) || (windowAdapterDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (windowAdapterDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(windowAdapterDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(windowAdapterDialog);
    }

    public GradientDrawable generateMenuBackground(Context context) {
        float backgroundCorner = getBackgroundCorner();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadii(new float[]{backgroundCorner, backgroundCorner, backgroundCorner, backgroundCorner, 0.0f, 0.0f, 0.0f, 0.0f});
        gradientDrawable.setColor(getBackgroundColor());
        return gradientDrawable;
    }

    public static void INVOKESPECIAL_com_tt_miniapp_titlemenu_MenuDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(WindowAdapterDialog windowAdapterDialog) {
        INVOKESPECIAL_com_tt_miniapp_titlemenu_MenuDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(windowAdapterDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((windowAdapterDialog instanceof Dialog) && windowAdapterDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(windowAdapterDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (windowAdapterDialog instanceof Dialog) && windowAdapterDialog != null) {
                c2252541CzJ.LJIIIIZZ(windowAdapterDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (windowAdapterDialog instanceof Dialog) && windowAdapterDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(windowAdapterDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (windowAdapterDialog instanceof Dialog) && windowAdapterDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(windowAdapterDialog));
        }
    }

    public MagicIndicator generateIndicator(Context context, ViewPager viewPager) {
        int count;
        CircleNavigator circleNavigator = new CircleNavigator(context);
        circleNavigator.setSelectedColor(ResUtils.getColor(context, R.color.__res_0x7f060e1c));
        circleNavigator.setUnselectedColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1A000000"));
        if (viewPager.getAdapter() == null) {
            count = 0;
        } else {
            count = viewPager.getAdapter().getCount();
        }
        circleNavigator.setCircleCount(count);
        final MagicIndicator magicIndicator = new MagicIndicator(context);
        magicIndicator.setNavigator(circleNavigator);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = (int) com.bytedance.bdp.bdpbase.util.UIUtils.dip2Px(this.mAppContext.getApplicationContext(), 30.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(magicIndicator, layoutParams);
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.tt.miniapp.titlemenu.MenuDialog.1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
                magicIndicator.onPageScrollStateChanged(i);
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                magicIndicator.onPageSelected(i);
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
                magicIndicator.onPageScrolled(i, f, i2);
            }
        });
        return magicIndicator;
    }

    public MenuDialog(BdpAppContext bdpAppContext, int i, boolean z) {
        super(bdpAppContext.getCurrentActivity(), i);
        this.mAllMenuItemList = new ArrayList();
        this.mMenuItemList = new ArrayList();
        this.openSource = FavoriteService.Type.NoBubble;
        this.mAppContext = bdpAppContext;
        this.useNewMenuDialog = z;
        LocaleManager.getInst().registerLangChangeListener(this);
        initMenuItemList();
    }
}
