package com.ss.android.ugc.aweme.compliance.business.protocolmanage.service;

import X.C21421518le;
import com.bytedance.timon.disclosure_detection_api.IDisclosureDetectionService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class JingXuanProtocolManagePassService implements IProtocolManagePassService {
    @Override // com.ss.android.ugc.aweme.compliance.business.protocolmanage.service.IProtocolManagePassService
    public String getProtocol(String protocolKey) {
        String strLIZ;
        String strLIZ2;
        Intrinsics.checkNotNullParameter(protocolKey, "protocolKey");
        IDisclosureDetectionService iDisclosureDetectionService = C21421518le.LIZIZ;
        if (iDisclosureDetectionService == null || (strLIZ2 = iDisclosureDetectionService.LIZ("568863", protocolKey)) == null) {
            if (iDisclosureDetectionService == null || (strLIZ = iDisclosureDetectionService.LIZ("1128", protocolKey)) == null) {
                String strLIZIZ = C21421518le.LIZIZ("568863", protocolKey);
                if (strLIZIZ == null) {
                    return C21421518le.LIZIZ("1128", protocolKey);
                }
                return strLIZIZ;
            }
            return strLIZ;
        }
        return strLIZ2;
    }
}
