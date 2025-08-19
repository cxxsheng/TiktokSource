package com.ss.android.ugc.aweme.task.handler;

import X.C1103980ej3;
import X.InterfaceC1103990ej4;
import com.ss.android.ugc.aweme.task.business.IBizTaskService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class BizTaskServiceImpl implements IBizTaskService {
    public static volatile BizTaskServiceImpl LIZ;

    public static BizTaskServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (BizTaskServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new BizTaskServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.task.business.IBizTaskService
    public final void updateShareButtonTittle(String tittle) {
        UGBizTaskManagerHandler uGBizTaskManagerHandler;
        Intrinsics.checkNotNullParameter(tittle, "tittle");
        InterfaceC1103990ej4 interfaceC1103990ej4LIZ = C1103980ej3.LIZ("biz_task_manager");
        if ((interfaceC1103990ej4LIZ instanceof UGBizTaskManagerHandler) && (uGBizTaskManagerHandler = (UGBizTaskManagerHandler) interfaceC1103990ej4LIZ) != null) {
            uGBizTaskManagerHandler.setShareButtonTittle(tittle);
        }
    }

    @Override // com.ss.android.ugc.aweme.task.business.IBizTaskService
    public final void updateShareExperimentData(String style) {
        UGBizTaskManagerHandler uGBizTaskManagerHandler;
        Intrinsics.checkNotNullParameter(style, "style");
        InterfaceC1103990ej4 interfaceC1103990ej4LIZ = C1103980ej3.LIZ("biz_task_manager");
        if ((interfaceC1103990ej4LIZ instanceof UGBizTaskManagerHandler) && (uGBizTaskManagerHandler = (UGBizTaskManagerHandler) interfaceC1103990ej4LIZ) != null) {
            uGBizTaskManagerHandler.setCoinStyle(style);
        }
    }
}
