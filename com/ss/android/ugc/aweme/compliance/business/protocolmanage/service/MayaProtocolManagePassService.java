package com.ss.android.ugc.aweme.compliance.business.protocolmanage.service;

import X.C21421518le;
import com.bytedance.timon.disclosure_detection_api.IDisclosureDetectionService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class MayaProtocolManagePassService implements IProtocolManagePassService {
    @Override // com.ss.android.ugc.aweme.compliance.business.protocolmanage.service.IProtocolManagePassService
    public String getProtocol(String protocolKey) {
        Intrinsics.checkNotNullParameter(protocolKey, "protocolKey");
        IDisclosureDetectionService iDisclosureDetectionService = C21421518le.LIZIZ;
        if (iDisclosureDetectionService != null) {
            String strLIZ = iDisclosureDetectionService.LIZ("1349", protocolKey);
            if (strLIZ == null) {
                String strLIZ2 = iDisclosureDetectionService.LIZ("1128", protocolKey);
                if (strLIZ2 != null) {
                    return strLIZ2;
                }
            } else {
                return strLIZ;
            }
        }
        return C21421518le.LIZIZ("1349", protocolKey);
    }
}
