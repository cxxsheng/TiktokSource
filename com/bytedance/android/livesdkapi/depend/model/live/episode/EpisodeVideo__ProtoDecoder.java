package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C0AB8;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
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
public final class EpisodeVideo__ProtoDecoder implements IProtoDecoder<EpisodeVideo> {
    public static final C0AB8 Companion;
    public static final InterfaceC21248117ym<EpisodeVideo> META;
    public static final InterfaceC21252217zR meta_cast_info;
    public static final InterfaceC21252217zR meta_comment_special_effect_data;
    public static final InterfaceC21252217zR meta_definition_infos;
    public static final InterfaceC21252217zR meta_download_sizes;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_play_info;
    public static final InterfaceC21252217zR meta_refresh;
    public static final InterfaceC21252217zR meta_replay_stream_url;
    public static final InterfaceC21252217zR meta_segment_flow_time_list;
    public static final InterfaceC21252217zR meta_start_position;
    public static final InterfaceC21252217zR meta_vid;
    public static final InterfaceC21252217zR meta_video_code;
    public static final InterfaceC21252217zR meta_video_model_type;
    public static final InterfaceC21252217zR meta_watermarked_encrypt;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0AB8 c0ab8 = new C0AB8();
        Companion = c0ab8;
        C21247917yk c21247917yk = new C21247917yk("replay_stream_url", 15, new C21247617yh("webcast.data.ReplayStreamUrl"), AFLambdaS301S0000000_5.get$arr$(2890));
        meta_replay_stream_url = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("video_model_type", 11, c260330A2a, null);
        meta_video_model_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("cast_info", 3, new C21247617yh("webcast.data.VideoModelContainer"), AFLambdaS301S0000000_5.get$arr$(2885));
        meta_cast_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("start_position", 2, new C21247617yh("webcast.data.VideoInfo.StartLocation"), AFLambdaS301S0000000_5.get$arr$(2892));
        meta_start_position = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("refresh", 16, C260360A2d.LIZJ, null);
        meta_refresh = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("download_sizes", 8, new C1607280rop(new C21247617yh("webcast.data.VideoInfo.Size")), AFLambdaS301S0000000_5.get$arr$(2888));
        meta_download_sizes = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("play_info", 1, new C21247617yh("webcast.data.VideoModelContainer"), AFLambdaS301S0000000_5.get$arr$(2889));
        meta_play_info = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("watermarked_encrypt", 4, new C21247617yh("webcast.data.VideoModelContainer"), AFLambdaS301S0000000_5.get$arr$(2893));
        meta_watermarked_encrypt = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("definition_infos", 18, new C1607280rop(new C21247617yh("webcast.data.DefinitionInfo")), AFLambdaS301S0000000_5.get$arr$(2887));
        meta_definition_infos = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("duration", 7, C0A2Z.LIZJ, null);
        meta_duration = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("comment_special_effect_data", 14, new C21247617yh("webcast.data.CommentSpecialEffectData"), AFLambdaS301S0000000_5.get$arr$(2886));
        meta_comment_special_effect_data = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("vid", 5, C260390A2g.LIZJ, null);
        meta_vid = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("segment_flow_time_list", 6, new C1607280rop(new C21247617yh("webcast.data.SegmentFlowTime")), AFLambdaS301S0000000_5.get$arr$(2891));
        meta_segment_flow_time_list = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("video_code", 9, c260330A2a, null);
        meta_video_code = c21247917yk14;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk11, c21247917yk13, c21247917yk5, c21247917yk7, c21247917yk6, c21247917yk10, c21247917yk12, c21247917yk9, c21247917yk14, c21247917yk2, c21247917yk8, c21247917yk3};
        EpisodeVideo__ProtoDecoder$Companion$META$1 episodeVideo__ProtoDecoder$Companion$META$1 = new EpisodeVideo__ProtoDecoder$Companion$META$1(c0ab8);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.VideoInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 14);
        META = new C21247817yj(EpisodeVideo.class, c21247617yh, arrayList, arrayList2, episodeVideo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public EpisodeVideo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AB8.LIZ(flexDataNode);
    }
}
