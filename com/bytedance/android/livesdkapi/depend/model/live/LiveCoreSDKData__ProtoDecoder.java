package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AH7;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LiveCoreSDKData__ProtoDecoder implements IProtoDecoder<LiveCoreSDKData> {
    public static final C0AH7 Companion;
    public static final InterfaceC21248117ym<LiveCoreSDKData> META;
    public static final InterfaceC21252217zR meta_pull_data;
    public static final InterfaceC21252217zR meta_push_data;
    public static final InterfaceC21252217zR meta_size;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AH7 c0ah7 = new C0AH7();
        Companion = c0ah7;
        C21247917yk c21247917yk = new C21247917yk("pull_data", 1, new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData"), AFLambdaS301S0000000_5.get$arr$(2570));
        meta_pull_data = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("push_data", 2, new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PushData"), AFLambdaS301S0000000_5.get$arr$(2571));
        meta_push_data = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("size", 3, C260390A2g.LIZJ, null);
        meta_size = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        LiveCoreSDKData__ProtoDecoder$Companion$META$1 liveCoreSDKData__ProtoDecoder$Companion$META$1 = new LiveCoreSDKData__ProtoDecoder$Companion$META$1(c0ah7);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(LiveCoreSDKData.class, c21247617yh, arrayList, arrayList2, liveCoreSDKData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LiveCoreSDKData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AH7.LIZ(flexDataNode);
    }
}
