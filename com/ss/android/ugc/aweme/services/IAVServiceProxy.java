package com.ss.android.ugc.aweme.services;

import X.C0RIK;
import X.C0S9E;
import X.C0SIU;
import X.C0TLO;
import X.C1A0W;
import X.C1DR2;
import X.InterfaceC23585095w;
import X.InterfaceC433220Gs1;
import X.InterfaceC497700JWz;
import X.InterfaceC524570Kay;
import X.InterfaceC533430KpG;
import X.InterfaceC688470Qsk;
import X.InterfaceC693430R1u;
import X.InterfaceC694970R7s;
import X.InterfaceC695350R9e;
import X.InterfaceC699520RPf;
import X.InterfaceC702730Rae;
import X.InterfaceC751640TTr;
import X.InterfaceC758920Tj5;
import X.InterfaceC763110Tpq;
import X.InterfaceC765040Tsx;
import X.InterfaceC765050Tsy;
import X.InterfaceC765180TtB;
import X.InterfaceC765190TtC;
import X.InterfaceC765220TtF;
import X.InterfaceC765230TtG;
import X.InterfaceC765240TtH;
import X.InterfaceC765250TtI;
import X.InterfaceC769990U2g;
import com.ss.android.ugc.aweme.port.in.IABTestService;
import com.ss.android.ugc.aweme.port.in.IHashTagService;
import com.ss.android.ugc.aweme.port.in.ILocationService;
import com.ss.android.ugc.aweme.port.in.IPoiService;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import com.ss.android.ugc.aweme.port.in.ISchedulerService;
import com.ss.android.ugc.aweme.services.composer.IMainComposerService;
import com.ss.android.ugc.aweme.services.superentrance.ISuperEntrancePrivacyService;

/* loaded from: classes11.dex */
public interface IAVServiceProxy extends IFoundationAVServiceProxy {
    @Override // com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy
    /* bridge */ /* synthetic */ InterfaceC695350R9e getABService();

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy
    IABTestService getABService();

    C0TLO getAVConverter();

    InterfaceC23585095w getAppUpdateService();

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy
    InterfaceC765180TtB getApplicationService();

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy
    /* bridge */ /* synthetic */ InterfaceC765240TtH getApplicationService();

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy
    InterfaceC765190TtC getBridgeService();

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy
    /* bridge */ /* synthetic */ InterfaceC765250TtI getBridgeService();

    InterfaceC751640TTr getBusinessGoodsService();

    InterfaceC693430R1u getChooseFileService();

    InterfaceC497700JWz getCommerceService();

    InterfaceC533430KpG getCookieService();

    InterfaceC769990U2g getDmtChallengeService();

    IHashTagService getHashTagService();

    InterfaceC688470Qsk getLiveService();

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy
    /* bridge */ /* synthetic */ C1A0W getLocationService();

    @Override // com.ss.android.ugc.aweme.services.IFoundationAVServiceProxy
    ILocationService getLocationService();

    C0SIU getMainAwemeService();

    C0RIK getMainEnterRecordService();

    InterfaceC433220Gs1 getMiniAppService();

    C1DR2 getMusicService();

    InterfaceC763110Tpq getNationalTaskService();

    InterfaceC702730Rae getPerformanceService();

    IPoiService getPoiService();

    IPublishService getPublishService();

    ISchedulerService getSchedulerService();

    InterfaceC765040Tsx getSettingService();

    IMainComposerService getShareDependService();

    C0S9E getSpService();

    InterfaceC765230TtG getSpringDowngradeService();

    InterfaceC699520RPf getStickerToFeedService();

    InterfaceC524570Kay getStoryPublishService();

    InterfaceC758920Tj5 getSummonFriendService();

    InterfaceC765050Tsy getToolsComponentService();

    InterfaceC765220TtF getWikiService();

    ISuperEntrancePrivacyService superEntrancePrivacyService();

    InterfaceC694970R7s xRtcSDKAbilityService();
}
