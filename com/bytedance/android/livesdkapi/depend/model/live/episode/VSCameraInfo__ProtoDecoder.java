package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C0ACF;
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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class VSCameraInfo__ProtoDecoder implements IProtoDecoder<VSCameraInfo> {
    public static final C0ACF Companion;
    public static final InterfaceC21248117ym<VSCameraInfo> META;
    public static final InterfaceC21252217zR meta_ban_switch;
    public static final InterfaceC21252217zR meta_camera_id;
    public static final InterfaceC21252217zR meta_camera_id_str;
    public static final InterfaceC21252217zR meta_camera_match_info;
    public static final InterfaceC21252217zR meta_camera_room_auth;
    public static final InterfaceC21252217zR meta_camera_type;
    public static final InterfaceC21252217zR meta_cover;
    public static final InterfaceC21252217zR meta_cover_vertical;
    public static final InterfaceC21252217zR meta_end_time;
    public static final InterfaceC21252217zR meta_group_id;
    public static final InterfaceC21252217zR meta_is_subscribed;
    public static final InterfaceC21252217zR meta_label;
    public static final InterfaceC21252217zR meta_start_time;
    public static final InterfaceC21252217zR meta_stream_info;
    public static final InterfaceC21252217zR meta_style;
    public static final InterfaceC21252217zR meta_title;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0ACF c0acf = new C0ACF();
        Companion = c0acf;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("end_time", 8, c0a2z, null);
        meta_end_time = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("camera_type", 15, c260330A2a, null);
        meta_camera_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("camera_room_auth", 10, new C21247617yh("webcast.data.RoomAuthStatus"), AFLambdaS301S0000000_5.get$arr$(2973));
        meta_camera_room_auth = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_TITLE, 3, c260390A2g, null);
        meta_title = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("stream_info", 6, new C21247617yh("webcast.data.StreamUrl"), AFLambdaS301S0000000_5.get$arr$(2977));
        meta_stream_info = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("label", 16, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2976));
        meta_label = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("camera_match_info", 13, new C21247617yh("webcast.data.CameraMatchInfo"), AFLambdaS301S0000000_5.get$arr$(2972));
        meta_camera_match_info = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("cover_vertical", 5, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2975));
        meta_cover_vertical = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("group_id", 14, c0a2z, null);
        meta_group_id = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("cover", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2974));
        meta_cover = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("camera_id_str", 2, c260390A2g, null);
        meta_camera_id_str = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("style", 9, c260330A2a, null);
        meta_style = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("camera_id", 1, c0a2z, null);
        meta_camera_id = c21247917yk13;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk14 = new C21247917yk("ban_switch", 21, c260360A2d, null);
        meta_ban_switch = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("is_subscribed", 18, c260360A2d, null);
        meta_is_subscribed = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("start_time", 7, c0a2z, null);
        meta_start_time = c21247917yk16;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk13, c21247917yk6, c21247917yk4, c21247917yk11, c21247917yk7, c21247917yk10, c21247917yk5, c21247917yk16, c21247917yk9, c21247917yk8, c21247917yk12, c21247917yk15, c21247917yk3, c21247917yk14};
        VSCameraInfo__ProtoDecoder$Companion$META$1 vSCameraInfo__ProtoDecoder$Companion$META$1 = new VSCameraInfo__ProtoDecoder$Companion$META$1(c0acf);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.VSCameraInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 16);
        META = new C21247817yj(VSCameraInfo.class, c21247617yh, arrayList, arrayList2, vSCameraInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public VSCameraInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ACF.LIZ(flexDataNode);
    }
}
