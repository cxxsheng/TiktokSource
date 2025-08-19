package com.bytedance.android.livesdk.message.model;

import X.C09XS;
import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TempStateAreaReachMessage__ProtoDecoder implements IProtoDecoder<TempStateAreaReachMessage> {
    public static final C09XS Companion;
    public static final InterfaceC21248117ym<TempStateAreaReachMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_elem_id;
    public static final InterfaceC21252217zR meta_elem_type;
    public static final InterfaceC21252217zR meta_item_id;
    public static final InterfaceC21252217zR meta_resource;
    public static final InterfaceC21252217zR meta_status;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09XS c09xs = new C09XS();
        Companion = c09xs;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("elem_type", 2, c0a2z, null);
        meta_elem_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("elem_id", 3, c0a2z, null);
        meta_elem_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("item_id", 4, c0a2z, null);
        meta_item_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("status", 5, c0a2z, null);
        meta_status = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("resource", 6, new C21247617yh("webcast.im.TempStateAreaReachMessage.Resource"), AFLambdaS301S0000000_5.get$arr$(2230));
        meta_resource = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2229));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk3, c21247917yk5, c21247917yk2, c21247917yk, c21247917yk4};
        TempStateAreaReachMessage__ProtoDecoder$Companion$META$1 tempStateAreaReachMessage__ProtoDecoder$Companion$META$1 = new TempStateAreaReachMessage__ProtoDecoder$Companion$META$1(c09xs);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.TempStateAreaReachMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(TempStateAreaReachMessage.class, c21247617yh, arrayList, tempStateAreaReachMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TempStateAreaReachMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09XS.LIZ(flexDataNode);
    }
}
