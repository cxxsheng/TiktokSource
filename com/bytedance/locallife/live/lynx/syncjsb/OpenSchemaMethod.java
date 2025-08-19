package com.bytedance.locallife.live.lynx.syncjsb;

import X.AbstractC1511000pJX;
import X.C1511100pJh;
import X.C2321321Fmx;
import X.C2340571Gcu;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class OpenSchemaMethod extends AbstractC1511000pJX {
    @Override // X.AbstractC1511000pJX
    public final String LIZJ() {
        return "openSchema";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenSchemaMethod(String uniqueKey) {
        super(uniqueKey);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
    }

    @Override // X.AbstractC1511000pJX
    public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        final String strLIZLLL = C1511100pJh.LIZLLL(data, "url");
        final int iIntValue = 0;
        if (strLIZLLL != null && strLIZLLL.length() != 0) {
            Integer numLIZIZ = C1511100pJh.LIZIZ("show_live_window_when_open_next_page", data);
            if (numLIZIZ != null) {
                iIntValue = numLIZIZ.intValue();
            }
            final String strLIZLLL2 = C1511100pJh.LIZLLL(data, "show_live_window_request_page");
            if (strLIZLLL2 == null) {
                strLIZLLL2 = "";
            }
            C2321321Fmx.LJII(new Function0<Unit>() { // from class: com.bytedance.locallife.live.lynx.syncjsb.OpenSchemaMethod$handleMethod$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C2340571Gcu.LIZIZ(iIntValue, strLIZLLL2);
                    HostServiceUtilsKt.LJJJJI().openSchema(LiveLifeSaaSUtil.LIZLLL().getCurrentActivity(), strLIZLLL);
                    return Unit.INSTANCE;
                }
            });
            return AbstractC1511000pJX.LIZLLL(this, null, 3);
        }
        return AbstractC1511000pJX.LIZIZ("url is null or empty");
    }
}
