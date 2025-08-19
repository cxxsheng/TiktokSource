package com.ss.android.ugc.aweme.im.sdk.chat.rips.topbar.pushbanner.tabview;

import X.C0HDD;
import X.C15HU;
import X.C1709240uTH;
import X.C1740710vI2;
import X.C1747110vSM;
import X.C19908112o8;
import X.C20536515Hk;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPushGuideBannerSettings;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LayoutManagerApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.AppBarLayoutApi;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.IMPushBannerManager;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import com.ss.android.ugc.awemepushapi.PushGuideSelection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes38.dex */
public abstract class BasicPushBannerLogic extends PriorityLogic<C1709240uTH> implements C15HU {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty appBarLayoutApi$delegate;
    public final ReadOnlyProperty layoutManagerApi$delegate;
    public final Map<String, String> mobExt;

    public abstract IMPushBannerManager getPushBannerManager();

    public abstract String getTagKey();

    public abstract void setPushBannerManager(IMPushBannerManager iMPushBannerManager);

    public abstract void setTagKey(String str);

    public boolean tryInflate() {
        return true;
    }

    public final Map<String, String> getMobExt() {
        return this.mobExt;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        requestToHide();
    }

    private final AppBarLayoutApi getAppBarLayoutApi() {
        return (AppBarLayoutApi) this.appBarLayoutApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final LayoutManagerApi getLayoutManagerApi() {
        return (LayoutManagerApi) this.layoutManagerApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        String tagKey = getTagKey();
        pushGuideManager.getClass();
        PushGuideManager.LJI(tagKey);
    }

    @Override // X.C15HU
    public void show() {
        postState(AFLambdaS401S0000000_42.get$arr$(53));
        requestToShow();
    }

    @Override // X.C15HU
    public void showDirect() {
        postState(AFLambdaS401S0000000_42.get$arr$(54));
        requestToShow();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        postState(AFLambdaS401S0000000_42.get$arr$(51));
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        String tagKey = getTagKey();
        pushGuideManager.getClass();
        PushGuideManager.LJI(tagKey);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        postState(new ALambdaS926S0100000_42(this, 268));
        getPushBannerManager().LJIIIIZZ(null);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BasicPushBannerLogic.class, "layoutManagerApi", "getLayoutManagerApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/list/LayoutManagerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(BasicPushBannerLogic.class, "appBarLayoutApi", "getAppBarLayoutApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/sessionheader/AppBarLayoutApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public void handleClickPushGuide() {
        Map<String, Integer> actionMap;
        PushGuideSelection pushGuideSelection;
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        C20536515Hk c20536515HkLIZ = getPushBannerManager().LIZ();
        if (c20536515HkLIZ != null && (pushGuideSelection = c20536515HkLIZ.LIZIZ) != null) {
            actionMap = pushGuideSelection.getActionMap();
        } else {
            actionMap = null;
        }
        PushGuideManager.LJII(pushGuideManager, actionMap);
        C1747110vSM c1747110vSM = new C1747110vSM();
        new ALambdaS926S0100000_42(this, 267);
        c1747110vSM.LIZ = new ALambdaS873S0100000_42(this, 341);
        DefaultIMOpenPushService.LJIILIIL().LJIIIIZZ(c1747110vSM);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void refreshBanner() {
        C1709240uTH c1709240uTH;
        Lazy lazy = ImPushGuideBannerSettings.LIZLLL;
        if (((C19908112o8) lazy.getValue()).LIZIZ() != 1) {
            IMPushBannerManager pushBannerManager = getPushBannerManager();
            PushGuideMessage pushGuideMessageLIZ = ((C19908112o8) lazy.getValue()).LIZ();
            if (pushGuideMessageLIZ == null) {
                pushGuideMessageLIZ = (PushGuideMessage) ImPushGuideBannerSettings.LIZIZ.getValue();
            }
            pushBannerManager.LJIIJ(pushGuideMessageLIZ);
            setState(new ALambdaS926S0100000_42(this, 269));
        }
        IMPushBannerManager pushBannerManager2 = getPushBannerManager();
        pushBannerManager2.getClass();
        if (IMPushBannerManager.LJ(false) && (c1709240uTH = (C1709240uTH) getState()) != null && !c1709240uTH.b) {
            pushBannerManager2.LJIIL(this, getLayoutManagerApi(), getAppBarLayoutApi(), null);
            return;
        }
        C1709240uTH c1709240uTH2 = (C1709240uTH) getState();
        if (c1709240uTH2 == null || !c1709240uTH2.b) {
            return;
        }
        if (!IMPushBannerManager.LIZ && !C0HDD.LIZJ(C1740710vI2.LIZJ())) {
            return;
        }
        setState(AFLambdaS401S0000000_42.get$arr$(52));
        requestToHide();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicPushBannerLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.mobExt = new LinkedHashMap();
        this.layoutManagerApi$delegate = getInjectionAware().LJI(this, LayoutManagerApi.class, null);
        this.appBarLayoutApi$delegate = getInjectionAware().LJI(this, AppBarLayoutApi.class, null);
    }
}
