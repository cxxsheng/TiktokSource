package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2493809jB;
import X.C2493909jC;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class WelfareProjectOperateMessage__ProtoDecoder implements IProtoDecoder<C2493909jC> {
    public static final C2493809jB Companion;
    public static final InterfaceC21248117ym<C2493909jC> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_op_type;
    public static final InterfaceC21252217zR meta_project;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2493809jB c2493809jB = new C2493809jB();
        Companion = c2493809jB;
        C21247917yk c21247917yk = new C21247917yk("op_type", 2, C0A2Z.LIZJ, null);
        meta_op_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("project", 3, new C21247617yh("webcast.data.WelfareProjectInfo"), AFLambdaS301S0000000_5.get$arr$(2307));
        meta_project = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2306));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        WelfareProjectOperateMessage__ProtoDecoder$Companion$META$1 welfareProjectOperateMessage__ProtoDecoder$Companion$META$1 = new WelfareProjectOperateMessage__ProtoDecoder$Companion$META$1(c2493809jB);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.WelfareProjectOperateMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C2493909jC.class, c21247617yh, arrayList, welfareProjectOperateMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2493909jC decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2493809jB.LIZ(flexDataNode);
    }
}
