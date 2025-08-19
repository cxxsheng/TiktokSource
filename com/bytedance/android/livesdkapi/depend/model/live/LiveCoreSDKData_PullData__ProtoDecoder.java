package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AH9;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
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
public final class LiveCoreSDKData_PullData__ProtoDecoder implements IProtoDecoder<LiveCoreSDKData.PullData> {
    public static final C0AH9 Companion;
    public static final InterfaceC21248117ym<LiveCoreSDKData.PullData> META;
    public static final InterfaceC21252217zR meta_Flv;
    public static final InterfaceC21252217zR meta_Hls;
    public static final InterfaceC21252217zR meta_codec;
    public static final InterfaceC21252217zR meta_display;
    public static final InterfaceC21252217zR meta_extension;
    public static final InterfaceC21252217zR meta_hls_data_unencrypted;
    public static final InterfaceC21252217zR meta_kind;
    public static final InterfaceC21252217zR meta_options;
    public static final InterfaceC21252217zR meta_stream_data;
    public static final InterfaceC21252217zR meta_version;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AH9 c0ah9 = new C0AH9();
        Companion = c0ah9;
        C21247917yk c21247917yk = new C21247917yk("Hls", 7, new C1607280rop(new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData.PlayInfo")), AFLambdaS301S0000000_5.get$arr$(2565));
        meta_Hls = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("display", 10, new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData.Display"), AFLambdaS301S0000000_5.get$arr$(2566));
        meta_display = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("version", 3, C0A2Z.LIZJ, null);
        meta_version = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("extension", 6, new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData.Extension"), AFLambdaS301S0000000_5.get$arr$(2567));
        meta_extension = c21247917yk4;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("stream_data", 1, c260390A2g, null);
        meta_stream_data = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("codec", 9, c260390A2g, null);
        meta_codec = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("hls_data_unencrypted", 4, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_hls_data_unencrypted = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("Flv", 8, new C1607280rop(new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData.PlayInfo")), AFLambdaS301S0000000_5.get$arr$(2564));
        meta_Flv = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("options", 2, new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData.Options"), AFLambdaS301S0000000_5.get$arr$(2568));
        meta_options = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("kind", 5, C260330A2a.LIZJ, null);
        meta_kind = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk8, c21247917yk4, c21247917yk5, c21247917yk7, c21247917yk10, c21247917yk2, c21247917yk9, c21247917yk3, c21247917yk};
        LiveCoreSDKData_PullData__ProtoDecoder$Companion$META$1 liveCoreSDKData_PullData__ProtoDecoder$Companion$META$1 = new LiveCoreSDKData_PullData__ProtoDecoder$Companion$META$1(c0ah9);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247817yj(LiveCoreSDKData.PullData.class, c21247617yh, arrayList, arrayList2, liveCoreSDKData_PullData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LiveCoreSDKData.PullData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AH9.LIZ(flexDataNode);
    }
}
