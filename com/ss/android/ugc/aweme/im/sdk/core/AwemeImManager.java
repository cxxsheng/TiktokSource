package com.ss.android.ugc.aweme.im.sdk.core;

import X.C0FRW;
import X.C0M7T;
import X.C0M7W;
import X.C1297560jlH;
import X.C1726940uvp;
import X.C1730050v0q;
import X.C1740710vI2;
import X.C1744370vNw;
import X.C1744440vO3;
import X.C1750380vXd;
import X.C1750480vXn;
import X.C1754050vdY;
import X.C1846690y2y;
import X.C1854230yF8;
import X.C1854350yFK;
import X.C1856480yIl;
import X.C1859830yOA;
import X.C20861016dR;
import X.C530050Kjo;
import X.C568800MCl;
import X.CallableC1858270yLe;
import X.InterfaceC21443718pE;
import Y.ARunnableS160S0000000_34;
import android.os.Handler;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.im.core.core.TokenManager;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.abtest.ABIMBizAccountOtherFilterLight;
import com.ss.android.ugc.aweme.im.abtest.ABIMSkyLightBirthdayModifyShow;
import com.ss.android.ugc.aweme.im.abtest.ImActiveOfflineExp;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp;
import com.ss.android.ugc.aweme.im.abtest.ImExceptionMonitorSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus.UserChatStateManager;
import com.ss.android.ugc.aweme.im.business.chat.platform.PlatformConfManager;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.IMStrategyRequestWhenLoginEnable;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.IMStrategyRetryEnable;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileMessageSender;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadManager;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.VideoMsgSender;
import com.ss.android.ugc.aweme.im.monitor.ImExceptionMonitor;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMRelationFilterLight;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImDeleteReportXInstallSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.UserActiveStatusConfigSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.communicationmisc.ImCommunicationMisc;
import com.ss.android.ugc.aweme.im.sdk.group.intimate.IntimateManager;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.module.session.DemoteExpiredSessionHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.expire.SessionExpiredHelper;
import com.ss.android.ugc.aweme.im.sdk.providedservices.BusinessSessionProxyManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.DefaultMainProxy;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusUpdateHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.def.UserActiveReportScene;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.internal.UserActiveStatusReporter;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.internal.UserActiveStatusRepository;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.RelationFetchManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.def.RelationFetchScene;
import com.ss.android.ugc.aweme.im.sdk.setting.IMUserRepositoryAutoCancelSettings;
import com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareVideoTaskManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.bduploader.BDImageUploader;
import com.ss.bduploader.BDObjectUploader;
import com.ss.bduploader.BDVideoUploader;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes31.dex */
public class AwemeImManager {
    public static AwemeImManager LIZLLL;
    public IIMMainProxy LIZ;
    public volatile boolean LIZIZ;
    public ChatPermission LIZJ;

    @Subscribe
    public void onEvent(C1297560jlH c1297560jlH) {
    }

    public AwemeImManager() {
        TraceLog.Companion companion = TraceLog.LJI;
        boolean zLJIIIZ = C1740710vI2.LJIIIZ();
        companion.getClass();
        TraceLog.LJII = zLJIIIZ;
    }

    public IIMMainProxy getProxy() {
        IIMMainProxy iIMMainProxy = this.LIZ;
        if (iIMMainProxy == null) {
            return new DefaultMainProxy();
        }
        return iIMMainProxy;
    }

    public static AwemeImManager instance() {
        if (LIZLLL == null) {
            synchronized (AwemeImManager.class) {
                if (LIZLLL == null) {
                    LIZLLL = new AwemeImManager();
                }
            }
        }
        return LIZLLL;
    }

    public static void LIZIZ() {
        IMUserRepository.LIZ.getClass();
        IMUserRepository.LJIIL().clear();
        IMUserRepository.LJIILIIL().clear();
        if (((Boolean) IMUserRepositoryAutoCancelSettings.LIZ.getValue()).booleanValue()) {
            JobKt__JobKt.cancelChildren$default((Job) IMUserRepository.LJIIJ, (CancellationException) null, 1, (Object) null);
        }
        IMUserRepository.LJIIL.clear();
        ThreadPoolHelper.getIOExecutor().submit(new ARunnableS160S0000000_34(1));
        LightInteractionService.LIZIZ.getClass();
        ((LinkedHashMap) LightInteractionService.LIZLLL).clear();
    }

    public static void LIZ() {
        BDUploadController bDUploadController = UploadManager.LIZJ().LIZ;
        LinkedHashSet<BDImageUploader> linkedHashSet = bDUploadController.LIZ;
        if (linkedHashSet != null) {
            Iterator<BDImageUploader> it = linkedHashSet.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                BDImageUploader next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                BDImageUploader bDImageUploader = next;
                bDImageUploader.setListener(null);
                bDImageUploader.close();
            }
            linkedHashSet.clear();
        }
        LinkedHashSet<InterfaceC21443718pE> linkedHashSet2 = bDUploadController.LIZIZ;
        if (linkedHashSet2 != null) {
            Iterator<InterfaceC21443718pE> it2 = linkedHashSet2.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                InterfaceC21443718pE next2 = it2.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                next2.close();
            }
        }
        LinkedHashSet<BDVideoUploader> linkedHashSet3 = bDUploadController.LIZJ;
        if (linkedHashSet3 != null) {
            Iterator<BDVideoUploader> it3 = linkedHashSet3.iterator();
            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
            while (it3.hasNext()) {
                BDVideoUploader next3 = it3.next();
                Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                BDVideoUploader bDVideoUploader = next3;
                bDVideoUploader.setListener(null);
                bDVideoUploader.close();
            }
            linkedHashSet3.clear();
        }
        for (BDVideoUploader bDVideoUploader2 : bDUploadController.LIZLLL.values()) {
            Intrinsics.checkNotNullExpressionValue(bDVideoUploader2, "next(...)");
            BDVideoUploader bDVideoUploader3 = bDVideoUploader2;
            bDVideoUploader3.setListener(null);
            bDVideoUploader3.close();
        }
        bDUploadController.LIZLLL.clear();
        Collection<BDObjectUploader> collectionValues = bDUploadController.LJ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it4 = collectionValues.iterator();
        while (it4.hasNext()) {
            ((BDObjectUploader) it4.next()).close();
        }
        bDUploadController.LJ.clear();
        C1744440vO3.LJFF.LIZIZ().LIZIZ();
        C1744370vNw.LJII().LIZIZ();
        VideoMsgSender.LJFF.LIZIZ();
    }

    public static void LIZJ() {
        boolean z;
        boolean z2;
        boolean z3;
        Class clsLIZJ;
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        C1854230yF8 c1854230yF8LJIILIIL = UserActiveStatusManager.LJIILIIL();
        if (C1754050vdY.LJ().LIZ.getInt("enable_enterprise_active_by_privacy", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        c1854230yF8LJIILIIL.LIZIZ = z;
        UserActiveStatusManager.LJIILIIL().LIZ = C1754050vdY.LJ().LIZ.getBoolean("enable_active_by_privacy", false);
        C1854230yF8 c1854230yF8LJIILIIL2 = UserActiveStatusManager.LJIILIIL();
        C1854350yFK c1854350yFKLIZ = UserActiveStatusConfigSettings.LIZ();
        c1854230yF8LJIILIIL2.getClass();
        Intrinsics.checkNotNullParameter(c1854350yFKLIZ, "<set-?>");
        c1854230yF8LJIILIIL2.LIZJ = c1854350yFKLIZ;
        UserActiveStatusReporter userActiveStatusReporter = (UserActiveStatusReporter) UserActiveStatusManager.LJIIIZ.getValue();
        C1854230yF8 config = UserActiveStatusManager.LJIILIIL();
        userActiveStatusReporter.getClass();
        Intrinsics.checkNotNullParameter(config, "config");
        boolean zLJ = C568800MCl.LJ();
        IMModuleTag iMModuleTag = IMModuleTag.ACTIVE_STATUS;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshLoginStatus: ");
        sb.append(zLJ);
        sb.append(" config=");
        sb.append(config);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (zLJ) {
            userActiveStatusReporter.a = config.LIZ();
            userActiveStatusReporter.LIZ(UserActiveReportScene.LOGIN);
        } else {
            userActiveStatusReporter.LIZLLL();
        }
        ((UserActiveStatusUpdateHelper) UserActiveStatusManager.LJIIJJI.getValue()).LIZ.clear();
        UserActiveStatusRepository userActiveStatusRepositoryLJIIZILJ = UserActiveStatusManager.LJIIZILJ();
        userActiveStatusRepositoryLJIIZILJ.LIZJ().clear();
        userActiveStatusRepositoryLJIIZILJ.LIZ().clear();
        ((ConcurrentHashMap) userActiveStatusRepositoryLJIIZILJ.LIZLLL.getValue()).clear();
        if (((Boolean) ImActiveOfflineExp.LIZ.getValue()).booleanValue() && UserActiveStatusManager.LJI) {
            ((ConcurrentHashMap) UserActiveStatusManager.LIZIZ.getValue()).clear();
            ((CopyOnWriteArraySet) UserActiveStatusManager.LIZJ.getValue()).clear();
            QmiHandler.removeMessages2((Handler) UserActiveStatusManager.LJ.getValue(), 1);
            UserActiveStatusManager.LIZLLL = false;
        }
        UserChatStateManager.LIZ();
        IMLog.i("reset");
        C530050Kjo.a = null;
        ABIMRelationFilterLight aBIMRelationFilterLight = ABIMRelationFilterLight.LIZ;
        IMLog.LIZIZ("FilterNegativeRelation", "resetFilteredCache");
        EventBusWrapper.unregister(ABIMRelationFilterLight.LIZ);
        ((HashSet) ABIMRelationFilterLight.LIZJ).clear();
        ((HashSet) ABIMRelationFilterLight.LIZLLL).clear();
        ABIMRelationFilterLight.LJ = false;
        C0M7W c0m7w = C0M7T.LIZ;
        if (ImAlbumRefactorExp.LIZ()) {
            C0M7T.LIZ("clear_from_switch_count");
        }
        ABIMBizAccountOtherFilterLight aBIMBizAccountOtherFilterLight = ABIMBizAccountOtherFilterLight.LIZ;
        IMLog.LIZIZ("FilterBusiness", "resetFilteredCache");
        EventBusWrapper.unregister(ABIMBizAccountOtherFilterLight.LIZ);
        ((HashSet) ABIMBizAccountOtherFilterLight.LIZJ).clear();
        ((HashSet) ABIMBizAccountOtherFilterLight.LIZLLL).clear();
        ABIMBizAccountOtherFilterLight.LJ = false;
        if (C568800MCl.LJ()) {
            long jLIZLLL = C568800MCl.LIZLLL();
            if (jLIZLLL != C1754050vdY.LJ().LIZJ.getLong("userid", -1L)) {
                z2 = true;
            } else {
                z2 = false;
            }
            C1754050vdY.LJ().LIZJ.storeLong("userid", jLIZLLL);
            if (z2) {
                LIZIZ();
                RelationFetchManager relationFetchManager = RelationFetchManager.a;
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                if (platformAbility.getAccount().isNewUser()) {
                    RelationFetchManager.h = 1;
                }
                C0FRW.LIZ = false;
                if (!C1754050vdY.LJ().LIZ.getBoolean("db_separate_full_fetch_once", false)) {
                    IMLog.i("RelationFetchManager", "checkFullFetch true, not full once");
                    z3 = true;
                } else {
                    IMLog.i("RelationFetchManager", "checkFullFetch false");
                    z3 = false;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("signalFromLoginUserChanged, fullFetch:");
                sb2.append(z3);
                IMLog.i("RelationFetchManager", StringBuilderCache.release(sb2));
                if (z3) {
                    RelationFetchManager relationFetchManager2 = RelationFetchManager.a;
                    RelationFetchManager.LJFF(relationFetchManager2, RelationFetchScene.COLDUP_FULL, true, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.RelationFetchManager$signalFromLoginUserChanged$1
                        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                        public final int triggerType() {
                            return 1;
                        }
                    }, 4);
                    RelationFetchManager.LJFF(relationFetchManager2, RelationFetchScene.COLDUP_DIFF, false, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.RelationFetchManager$signalFromLoginUserChanged$2
                        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                        public final int triggerType() {
                            return 1;
                        }
                    }, 4);
                } else if (C0FRW.LIZ()) {
                    RelationFetchManager.LJFF(RelationFetchManager.a, RelationFetchScene.COLDUP_FULL, true, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.RelationFetchManager$signalFromLoginUserChanged$3
                        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                        public final int triggerType() {
                            return 1;
                        }
                    }, 4);
                } else {
                    RelationFetchManager.LJFF(RelationFetchManager.a, RelationFetchScene.COLDUP_DIFF, false, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.RelationFetchManager$signalFromLoginUserChanged$4
                        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                        public final int triggerType() {
                            return 1;
                        }
                    }, 4);
                }
                RelationFetchManager.g = null;
                C1846690y2y.LIZIZ.LJIIIZ(true);
                if (((Boolean) IMStrategyRequestWhenLoginEnable.LIZ.getValue()).booleanValue()) {
                    StrategyConfigManager strategyConfigManager = StrategyConfigManager.a;
                    if ((((Number) IMStrategyRetryEnable.LIZ.getValue()).intValue() & 4) > 0) {
                        StrategyConfigManager.LIZ(strategyConfigManager, false, null, false, 0, 15);
                    }
                }
                C1859830yOA c1859830yOALJIIIIZZ = C1859830yOA.LJIIIIZZ();
                c1859830yOALJIIIIZZ.getClass();
                C530050Kjo.LIZ().LIZJ();
                c1859830yOALJIIIIZZ.i.LIZLLL = false;
                SessionCacheManager.LIZ.getClass();
                SessionCacheManager.LIZJ = null;
                SessionCacheManager.LIZLLL = null;
                SessionCacheManager.LIZIZ = null;
                BusinessSessionProxyManager businessSessionProxyManager = BusinessSessionProxyManager.INSTANCE;
                businessSessionProxyManager.registerFlow();
                if (platformAbility.getFlowBiz().LIZ() && (clsLIZJ = platformAbility.getBizSession().LIZJ()) != null) {
                    businessSessionProxyManager.load(0, clsLIZJ);
                }
                LIZ();
                EmojiServiceProxy.get().ee().LIZ();
                if (platformAbility.getPerfOpt().LJIIZILJ().LJIILLIIL()) {
                    MessageConfManager.LJIIJ(null);
                }
                MessageConfManager.LIZLLL = null;
                MessageConfManager.LJ = null;
                PlatformConfManager.LIZ.clear();
                PlatformConfManager.LIZJ.clear();
                PlatformConfManager.LIZIZ.clear();
                IMLog.i("clearCache");
                C1726940uvp.LIZ = null;
                C1726940uvp.LIZIZ = false;
                C1726940uvp.LIZJ();
                ShareGoodContent.shopGuideInfoRecord = null;
                ShareLiveContent.shopGuideInfoRecord = null;
                ImBulletViewContent.shopGuideInfoRecord = null;
                ((LinkedHashMap) IntimateManager.LIZ).clear();
                ImCommunicationMisc.LJ();
                ImExceptionMonitor imExceptionMonitor = ImExceptionMonitor.LIZ;
                if (ImExceptionMonitorSetting.LIZLLL()) {
                    ImExceptionMonitor.LJIIIIZZ = true;
                    ImExceptionMonitor.LJIJI();
                    IMLog2.LJIIJ(IMModuleTag.IM_EXCEPTION_MONITOR, "onUserChange value:" + ABManager.getInstance().getStringValue(true, "im_highly_active_users_tag", 31744, ""), null);
                    ImExceptionMonitor.LJIJJLI();
                }
                ShareVideoTaskManager.LIZ.getClass();
                ShareVideoTaskManager.LIZIZ = null;
                ShareVideoTaskManager.LIZLLL(true);
                GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                IMLog2.LIZ(IMModuleTag.GROUP_PFP, " 更换账号，清理数据", null);
                GroupPFPHelper.c.evictAll();
                GroupPFPHelper.b.clear();
                GroupPFPHelper.d.clear();
                FileMessageSender.LIZ.getClass();
                FileMessageSender.LIZ();
                FileDownloader.LIZ.getClass();
                FileDownloader.LIZJ();
                if (ABIMSkyLightBirthdayModifyShow.LIZ()) {
                    C1750480vXn.LIZ.clear();
                }
            }
            if (!((Boolean) ABImDeleteReportXInstallSetting.LIZ.getValue()).booleanValue()) {
                C1750380vXd.LIZIZ(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.core.AwemeImManager.1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 1;
                    }
                }, C20861016dR.LIZ(C1740710vI2.LIZJ()));
            }
            DemoteExpiredSessionHelper.LIZ(false);
            TopKFriendsManager.LJFF();
            SessionExpiredHelper sessionExpiredHelper = SessionExpiredHelper.a;
            ImTask.callInBackground("SessionExpiredHelper_onLogin", CallableC1858270yLe.a);
            return;
        }
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        c1754050vdYLJ.LIZJ.erase("userid");
        c1754050vdYLJ.LIZJ.erase("token");
        LIZIZ();
        PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
        platformAbility2.getInnerPush().removeAllInnerPushByForce();
        LIZ();
        EmojiServiceProxy.get().ee().LIZ();
        if (platformAbility2.getPerfOpt().LJIIZILJ().LJIILLIIL()) {
            MessageConfManager.LJIIJ(null);
        }
        MessageConfManager.LIZLLL = null;
        MessageConfManager.LJ = null;
        PlatformConfManager.LIZ.clear();
        PlatformConfManager.LIZJ.clear();
        PlatformConfManager.LIZIZ.clear();
        ShareGoodContent.shopGuideInfoRecord = null;
        ShareLiveContent.shopGuideInfoRecord = null;
        ((LinkedHashMap) IntimateManager.LIZ).clear();
        FileMessageSender.LIZ.getClass();
        Map<String, FileMessageSender.Uploader> map = FileMessageSender.LIZIZ;
        synchronized (map) {
            ((LinkedHashMap) map).clear();
        }
        FileDownloader.LIZ.getClass();
        FileDownloader.LIZJ();
        C1846690y2y.LIZIZ.LJIIIZ(false);
    }

    @Subscribe
    public void onTeenageEvent(C1856480yIl c1856480yIl) {
        IMLog2.LJIIJ(IMModuleTag.INIT, "onTeenageEvent", null);
        boolean z = c1856480yIl.LIZ;
        UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
        if (z) {
            UserActiveStatusReporter userActiveStatusReporter = (UserActiveStatusReporter) UserActiveStatusManager.LJIIIZ.getValue();
            userActiveStatusReporter.getClass();
            userActiveStatusReporter.a = new C1854230yF8();
            userActiveStatusReporter.LIZLLL();
            String strLIZJ = C568800MCl.LIZJ();
            Intrinsics.checkNotNullExpressionValue(strLIZJ, "getSecUid(...)");
            UserActiveStatusManager.LIZJ(strLIZJ);
        } else {
            UserActiveStatusManager.LJJIJ("onTeenageEvent", false, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager$switchTeenMode$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 1;
                }
            });
        }
        C1730050v0q.LIZ().getClass();
        SDKManager sDKManager = SDKManager.a;
        if (z) {
            SDKManager.LJIIL();
        } else {
            SDKManager.LJIIIZ("onTeenModeChanged", IMEnum.LoginSdkSource.TEEN_MODE_CHANGE);
        }
        TokenManager tokenManager = TokenManager.r;
        if (z) {
            tokenManager.LJIILIIL("");
            TokenManager.s = 0;
            QmiHandler.removeMessages2(tokenManager, 1);
        } else {
            tokenManager.LJII();
            if (((Boolean) ABImDeleteReportXInstallSetting.LIZ.getValue()).booleanValue()) {
                return;
            }
            C1750380vXd.LIZIZ(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.core.AwemeImManager.2
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 1;
                }
            }, C20861016dR.LIZ(C1740710vI2.LIZJ()));
        }
    }
}
