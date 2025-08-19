package com.ss.android.ugc.aweme.compliance.business.protocolmanage.service;

import X.C21421518le;
import com.bytedance.timon.disclosure_detection_api.IDisclosureDetectionService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class DefaultProtocolManagePassService implements IProtocolManagePassService {
    public static volatile DefaultProtocolManagePassService LIZ;

    public static DefaultProtocolManagePassService LIZ() {
        if (LIZ == null) {
            synchronized (DefaultProtocolManagePassService.class) {
                if (LIZ == null) {
                    LIZ = new DefaultProtocolManagePassService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.compliance.business.protocolmanage.service.IProtocolManagePassService
    public final String getProtocol(String protocolKey) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(protocolKey, "protocolKey");
        IDisclosureDetectionService iDisclosureDetectionService = C21421518le.LIZIZ;
        if (iDisclosureDetectionService == null || (strLIZ = iDisclosureDetectionService.LIZ("1128", protocolKey)) == null) {
            return C21421518le.LIZIZ("1128", protocolKey);
        }
        return strLIZ;
    }
}
