package com.bytedance.android.livesdk.message.model;

import X.C07G9;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2444009b9;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class OfficialRoomMessage__ProtoDecoder implements IProtoDecoder<C07G9> {
    public static final C2444009b9 Companion;
    public static final InterfaceC21248117ym<C07G9> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_official_room_info;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2444009b9 c2444009b9 = new C2444009b9();
        Companion = c2444009b9;
        C21247917yk c21247917yk = new C21247917yk("official_room_info", 2, new C21247617yh("webcast.data.OfficialRoomInfo"), AFLambdaS301S0000000_5.get$arr$(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
        meta_official_room_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1999));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        OfficialRoomMessage__ProtoDecoder$Companion$META$1 officialRoomMessage__ProtoDecoder$Companion$META$1 = new OfficialRoomMessage__ProtoDecoder$Companion$META$1(c2444009b9);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.OfficialRoomMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C07G9.class, c21247617yh, arrayList, officialRoomMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C07G9 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2444009b9.LIZ(flexDataNode);
    }
}
