package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2384361IFj;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class RoomAuthStatus_RoomAuthSpecialStyle__ProtoDecoder implements IProtoDecoder<RoomAuthStatus.RoomAuthSpecialStyle> {
    public static final C2384361IFj Companion;
    public static final InterfaceC21248117ym<RoomAuthStatus.RoomAuthSpecialStyle> META;
    public static final InterfaceC21252217zR meta_CastScreenAuth;
    public static final InterfaceC21252217zR meta_Chat;
    public static final InterfaceC21252217zR meta_Landscape;
    public static final InterfaceC21252217zR meta_Like;
    public static final InterfaceC21252217zR meta_RoomChannel;
    public static final InterfaceC21252217zR meta_Share;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C2384361IFj c2384361IFj = new C2384361IFj();
        Companion = c2384361IFj;
        C21247917yk c21247917yk = new C21247917yk("RoomChannel", 5, new C21247617yh("webcast.data.RoomAuthStatus.RoomAuthSpecialStyle.Style"), AFLambdaS350S0000000_52.get$arr$(181));
        meta_RoomChannel = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("Chat", 1, new C21247617yh("webcast.data.RoomAuthStatus.RoomAuthSpecialStyle.Style"), AFLambdaS350S0000000_52.get$arr$(178));
        meta_Chat = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("Share", 6, new C21247617yh("webcast.data.RoomAuthStatus.RoomAuthSpecialStyle.Style"), AFLambdaS350S0000000_52.get$arr$(182));
        meta_Share = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("Landscape", 8, new C21247617yh("webcast.data.RoomAuthStatus.RoomAuthSpecialStyle.Style"), AFLambdaS350S0000000_52.get$arr$(179));
        meta_Landscape = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("Like", 4, new C21247617yh("webcast.data.RoomAuthStatus.RoomAuthSpecialStyle.Style"), AFLambdaS350S0000000_52.get$arr$(180));
        meta_Like = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("CastScreenAuth", 7, new C21247617yh("webcast.data.RoomAuthStatus.RoomAuthSpecialStyle.Style"), AFLambdaS350S0000000_52.get$arr$(177));
        meta_CastScreenAuth = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk5, c21247917yk2, c21247917yk6, c21247917yk3};
        RoomAuthStatus_RoomAuthSpecialStyle__ProtoDecoder$Companion$META$1 roomAuthStatus_RoomAuthSpecialStyle__ProtoDecoder$Companion$META$1 = new RoomAuthStatus_RoomAuthSpecialStyle__ProtoDecoder$Companion$META$1(c2384361IFj);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomAuthStatus.RoomAuthSpecialStyle");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(RoomAuthStatus.RoomAuthSpecialStyle.class, c21247617yh, arrayList, arrayList2, roomAuthStatus_RoomAuthSpecialStyle__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomAuthStatus.RoomAuthSpecialStyle decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2384361IFj.LIZ(flexDataNode);
    }
}
