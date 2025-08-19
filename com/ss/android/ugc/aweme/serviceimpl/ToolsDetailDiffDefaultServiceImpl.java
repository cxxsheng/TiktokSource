package com.ss.android.ugc.aweme.serviceimpl;

import X.C1338740kph;

/* loaded from: classes22.dex */
public final class ToolsDetailDiffDefaultServiceImpl implements ToolsDetailDiffService {
    public static volatile ToolsDetailDiffDefaultServiceImpl LIZIZ;
    public final C1338740kph LIZ = C1338740kph.LIZ;

    public static ToolsDetailDiffDefaultServiceImpl LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ToolsDetailDiffDefaultServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ToolsDetailDiffDefaultServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.serviceimpl.ToolsDetailDiffService
    public final C1338740kph LIZ() {
        return this.LIZ;
    }
}
