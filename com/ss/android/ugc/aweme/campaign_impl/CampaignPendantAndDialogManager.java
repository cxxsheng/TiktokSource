package com.ss.android.ugc.aweme.campaign_impl;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.campaign_api.api.ICampaignPendantAndDialogService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.campaign.log.CampaignLogger;

/* loaded from: classes12.dex */
public final class CampaignPendantAndDialogManager implements ICampaignPendantAndDialogService {
    public static volatile CampaignPendantAndDialogManager LIZ;

    public static CampaignPendantAndDialogManager LIZJ() {
        if (LIZ == null) {
            synchronized (CampaignPendantAndDialogManager.class) {
                if (LIZ == null) {
                    LIZ = new CampaignPendantAndDialogManager();
                }
            }
        }
        return LIZ;
    }

    public static ICampaignPendantAndDialogService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICampaignPendantAndDialogService.class, false);
        if (serviceFromMap != null) {
            return (ICampaignPendantAndDialogService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.campaign_api.api.ICampaignPendantAndDialogService
    public final boolean LIZ() {
        try {
            return !ComplianceServiceProvider.businessService().isGuestMode();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.cam55", "canscam1penanddi", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.d("CampaignPendantAndDialogManager", "Exception when check canShowPendantAndDialog");
            return false;
        }
    }
}
