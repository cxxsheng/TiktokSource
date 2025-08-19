package com.ss.android.ugc.aweme.tools_detail.common;

import X.InterfaceC553750Lgw;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import java.util.HashMap;

/* loaded from: classes12.dex */
public final class ToolsDetailOperatorService implements IDetailPageOperatorService {
    public static volatile ToolsDetailOperatorService LIZ;

    public static ToolsDetailOperatorService LIZIZ() {
        if (LIZ == null) {
            synchronized (ToolsDetailOperatorService.class) {
                if (LIZ == null) {
                    LIZ = new ToolsDetailOperatorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.IDetailPageOperatorService
    public final HashMap<String, InterfaceC553750Lgw> LIZ() {
        return new HashMap<>();
    }
}
