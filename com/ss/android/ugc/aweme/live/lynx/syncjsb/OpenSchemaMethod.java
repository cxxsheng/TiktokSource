package com.ss.android.ugc.aweme.live.lynx.syncjsb;

import X.AbstractC1510460pIf;
import X.C1510510pIk;
import X.C1FZO;
import X.C934570aJo;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRouter;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class OpenSchemaMethod extends AbstractC1510460pIf {
    @Override // X.AbstractC1510460pIf
    public final String LIZJ() {
        return "openSchema";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenSchemaMethod(String uniqueKey) {
        super(uniqueKey);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
    }

    @Override // X.AbstractC1510460pIf
    public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        final String strLIZLLL = C1510510pIk.LIZLLL(data, "url");
        final int iIntValue = 0;
        if (strLIZLLL != null && strLIZLLL.length() != 0) {
            Integer numLIZIZ = C1510510pIk.LIZIZ("show_live_window_when_open_next_page", data);
            if (numLIZIZ != null) {
                iIntValue = numLIZIZ.intValue();
            }
            final String strLIZLLL2 = C1510510pIk.LIZLLL(data, "show_live_window_request_page");
            if (strLIZLLL2 == null) {
                strLIZLLL2 = "";
            }
            C1FZO.LJII(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.live.lynx.syncjsb.OpenSchemaMethod$handleMethod$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C934570aJo.LIZJ(iIntValue, strLIZLLL2);
                    SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), strLIZLLL).open();
                    return Unit.INSTANCE;
                }
            });
            return AbstractC1510460pIf.LIZLLL(this, null, 3);
        }
        return AbstractC1510460pIf.LIZIZ("url is null or empty");
    }
}
