package com.ss.android.ugc.aweme.im.service;

import X.C05ZV;
import X.InterfaceC1079670e5q;
import X.InterfaceC1121290fAy;
import X.InterfaceC1256860ihd;
import X.InterfaceC1361170lPs;
import X.InterfaceC1621830sCI;
import X.InterfaceC1666040tLb;
import X.InterfaceC1737560vCx;
import X.InterfaceC1739030vFK;
import X.InterfaceC1743090vLs;
import X.InterfaceC1854150yF0;
import X.InterfaceC1863300yTl;
import X.InterfaceC1863530yU8;
import X.InterfaceC1863550yUA;
import X.InterfaceC1863570yUC;
import X.InterfaceC1863700yUP;
import X.InterfaceC1863710yUQ;
import X.InterfaceC194731110k;
import X.InterfaceC20461314vA;
import X.InterfaceC21593319Vw;
import X.InterfaceC2246511Cpa;
import X.InterfaceC559380Lq1;
import X.InterfaceC770902sy;
import X.InterfaceC821540W4n;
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
import com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService;
import com.ss.android.ugc.aweme.im.service.service.IIMExternalStreakService;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.im.service.service.IImConversationService;
import com.ss.android.ugc.aweme.im.service.service.IImGroupService;
import com.ss.android.ugc.aweme.im.service.service.IImInnerPushService;
import com.ss.android.ugc.aweme.im.service.service.IImJsbService;
import com.ss.android.ugc.aweme.im.service.service.IImMessageService;
import com.ss.android.ugc.aweme.im.service.service.IImMiscService;
import com.ss.android.ugc.aweme.im.service.service.IImShareService;
import com.ss.android.ugc.aweme.im.service.service.IImUtilService;
import com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService;

/* loaded from: classes31.dex */
public interface IIMService extends IIMInternalService {
    IExternalSTService getAIGroupPhotoService();

    C05ZV getAwemeDetailService();

    InterfaceC1621830sCI getConsultMsgService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    IExternalContactSelectPanelService getContactSelectPanelService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    /* bridge */ /* synthetic */ IIMContactSelectPanelService getContactSelectPanelService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    IExternalContactService getContactService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    /* bridge */ /* synthetic */ IImContactService getContactService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    IExternalConversationService getConversationService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    /* bridge */ /* synthetic */ IImConversationService getConversationService();

    IIMCoreService getCoreService();

    InterfaceC1121290fAy getCreatorFeedbackService();

    InterfaceC1863700yUP getExceptionMonitorService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    /* bridge */ /* synthetic */ InterfaceC2246511Cpa getExperimentService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    IExternalExperimentService getExperimentService();

    InterfaceC1361170lPs getF2fService();

    InterfaceC1666040tLb getFeedExtensionService();

    InterfaceC21593319Vw getFeedPushGuideService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    /* bridge */ /* synthetic */ InterfaceC1079670e5q getFeedService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    InterfaceC1854150yF0 getFeedService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    IExternalGroupService getGroupService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    /* bridge */ /* synthetic */ IImGroupService getGroupService();

    InterfaceC1863710yUQ getHuoLongGuoService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    InterfaceC1863530yU8 getImGlobalPlaneService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    /* bridge */ /* synthetic */ InterfaceC1863550yUA getImGlobalPlaneService();

    IExternalLogService getImLogService();

    IExternalVideoEditorConfigService getImVideoEditorConfigService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    IExternalInnerPushService getInnerPushService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    /* bridge */ /* synthetic */ IImInnerPushService getInnerPushService();

    IImJsbService getJsbService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    IExternalMessageService getMessageService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    /* bridge */ /* synthetic */ IImMessageService getMessageService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    IExternalMiscService getMiscService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    /* bridge */ /* synthetic */ IImMiscService getMiscService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    /* bridge */ /* synthetic */ InterfaceC1739030vFK getMobService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    InterfaceC1863300yTl getMobService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    InterfaceC194731110k getNavBarService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    InterfaceC20461314vA getNoticeService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    /* bridge */ /* synthetic */ InterfaceC1737560vCx getOuterPushService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    InterfaceC1863570yUC getOuterPushService();

    InterfaceC1256860ihd getPerformanceService();

    InterfaceC559380Lq1 getReplyInputService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    IIMSecurityService getSecurityService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    IExternalShareService getShareService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    /* bridge */ /* synthetic */ IImShareService getShareService();

    IImPublishShareService getShootPublishShare();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    InterfaceC821540W4n getSpService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    /* bridge */ /* synthetic */ InterfaceC1743090vLs getSpService();

    IIMExternalStreakService getStreakService();

    InterfaceC770902sy getTickleService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    IExternalUtilService getUtilService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    /* bridge */ /* synthetic */ IImUtilService getUtilService();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    void initInSubThread();

    @Override // com.ss.android.ugc.aweme.im.service.IIMInternalService
    boolean isImReduction();
}
