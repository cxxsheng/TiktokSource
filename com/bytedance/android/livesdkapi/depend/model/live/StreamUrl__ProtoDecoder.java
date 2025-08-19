package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C264330AHk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class StreamUrl__ProtoDecoder implements IProtoDecoder<StreamUrl> {
    public static final C264330AHk Companion;
    public static final InterfaceC21248117ym<StreamUrl> META;
    public static final InterfaceC21252217zR meta_candidate_resolution;
    public static final InterfaceC21252217zR meta_default_resolution;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_flv_pull_url;
    public static final InterfaceC21252217zR meta_flv_pull_url_params;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_id_str;
    public static final InterfaceC21252217zR meta_live_core_sdk_data;
    public static final InterfaceC21252217zR meta_open_stream_url_encrypt;
    public static final InterfaceC21252217zR meta_play;
    public static final InterfaceC21252217zR meta_provider;
    public static final InterfaceC21252217zR meta_pull_datas;
    public static final InterfaceC21252217zR meta_push_urls;
    public static final InterfaceC21252217zR meta_resolution_name;
    public static final InterfaceC21252217zR meta_rtmp_pull_url;
    public static final InterfaceC21252217zR meta_rtmp_pull_url_params;
    public static final InterfaceC21252217zR meta_rtmp_push_url;
    public static final InterfaceC21252217zR meta_rtmp_push_url_params;
    public static final InterfaceC21252217zR meta_stream_control_type;
    public static final InterfaceC21252217zR meta_stream_orientation;
    public static final InterfaceC21252217zR meta_vr_type;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C264330AHk c264330AHk = new C264330AHk();
        Companion = c264330AHk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("stream_orientation", 21, c260330A2a, null);
        meta_stream_orientation = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("resolution_name", 4, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_resolution_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("default_resolution", 5, c260390A2g, null);
        meta_default_resolution = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("play", 24, new C21247617yh("webcast.data.StreamUrl.PlaySetting"), AFLambdaS301S0000000_5.get$arr$(2804));
        meta_play = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("rtmp_push_url", 7, c260390A2g, null);
        meta_rtmp_push_url = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("stream_control_type", 20, c260330A2a, null);
        meta_stream_control_type = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("pull_datas", 23, new C1607300ror(c260390A2g, new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData")), AFLambdaS301S0000000_5.get$arr$(2805));
        meta_pull_datas = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("live_core_sdk_data", 17, new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData"), AFLambdaS301S0000000_5.get$arr$(2802));
        meta_live_core_sdk_data = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("flv_pull_url_params", 14, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_flv_pull_url_params = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("vr_type", 26, c260330A2a, null);
        meta_vr_type = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("rtmp_pull_url", 8, c260390A2g, null);
        meta_rtmp_pull_url = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("open_stream_url_encrypt", 5000, new C21247617yh("webcast.data.OpenStreamUrlEncrypt"), AFLambdaS301S0000000_5.get$arr$(2803));
        meta_open_stream_url_encrypt = c21247917yk12;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk13 = new C21247917yk("id", 2, c0a2z, null);
        meta_id = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("flv_pull_url", 9, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_flv_pull_url = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("push_urls", 16, new C1607280rop(c260390A2g), null);
        meta_push_urls = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk(MiPushMessage.KEY_EXTRA, 6, new C21247617yh("webcast.data.StreamUrl.StreamUrlExtra"), AFLambdaS301S0000000_5.get$arr$(2801));
        meta_extra = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("rtmp_pull_url_params", 13, c260390A2g, null);
        meta_rtmp_pull_url_params = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("rtmp_push_url_params", 15, c260390A2g, null);
        meta_rtmp_push_url_params = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("provider", 1, c0a2z, null);
        meta_provider = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("id_str", 3, c260390A2g, null);
        meta_id_str = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("candidate_resolution", 10, new C1607280rop(c260390A2g), null);
        meta_candidate_resolution = c21247917yk21;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk10, c21247917yk2, c21247917yk, c21247917yk12, c21247917yk11, c21247917yk8, c21247917yk14, c21247917yk3, c21247917yk6, c21247917yk9, c21247917yk19, c21247917yk16, c21247917yk20, c21247917yk15, c21247917yk5, c21247917yk13, c21247917yk18, c21247917yk7, c21247917yk17, c21247917yk21};
        StreamUrl__ProtoDecoder$Companion$META$1 streamUrl__ProtoDecoder$Companion$META$1 = new StreamUrl__ProtoDecoder$Companion$META$1(c264330AHk);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StreamUrl");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 21);
        META = new C21247817yj(StreamUrl.class, c21247617yh, arrayList, arrayList2, streamUrl__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public StreamUrl decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264330AHk.LIZ(flexDataNode);
    }
}
