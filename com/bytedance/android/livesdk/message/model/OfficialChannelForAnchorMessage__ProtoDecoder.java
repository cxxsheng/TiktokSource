package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2476809gR;
import X.C2476909gS;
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
public final class OfficialChannelForAnchorMessage__ProtoDecoder implements IProtoDecoder<C2476909gS> {
    public static final C2476809gR Companion;
    public static final InterfaceC21248117ym<C2476909gS> META;
    public static final InterfaceC21252217zR meta_channel_user;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_end_timestamp;
    public static final InterfaceC21252217zR meta_room_id;
    public static final InterfaceC21252217zR meta_start_timestamp;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2476809gR c2476809gR = new C2476809gR();
        Companion = c2476809gR;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("start_timestamp", 2, c0a2z, null);
        meta_start_timestamp = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("end_timestamp", 3, c0a2z, null);
        meta_end_timestamp = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_CONTENT, 4, C260390A2g.LIZJ, null);
        meta_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("room_id", 5, c0a2z, null);
        meta_room_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("channel_user", 6, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1996));
        meta_channel_user = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1997));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk6, c21247917yk, c21247917yk5, c21247917yk3};
        OfficialChannelForAnchorMessage__ProtoDecoder$Companion$META$1 officialChannelForAnchorMessage__ProtoDecoder$Companion$META$1 = new OfficialChannelForAnchorMessage__ProtoDecoder$Companion$META$1(c2476809gR);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.OChannelAnchorMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C2476909gS.class, c21247617yh, arrayList, officialChannelForAnchorMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2476909gS decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2476809gR.LIZ(flexDataNode);
    }
}
