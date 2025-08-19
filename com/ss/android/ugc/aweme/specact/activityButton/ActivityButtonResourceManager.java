package com.ss.android.ugc.aweme.specact.activityButton;

import X.C1067860dmn;
import X.C21643319gK;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes40.dex */
public final class ActivityButtonResourceManager implements IActivityButtonResourceManager {
    public static volatile ActivityButtonResourceManager LIZJ;
    public C1067860dmn LIZ;
    public C21643319gK[] LIZIZ;

    public static ActivityButtonResourceManager LIZIZ() {
        if (LIZJ == null) {
            synchronized (ActivityButtonResourceManager.class) {
                if (LIZJ == null) {
                    LIZJ = new ActivityButtonResourceManager();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.specact.activityButton.IActivityButtonResourceManager
    public final void onSettingsCallback(C21643319gK[] c21643319gKArr) {
        this.LIZIZ = c21643319gKArr;
    }

    @Override // com.ss.android.ugc.aweme.specact.activityButton.IActivityButtonResourceManager
    public final void storeClickedState(String activityId) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Lazy lazy = ActivityButtonStorage.LIZ;
        Keva keva = (Keva) ActivityButtonStorage.LIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(activityId);
        sb.append('_');
        sb.append(AccountProxyService.userService().getCurUserId());
        keva.storeBoolean(StringBuilderCache.release(sb), true);
    }

    public final boolean LIZ(C21643319gK c21643319gK) {
        boolean z;
        String strLIZIZ;
        C1067860dmn[] c1067860dmnArrLIZJ;
        int iIntValue;
        String strLIZ = c21643319gK.LIZ();
        if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
            z = false;
        } else {
            z = true;
        }
        if (!z && (strLIZIZ = c21643319gK.LIZIZ()) != null && !StringsKt__StringsKt.isBlank(strLIZIZ) && (c1067860dmnArrLIZJ = c21643319gK.LIZJ()) != null && c1067860dmnArrLIZJ.length != 0) {
            Lazy lazy = ActivityButtonStorage.LIZ;
            String activityId = c21643319gK.LIZ();
            Intrinsics.checkNotNull(activityId);
            Intrinsics.checkNotNullParameter(activityId, "activityId");
            Keva keva = (Keva) ActivityButtonStorage.LIZ.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(activityId);
            sb.append('_');
            sb.append(AccountProxyService.userService().getCurUserId());
            if (!keva.getBoolean(StringBuilderCache.release(sb), false)) {
                long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
                C1067860dmn[] c1067860dmnArrLIZJ2 = c21643319gK.LIZJ();
                if (c1067860dmnArrLIZJ2 != null) {
                    for (C1067860dmn c1067860dmn : c1067860dmnArrLIZJ2) {
                        long jLIZJ = c1067860dmn.LIZJ();
                        long jLIZ = c1067860dmn.LIZ();
                        Integer numLIZLLL = c21643319gK.LIZLLL();
                        if (numLIZLLL != null) {
                            iIntValue = numLIZLLL.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        long j = (iIntValue / 1000) + serverTime;
                        if (jLIZJ <= j && j <= jLIZ) {
                            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("checkValid() —> 找到要展示的ButtonData: ");
                            sb2.append(c1067860dmn);
                            campaignLogger.i("ActivityButton", StringBuilderCache.release(sb2));
                            this.LIZ = c1067860dmn;
                            return true;
                        }
                    }
                }
                CampaignLogger.INSTANCE.i("ActivityButton", "checkValid() —> 没有找到要展示的ButtonData");
                this.LIZ = null;
                return false;
            }
        }
        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("活动Button不展示: activityId = ");
        sb3.append(c21643319gK.LIZ());
        sb3.append(", activityType = ");
        sb3.append(c21643319gK.LIZIZ());
        sb3.append(", buttonData = ");
        sb3.append(c21643319gK.LIZJ());
        sb3.append(", 是否已经点击过: ");
        Lazy lazy2 = ActivityButtonStorage.LIZ;
        String strLIZ2 = c21643319gK.LIZ();
        if (strLIZ2 == null) {
            strLIZ2 = "";
        }
        Keva keva2 = (Keva) ActivityButtonStorage.LIZ.getValue();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strLIZ2);
        sb4.append('_');
        sb4.append(AccountProxyService.userService().getCurUserId());
        sb3.append(keva2.getBoolean(StringBuilderCache.release(sb4), false));
        campaignLogger2.i("ActivityButton", StringBuilderCache.release(sb3));
        return false;
    }

    @Override // com.ss.android.ugc.aweme.specact.activityButton.IActivityButtonResourceManager
    public final C1067860dmn getShouldShowButtonData(String activityTag, String activityType) {
        Intrinsics.checkNotNullParameter(activityTag, "activityTag");
        Intrinsics.checkNotNullParameter(activityType, "activityType");
        C21643319gK curActivityButtonSettings = getCurActivityButtonSettings(activityTag, activityType);
        if (curActivityButtonSettings != null && LIZ(curActivityButtonSettings)) {
            return this.LIZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.specact.activityButton.IActivityButtonResourceManager
    public final boolean shouldShowActivityButton(String activityTag, String activityType) {
        Intrinsics.checkNotNullParameter(activityTag, "activityTag");
        Intrinsics.checkNotNullParameter(activityType, "activityType");
        if (getCurActivityButtonSettings(activityTag, activityType) != null && getShouldShowButtonData(activityTag, activityType) != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.specact.activityButton.IActivityButtonResourceManager
    public final C21643319gK getCurActivityButtonSettings(String activityTag, String activityType) {
        Intrinsics.checkNotNullParameter(activityTag, "activityTag");
        Intrinsics.checkNotNullParameter(activityType, "activityType");
        C21643319gK[] c21643319gKArr = this.LIZIZ;
        C21643319gK c21643319gK = null;
        if (c21643319gKArr != null) {
            ArrayList arrayList = new ArrayList();
            for (C21643319gK c21643319gK2 : c21643319gKArr) {
                if (Intrinsics.areEqual(c21643319gK2.LIZ(), activityTag) && Intrinsics.areEqual(c21643319gK2.LIZIZ(), activityType)) {
                    arrayList.add(c21643319gK2);
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (LIZ((C21643319gK) next)) {
                    c21643319gK = next;
                    break;
                }
            }
            c21643319gK = c21643319gK;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前活动button的配置: ");
        sb.append(c21643319gK);
        campaignLogger.i("ActivityButton", StringBuilderCache.release(sb));
        return c21643319gK;
    }
}
