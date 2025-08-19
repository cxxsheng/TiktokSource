package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C1722740up3;
import X.C1722750up4;
import X.C1723480uqF;
import X.C1723490uqG;
import X.InterfaceC1728110uxi;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.XiaoMiOfflineNotificationManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class OfflineNotificationServiceLogic extends RipsServiceLogic {
    public final BaseOfflineNotificationManager c;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        BaseOfflineNotificationManager baseOfflineNotificationManager = this.c;
        if (baseOfflineNotificationManager != null) {
            QmiHandler.removeCallbacksAndMessages2(baseOfflineNotificationManager.LJI, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfflineNotificationServiceLogic(InterfaceC1728110uxi ripsContext) {
        BaseOfflineNotificationManager c1722750up4;
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        if (RomUtils.isVivoRom()) {
            c1722750up4 = new C1723480uqF();
        } else if (RomUtils.isMiuiRom()) {
            c1722750up4 = new XiaoMiOfflineNotificationManager();
        } else if (RomUtils.isOppoRom()) {
            c1722750up4 = new C1722740up3();
        } else if (RomUtils.isHonorRom()) {
            c1722750up4 = new C1723490uqG();
        } else {
            c1722750up4 = new C1722750up4();
        }
        this.c = c1722750up4;
    }

    public final void LJIILLIIL(long j) {
        BaseOfflineNotificationManager baseOfflineNotificationManager = this.c;
        if (baseOfflineNotificationManager != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("triggerClear delay = ");
            sb.append(j);
            sb.append(" tempQueue.isNotEmpty=");
            sb.append(!baseOfflineNotificationManager.LIZJ.isEmpty());
            IMLog.LIZIZ("OfflineNotificationManager", StringBuilderCache.release(sb));
            if (baseOfflineNotificationManager.LJI()) {
                if (!QmiHandler.hasMessages2(baseOfflineNotificationManager.LJI, 1)) {
                    baseOfflineNotificationManager.LJI.sendEmptyMessageDelayed(1, j);
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis() + j;
                if (jCurrentTimeMillis <= baseOfflineNotificationManager.LJ) {
                    return;
                }
                baseOfflineNotificationManager.LJ = jCurrentTimeMillis;
            }
        }
    }
}
