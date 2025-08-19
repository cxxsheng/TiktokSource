package com.ss.android.ugc.aweme.im.sdk.providedservices;

import X.C05ZV;
import X.C0MHG;
import X.C0W60;
import X.C1082170e9s;
import X.C10ZF;
import X.C154M;
import X.C1846680y2x;
import X.C1848180y5N;
import X.C1853880yEZ;
import X.C1860020yOT;
import X.C1860830yPm;
import X.C1863380yTt;
import X.C1863610yUG;
import X.C1863650yUK;
import X.C20639715iq;
import X.C20640315iw;
import X.C21444818pP;
import X.C2246051Coq;
import X.C2247391Cr0;
import X.InterfaceC1082580eAX;
import X.InterfaceC1121290fAy;
import X.InterfaceC1256860ihd;
import X.InterfaceC1269770j2S;
import X.InterfaceC1361170lPs;
import X.InterfaceC1449305f6;
import X.InterfaceC1621830sCI;
import X.InterfaceC1666040tLb;
import X.InterfaceC1849060y6n;
import X.InterfaceC1854150yF0;
import X.InterfaceC1857100yJl;
import X.InterfaceC1860030yOU;
import X.InterfaceC1863300yTl;
import X.InterfaceC1863530yU8;
import X.InterfaceC1863570yUC;
import X.InterfaceC1863700yUP;
import X.InterfaceC1863710yUQ;
import X.InterfaceC1866630yZ8;
import X.InterfaceC194731110k;
import X.InterfaceC20461314vA;
import X.InterfaceC21593319Vw;
import X.InterfaceC559380Lq1;
import X.InterfaceC575780MbN;
import X.InterfaceC770902sy;
import X.InterfaceC821540W4n;
import X.InterfaceC821620W4v;
import android.app.Application;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.im.platform.ImLogServiceImpl;
import com.im.platform.aweme.editor.ImVideoEditorConfigService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.di.IMServiceEntrance;
import com.ss.android.ugc.aweme.fund.redpacket.service.IRedPacketUtilService;
import com.ss.android.ugc.aweme.fund.redpacket.service.RedPacketUtilService;
import com.ss.android.ugc.aweme.im.bridge.ShareAwemeIMMethod;
import com.ss.android.ugc.aweme.im.sdk.core.AwemeImManager;
import com.ss.android.ugc.aweme.im.sdk.service.FeedPushGuideServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.service.ImAwemeDetailService;
import com.ss.android.ugc.aweme.im.sdk.service.ImContactSelectPanelServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.service.ImF2fServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.service.ImGroupServiceExtImpl;
import com.ss.android.ugc.aweme.im.sdk.service.ImStreakExternalServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.service.PublishImShare;
import com.ss.android.ugc.aweme.im.security.service.IMSecurityService;
import com.ss.android.ugc.aweme.im.service.IIMCoreService;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.model.OldJsbSwitcherConfig;
import com.ss.android.ugc.aweme.im.service.security.IIMSecurityService;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactSelectPanelService;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.im.service.service.IExternalGroupService;
import com.ss.android.ugc.aweme.im.service.service.IExternalInnerPushService;
import com.ss.android.ugc.aweme.im.service.service.IExternalLogService;
import com.ss.android.ugc.aweme.im.service.service.IExternalMessageService;
import com.ss.android.ugc.aweme.im.service.service.IExternalMiscService;
import com.ss.android.ugc.aweme.im.service.service.IExternalSTService;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.service.service.IExternalUtilService;
import com.ss.android.ugc.aweme.im.service.service.IExternalVideoEditorConfigService;
import com.ss.android.ugc.aweme.im.service.service.IIMExternalStreakService;
import com.ss.android.ugc.aweme.im.service.service.IImEmojiService;
import com.ss.android.ugc.aweme.im.service.service.IImJsbService;
import com.ss.android.ugc.aweme.im.service.service.ILightInteractionService;
import com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.life_service.im.ILifeServiceImService;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes31.dex */
public class ExternalIMServiceImpl implements IIMService {
    public static volatile ExternalIMServiceImpl singletonServiceImplInstanceOfSPI;
    public final IIMInternalService delegate = IMInternalService.createIIMInternalServicebyMonsterPlugin(false);

    public static ExternalIMServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (ExternalIMServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new ExternalIMServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService
    public InterfaceC1666040tLb getFeedExtensionService() {
        return new InterfaceC1666040tLb() { // from class: X.0yTv
        };
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService
    public IExternalSTService getAIGroupPhotoService() {
        ensureInit();
        return C0MHG.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService
    public C05ZV getAwemeDetailService() {
        ensureInit();
        return ImAwemeDetailService.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService
    public InterfaceC1621830sCI getConsultMsgService() {
        ensureInit();
        return new InterfaceC1621830sCI() { // from class: X.0yTx
        };
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService
    public InterfaceC1121290fAy getCreatorFeedbackService() {
        ensureInit();
        return new InterfaceC1121290fAy() { // from class: X.0yTy
        };
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService
    public InterfaceC1863700yUP getExceptionMonitorService() {
        ensureInit();
        return new InterfaceC1863700yUP() { // from class: X.0yTz
        };
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService
    public InterfaceC1361170lPs getF2fService() {
        ensureInit();
        return ImF2fServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService
    public InterfaceC21593319Vw getFeedPushGuideService() {
        ensureInit();
        return FeedPushGuideServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService
    public InterfaceC1863710yUQ getHuoLongGuoService() {
        ensureInit();
        return C154M.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService
    public IImJsbService getJsbService() {
        ensureInit();
        return new IImJsbService() { // from class: X.16LI
            @Override // com.ss.android.ugc.aweme.im.service.service.IImJsbService
            public final OldJsbSwitcherConfig oldJSBSwitcher() {
                return new OldJsbSwitcherConfig();
            }

            @Override // com.ss.android.ugc.aweme.im.service.service.IImJsbService
            public final List<Class<? extends IDLXBridgeMethod>> registerImModuleXBridge() {
                List<Class<? extends IDLXBridgeMethod>> listEmptyList;
                IMLog.i("register im x-bridge");
                IRedPacketUtilService iRedPacketUtilServiceLIZ = RedPacketUtilService.LIZ();
                if (iRedPacketUtilServiceLIZ != null) {
                    iRedPacketUtilServiceLIZ.registerLiveXBridge();
                }
                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C16BU.class, ShareAwemeIMMethod.class, C20857816cv.class, C1492160op9.class, C20861616dX.class, C1123760fEx.class, C1123720fEt.class, C16LJ.class, C1842820xwj.class, C1844840xzz.class, C1848950y6c.class, C1318550kJ8.class, C21313118Mc.class, C1492200opD.class, C20859216d9.class, C20853316cC.class, C528280Kgx.class, C1844870y02.class, C1124430fG2.class, C20860416dL.class});
                ILifeServiceImService iLifeServiceImService = (ILifeServiceImService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ILifeServiceImService.class));
                if (iLifeServiceImService == null || (listEmptyList = iLifeServiceImService.getIDLXBridgeMethods()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                return CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) listListOf, (Iterable) listEmptyList), (Iterable) C20553215Nv.LIZIZ.LJIJJLI().LJIIIIZZ());
            }

            @Override // com.ss.android.ugc.aweme.im.service.service.IImJsbService
            public final void jsbMonitor(String jsbName, String str, int i, String str2, String str3, long j) {
                Intrinsics.checkNotNullParameter(jsbName, "jsbName");
                C553401yz.LIZ(i, jsbName, j, str, str2, str3);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService, com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC194731110k getNavBarService() {
        ensureInit();
        return C1860020yOT.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService
    public InterfaceC1256860ihd getPerformanceService() {
        ensureInit();
        return new InterfaceC1256860ihd() { // from class: X.0yTu
        };
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService
    public InterfaceC559380Lq1 getReplyInputService() {
        ensureInit();
        return new InterfaceC559380Lq1() { // from class: X.0yTw
        };
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService
    public IImPublishShareService getShootPublishShare() {
        ensureInit();
        return PublishImShare.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService
    public IIMExternalStreakService getStreakService() {
        ensureInit();
        return ImStreakExternalServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService
    public InterfaceC770902sy getTickleService() {
        ensureInit();
        return C0W60.LIZ;
    }

    private void ensureInit() {
        this.delegate.ensureIMInit(ApplicationHolder.getApplication());
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public boolean canIm() {
        ensureInit();
        return this.delegate.canIm();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public void ensureIMState() {
        ensureInit();
        this.delegate.ensureIMState();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC821620W4v getB2CService() {
        ensureInit();
        return this.delegate.getB2CService();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService, com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IExternalContactSelectPanelService getContactSelectPanelService() {
        ensureInit();
        return ImContactSelectPanelServiceImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService, com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IExternalContactService getContactService() {
        ensureInit();
        return C1082170e9s.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService, com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IExternalConversationService getConversationService() {
        ensureInit();
        return C1860830yPm.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService
    public IIMCoreService getCoreService() {
        ensureInit();
        return IMCoreService.createIIMCoreServicebyMonsterPlugin(false);
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IImEmojiService getEmojiService() {
        ensureInit();
        return this.delegate.getEmojiService();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService, com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IExternalExperimentService getExperimentService() {
        ensureInit();
        C1863650yUK c1863650yUK = C1863650yUK.LIZJ;
        return C1863650yUK.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService, com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC1854150yF0 getFeedService() {
        ensureInit();
        return C1853880yEZ.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService, com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IExternalGroupService getGroupService() {
        ensureInit();
        return ImGroupServiceExtImpl.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService, com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC1863530yU8 getImGlobalPlaneService() {
        ensureInit();
        return C20639715iq.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IIMMainProxy getImMainProxy() {
        ensureInit();
        return this.delegate.getImMainProxy();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService, com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IExternalInnerPushService getInnerPushService() {
        ensureInit();
        return C2246051Coq.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public ILightInteractionService getInteractionService() {
        ensureInit();
        return this.delegate.getInteractionService();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService, com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IExternalMessageService getMessageService() {
        ensureInit();
        return C21444818pP.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService, com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IExternalMiscService getMiscService() {
        ensureInit();
        return C2247391Cr0.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService, com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC1863300yTl getMobService() {
        ensureInit();
        return C20640315iw.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC1866630yZ8 getMonitorService() {
        ensureInit();
        return this.delegate.getMonitorService();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC1860030yOU getNetMonitorService() {
        ensureInit();
        return this.delegate.getNetMonitorService();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService, com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC20461314vA getNoticeService() {
        ensureInit();
        return this.delegate.getNoticeService();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService, com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC1863570yUC getOuterPushService() {
        ensureInit();
        return C1863380yTt.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC1857100yJl getRecommendFriendService() {
        ensureInit();
        return this.delegate.getRecommendFriendService();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC1082580eAX getReduceRecommendHelper() {
        ensureInit();
        return this.delegate.getReduceRecommendHelper();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC1269770j2S getSessionListService() {
        ensureInit();
        return this.delegate.getSessionListService();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC1449305f6 getSessionLongClickPopoverService() {
        ensureInit();
        return this.delegate.getSessionLongClickPopoverService();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService, com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IExternalShareService getShareService() {
        ensureInit();
        return C1846680y2x.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService, com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC821540W4n getSpService() {
        ensureInit();
        return C1848180y5N.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IImUserActiveService getUserActiveStatusService() {
        ensureInit();
        return this.delegate.getUserActiveStatusService();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService, com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IExternalUtilService getUtilService() {
        ensureInit();
        return C1863610yUG.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public C10ZF getXPlanService() {
        ensureInit();
        return this.delegate.getXPlanService();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public InterfaceC1849060y6n getXrtcService() {
        ensureInit();
        return this.delegate.getXrtcService();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService, com.ss.android.ugc.aweme.im.service.IIMInternalService
    public void initInSubThread() {
        ensureInit();
        AwemeImManager.instance().getClass();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService, com.ss.android.ugc.aweme.im.service.IIMInternalService
    public boolean isImReduction() {
        ensureInit();
        return this.delegate.isImReduction();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public void refreshLoginState() {
        ensureInit();
        this.delegate.refreshLoginState();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public void resetLoginState() {
        ensureInit();
        this.delegate.resetLoginState();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IImEntranceService getImEntranceService() {
        ensureInit();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IImEntranceService.class, false);
        if (serviceFromMap != null) {
            return (IImEntranceService) serviceFromMap;
        }
        return IMServiceEntrance.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService
    public IExternalLogService getImLogService() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IExternalLogService.class, false);
        if (serviceFromMap != null) {
            return (IExternalLogService) serviceFromMap;
        }
        return ImLogServiceImpl.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService
    public IExternalVideoEditorConfigService getImVideoEditorConfigService() {
        ensureInit();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IExternalVideoEditorConfigService.class, false);
        if (serviceFromMap != null) {
            return (IExternalVideoEditorConfigService) serviceFromMap;
        }
        return ImVideoEditorConfigService.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMService, com.ss.android.ugc.aweme.im.service.IIMInternalService
    public IIMSecurityService getSecurityService() {
        ensureInit();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMSecurityService.class, false);
        if (serviceFromMap != null) {
            return (IIMSecurityService) serviceFromMap;
        }
        return IMSecurityService.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public void ensureIMInit(Application application) {
        this.delegate.ensureIMInit(application);
    }

    public static IIMService createIIMServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMService.class, z);
        if (serviceFromMap != null) {
            return (IIMService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    public void initialize(Application application, IIMMainProxy iIMMainProxy, InterfaceC575780MbN interfaceC575780MbN) {
        this.delegate.initialize(application, iIMMainProxy, interfaceC575780MbN);
    }
}
