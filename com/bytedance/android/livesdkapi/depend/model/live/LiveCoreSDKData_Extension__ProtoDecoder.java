package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AHI;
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
public final class LiveCoreSDKData_Extension__ProtoDecoder implements IProtoDecoder<LiveCoreSDKData.Extension> {
    public static final C0AHI Companion;
    public static final InterfaceC21248117ym<LiveCoreSDKData.Extension> META;
    public static final InterfaceC21252217zR meta_camera_clip;
    public static final InterfaceC21252217zR meta_camera_clip_custom;
    public static final InterfaceC21252217zR meta_camera_hidden;
    public static final InterfaceC21252217zR meta_camera_horizontal_hidden;
    public static final InterfaceC21252217zR meta_camera_horizontal_position;
    public static final InterfaceC21252217zR meta_camera_horizontal_type;
    public static final InterfaceC21252217zR meta_camera_vertical_type;
    public static final InterfaceC21252217zR meta_display_mode;
    public static final InterfaceC21252217zR meta_game_clip;
    public static final InterfaceC21252217zR meta_game_hidden;
    public static final InterfaceC21252217zR meta_game_room_id;
    public static final InterfaceC21252217zR meta_layout;
    public static final InterfaceC21252217zR meta_multi_view_data;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AHI c0ahi = new C0AHI();
        Companion = c0ahi;
        C21247917yk c21247917yk = new C21247917yk("game_clip", 1, new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData.Clip"), AFLambdaS301S0000000_5.get$arr$(2561));
        meta_game_clip = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("camera_vertical_type", 11, c260330A2a, null);
        meta_camera_vertical_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("camera_hidden", 3, c260330A2a, null);
        meta_camera_hidden = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("layout", 9, c260330A2a, null);
        meta_layout = c21247917yk4;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("multi_view_data", 15, c260390A2g, null);
        meta_multi_view_data = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("camera_horizontal_hidden", 13, c260330A2a, null);
        meta_camera_horizontal_hidden = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("camera_horizontal_position", 12, new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData.CameraHorizontalPosition"), AFLambdaS301S0000000_5.get$arr$(2560));
        meta_camera_horizontal_position = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("display_mode", 6, c260330A2a, null);
        meta_display_mode = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("game_room_id", 8, c260390A2g, null);
        meta_game_room_id = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("camera_clip", 2, new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData.Clip"), AFLambdaS301S0000000_5.get$arr$(2558));
        meta_camera_clip = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("camera_horizontal_type", 14, c260330A2a, null);
        meta_camera_horizontal_type = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("game_hidden", 7, c260330A2a, null);
        meta_game_hidden = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("camera_clip_custom", 10, new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData.Clip"), AFLambdaS301S0000000_5.get$arr$(2559));
        meta_camera_clip_custom = c21247917yk13;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk8, c21247917yk9, c21247917yk12, c21247917yk2, c21247917yk5, c21247917yk4, c21247917yk13, c21247917yk11, c21247917yk, c21247917yk3, c21247917yk7, c21247917yk10};
        LiveCoreSDKData_Extension__ProtoDecoder$Companion$META$1 liveCoreSDKData_Extension__ProtoDecoder$Companion$META$1 = new LiveCoreSDKData_Extension__ProtoDecoder$Companion$META$1(c0ahi);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StreamUrl.LiveCoreSDKData.PullData.Extension");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        META = new C21247817yj(LiveCoreSDKData.Extension.class, c21247617yh, arrayList, arrayList2, liveCoreSDKData_Extension__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LiveCoreSDKData.Extension decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AHI.LIZ(flexDataNode);
    }
}
