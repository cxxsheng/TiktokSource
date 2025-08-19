package com.bytedance.android.livesdk.message.model;

import X.C0A2Y;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2451409cL;
import X.C2451509cM;
import X.C260330A2a;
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
public final class AvatarMessage__ProtoDecoder implements IProtoDecoder<C2451509cM> {
    public static final C2451409cL Companion;
    public static final InterfaceC21248117ym<C2451509cM> META;
    public static final InterfaceC21252217zR meta_cmd;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_context;
    public static final InterfaceC21252217zR meta_payload;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2451409cL c2451409cL = new C2451409cL();
        Companion = c2451409cL;
        C21247917yk c21247917yk = new C21247917yk("cmd", 2, C260330A2a.LIZJ, null);
        meta_cmd = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("payload", 3, C0A2Y.LIZJ, null);
        meta_payload = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("context", 4, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_context = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1322));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk};
        AvatarMessage__ProtoDecoder$Companion$META$1 avatarMessage__ProtoDecoder$Companion$META$1 = new AvatarMessage__ProtoDecoder$Companion$META$1(c2451409cL);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AvatarMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C2451509cM.class, c21247617yh, arrayList, avatarMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2451509cM decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2451409cL.LIZ(flexDataNode);
    }
}
