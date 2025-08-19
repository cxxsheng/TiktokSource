package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AH8;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class StreamUrl_OpenStreamUrlEncrypt__ProtoDecoder implements IProtoDecoder<StreamUrl.OpenStreamUrlEncrypt> {
    public static final C0AH8 Companion;
    public static final InterfaceC21248117ym<StreamUrl.OpenStreamUrlEncrypt> META;
    public static final InterfaceC21252217zR meta_Flv;
    public static final InterfaceC21252217zR meta_Hls;
    public static final InterfaceC21252217zR meta_flv_pull_url;
    public static final InterfaceC21252217zR meta_pull_datas;
    public static final InterfaceC21252217zR meta_rtmp_pull_url;
    public static final InterfaceC21252217zR meta_stream_data;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AH8 c0ah8 = new C0AH8();
        Companion = c0ah8;
        C21247917yk c21247917yk = new C21247917yk("Flv", 6, new C1607280rop(new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData.PlayInfo")), AFLambdaS301S0000000_5.get$arr$(2798));
        meta_Flv = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("Hls", 5, new C1607280rop(new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData.PlayInfo")), AFLambdaS301S0000000_5.get$arr$(2799));
        meta_Hls = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("pull_datas", 8, new C1607300ror(c260390A2g, new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData")), AFLambdaS301S0000000_5.get$arr$(2800));
        meta_pull_datas = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("rtmp_pull_url", 1, c260390A2g, null);
        meta_rtmp_pull_url = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("flv_pull_url", 3, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_flv_pull_url = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("stream_data", 4, c260390A2g, null);
        meta_stream_data = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk6, c21247917yk4, c21247917yk3, c21247917yk5, c21247917yk2};
        StreamUrl_OpenStreamUrlEncrypt__ProtoDecoder$Companion$META$1 streamUrl_OpenStreamUrlEncrypt__ProtoDecoder$Companion$META$1 = new StreamUrl_OpenStreamUrlEncrypt__ProtoDecoder$Companion$META$1(c0ah8);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.OpenStreamUrlEncrypt");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(StreamUrl.OpenStreamUrlEncrypt.class, c21247617yh, arrayList, streamUrl_OpenStreamUrlEncrypt__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public StreamUrl.OpenStreamUrlEncrypt decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AH8.LIZ(flexDataNode);
    }
}
