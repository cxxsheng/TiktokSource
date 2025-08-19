package com.bytedance.android.livesdk.message.model;

import X.C1889107Li;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2426209Vx;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomAuthMessage__ProtoDecoder implements IProtoDecoder<C1889107Li> {
    public static final C2426209Vx Companion;
    public static final InterfaceC21248117ym<C1889107Li> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_show_user_card;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2426209Vx c2426209Vx = new C2426209Vx();
        Companion = c2426209Vx;
        C21247917yk c21247917yk = new C21247917yk("show_user_card", 2, C260360A2d.LIZJ, null);
        meta_show_user_card = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2112));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        RoomAuthMessage__ProtoDecoder$Companion$META$1 roomAuthMessage__ProtoDecoder$Companion$META$1 = new RoomAuthMessage__ProtoDecoder$Companion$META$1(c2426209Vx);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomAuthMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1889107Li.class, c21247617yh, arrayList, roomAuthMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1889107Li decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2426209Vx.LIZ(flexDataNode);
    }
}
