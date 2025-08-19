package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2474509g4;
import X.C2474609g5;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class VerificationCodeMessage__ProtoDecoder implements IProtoDecoder<C2474609g5> {
    public static final C2474509g4 Companion;
    public static final InterfaceC21248117ym<C2474609g5> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2474509g4 c2474509g4 = new C2474509g4();
        Companion = c2474509g4;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 2, c0a2z, null);
        meta_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("duration", 3, c0a2z, null);
        meta_duration = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2289));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        VerificationCodeMessage__ProtoDecoder$Companion$META$1 verificationCodeMessage__ProtoDecoder$Companion$META$1 = new VerificationCodeMessage__ProtoDecoder$Companion$META$1(c2474509g4);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.VerificationCodeMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C2474609g5.class, c21247617yh, arrayList, verificationCodeMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2474609g5 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2474509g4.LIZ(flexDataNode);
    }
}
