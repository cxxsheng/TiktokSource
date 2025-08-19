package com.bytedance.bdp.app.miniapp.apiimpl.checkers;

import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.miniapp.page.MiniAppViewService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class JsbSafeChecker {
    public static List<String> LIZIZ;
    public static List<String> LIZJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(39));

    public final BdpMiniAppService LIZ() {
        return (BdpMiniAppService) this.LIZ.getValue();
    }

    public static final class Companion {
        public static void LIZ(SchemaInfo schemaInfo) {
            Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
            BdpPool.executeQuickly(new ALambdaS842S0100000_11(schemaInfo, 27));
        }
    }

    public static String LIZIZ(BdpAppContext bdpAppContext) {
        String currentPagePath = ((MiniAppViewService) bdpAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPagePath();
        if (currentPagePath == null) {
            return "";
        }
        return currentPagePath;
    }
}
