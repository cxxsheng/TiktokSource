package com.minigame.merge.miniapp.titlemenu.more;

import X.C08KI;
import X.C0J0F;
import X.C0J0G;
import X.C0J0H;
import X.C0J0I;
import X.C0J0J;
import X.C0J0K;
import X.C0J0O;
import X.C0J0Q;
import X.C0J0U;
import X.C0J0X;
import X.C0J0Z;
import X.C0JJY;
import X.C1254790ieI;
import X.C1782390wNG;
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
import X.C496360JRv;
import Y.ACListenerS48S0100000_11;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.language.LanguageChangeListener;
import com.bytedance.minigame.merge.appbase.interaction.util.InteractionSdkKt;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.FollowAwemeModel;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.minigame.merge.miniapp.game.live.IGameLiveService;
import com.minigame.merge.miniapp.game.live.IGameLiveServiceV2;
import com.minigame.merge.miniapp.secrecy.ui.SecrecyUIHelper;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaServiceInterface;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.minigame.merge.miniapp.titlemenu.BdpMenuItem;
import com.minigame.merge.miniapp.titlemenu.MenuItemEventType;
import com.minigame.merge.miniapp.titlemenu.MoreMenuHelperService;
import com.minigame.merge.miniapp.titlemenu.view.MenuItemStyle;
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
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS225S0300000_2;
import kotlin.jvm.internal.ALambdaS234S0300000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class AbsMoreMenuDialog extends AbsDialog implements LanguageChangeListener {
    public RelativeLayout awemeInfoView;
    public final Lazy cancelTextViewHeight$delegate;
    public final BdpAppContext mAppContext;
    public final String mCompanyName;
    public TextView mCompanyNameTv;
    public C0J0H mDiamondPaySettingMenuItem;
    public TextView mGameNameTv;
    public RelativeLayout mHeadContainer;
    public RoundedImageView mHeadView;
    public final Lazy mHelper$delegate;
    public final HashSet<?> mInnerItemClass;
    public boolean mLand;
    public final int mMaxFriendsNum;
    public List<BdpMenuItem<?>> mMenuItems;
    public List<? extends BdpMenuItem<?>> mMenuList;
    public final HashSet<?> mMustAddItemClass;
    public C489220J0j mSettingsMenuItem;
    public boolean mShowAllBtn;
    public final Lazy mShowAwemeInfoView$delegate;
    public final Lazy mShowGameCommunity$delegate;
    public final Lazy mShowOwnGame$delegate;
    public List<? extends BdpMenuItem<?>> mSourceMenuList;
    public SuffixMetaEntity mSuffixMetaEntity;
    public final String mTAG;

    public static void android_widget_RelativeLayout_fork_by_sceneContext_setId(RelativeLayout relativeLayout, int i) {
        relativeLayout.setId(i);
        SceneContextHookUtil.setViewInvokePoint(relativeLayout, "com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog.initView()");
    }

    public abstract int configCancelBtnHeight();

    @Override // com.minigame.merge.miniapp.titlemenu.more.AbsDialog
    public abstract MenuItemStyle getMenuStyle();

    @Override // com.minigame.merge.miniapp.titlemenu.more.AbsDialog
    public abstract boolean getShowAllBtn();

    public abstract void initDouyinAccountView(RelativeLayout relativeLayout);

    public abstract List<BdpMenuItem<?>> initMenuItem();

    public abstract RelativeLayout initMenuItemsView();

    @Override // com.bytedance.minigame.merge.appbase.base.language.LanguageChangeListener
    public void onLanguageChange() {
    }

    public final RelativeLayout getAwemeInfoView() {
        return this.awemeInfoView;
    }

    public final BdpAppContext getMAppContext() {
        return this.mAppContext;
    }

    public final String getMCompanyName() {
        return this.mCompanyName;
    }

    public final TextView getMCompanyNameTv() {
        return this.mCompanyNameTv;
    }

    public final C0J0H getMDiamondPaySettingMenuItem() {
        return this.mDiamondPaySettingMenuItem;
    }

    public final TextView getMGameNameTv() {
        return this.mGameNameTv;
    }

    public final RelativeLayout getMHeadContainer() {
        return this.mHeadContainer;
    }

    public final RoundedImageView getMHeadView() {
        return this.mHeadView;
    }

    public final HashSet<?> getMInnerItemClass() {
        return this.mInnerItemClass;
    }

    public final boolean getMLand() {
        return this.mLand;
    }

    public final int getMMaxFriendsNum() {
        return this.mMaxFriendsNum;
    }

    public final List<BdpMenuItem<?>> getMMenuItems() {
        return this.mMenuItems;
    }

    public final HashSet<?> getMMustAddItemClass() {
        return this.mMustAddItemClass;
    }

    public final C489220J0j getMSettingsMenuItem() {
        return this.mSettingsMenuItem;
    }

    public final boolean getMShowAllBtn() {
        return this.mShowAllBtn;
    }

    public final List<BdpMenuItem<?>> getMSourceMenuList() {
        return this.mSourceMenuList;
    }

    private final int getCancelTextViewHeight() {
        return ((Number) this.cancelTextViewHeight$delegate.getValue()).intValue();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        getMHelper().dismiss();
    }

    public final MoreMenuHelperService getMHelper() {
        return (MoreMenuHelperService) this.mHelper$delegate.getValue();
    }

    public final boolean getMShowAwemeInfoView() {
        return ((Boolean) this.mShowAwemeInfoView$delegate.getValue()).booleanValue();
    }

    public final boolean getMShowGameCommunity() {
        return ((Boolean) this.mShowGameCommunity$delegate.getValue()).booleanValue();
    }

    public final boolean getMShowOwnGame() {
        return ((Boolean) this.mShowOwnGame$delegate.getValue()).booleanValue();
    }

    private final HashSet<?> initMustAddItemClass() {
        HashSet<?> hashSet = new HashSet<>();
        hashSet.add(C0J0X.class);
        hashSet.add(C489220J0j.class);
        hashSet.add(C0J0H.class);
        hashSet.add(C0J0O.class);
        hashSet.add(C0J0I.class);
        return hashSet;
    }

    public final SuffixMetaEntity getMSuffixMetaEntity() {
        SuffixMetaEntity suffixMetaEntity = this.mSuffixMetaEntity;
        if (suffixMetaEntity == null) {
            SuffixMetaEntity orNull = ((SuffixMetaServiceInterface) this.mAppContext.getService(SuffixMetaServiceInterface.class)).getOrNull(true);
            this.mSuffixMetaEntity = orNull;
            return orNull;
        }
        return suffixMetaEntity;
    }

    private final boolean isDisplayRestartMenuItem() {
        String appId = this.mAppContext.getAppInfo().getAppId();
        ArrayMap<String, Boolean> currentPageHideRestartMenuArrayMap = ((MiniAppStatusService) this.mAppContext.getService(MiniAppStatusService.class)).getCurrentPageHideRestartMenuArrayMap();
        if (!currentPageHideRestartMenuArrayMap.containsKey(appId)) {
            return true;
        }
        Boolean bool = currentPageHideRestartMenuArrayMap.get(appId);
        Intrinsics.checkNotNull(bool);
        if (!bool.booleanValue()) {
            return true;
        }
        BdpLogger.d(this.mTAG, "not show restart menu");
        return false;
    }

    private final boolean isDisplayShareMenuItem() {
        IAppInfo appInfo = this.mAppContext.getAppInfo();
        if (appInfo.getShareLevel() == 3) {
            return false;
        }
        String appId = appInfo.getAppId();
        BdpLogger.d(this.mTAG, "currentPage ", appId);
        ArrayMap<String, Boolean> currentPageHideShareMenuArrayMap = ((MiniAppStatusService) this.mAppContext.getService(MiniAppStatusService.class)).getCurrentPageHideShareMenuArrayMap();
        if (currentPageHideShareMenuArrayMap.containsKey(appId)) {
            Boolean bool = currentPageHideShareMenuArrayMap.get(appId);
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                BdpLogger.d(this.mTAG, "not show share menu");
                return false;
            }
        }
        return true;
    }

    private final void setDialogLocation() {
        Window window = getWindow();
        if (window != null) {
            String brand = DevicesUtil.getBrand();
            Intrinsics.checkNotNullExpressionValue(brand, "getBrand()");
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = brand.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (TextUtils.equals(lowerCase, "huawei")) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 2822);
            }
            window.setGravity(80);
            window.setWindowAnimations(R.style.mgl_i_anim_dialog_bottom);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 2304);
        }
    }

    private final void setDialogSize() throws Resources.NotFoundException {
        int dimensionPixelSize;
        if (getWindow() == null) {
            return;
        }
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (ResUtils.getResources().getConfiguration().orientation == 1) {
            dimensionPixelSize = DevicesUtil.getScreenWidth(getContext());
        } else {
            dimensionPixelSize = ResUtils.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0707a2);
        }
        attributes.width = dimensionPixelSize;
        attributes.height = -2;
        Window window2 = getWindow();
        Intrinsics.checkNotNull(window2);
        window2.setAttributes(attributes);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003c A[PHI: r1
      0x003c: PHI (r1v1 boolean) = (r1v0 boolean), (r1v7 boolean) binds: [B:21:0x0039, B:8:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void show() {
        /*
            r4 = this;
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r4.mAppContext
            android.app.Activity r3 = r0.getCurrentActivity()
            r2 = 1
            if (r3 == 0) goto L74
            boolean r0 = r3.isFinishing()
            if (r0 != 0) goto L38
            r1 = 1
        L10:
            boolean r0 = r3.isDestroyed()
            if (r0 == 0) goto L3c
            r0 = 1
        L17:
            if (r1 == 0) goto L74
            if (r0 != 0) goto L74
            INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_AbsMoreMenuDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(r4)
            java.util.List<com.minigame.merge.miniapp.titlemenu.BdpMenuItem<?>> r0 = r4.mMenuItems
            if (r0 == 0) goto L3e
            java.util.Iterator r1 = r0.iterator()
        L26:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L3e
            java.lang.Object r0 = r1.next()
            com.minigame.merge.miniapp.titlemenu.BdpMenuItem r0 = (com.minigame.merge.miniapp.titlemenu.BdpMenuItem) r0
            if (r0 == 0) goto L26
            r0.onMenuShow()
            goto L26
        L38:
            r1 = 0
            if (r3 == 0) goto L3c
            goto L10
        L3c:
            r0 = 0
            goto L17
        L3e:
            java.util.List<com.minigame.merge.miniapp.titlemenu.BdpMenuItem<?>> r1 = r4.mMenuItems
            if (r1 == 0) goto L6c
            X.0J0H r0 = r4.mDiamondPaySettingMenuItem
            boolean r0 = r1.contains(r0)
            if (r0 != r2) goto L6c
        L4a:
            boolean r0 = r4.getMShowAwemeInfoView()
            if (r0 == 0) goto L74
            android.widget.RelativeLayout r2 = r4.awemeInfoView
            if (r2 == 0) goto L5f
            int r1 = r2.getVisibility()
            r0 = 8
            if (r1 != r0) goto L5f
            r4.initDouyinAccountView(r2)
        L5f:
            android.widget.TextView r0 = r4.mGameNameTv
            r4.showGameName(r0)
            com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView r1 = r4.mHeadView
            android.widget.RelativeLayout r0 = r4.mHeadContainer
            r4.showHeadView(r1, r0)
            return
        L6c:
            X.0J0H r0 = r4.mDiamondPaySettingMenuItem
            if (r0 == 0) goto L4a
            r0.onMenuShow()
            goto L4a
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.titlemenu.more.AbsMoreMenuDialog.show():void");
    }

    public final boolean showAwemeInfoView() {
        String str;
        if (!TextUtils.isEmpty(this.mCompanyName)) {
            str = this.mCompanyName;
        } else {
            SuffixMetaEntity mSuffixMetaEntity = getMSuffixMetaEntity();
            if (mSuffixMetaEntity == null || (str = mSuffixMetaEntity.f8313m) == null) {
                str = "";
            }
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.MGL_MENU_TITLE_CONFIG.toString());
        String str2 = this.mTAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mgl_menu_entrance_config:");
        sb.append(jSONObjectLIZIZ);
        BdpLogger.i(str2, StringBuilderCache.release(sb));
        if (jSONObjectLIZIZ == null) {
            return false;
        }
        return jSONObjectLIZIZ.optBoolean("isOpenMenuTitle", false);
    }

    private final HashSet<?> initInnerItemClass() {
        BdpMenuItem<BdpAppContext> menuItem;
        HashSet<?> hashSet = new HashSet<>();
        hashSet.add(C0J0U.class);
        hashSet.add(C0J0O.class);
        hashSet.add(C489270J0o.class);
        hashSet.add(C489170J0e.class);
        hashSet.add(C0J0J.class);
        hashSet.add(C0J0X.class);
        hashSet.add(C0J0Q.class);
        hashSet.add(C489220J0j.class);
        hashSet.add(C0J0H.class);
        hashSet.add(C0J0Z.class);
        hashSet.add(C489140J0b.class);
        hashSet.add(C0J0F.class);
        hashSet.add(C0J0K.class);
        hashSet.add(C489160J0d.class);
        hashSet.add(C0J0G.class);
        if (this.mAppContext.getCurrentActivity() != null) {
            IGameLiveServiceV2 iGameLiveServiceV2 = (IGameLiveServiceV2) this.mAppContext.getService(IGameLiveServiceV2.class);
            if (iGameLiveServiceV2.shouldUseNewGameLiveService()) {
                menuItem = iGameLiveServiceV2.getMenuItem(this, getMenuStyle());
            } else {
                IGameLiveService iGameLiveService = (IGameLiveService) this.mAppContext.getService(IGameLiveService.class);
                Application hostApplication = HostAppInfoUtil.getHostApplication();
                Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication()");
                menuItem = iGameLiveService.getMenuItem(hostApplication, this, getMenuStyle());
            }
            if (menuItem != null) {
                hashSet.add(menuItem);
            }
        }
        hashSet.add(C0J0I.class);
        return hashSet;
    }

    public void initView() throws Resources.NotFoundException {
        String str;
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        RelativeLayout relativeLayoutSecrecyTipView = secrecyTipView(relativeLayout);
        if (!TextUtils.isEmpty(this.mCompanyName)) {
            str = this.mCompanyName;
        } else {
            SuffixMetaEntity mSuffixMetaEntity = getMSuffixMetaEntity();
            if (mSuffixMetaEntity == null || (str = mSuffixMetaEntity.f8313m) == null) {
                str = "";
            }
        }
        if (!TextUtils.isEmpty(str)) {
            initDouyinAccountView(relativeLayoutSecrecyTipView);
        } else {
            relativeLayoutSecrecyTipView.setVisibility(8);
        }
        this.awemeInfoView = relativeLayoutSecrecyTipView;
        relativeLayout.addView(relativeLayoutSecrecyTipView);
        RelativeLayout relativeLayoutInitMenuItemsView = initMenuItemsView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayoutInitMenuItemsView, new RelativeLayout.LayoutParams(-1, -2));
        android_widget_RelativeLayout_fork_by_sceneContext_setId(relativeLayoutInitMenuItemsView, View.generateViewId());
        ViewGroup.LayoutParams layoutParams = relativeLayoutInitMenuItemsView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        ((RelativeLayout.LayoutParams) layoutParams).addRule(3, relativeLayoutSecrecyTipView.getId());
        relativeLayout.addView(relativeLayoutInitMenuItemsView);
        relativeLayout.addView(generateCancelTextView(this.mAppContext.getApplicationContext(), getCancelTextViewHeight(), relativeLayoutInitMenuItemsView.getId()));
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        relativeLayout.setBackground(generateMenuBackground(context));
        setContentView(relativeLayout);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        setDialogLocation();
        setDialogSize();
    }

    public final List<BdpMenuItem<?>> getViewItems() {
        if (this.mSourceMenuList != null && (!r0.isEmpty())) {
            List list = this.mSourceMenuList;
            Intrinsics.checkNotNull(list);
            return list;
        }
        ArrayList arrayList = new ArrayList();
        Object objClone = this.mMustAddItemClass.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.HashSet<*>{ kotlin.collections.TypeAliasesKt.HashSet<*> }");
        HashSet hashSet = (HashSet) objClone;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("abort");
        arrayList2.add("feedback_and_helper");
        arrayList2.add("generate_shortcut");
        arrayList2.add("share");
        arrayList2.add("favorite_mini_app");
        boolean zOpenGameUseInteractionSdk = InteractionSdkKt.openGameUseInteractionSdk(this.mAppContext.getAppInfo().getSchemeInfo());
        List<? extends BdpMenuItem<?>> list2 = this.mMenuList;
        if (list2 != null) {
            for (BdpMenuItem<?> bdpMenuItem : list2) {
                boolean zIsVisible = isVisible(bdpMenuItem);
                if (isShareCategory(bdpMenuItem)) {
                    zIsVisible &= isDisplayShareMenuItem();
                }
                if (isRestartCategory(bdpMenuItem)) {
                    zIsVisible &= isDisplayRestartMenuItem();
                }
                if (CollectionsKt___CollectionsKt.contains(hashSet, bdpMenuItem.getClass())) {
                    TypeIntrinsics.asMutableCollection(hashSet).remove(bdpMenuItem.getClass());
                }
                if (zIsVisible) {
                    if (CollectionsKt___CollectionsKt.contains(this.mInnerItemClass, bdpMenuItem.getClass())) {
                        View view = bdpMenuItem.getView();
                        if (view instanceof C0JJY) {
                            ((C0JJY) view).setReportHostCustomClickEvent(false);
                        }
                    }
                    if (!zOpenGameUseInteractionSdk || arrayList2.contains(bdpMenuItem.getId())) {
                        arrayList.add(bdpMenuItem);
                    } else {
                        String str = this.mTAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("remove this item: ");
                        sb.append(bdpMenuItem.getId());
                        sb.append(" because interaction sdk no use");
                        BdpLogger.i(str, StringBuilderCache.release(sb));
                    }
                    if (bdpMenuItem instanceof C489220J0j) {
                        this.mSettingsMenuItem = (C489220J0j) bdpMenuItem;
                    }
                }
                if (bdpMenuItem instanceof C0J0H) {
                    this.mDiamondPaySettingMenuItem = (C0J0H) bdpMenuItem;
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNull(next, "null cannot be cast to non-null type java.lang.Class<*>");
            BdpMenuItem<?> bdpMenuItemMakeEssentialMenuItem = makeEssentialMenuItem((Class) next);
            if (bdpMenuItemMakeEssentialMenuItem != null && (!isVisible(bdpMenuItemMakeEssentialMenuItem))) {
                if (zOpenGameUseInteractionSdk) {
                    if (arrayList2.contains(bdpMenuItemMakeEssentialMenuItem.getId())) {
                        arrayList.add(bdpMenuItemMakeEssentialMenuItem);
                    } else {
                        String str2 = this.mTAG;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("remove this item: ");
                        sb2.append(bdpMenuItemMakeEssentialMenuItem.getId());
                        sb2.append(" because interaction sdk no use");
                        BdpLogger.i(str2, StringBuilderCache.release(sb2));
                    }
                } else if (!this.mAppContext.getAppInfo().isSCGame() || !(bdpMenuItemMakeEssentialMenuItem instanceof C0J0F)) {
                    arrayList.add(bdpMenuItemMakeEssentialMenuItem);
                }
            }
        }
        this.mMenuItems = arrayList;
        return arrayList;
    }

    public final void setAwemeInfoView(RelativeLayout relativeLayout) {
        this.awemeInfoView = relativeLayout;
    }

    public final void setMCompanyNameTv(TextView textView) {
        this.mCompanyNameTv = textView;
    }

    public final void setMDiamondPaySettingMenuItem(C0J0H c0j0h) {
        this.mDiamondPaySettingMenuItem = c0j0h;
    }

    public final void setMGameNameTv(TextView textView) {
        this.mGameNameTv = textView;
    }

    public final void setMHeadContainer(RelativeLayout relativeLayout) {
        this.mHeadContainer = relativeLayout;
    }

    public final void setMHeadView(RoundedImageView roundedImageView) {
        this.mHeadView = roundedImageView;
    }

    public final void setMLand(boolean z) {
        this.mLand = z;
    }

    public final void setMMenuItems(List<BdpMenuItem<?>> list) {
        this.mMenuItems = list;
    }

    public final void setMSettingsMenuItem(C489220J0j c489220J0j) {
        this.mSettingsMenuItem = c489220J0j;
    }

    public final void setMShowAllBtn(boolean z) {
        this.mShowAllBtn = z;
    }

    public final void setMSourceMenuList(List<? extends BdpMenuItem<?>> list) {
        this.mSourceMenuList = list;
    }

    public final void setMSuffixMetaEntity(SuffixMetaEntity suffixMetaEntity) {
        this.mSuffixMetaEntity = suffixMetaEntity;
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_AbsMoreMenuDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AbsDialog absDialog) {
        super.show();
        DialogLancet.injectIfEnable(absDialog);
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_AbsMoreMenuDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AbsDialog absDialog) {
        INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_AbsMoreMenuDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(absDialog);
        C1254790ieI.LIZ(absDialog);
    }

    public final void showGameName(TextView textView) {
        if (textView == null) {
            return;
        }
        getAccountInfo(new ALambdaS895S0100000_11(textView, 75));
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_AbsMoreMenuDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AbsDialog absDialog) {
        Intrinsics.checkNotNull(absDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(absDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(absDialog);
        }
        INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_AbsMoreMenuDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(absDialog);
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_AbsMoreMenuDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AbsDialog absDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_AbsMoreMenuDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(absDialog);
        } else {
            ModalEventMonitor.record(3, absDialog.getClass().getName());
            INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_AbsMoreMenuDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(absDialog);
        }
    }

    private final boolean isRestartCategory(BdpMenuItem<?> bdpMenuItem) {
        if (bdpMenuItem.getCategory() != null && Intrinsics.areEqual(bdpMenuItem.getId(), "restart_mini_app")) {
            return true;
        }
        return false;
    }

    private final boolean isShareCategory(BdpMenuItem<?> bdpMenuItem) {
        if (bdpMenuItem.getCategory() != null && bdpMenuItem.getCategory() == BdpMenuItem.ItemCategory.SHARE && Intrinsics.areEqual(bdpMenuItem.getId(), "share")) {
            return true;
        }
        return false;
    }

    private final boolean isVisible(BdpMenuItem<?> bdpMenuItem) {
        if (bdpMenuItem.getView() != null && bdpMenuItem.getView().getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void getAccountInfo(Function1<? super BdpAwemeService.AwemeOfficialAccountInfo, Unit> showAccountInfo) {
        Intrinsics.checkNotNullParameter(showAccountInfo, "showAccountInfo");
        ((MoreMenuHelperService) this.mAppContext.getService(MoreMenuHelperService.class)).getAwemeOfficialAccountInfo(showAccountInfo);
    }

    public final void getAwemeModel(Function1<? super FollowAwemeModel, Unit> showAwemeModel) {
        Intrinsics.checkNotNullParameter(showAwemeModel, "showAwemeModel");
        ((MoreMenuHelperService) this.mAppContext.getService(MoreMenuHelperService.class)).getAwemeModel(new ALambdaS895S0100000_11(showAwemeModel, (Function1<? super View, Unit>) 74));
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_AbsMoreMenuDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AbsDialog absDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_AbsMoreMenuDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(absDialog);
        if (absDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((absDialog instanceof BottomSheetDialog) || (absDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (absDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(absDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(absDialog);
    }

    public static void INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_AbsMoreMenuDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AbsDialog absDialog) {
        INVOKESPECIAL_com_minigame_merge_miniapp_titlemenu_more_AbsMoreMenuDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(absDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((absDialog instanceof Dialog) && absDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(absDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (absDialog instanceof Dialog) && absDialog != null) {
                c2252541CzJ.LJIIIIZZ(absDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (absDialog instanceof Dialog) && absDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(absDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (absDialog instanceof Dialog) && absDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(absDialog));
        }
    }

    private final GradientDrawable generateMenuBackground(Context context) {
        int iLIZIZ = (int) C496360JRv.LIZIZ(BdpCustomUiConfig.getMorePanelLandCornerRadius());
        if (ResUtils.getResources().getConfiguration().orientation == 1) {
            iLIZIZ = (int) C496360JRv.LIZIZ(BdpCustomUiConfig.getMorePanelPortraitCornerRadius());
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        float f = iLIZIZ;
        gradientDrawable.setCornerRadii(new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f});
        gradientDrawable.setColor(ResUtils.getColor(R.color.__res_0x7f061331));
        return gradientDrawable;
    }

    private final BdpMenuItem<?> makeEssentialMenuItem(Class<?> cls) {
        if (Intrinsics.areEqual(cls, C0J0X.class)) {
            return new C0J0X(this.mAppContext, getMenuStyle());
        }
        if (Intrinsics.areEqual(cls, C489220J0j.class)) {
            C489220J0j c489220J0j = new C489220J0j(this.mAppContext, getMenuStyle());
            this.mSettingsMenuItem = c489220J0j;
            return c489220J0j;
        }
        if (Intrinsics.areEqual(cls, C0J0O.class)) {
            return new C0J0O(this.mAppContext, getMenuStyle());
        }
        if (Intrinsics.areEqual(cls, C0J0H.class)) {
            C0J0H c0j0h = this.mDiamondPaySettingMenuItem;
            if (c0j0h != null) {
                return c0j0h;
            }
            C0J0H c0j0h2 = new C0J0H(this.mAppContext, getMenuStyle());
            this.mDiamondPaySettingMenuItem = c0j0h2;
            return c0j0h2;
        }
        return null;
    }

    public final RelativeLayout secrecyTipView(RelativeLayout rootView) {
        int iAddSecrecyTip;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        int iGenerateViewId = View.generateViewId();
        if (this.mSettingsMenuItem != null && ((SecrecyUIHelper) this.mAppContext.getService(SecrecyUIHelper.class)).getShownEntity() != null) {
            SecrecyUIHelper secrecyUIHelper = (SecrecyUIHelper) this.mAppContext.getService(SecrecyUIHelper.class);
            C489220J0j c489220J0j = this.mSettingsMenuItem;
            Intrinsics.checkNotNull(c489220J0j);
            iAddSecrecyTip = secrecyUIHelper.addSecrecyTip(rootView, c489220J0j.b, iGenerateViewId);
        } else {
            iAddSecrecyTip = 0;
        }
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new RelativeLayout.LayoutParams(-1, -2));
        android_widget_RelativeLayout_fork_by_sceneContext_setId(relativeLayout, View.generateViewId());
        if (iAddSecrecyTip > 0) {
            ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            ((RelativeLayout.LayoutParams) layoutParams).addRule(3, iGenerateViewId);
        }
        return relativeLayout;
    }

    public final void followDesignateAwemeUser(FollowAwemeModel awemeModel, Function1<? super Boolean, Unit> showFollow) {
        Intrinsics.checkNotNullParameter(awemeModel, "awemeModel");
        Intrinsics.checkNotNullParameter(showFollow, "showFollow");
        ((MoreMenuHelperService) this.mAppContext.getService(MoreMenuHelperService.class)).followDesignateAwemeUser(awemeModel, showFollow);
    }

    public final void openAwemeUserProfile(FollowAwemeModel awemeModel, Function1<? super Boolean, Unit> showFollow) {
        Intrinsics.checkNotNullParameter(awemeModel, "awemeModel");
        Intrinsics.checkNotNullParameter(showFollow, "showFollow");
        ((MoreMenuHelperService) this.mAppContext.getService(MoreMenuHelperService.class)).openAwemeUserProfile(awemeModel, showFollow);
    }

    public final void setClickToOpenAwemeUserProfile(View view, Function1<? super Boolean, Unit> showFollow) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(showFollow, "showFollow");
        getAwemeModel(new ALambdaS225S0300000_2(view, (View) this, (AbsMoreMenuDialog) showFollow, (Function1<? super Boolean, Unit>) 3));
    }

    public final void showHeadView(RoundedImageView roundedImageView, RelativeLayout relativeLayout) {
        if (roundedImageView == null || relativeLayout == null || relativeLayout.getVisibility() == 0) {
            return;
        }
        getAccountInfo(new ALambdaS234S0300000_11(this, relativeLayout, roundedImageView, 8));
    }

    public final C08KI generateIndicator(Context context, ViewPager vpMenuPanel) {
        int count;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vpMenuPanel, "vpMenuPanel");
        C1782390wNG c1782390wNG = new C1782390wNG(context);
        c1782390wNG.setSelectedColor(ResUtils.getColor(R.color.__res_0x7f060e1c));
        c1782390wNG.setUnselectedColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1A000000"));
        if (vpMenuPanel.getAdapter() == null) {
            count = 0;
        } else {
            PagerAdapter adapter = vpMenuPanel.getAdapter();
            Intrinsics.checkNotNull(adapter);
            count = adapter.getCount();
        }
        c1782390wNG.setCircleCount(count);
        final C08KI c08ki = new C08KI(context);
        c08ki.setNavigator(c1782390wNG);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c08ki, layoutParams);
        vpMenuPanel.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.08KK
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                C08KJ c08kj = c08ki.a;
                if (c08kj != null) {
                    c08kj.LIZ();
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                C08KJ c08kj = c08ki.a;
                if (c08kj != null) {
                    c08kj.onPageSelected(i);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                C08KJ c08kj = c08ki.a;
                if (c08kj != null) {
                    c08kj.onPageScrolled();
                }
            }
        });
        return c08ki;
    }

    private final TextView generateCancelTextView(Context context, int i, int i2) {
        TextView textView = new TextView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, i);
        layoutParams.addRule(3, i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        textView.setBackgroundColor(-1);
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        textView.setTextSize(16.0f);
        textView.setText(context.getString(R.string.__res_0x7f115a29));
        textView.setGravity(17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS48S0100000_11(this, 23));
        C482310Ip0.LJJIIZ(this.mAppContext, "mp_more_selected_btn_show", MenuItemEventType.CANCEL.getTypeName(), this.mShowAllBtn);
        return textView;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbsMoreMenuDialog(BdpAppContext mAppContext, List<? extends BdpMenuItem<?>> list, String str, int i, boolean z) throws Resources.NotFoundException {
        boolean z2;
        List<? extends BdpMenuItem<?>> listInitMenuItem;
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        Context currentActivity = mAppContext.getCurrentActivity();
        super(currentActivity == null ? mAppContext.getApplicationContext() : currentActivity, i);
        this.mAppContext = mAppContext;
        this.mSourceMenuList = list;
        this.mCompanyName = str;
        this.mShowAllBtn = z;
        this.mTAG = "AbsMoreMenuDialog";
        this.mMaxFriendsNum = 25;
        this.cancelTextViewHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 460));
        this.mShowGameCommunity$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 463));
        this.mShowOwnGame$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 464));
        this.mHelper$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 461));
        this.mShowAwemeInfoView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 462));
        if (getContext().getResources().getConfiguration().orientation == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.mLand = z2;
        if (this.mSourceMenuList != null && (!r0.isEmpty())) {
            listInitMenuItem = this.mSourceMenuList;
        } else {
            listInitMenuItem = initMenuItem();
        }
        this.mMenuList = listInitMenuItem;
        this.mInnerItemClass = initInnerItemClass();
        this.mMustAddItemClass = initMustAddItemClass();
        initView();
    }
}
