package com.ss.android.ugc.aweme.growth_shopping_api;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DefaultTaskPanelServiceImpl implements ITaskPanelService {
    public static volatile DefaultTaskPanelServiceImpl LIZ;

    public static DefaultTaskPanelServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (DefaultTaskPanelServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DefaultTaskPanelServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.ITaskPanelService
    public final void LIZ(Context context, String pageName, String managerKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(managerKey, "managerKey");
    }

    @Override // com.ss.android.ugc.aweme.growth_shopping_api.ITaskPanelService
    public final void LIZIZ(String managerKey) {
        Intrinsics.checkNotNullParameter(managerKey, "managerKey");
    }
}
