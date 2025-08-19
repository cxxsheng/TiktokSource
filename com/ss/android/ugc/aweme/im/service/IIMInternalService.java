package com.ss.android.ugc.aweme.im.service;

import X.C10ZF;
import X.C1844710xzm;
import X.InterfaceC1079670e5q;
import X.InterfaceC1082580eAX;
import X.InterfaceC1269770j2S;
import X.InterfaceC1449305f6;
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
import android.app.Application;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IImEntranceService;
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
import kotlin.jvm.JvmStatic;

/* loaded from: classes31.dex */
public interface IIMInternalService {
    public static final C1844710xzm Companion = C1844710xzm.LIZ;

    /* renamed from: com.ss.android.ugc.aweme.im.service.IIMInternalService$-CC, reason: invalid class name */
    /* loaded from: classes29.dex */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static IIMInternalService get() {
            IIMInternalService.Companion.getClass();
            return C1844710xzm.LIZ();
        }
    }

    boolean canIm();

    void ensureIMInit(Application application);

    void ensureIMState();

    InterfaceC821620W4v getB2CService();

    IIMContactSelectPanelService getContactSelectPanelService();

    IImContactService getContactService();

    IImConversationService getConversationService();

    IImEmojiService getEmojiService();

    InterfaceC2246511Cpa getExperimentService();

    InterfaceC1079670e5q getFeedService();

    IImGroupService getGroupService();

    IImEntranceService getImEntranceService();

    InterfaceC1863550yUA getImGlobalPlaneService();

    IIMMainProxy getImMainProxy();

    IImInnerPushService getInnerPushService();

    ILightInteractionService getInteractionService();

    IImMessageService getMessageService();

    IImMiscService getMiscService();

    InterfaceC1739030vFK getMobService();

    InterfaceC1866630yZ8 getMonitorService();

    InterfaceC194731110k getNavBarService();

    InterfaceC1860030yOU getNetMonitorService();

    InterfaceC20461314vA getNoticeService();

    InterfaceC1737560vCx getOuterPushService();

    InterfaceC1857100yJl getRecommendFriendService();

    InterfaceC1082580eAX getReduceRecommendHelper();

    IIMSecurityService getSecurityService();

    InterfaceC1269770j2S getSessionListService();

    InterfaceC1449305f6 getSessionLongClickPopoverService();

    IImShareService getShareService();

    InterfaceC1743090vLs getSpService();

    IImUserActiveService getUserActiveStatusService();

    IImUtilService getUtilService();

    C10ZF getXPlanService();

    InterfaceC1849060y6n getXrtcService();

    void initInSubThread();

    void initialize(Application application, IIMMainProxy iIMMainProxy, InterfaceC575780MbN interfaceC575780MbN);

    boolean isImReduction();

    void refreshLoginState();

    void resetLoginState();
}
