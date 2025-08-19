package com.bytedance.android.livesdk.message.model;

import X.C09Y6;
import X.C09Y7;
import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PopularCardMessage_PopularCardInfo__ProtoDecoder implements IProtoDecoder<C09Y7> {
    public static final C09Y6 Companion;
    public static final InterfaceC21248117ym<C09Y7> META;
    public static final InterfaceC21252217zR meta_end_time;
    public static final InterfaceC21252217zR meta_enter_number;
    public static final InterfaceC21252217zR meta_start_time;
    public static final InterfaceC21252217zR meta_status;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09Y6 c09y6 = new C09Y6();
        Companion = c09y6;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("status", 1, c260330A2a, null);
        meta_status = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("start_time", 2, c0a2z, null);
        meta_start_time = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("end_time", 3, c0a2z, null);
        meta_end_time = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("enter_number", 4, c260330A2a, null);
        meta_enter_number = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk};
        PopularCardMessage_PopularCardInfo__ProtoDecoder$Companion$META$1 popularCardMessage_PopularCardInfo__ProtoDecoder$Companion$META$1 = new PopularCardMessage_PopularCardInfo__ProtoDecoder$Companion$META$1(c09y6);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PopularCardMessage.PopularCardInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C09Y7.class, c21247617yh, arrayList, popularCardMessage_PopularCardInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C09Y7 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09Y6.LIZ(flexDataNode);
    }
}
