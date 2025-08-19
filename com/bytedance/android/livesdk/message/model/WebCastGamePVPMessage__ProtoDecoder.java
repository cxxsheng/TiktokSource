package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2450409cB;
import X.C2450509cC;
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
public final class WebCastGamePVPMessage__ProtoDecoder implements IProtoDecoder<C2450509cC> {
    public static final C2450409cB Companion;
    public static final InterfaceC21248117ym<C2450509cC> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_game_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2450409cB c2450409cB = new C2450409cB();
        Companion = c2450409cB;
        C21247917yk c21247917yk = new C21247917yk("game_id", 2, C0A2Z.LIZJ, null);
        meta_game_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_EXTRA, 3, C260390A2g.LIZJ, null);
        meta_extra = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2303));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        WebCastGamePVPMessage__ProtoDecoder$Companion$META$1 webCastGamePVPMessage__ProtoDecoder$Companion$META$1 = new WebCastGamePVPMessage__ProtoDecoder$Companion$META$1(c2450409cB);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GamePVPMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C2450509cC.class, c21247617yh, arrayList, webCastGamePVPMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2450509cC decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2450409cB.LIZ(flexDataNode);
    }
}
