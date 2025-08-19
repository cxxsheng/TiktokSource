package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2435409Zl;
import X.C2435509Zm;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomBgMessage__ProtoDecoder implements IProtoDecoder<C2435509Zm> {
    public static final C2435409Zl Companion;
    public static final InterfaceC21248117ym<C2435509Zm> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_room_background;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2435409Zl c2435409Zl = new C2435409Zl();
        Companion = c2435409Zl;
        C21247917yk c21247917yk = new C21247917yk("room_background", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2114));
        meta_room_background = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2113));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        RoomBgMessage__ProtoDecoder$Companion$META$1 roomBgMessage__ProtoDecoder$Companion$META$1 = new RoomBgMessage__ProtoDecoder$Companion$META$1(c2435409Zl);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomBackgroundMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C2435509Zm.class, c21247617yh, arrayList, roomBgMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2435509Zm decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2435409Zl.LIZ(flexDataNode);
    }
}
