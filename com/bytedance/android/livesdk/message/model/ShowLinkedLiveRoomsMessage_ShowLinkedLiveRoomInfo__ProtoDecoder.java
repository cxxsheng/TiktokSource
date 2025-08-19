package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2473509fu;
import X.C2473609fv;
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
public final class ShowLinkedLiveRoomsMessage_ShowLinkedLiveRoomInfo__ProtoDecoder implements IProtoDecoder<C2473609fv> {
    public static final C2473509fu Companion;
    public static final InterfaceC21248117ym<C2473609fv> META;
    public static final InterfaceC21252217zR meta_avatar_large;
    public static final InterfaceC21252217zR meta_avatar_medium;
    public static final InterfaceC21252217zR meta_avatar_thumb;
    public static final InterfaceC21252217zR meta_owner_user_id;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_room_title;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2473509fu c2473509fu = new C2473509fu();
        Companion = c2473509fu;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("owner_user_id", 1, c0a2z, null);
        meta_owner_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("room_id", 2, c0a2z, null);
        meta_room_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("room_title", 3, C260390A2g.LIZJ, null);
        meta_room_title = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("avatar_thumb", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2190));
        meta_avatar_thumb = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("avatar_medium", 5, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2189));
        meta_avatar_medium = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("avatar_large", 6, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2188));
        meta_avatar_large = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk6, c21247917yk5, c21247917yk, c21247917yk4, c21247917yk3};
        ShowLinkedLiveRoomsMessage_ShowLinkedLiveRoomInfo__ProtoDecoder$Companion$META$1 showLinkedLiveRoomsMessage_ShowLinkedLiveRoomInfo__ProtoDecoder$Companion$META$1 = new ShowLinkedLiveRoomsMessage_ShowLinkedLiveRoomInfo__ProtoDecoder$Companion$META$1(c2473509fu);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ShowLinkedLiveRoomsMessage.ShowLinkedLiveRoomInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C2473609fv.class, c21247617yh, arrayList, showLinkedLiveRoomsMessage_ShowLinkedLiveRoomInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2473609fv decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2473509fu.LIZ(flexDataNode);
    }
}
