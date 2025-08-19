package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2464509eS;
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
public final class LinkBattleNotifyMessage__ProtoDecoder implements IProtoDecoder<LinkBattleNotifyMessage> {
    public static final C2464509eS Companion;
    public static final InterfaceC21248117ym<LinkBattleNotifyMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_continue_seconds;
    public static final InterfaceC21252217zR meta_notify_type;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2464509eS c2464509eS = new C2464509eS();
        Companion = c2464509eS;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_CONTENT, 2, C260390A2g.LIZJ, null);
        meta_content = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("notify_type", 3, C260330A2a.LIZJ, null);
        meta_notify_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("continue_seconds", 4, C0A2Z.LIZJ, null);
        meta_continue_seconds = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1652));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk};
        LinkBattleNotifyMessage__ProtoDecoder$Companion$META$1 linkBattleNotifyMessage__ProtoDecoder$Companion$META$1 = new LinkBattleNotifyMessage__ProtoDecoder$Companion$META$1(c2464509eS);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattleNotifyMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(LinkBattleNotifyMessage.class, c21247617yh, arrayList, arrayList2, linkBattleNotifyMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkBattleNotifyMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2464509eS.LIZ(flexDataNode);
    }
}
