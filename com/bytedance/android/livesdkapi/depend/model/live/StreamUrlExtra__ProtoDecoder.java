package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C269000AZj;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class StreamUrlExtra__ProtoDecoder implements IProtoDecoder<StreamUrlExtra> {
    public static final C269000AZj Companion;
    public static final InterfaceC21248117ym<StreamUrlExtra> META;
    public static final InterfaceC21252217zR meta_adaption_info;
    public static final InterfaceC21252217zR meta_anchor_interact_profile;
    public static final InterfaceC21252217zR meta_audience_interact_profile;
    public static final InterfaceC21252217zR meta_bframe_enable;
    public static final InterfaceC21252217zR meta_bitrate_adapt_strategy;
    public static final InterfaceC21252217zR meta_default_bitrate;
    public static final InterfaceC21252217zR meta_fps;
    public static final InterfaceC21252217zR meta_gop_sec;
    public static final InterfaceC21252217zR meta_h265_enable;
    public static final InterfaceC21252217zR meta_hardware_encode;
    public static final InterfaceC21252217zR meta_height;
    public static final InterfaceC21252217zR meta_max_bitrate;
    public static final InterfaceC21252217zR meta_min_bitrate;
    public static final InterfaceC21252217zR meta_roi;
    public static final InterfaceC21252217zR meta_super_resolution;
    public static final InterfaceC21252217zR meta_sw_roi;
    public static final InterfaceC21252217zR meta_video_profile;
    public static final InterfaceC21252217zR meta_width;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C269000AZj c269000AZj = new C269000AZj();
        Companion = c269000AZj;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("fps", 3, c0a2z, null);
        meta_fps = c21247917yk;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("sw_roi", 19, c260360A2d, null);
        meta_sw_roi = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("max_bitrate", 4, c0a2z, null);
        meta_max_bitrate = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("bitrate_adapt_strategy", 7, c0a2z, null);
        meta_bitrate_adapt_strategy = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("h265_enable", 15, c260360A2d, null);
        meta_h265_enable = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("gop_sec", 16, c0a2z, null);
        meta_gop_sec = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("default_bitrate", 6, c0a2z, null);
        meta_default_bitrate = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("video_profile", 12, c0a2z, null);
        meta_video_profile = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("anchor_interact_profile", 8, c0a2z, null);
        meta_anchor_interact_profile = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("roi", 18, c260360A2d, null);
        meta_roi = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("height", 1, c0a2z, null);
        meta_height = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("hardware_encode", 10, c260360A2d, null);
        meta_hardware_encode = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("audience_interact_profile", 9, c0a2z, null);
        meta_audience_interact_profile = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("min_bitrate", 5, c0a2z, null);
        meta_min_bitrate = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("bframe_enable", 17, c260360A2d, null);
        meta_bframe_enable = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("super_resolution", 14, new C21247617yh("webcast.data.StreamUrl.StreamUrlExtra.SuperResolution"), AFLambdaS301S0000000_5.get$arr$(2797));
        meta_super_resolution = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("width", 2, c0a2z, null);
        meta_width = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("adaption_info", 22, new C21247617yh("webcast.data.StreamUrl.StreamUrlExtra.AdaptionInfo"), AFLambdaS301S0000000_5.get$arr$(2796));
        meta_adaption_info = c21247917yk18;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk18, c21247917yk2, c21247917yk, c21247917yk13, c21247917yk5, c21247917yk3, c21247917yk10, c21247917yk15, c21247917yk4, c21247917yk12, c21247917yk16, c21247917yk9, c21247917yk6, c21247917yk17, c21247917yk7, c21247917yk8, c21247917yk14, c21247917yk11};
        StreamUrlExtra__ProtoDecoder$Companion$META$1 streamUrlExtra__ProtoDecoder$Companion$META$1 = new StreamUrlExtra__ProtoDecoder$Companion$META$1(c269000AZj);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StreamUrl.StreamUrlExtra");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 18);
        META = new C21247817yj(StreamUrlExtra.class, c21247617yh, arrayList, arrayList2, streamUrlExtra__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public StreamUrlExtra decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C269000AZj.LIZ(flexDataNode);
    }
}
