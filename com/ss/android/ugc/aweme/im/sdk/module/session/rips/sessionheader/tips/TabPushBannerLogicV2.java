package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.tips;

import X.C0HDD;
import X.C0W2T;
import X.C1108040epb;
import X.C1108130epk;
import X.C15HG;
import X.C15HU;
import X.C1740710vI2;
import X.C1754270vdu;
import X.C1D5L;
import X.C20536115Hg;
import X.C20536215Hh;
import X.C20536315Hi;
import X.C20536515Hk;
import X.C20536815Hn;
import X.InterfaceC1866490yYu;
import X.InterfaceC1866530yYy;
import X.InterfaceC19389010mb;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LayoutManagerApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.AppBarLayoutApi;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.ImTabBannerConfig;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.OptExitPeriodLongBeat;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.OptExitPeriodShortBeat;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.OptLottieIntervalBeat;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.OptNormalFreRoundBeat;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.OptOncePerDayBeat;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.OptShowNoClickTimesBeat;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushBannerFrequencyControl;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushBannerStructCache;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideMessageMockUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.awemepushapi.BannerStruct;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import com.ss.android.ugc.awemepushapi.PushGuideSelection;
import com.ss.android.ugc.awemepushapi.SettingAction;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes38.dex */
public final class TabPushBannerLogicV2 extends PriorityLogic<C20536815Hn> implements C15HU {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty appBarLayoutApi$delegate;
    public final ReadOnlyProperty layoutManagerApi$delegate;
    public final C20536115Hg pushBannerManager;
    public final InterfaceC1866490yYu tabChangeListener;
    public final InterfaceC19389010mb userChangeListener;

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public boolean canBlockCheck() {
        return false;
    }

    @Override // X.C15HU
    public boolean tryInflate() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        refreshBanner();
    }

    private final AppBarLayoutApi getAppBarLayoutApi() {
        return (AppBarLayoutApi) this.appBarLayoutApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final LayoutManagerApi getLayoutManagerApi() {
        return (LayoutManagerApi) this.layoutManagerApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
        initObserver();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        setState(AFLambdaS401S0000000_42.get$arr$(63));
    }

    @Override // X.C15HU
    public void showDirect() {
        setState(AFLambdaS401S0000000_42.get$arr$(65));
        requestShow();
    }

    private final void requestShow() {
        requestToShow();
        if (this.pushBannerManager.LJIILL()) {
            PlatformAbility.LIZIZ.getAwemePush().LJIILIIL();
            checkShouldPsortAgain();
        }
    }

    public final void markLottiePlay() {
        Lazy lazy = PushBannerFrequencyControl.LIZ;
        OptLottieIntervalBeat.LJ.getClass();
        ((C1D5L) OptLottieIntervalBeat.LJFF.getValue()).trigger();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TabPushBannerLogicV2.class, "layoutManagerApi", "getLayoutManagerApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/list/LayoutManagerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TabPushBannerLogicV2.class, "appBarLayoutApi", "getAppBarLayoutApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/sessionheader/AppBarLayoutApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    private final void initObserver() {
        FragmentActivity fragmentActivity = (FragmentActivity) getInjectionAware().get(FragmentActivity.class, null);
        if (fragmentActivity != null) {
            PlatformAbility.LIZIZ.getAwemeMain().B0(fragmentActivity, this.tabChangeListener);
        }
        PlatformAbility.LIZIZ.getAccount().LJIJJ(this.userChangeListener);
    }

    private final void tryHideDirect() {
        setState(AFLambdaS401S0000000_42.get$arr$(66));
        requestToHide();
        ((Keva) PushBannerFrequencyControl.LIZIZ.getValue()).storeLong("banner_frequency_control", System.currentTimeMillis());
        PushBannerStructCache.LIZ = false;
        ((Keva) PushBannerStructCache.LIZIZ.getValue()).storeString("banner_struct_cache", "");
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        FragmentActivity fragmentActivity = (FragmentActivity) getInjectionAware().get(FragmentActivity.class, null);
        if (fragmentActivity != null) {
            PlatformAbility.LIZIZ.getAwemeMain().K0(fragmentActivity, this.tabChangeListener);
        }
        PlatformAbility.LIZIZ.getAccount().LIZJ(this.userChangeListener);
    }

    @Override // X.C15HU
    public void show() {
        BannerStruct bannerStruct;
        C20536515Hk c20536515HkLIZ = this.pushBannerManager.LIZ();
        if (c20536515HkLIZ != null && (bannerStruct = c20536515HkLIZ.LJ) != null && bannerStruct.getIconUrl() != null) {
            setState(AFLambdaS401S0000000_42.get$arr$(64));
            requestShow();
        }
    }

    public final void tryPlayAnim() {
        if (C20536315Hi.LIZ() && 1 == ABManager.getInstance().getIntValue(true, "push_banner_opt_icon_anim", 31744, 0)) {
            Lazy lazy = PushBannerFrequencyControl.LIZ;
            if (OptLottieIntervalBeat.LJ.LIZIZ()) {
                setState(AFLambdaS401S0000000_42.get$arr$(67));
            }
        }
    }

    private final void checkShouldPsortAgain() {
        BannerStruct bannerStruct;
        Integer incentiveShowRemain;
        int iIntValue;
        C20536515Hk c20536515HkLIZ = this.pushBannerManager.LIZ();
        if (c20536515HkLIZ == null || (bannerStruct = c20536515HkLIZ.LJ) == null || (incentiveShowRemain = bannerStruct.getIncentiveShowRemain()) == null || (iIntValue = incentiveShowRemain.intValue()) == -1) {
            return;
        }
        PlatformAbility.LIZIZ.getAwemePush().LJII();
        if (iIntValue < 0) {
            this.pushBannerManager.getClass();
            C20536115Hg.LIZIZ = null;
            C20536115Hg.LIZJ = null;
            this.pushBannerManager.LJIIL(this, getLayoutManagerApi(), getAppBarLayoutApi(), new ALambdaS873S0100000_42(this, 370));
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        setState(new ALambdaS926S0100000_42(this, 271));
        this.pushBannerManager.LJIIIIZZ(null);
        Lazy lazy = PushBannerFrequencyControl.LIZ;
        if (C20536215Hh.LIZ() && OptOncePerDayBeat.LJ.LIZIZ()) {
            ((C1D5L) OptOncePerDayBeat.LJFF.getValue()).trigger();
            OptShowNoClickTimesBeat optShowNoClickTimesBeat = OptShowNoClickTimesBeat.LJ;
            if (!optShowNoClickTimesBeat.LIZIZ()) {
                optShowNoClickTimesBeat.LIZLLL();
            }
            ((C1D5L) OptShowNoClickTimesBeat.LJFF.getValue()).trigger();
            if (!optShowNoClickTimesBeat.LIZIZ()) {
                if (OptNormalFreRoundBeat.LJ.LIZIZ()) {
                    OptExitPeriodShortBeat.LJ.getClass();
                    ((C1D5L) OptExitPeriodShortBeat.LJFF.getValue()).trigger();
                } else {
                    OptExitPeriodLongBeat.LJ.getClass();
                    ((C1D5L) OptExitPeriodLongBeat.LJFF.getValue()).trigger();
                }
                ((C1D5L) OptNormalFreRoundBeat.LJFF.getValue()).trigger();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void refreshBanner() {
        C20536815Hn c20536815Hn;
        IMLog.i("refresh banner data");
        if (!C15HG.LIZIZ()) {
            initDefault();
        }
        C20536115Hg c20536115Hg = this.pushBannerManager;
        c20536115Hg.getClass();
        if (IMPushBannerManager.LJ(false) && (c20536815Hn = (C20536815Hn) getState()) != null && !c20536815Hn.b) {
            c20536115Hg.LJIIL(this, getLayoutManagerApi(), getAppBarLayoutApi(), null);
            return;
        }
        C20536815Hn c20536815Hn2 = (C20536815Hn) getState();
        if (c20536815Hn2 != null && c20536815Hn2.b && (IMPushBannerManager.LIZ || C0HDD.LIZJ(C1740710vI2.LIZJ()))) {
            tryHideDirect();
            return;
        }
        C20536815Hn c20536815Hn3 = (C20536815Hn) getState();
        if (c20536815Hn3 == null || !c20536815Hn3.b || !this.pushBannerManager.LJIILL()) {
            return;
        }
        PlatformAbility.LIZIZ.getAwemePush().LJIILIIL();
        checkShouldPsortAgain();
    }

    public final void handleCancelClicked() {
        String incentiveType;
        double d;
        String selectionType;
        PushGuideSelection pushGuideSelection;
        BannerStruct bannerStruct;
        C20536115Hg c20536115Hg = this.pushBannerManager;
        c20536115Hg.getClass();
        IMPushBannerManager.LIZ = true;
        C20536515Hk c20536515HkLIZ = c20536115Hg.LIZ();
        if (c20536515HkLIZ != null && (bannerStruct = c20536515HkLIZ.LJ) != null) {
            incentiveType = bannerStruct.getIncentiveType();
        } else {
            incentiveType = null;
        }
        String str = "cash";
        if (!Intrinsics.areEqual(incentiveType, "cash")) {
            str = "";
        }
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        pushGuideManager.getClass();
        PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ("enter_message_tab_banner");
        if (pushGuideLJIIJ != null) {
            C20536515Hk c20536515HkLIZ2 = c20536115Hg.LIZ();
            if (c20536515HkLIZ2 != null) {
                d = c20536515HkLIZ2.LIZJ;
            } else {
                d = 0.0d;
            }
            pushGuideLJIIJ.LIZ = d;
            C20536515Hk c20536515HkLIZ3 = c20536115Hg.LIZ();
            if (c20536515HkLIZ3 == null || (pushGuideSelection = c20536515HkLIZ3.LIZIZ) == null || (selectionType = pushGuideSelection.getSelectionType()) == null) {
                selectionType = "Default";
            }
            pushGuideLJIIJ.LJIILL(selectionType);
            PushGuideManager.LJIILJJIL(pushGuideManager, pushGuideLJIIJ, "close", null, "reject", null, str, null, 84);
        }
        ((Keva) PushBannerFrequencyControl.LIZIZ.getValue()).storeLong("banner_frequency_control", System.currentTimeMillis());
        PushBannerStructCache.LIZ = false;
        ((Keva) PushBannerStructCache.LIZIZ.getValue()).storeString("banner_struct_cache", "");
        requestToHide();
    }

    private final void initDefault() {
        boolean z;
        C1108040epb c1108040epbLIZ;
        C1108040epb c1108040epbLIZ2;
        String strLIZ;
        String strLIZLLL;
        String strLIZIZ;
        String strLIZJ;
        if (PushGuideMessageMockUtil.LJ != C1754270vdu.LJI().LJIIIIZZ()) {
            z = true;
        } else {
            z = false;
        }
        PushGuideMessageMockUtil.LIZLLL = z;
        boolean zLJIIIIZZ = C1754270vdu.LJI().LJIIIIZZ();
        PushGuideMessageMockUtil.LJ = zLJIIIIZZ;
        if (zLJIIIIZZ) {
            c1108040epbLIZ = ((C1108130epk) PushGuideMessageMockUtil.LIZJ.getValue()).LIZIZ();
        } else {
            c1108040epbLIZ = ((C1108130epk) PushGuideMessageMockUtil.LIZJ.getValue()).LIZ();
        }
        if (PushGuideMessageMockUtil.LJ) {
            c1108040epbLIZ2 = ImTabBannerConfig.LIZ.LIZIZ();
        } else {
            c1108040epbLIZ2 = ImTabBannerConfig.LIZ.LIZ();
        }
        if (PushGuideMessageMockUtil.LIZ == null || PushGuideMessageMockUtil.LIZLLL) {
            try {
                PushGuideMessage pushGuideMessage = new PushGuideMessage();
                SettingAction settingAction = new SettingAction();
                settingAction.setKey("receive_push_range");
                settingAction.setValue(3);
                BannerStruct bannerStruct = new BannerStruct();
                String strLIZJ2 = null;
                if (c1108040epbLIZ == null || (strLIZ = c1108040epbLIZ.LIZ()) == null) {
                    if (c1108040epbLIZ2 == null) {
                        strLIZ = null;
                    } else {
                        strLIZ = c1108040epbLIZ2.LIZ();
                    }
                }
                bannerStruct.setBannerContent(strLIZ);
                if (c1108040epbLIZ == null || (strLIZLLL = c1108040epbLIZ.LIZLLL()) == null) {
                    if (c1108040epbLIZ2 == null) {
                        strLIZLLL = null;
                    } else {
                        strLIZLLL = c1108040epbLIZ2.LIZLLL();
                    }
                }
                bannerStruct.setBannerTitle(strLIZLLL);
                if (c1108040epbLIZ == null || (strLIZIZ = c1108040epbLIZ.LIZIZ()) == null) {
                    if (c1108040epbLIZ2 == null) {
                        strLIZIZ = null;
                    } else {
                        strLIZIZ = c1108040epbLIZ2.LIZIZ();
                    }
                }
                bannerStruct.setLeftBtnText(strLIZIZ);
                if (c1108040epbLIZ != null && (strLIZJ = c1108040epbLIZ.LIZJ()) != null) {
                    strLIZJ2 = strLIZJ;
                } else if (c1108040epbLIZ2 != null) {
                    strLIZJ2 = c1108040epbLIZ2.LIZJ();
                }
                bannerStruct.setRightBtnText(strLIZJ2);
                bannerStruct.setIconUrl("https://p3-ug-imc.byteimg.com/img/tos-cn-i-gflu06s87d/7fa38e7a895f4ccca906ca07f19c8b5e~tplv-gflu06s87d-image.png");
                bannerStruct.setSettingActions(CollectionsKt__CollectionsJVMKt.listOf(settingAction));
                PushGuideMessageMockUtil.LIZIZ = bannerStruct;
                pushGuideMessage.setExtraStr(GsonUtil.LJIIJJI(bannerStruct));
                PushGuideMessageMockUtil.LIZ = pushGuideMessage;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.be.gu.pus45", "g", "java/lang/Exception", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message != null) {
                    IMLog.LIZJ(message);
                }
            }
        }
        Pair pair = TuplesKt.to(PushGuideMessageMockUtil.LIZ, PushGuideMessageMockUtil.LIZIZ);
        C20536115Hg c20536115Hg = this.pushBannerManager;
        PushGuideMessage pushGuideMessage2 = (PushGuideMessage) pair.getFirst();
        BannerStruct bannerStruct2 = (BannerStruct) pair.getSecond();
        if (c20536115Hg.LIZJ() && pushGuideMessage2 != null && bannerStruct2 != null) {
            PushGuideSelection pushGuideSelection = new PushGuideSelection();
            pushGuideSelection.setSelectionType("only_friend");
            C20536115Hg.LIZIZ = new C20536515Hk("", pushGuideSelection, pushGuideMessage2.getGroupId(), pushGuideMessage2.getExtraStr(), bannerStruct2);
        }
    }

    @Subscribe
    public final void onEnableImBannerDismissEvent(C0W2T c0w2t) {
        refreshBanner();
    }

    public final void handleBannerClickOptNormal(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (C20536215Hh.LIZ()) {
            this.pushBannerManager.LJIILIIL(view, getOwner());
        } else {
            handlePushGuideClicked(view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabPushBannerLogicV2(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.layoutManagerApi$delegate = getInjectionAware().LJI(this, LayoutManagerApi.class, null);
        this.appBarLayoutApi$delegate = getInjectionAware().LJI(this, AppBarLayoutApi.class, null);
        this.pushBannerManager = new C20536115Hg();
        this.tabChangeListener = new InterfaceC1866490yYu() { // from class: X.15Hl
            @Override // X.InterfaceC1866490yYu
            public final void onTabChange(String str, String str2) {
                PlatformAbility.LIZIZ.getAwemeMain().h1();
                if (TextUtils.equals("NOTIFICATION", str)) {
                    this.a.refreshBanner();
                    this.a.tryPlayAnim();
                }
            }
        };
        this.userChangeListener = new InterfaceC19389010mb() { // from class: X.15Hm
            @Override // X.InterfaceC19389010mb
            public final String getListenerTag() {
                return "TabPushBannerLogicV2";
            }

            @Override // X.InterfaceC19389010mb
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // X.InterfaceC19389010mb
            public final void onUserLogin(User user) {
                this.a.pushBannerManager.getClass();
                C20536115Hg.LIZIZ = null;
                C20536115Hg.LIZJ = null;
            }

            @Override // X.InterfaceC19389010mb
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                this.a.pushBannerManager.getClass();
                C20536115Hg.LIZIZ = null;
                C20536115Hg.LIZJ = null;
            }

            @Override // X.InterfaceC19389010mb
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                this.a.pushBannerManager.getClass();
                C20536115Hg.LIZIZ = null;
                C20536115Hg.LIZJ = null;
                this.a.refreshBanner();
            }
        };
    }

    public final void handlePushGuideClicked(View view) {
        LinkedHashMap linkedHashMap;
        BannerStruct bannerStruct;
        List<SettingAction> settingActions;
        Intrinsics.checkNotNullParameter(view, "view");
        C20536115Hg c20536115Hg = this.pushBannerManager;
        LifecycleOwner lifecycle = getOwner();
        c20536115Hg.getClass();
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        pushGuideManager.getClass();
        PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ("enter_message_tab_banner");
        if (pushGuideLJIIJ != null) {
            pushGuideLJIIJ.LJ();
        }
        C20536515Hk c20536515HkLIZ = c20536115Hg.LIZ();
        if (c20536515HkLIZ != null && (bannerStruct = c20536515HkLIZ.LJ) != null && (settingActions = bannerStruct.getSettingActions()) != null) {
            linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(settingActions, 10)), 16));
            for (SettingAction settingAction : settingActions) {
                String key = settingAction.getKey();
                if (key == null) {
                    key = "";
                }
                linkedHashMap.put(key, Integer.valueOf(settingAction.getValue()));
            }
        } else {
            linkedHashMap = null;
        }
        PushGuideManager.LJII(pushGuideManager, linkedHashMap);
        PushGuideManager pushGuideManager2 = PushGuideManager.LIZ;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        PushGuideManager.LJIIIIZZ(pushGuideManager2, "enter_message_tab_banner", context, lifecycle, c20536115Hg.LIZ());
        ((Keva) PushBannerFrequencyControl.LIZIZ.getValue()).storeLong("banner_frequency_control", System.currentTimeMillis());
        IMPushBannerManager.LIZ = true;
        PushBannerStructCache.LIZ = false;
        ((Keva) PushBannerStructCache.LIZIZ.getValue()).storeString("banner_struct_cache", "");
        requestToHide();
    }

    private final void startIncentiveTask(String str, Long l) {
        if (str != null && StringUtilKt.isNotNullOrEmpty(str) && l != null) {
            InterfaceC1866530yYy awemePush = PlatformAbility.LIZIZ.getAwemePush();
            l.longValue();
            awemePush.LJI(str);
        }
    }

    public final void handleIncentivePushGuideClicked(View view, String str, Long l) {
        Intrinsics.checkNotNullParameter(view, "view");
        startIncentiveTask(str, l);
        handlePushGuideClicked(view);
    }

    public final void handleBannerClickOptCash(View view, String str, Long l) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (C20536215Hh.LIZ()) {
            startIncentiveTask(str, l);
            this.pushBannerManager.LJIILIIL(view, getOwner());
        } else {
            handleIncentivePushGuideClicked(view, str, l);
        }
    }
}
