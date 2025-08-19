package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2425909Vu;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AdminRecordHandleResultMessage__ProtoDecoder implements IProtoDecoder<AdminRecordHandleResultMessage> {
    public static final C2425909Vu Companion;
    public static final InterfaceC21248117ym<AdminRecordHandleResultMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_handle_type;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2425909Vu c2425909Vu = new C2425909Vu();
        Companion = c2425909Vu;
        C21247917yk c21247917yk = new C21247917yk("handle_type", 2, C260330A2a.LIZJ, null);
        meta_handle_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1272));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AdminRecordHandleResultMessage__ProtoDecoder$Companion$META$1 adminRecordHandleResultMessage__ProtoDecoder$Companion$META$1 = new AdminRecordHandleResultMessage__ProtoDecoder$Companion$META$1(c2425909Vu);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AdminRecordHandleMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(AdminRecordHandleResultMessage.class, c21247617yh, arrayList, adminRecordHandleResultMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AdminRecordHandleResultMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2425909Vu.LIZ(flexDataNode);
    }
}
