package com.bytedance.android.livesdk.revenue.service.vs;

import X.C18490075x;
import X.C1935707bM;
import X.InterfaceC1645740sor;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public /* synthetic */ class RevVsServiceImpl$vsLogger$3 extends FunctionReferenceImpl implements Function1<DataCenter, InterfaceC1645740sor> {
    public RevVsServiceImpl$vsLogger$3(Object obj) {
        super(1, obj, C1935707bM.class, "fromVsLogger", "fromVsLogger(Lcom/bytedance/ies/sdk/widgets/DataCenter;)Lcom/bytedance/android/livesdk/revenue/vs/IRevVsLogger;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final InterfaceC1645740sor invoke(DataCenter dataCenter) {
        final C18490075x c18490075xLIZ;
        this.receiver.getClass();
        if (dataCenter == null || (c18490075xLIZ = C18490075x.LIZ(dataCenter)) == null) {
            c18490075xLIZ = C18490075x.LIZJ;
            Intrinsics.checkNotNullExpressionValue(c18490075xLIZ, "get(...)");
        }
        return new InterfaceC1645740sor(c18490075xLIZ) { // from class: X.07bL
            public final C18490075x LIZ;

            {
                Intrinsics.checkNotNullParameter(c18490075xLIZ, "original");
                this.LIZ = c18490075xLIZ;
            }

            @Override // X.InterfaceC1645740sor
            public final void LIZ(Map extraParams, Object... args) {
                Intrinsics.checkNotNullParameter(extraParams, "extraParams");
                Intrinsics.checkNotNullParameter(args, "args");
                this.LIZ.LIZJ("send_gift", extraParams, Arrays.copyOf(args, args.length));
            }

            @Override // X.InterfaceC1645740sor
            public final void sendLog(String eventName, Map<String, String> extra) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(extra, "extra");
                this.LIZ.LIZJ(eventName, extra, new Object[0]);
            }
        };
    }
}
