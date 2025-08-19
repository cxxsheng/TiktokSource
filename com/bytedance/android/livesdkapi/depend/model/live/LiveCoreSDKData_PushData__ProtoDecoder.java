package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AH6;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LiveCoreSDKData_PushData__ProtoDecoder implements IProtoDecoder<LiveCoreSDKData.PushData> {
    public static final C0AH6 Companion;
    public static final InterfaceC21248117ym<LiveCoreSDKData.PushData> META;
    public static final InterfaceC21252217zR meta_pre_schedule;
    public static final InterfaceC21252217zR meta_push_stream_level;
    public static final InterfaceC21252217zR meta_resolution_params;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AH6 c0ah6 = new C0AH6();
        Companion = c0ah6;
        C21247917yk c21247917yk = new C21247917yk("resolution_params", 1, new C1607300ror(C260390A2g.LIZJ, new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PushData.ResolutionParams")), AFLambdaS301S0000000_5.get$arr$(2569));
        meta_resolution_params = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("pre_schedule", 3, C260360A2d.LIZJ, null);
        meta_pre_schedule = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("push_stream_level", 2, C260330A2a.LIZJ, null);
        meta_push_stream_level = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        LiveCoreSDKData_PushData__ProtoDecoder$Companion$META$1 liveCoreSDKData_PushData__ProtoDecoder$Companion$META$1 = new LiveCoreSDKData_PushData__ProtoDecoder$Companion$META$1(c0ah6);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PushData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(LiveCoreSDKData.PushData.class, c21247617yh, arrayList, arrayList2, liveCoreSDKData_PushData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LiveCoreSDKData.PushData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AH6.LIZ(flexDataNode);
    }
}
