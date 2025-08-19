package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2466009eh;
import X.C2466109ei;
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
public final class RoomImgMessage__ProtoDecoder implements IProtoDecoder<C2466109ei> {
    public static final C2466009eh Companion;
    public static final InterfaceC21248117ym<C2466109ei> META;
    public static final InterfaceC21252217zR meta_action;
    public static final InterfaceC21252217zR meta_bg_img_url;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2466009eh c2466009eh = new C2466009eh();
        Companion = c2466009eh;
        C21247917yk c21247917yk = new C21247917yk("action", 3, C0A2Z.LIZJ, null);
        meta_action = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("bg_img_url", 4, c260390A2g, null);
        meta_bg_img_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_CONTENT, 2, c260390A2g, null);
        meta_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2123));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk, c21247917yk3};
        RoomImgMessage__ProtoDecoder$Companion$META$1 roomImgMessage__ProtoDecoder$Companion$META$1 = new RoomImgMessage__ProtoDecoder$Companion$META$1(c2466009eh);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomImgMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C2466109ei.class, c21247617yh, arrayList, roomImgMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2466109ei decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2466009eh.LIZ(flexDataNode);
    }
}
