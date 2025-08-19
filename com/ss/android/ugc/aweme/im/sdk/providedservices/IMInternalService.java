package com.ss.android.ugc.aweme.im.sdk.providedservices;

import X.C10ZF;
import X.C1728540uyP;
import X.C1730050v0q;
import X.C1740710vI2;
import X.C1754050vdY;
import X.C20434714qs;
import X.InterfaceC1079670e5q;
import X.InterfaceC1082580eAX;
import X.InterfaceC1269770j2S;
import X.InterfaceC1449305f6;
import X.InterfaceC1703210uJY;
import X.InterfaceC1737560vCx;
import X.InterfaceC1739030vFK;
import X.InterfaceC1743090vLs;
import X.InterfaceC1849060y6n;
import X.InterfaceC1857100yJl;
import X.InterfaceC1860030yOU;
import X.InterfaceC1863550yUA;
import X.InterfaceC1866630yZ8;
import X.InterfaceC194731110k;
import X.InterfaceC20461314vA;
import X.InterfaceC2246511Cpa;
import X.InterfaceC575780MbN;
import X.InterfaceC821620W4v;
import Y.ARunnableS161S0000000_36;
import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.di.IMServiceEntrance;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.core.AwemeImManager;
import com.ss.android.ugc.aweme.im.sdk.service.ImServiceProvider;
import com.ss.android.ugc.aweme.im.sdk.service.ImXPlanService;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.security.IIMSecurityService;
import com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.im.service.service.IImConversationService;
import com.ss.android.ugc.aweme.im.service.service.IImEmojiService;
import com.ss.android.ugc.aweme.im.service.service.IImGroupService;
import com.ss.android.ugc.aweme.im.service.service.IImInnerPushService;
import com.ss.android.ugc.aweme.im.service.service.IImMessageService;
import com.ss.android.ugc.aweme.im.service.service.IImMiscService;
import com.ss.android.ugc.aweme.im.service.service.IImShareService;
import com.ss.android.ugc.aweme.im.service.service.IImUtilService;
import com.ss.android.ugc.aweme.im.service.service.ILightInteractionService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IMInternalService implements IIMInternalService {
    public static final Companion Companion = new Companion();
    public static IIMInternalService inst;
    public static volatile IMInternalService singletonServiceImplInstanceOfSPI;
    public InterfaceC575780MbN abInterface;
    public IIMMainProxy proxy;

    public static IMInternalService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (IMInternalService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new IMInternalService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @JvmStatic
    public static final IIMInternalService inst() {
        return Companion.inst();
    }

    public final InterfaceC575780MbN getAbInterface() {
        return this.abInterface;
    }

    public final IIMMainProxy getProxy() {
        return this.proxy;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public void ensureIMState() {
        ensureInit(AFLambdaS334S0000000_36.get$arr$(608));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC821620W4v getB2CService() {
        return (InterfaceC821620W4v) ensureInit(AFLambdaS334S0000000_36.get$arr$(604));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IIMContactSelectPanelService getContactSelectPanelService() {
        return (IIMContactSelectPanelService) ensureInit(AFLambdaS334S0000000_36.get$arr$(605));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IImContactService getContactService() {
        return (IImContactService) ensureInit(AFLambdaS334S0000000_36.get$arr$(606));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IImConversationService getConversationService() {
        return (IImConversationService) ensureInit(AFLambdaS334S0000000_36.get$arr$(607));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IImEmojiService getEmojiService() {
        return (IImEmojiService) ensureInit(AFLambdaS332S0000000_34.get$arr$(673));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC2246511Cpa getExperimentService() {
        return (InterfaceC2246511Cpa) ensureInit(new ALambdaS867S0100000_36(this, 689));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC1079670e5q getFeedService() {
        return (InterfaceC1079670e5q) ensureInit(AFLambdaS334S0000000_36.get$arr$(609));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IImGroupService getGroupService() {
        return (IImGroupService) ensureInit(AFLambdaS334S0000000_36.get$arr$(610));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC1863550yUA getImGlobalPlaneService() {
        return (InterfaceC1863550yUA) ensureInit(AFLambdaS334S0000000_36.get$arr$(612));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IImInnerPushService getInnerPushService() {
        return (IImInnerPushService) ensureInit(AFLambdaS334S0000000_36.get$arr$(615));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public ILightInteractionService getInteractionService() {
        return (ILightInteractionService) ensureInit(AFLambdaS334S0000000_36.get$arr$(616));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IImMessageService getMessageService() {
        return (IImMessageService) ensureInit(AFLambdaS334S0000000_36.get$arr$(618));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IImMiscService getMiscService() {
        return (IImMiscService) ensureInit(AFLambdaS334S0000000_36.get$arr$(619));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC1739030vFK getMobService() {
        return (InterfaceC1739030vFK) ensureInit(AFLambdaS334S0000000_36.get$arr$(620));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC1866630yZ8 getMonitorService() {
        return (InterfaceC1866630yZ8) ensureInit(AFLambdaS334S0000000_36.get$arr$(621));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC194731110k getNavBarService() {
        return (InterfaceC194731110k) ensureInit(AFLambdaS334S0000000_36.get$arr$(622));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC1860030yOU getNetMonitorService() {
        return (InterfaceC1860030yOU) ensureInit(AFLambdaS334S0000000_36.get$arr$(623));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC20461314vA getNoticeService() {
        return (InterfaceC20461314vA) ensureInit(AFLambdaS334S0000000_36.get$arr$(624));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC1737560vCx getOuterPushService() {
        return (InterfaceC1737560vCx) ensureInit(AFLambdaS334S0000000_36.get$arr$(625));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC1857100yJl getRecommendFriendService() {
        return (InterfaceC1857100yJl) ensureInit(AFLambdaS334S0000000_36.get$arr$(626));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC1082580eAX getReduceRecommendHelper() {
        return (InterfaceC1082580eAX) ensureInit(AFLambdaS334S0000000_36.get$arr$(627));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC1269770j2S getSessionListService() {
        return (InterfaceC1269770j2S) ensureInit(AFLambdaS334S0000000_36.get$arr$(630));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC1449305f6 getSessionLongClickPopoverService() {
        return (InterfaceC1449305f6) ensureInit(AFLambdaS334S0000000_36.get$arr$(631));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IImShareService getShareService() {
        return (IImShareService) ensureInit(AFLambdaS334S0000000_36.get$arr$(632));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC1743090vLs getSpService() {
        return (InterfaceC1743090vLs) ensureInit(AFLambdaS334S0000000_36.get$arr$(633));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IImUserActiveService getUserActiveStatusService() {
        return (IImUserActiveService) ensureInit(AFLambdaS334S0000000_36.get$arr$(634));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IImUtilService getUtilService() {
        return (IImUtilService) ensureInit(AFLambdaS334S0000000_36.get$arr$(635));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public C10ZF getXPlanService() {
        return (C10ZF) ensureInit(AFLambdaS334S0000000_36.get$arr$(636));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC1849060y6n getXrtcService() {
        return (InterfaceC1849060y6n) ensureInit(AFLambdaS334S0000000_36.get$arr$(637));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public void initInSubThread() {
        ensureInit(AFLambdaS334S0000000_36.get$arr$(614));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public void refreshLoginState() {
        ensureInit(AFLambdaS334S0000000_36.get$arr$(628));
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public void resetLoginState() {
        ensureInit(AFLambdaS332S0000000_34.get$arr$(674));
    }

    public IMInternalService() {
        IImEntranceService iImEntranceServiceLIZ;
        PlatformAbility.LIZIZ.getApplication().LIZLLL();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IImEntranceService.class, false);
        if (serviceFromMap != null) {
            iImEntranceServiceLIZ = (IImEntranceService) serviceFromMap;
        } else {
            iImEntranceServiceLIZ = IMServiceEntrance.LIZ();
        }
        iImEntranceServiceLIZ.init(this);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public boolean canIm() {
        return ((Boolean) ensureInit(AFLambdaS332S0000000_34.get$arr$(672))).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IImEntranceService getImEntranceService() {
        Object objEnsureInit = ensureInit(AFLambdaS334S0000000_36.get$arr$(611));
        Intrinsics.checkNotNullExpressionValue(objEnsureInit, "ensureInit(...)");
        return (IImEntranceService) objEnsureInit;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IIMMainProxy getImMainProxy() {
        Object objEnsureInit = ensureInit(AFLambdaS334S0000000_36.get$arr$(613));
        Intrinsics.checkNotNullExpressionValue(objEnsureInit, "ensureInit(...)");
        return (IIMMainProxy) objEnsureInit;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IIMSecurityService getSecurityService() {
        Object objEnsureInit = ensureInit(AFLambdaS334S0000000_36.get$arr$(629));
        Intrinsics.checkNotNullExpressionValue(objEnsureInit, "ensureInit(...)");
        return (IIMSecurityService) objEnsureInit;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public boolean isImReduction() {
        return ((Boolean) ensureInit(AFLambdaS334S0000000_36.get$arr$(617))).booleanValue();
    }

    /* loaded from: classes21.dex */
    public static final class Companion {
        @JvmStatic
        public final IIMInternalService inst() {
            if (IMInternalService.inst == null) {
                IMInternalService.inst = IMInternalService.createIIMInternalServicebyMonsterPlugin(false);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMService.inst: IMService not initialized: ");
                sb.append(IMInternalService.inst);
                CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            }
            return IMInternalService.inst;
        }
    }

    public final void setAbInterface(InterfaceC575780MbN interfaceC575780MbN) {
        this.abInterface = interfaceC575780MbN;
    }

    public final void setProxy(IIMMainProxy iIMMainProxy) {
        this.proxy = iIMMainProxy;
    }

    public static IIMInternalService createIIMInternalServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMInternalService.class, z);
        if (serviceFromMap != null) {
            return (IIMInternalService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    private final <T> T ensureInit(Function0<? extends T> function0) {
        ensureIMInit(C1740710vI2.LIZIZ());
        return function0.invoke();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public void ensureIMInit(Application application) {
        AwemeImManager awemeImManagerInstance = AwemeImManager.instance();
        IIMMainProxy defaultMainProxy = this.proxy;
        if (!awemeImManagerInstance.LIZIZ) {
            synchronized (awemeImManagerInstance) {
                if (awemeImManagerInstance.LIZIZ) {
                    return;
                }
                awemeImManagerInstance.LIZIZ = true;
                IMModuleTag iMModuleTag = IMModuleTag.INIT;
                IMLog2.LJIIJ(iMModuleTag, "start_init", null);
                try {
                    if (!ToolUtils.isMainProcess(application)) {
                        String curProcessName = ToolUtils.getCurProcessName(application);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("shouldAvoidEntryInit processName: ");
                        sb.append(curProcessName);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        if (StringUtils.isEmpty(curProcessName) || (!curProcessName.contains(":miniapp") && !curProcessName.contains(":minigame"))) {
                            IMLog2.LJIIJ(iMModuleTag, "shouldAvoidEntryInit return true with process: " + ToolUtils.getCurProcessName(application), null);
                            return;
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.co.awe52", "in", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (defaultMainProxy == null) {
                    defaultMainProxy = new DefaultMainProxy();
                }
                awemeImManagerInstance.LIZ = defaultMainProxy;
                application.registerActivityLifecycleCallbacks(C1728540uyP.a);
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                platformAbility.getEventBus().LIZ();
                EventBusWrapper.register(awemeImManagerInstance);
                C1754050vdY.LJ().getClass();
                InterfaceC1703210uJY interfaceC1703210uJYLIZ = C1730050v0q.LIZ();
                long jLJIIJJI = platformAbility.getBusinessCommon().LJIIJJI();
                interfaceC1703210uJYLIZ.getClass();
                C20434714qs.a.LIZIZ(jLJIIJJI);
                ARunnableS161S0000000_36 aRunnableS161S0000000_36 = new ARunnableS161S0000000_36(0);
                if (platformAbility.getTeen().LIZ()) {
                    ThreadUtils.LIZJ(15000L, aRunnableS161S0000000_36);
                } else {
                    aRunnableS161S0000000_36.run();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public void initialize(Application application, IIMMainProxy iIMMainProxy, InterfaceC575780MbN interfaceC575780MbN) {
        int xPlanStyle;
        inst = this;
        this.proxy = iIMMainProxy;
        this.abInterface = interfaceC575780MbN;
        Constants.LIZ = "https://aweme.snssdk.com/aweme/v1/";
        ImXPlanService imXPlanService = (ImXPlanService) ImServiceProvider.LJJI.getValue();
        if (iIMMainProxy != null) {
            xPlanStyle = iIMMainProxy.getXPlanStyle();
        } else {
            xPlanStyle = 0;
        }
        imXPlanService.LIZIZ = xPlanStyle;
    }
}
