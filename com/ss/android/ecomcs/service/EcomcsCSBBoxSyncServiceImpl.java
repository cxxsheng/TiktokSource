package com.ss.android.ecomcs.service;

import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.im.core.model.csbbox.CSBConversationUnreadResult;
import com.bytedance.im.core.model.csbbox.CSBMessageModel;
import com.bytedance.keva.Keva;
import com.ss.android.ecomcs.service.api.csb.IEcomcsCSBBoxSyncApi;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class EcomcsCSBBoxSyncServiceImpl implements IEcomcsCSBBoxSyncApi {
    public static volatile EcomcsCSBBoxSyncServiceImpl LIZJ;
    public final Keva LIZ;
    public int LIZIZ;

    public static EcomcsCSBBoxSyncServiceImpl LIZ() {
        if (LIZJ == null) {
            synchronized (EcomcsCSBBoxSyncServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new EcomcsCSBBoxSyncServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    public EcomcsCSBBoxSyncServiceImpl() {
        Keva repo = Keva.getRepo("ecomcs_csbbox_sync_repo");
        this.LIZ = repo;
        this.LIZIZ = repo.getInt("within_days", 14);
    }

    @Override // com.ss.android.ecomcs.service.api.csb.IEcomcsCSBBoxSyncApi
    public final void injectWithinDays(int i) {
        this.LIZIZ = i;
        this.LIZ.storeInt("within_days", i);
    }

    @Override // com.ss.android.ecomcs.service.api.csb.IEcomcsCSBBoxSyncApi
    public final CSBConversationUnreadResult LJIIL(CSBConversationModel conv) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(conv, "conv");
        CSBMessageModel cSBMessageModel = conv.LJIIJJI;
        if (cSBMessageModel != null) {
            long j = cSBMessageModel.LIZLLL;
            Integer numValueOf = Integer.valueOf(this.LIZIZ);
            long jCurrentTimeMillis = System.currentTimeMillis() / 86400000;
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 14;
            }
            if (j / 86400000 < jCurrentTimeMillis - (iIntValue - 1)) {
                return new CSBConversationUnreadResult(0, 0);
            }
        }
        return null;
    }
}
