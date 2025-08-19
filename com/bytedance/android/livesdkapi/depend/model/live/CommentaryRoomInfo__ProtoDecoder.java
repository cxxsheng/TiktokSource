package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AO0;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CommentaryRoomInfo__ProtoDecoder implements IProtoDecoder<CommentaryRoomInfo> {
    public static final C0AO0 Companion;
    public static final InterfaceC21248117ym<CommentaryRoomInfo> META;
    public static final InterfaceC21252217zR meta_avatar;
    public static final InterfaceC21252217zR meta_nickname;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_user_id;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_avatar$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    static {
        C0AO0 c0ao0 = new C0AO0();
        Companion = c0ao0;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("user_id", 1, c0a2z, null);
        meta_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("avatar", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(407));
        meta_avatar = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("room_id", 5, c0a2z, null);
        meta_room_id = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_TITLE, 4, c260390A2g, null);
        meta_title = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("nickname", 3, c260390A2g, null);
        meta_nickname = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("open_id", 5000, c260390A2g, null);
        meta_open_id = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk6, c21247917yk5, c21247917yk2, c21247917yk4};
        CommentaryRoomInfo__ProtoDecoder$Companion$META$1 commentaryRoomInfo__ProtoDecoder$Companion$META$1 = new CommentaryRoomInfo__ProtoDecoder$Companion$META$1(c0ao0);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CommentaryRoomInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(CommentaryRoomInfo.class, c21247617yh, arrayList, commentaryRoomInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public CommentaryRoomInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AO0.LIZ(flexDataNode);
    }
}
