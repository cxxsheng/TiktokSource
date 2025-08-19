package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2463809eL;
import X.C2463909eM;
import X.C260330A2a;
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
public final class GameInviteReplyMessage__ProtoDecoder implements IProtoDecoder<C2463909eM> {
    public static final C2463809eL Companion;
    public static final InterfaceC21248117ym<C2463909eM> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_reply;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2463809eL c2463809eL = new C2463809eL();
        Companion = c2463809eL;
        C21247917yk c21247917yk = new C21247917yk("reply", 2, C260330A2a.LIZJ, null);
        meta_reply = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_EXTRA, 3, C260390A2g.LIZJ, null);
        meta_extra = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1490));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        GameInviteReplyMessage__ProtoDecoder$Companion$META$1 gameInviteReplyMessage__ProtoDecoder$Companion$META$1 = new GameInviteReplyMessage__ProtoDecoder$Companion$META$1(c2463809eL);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GameInviteReplyMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C2463909eM.class, c21247617yh, arrayList, gameInviteReplyMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2463909eM decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2463809eL.LIZ(flexDataNode);
    }
}
