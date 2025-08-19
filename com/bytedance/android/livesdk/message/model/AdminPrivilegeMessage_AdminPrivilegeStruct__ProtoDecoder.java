package com.bytedance.android.livesdk.message.model;

import X.C07J1;
import X.C09VK;
import X.C0A2Z;
import X.C1607280rop;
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
public final class AdminPrivilegeMessage_AdminPrivilegeStruct__ProtoDecoder implements IProtoDecoder<C07J1> {
    public static final C09VK Companion;
    public static final InterfaceC21248117ym<C07J1> META;
    public static final InterfaceC21252217zR meta_current_privileges;
    public static final InterfaceC21252217zR meta_op;
    public static final InterfaceC21252217zR meta_privilege;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09VK c09vk = new C09VK();
        Companion = c09vk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("privilege", 1, c260330A2a, null);
        meta_privilege = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("op", 2, C0A2Z.LIZJ, null);
        meta_op = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("current_privileges", 3, new C1607280rop(c260330A2a), null);
        meta_current_privileges = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        AdminPrivilegeMessage_AdminPrivilegeStruct__ProtoDecoder$Companion$META$1 adminPrivilegeMessage_AdminPrivilegeStruct__ProtoDecoder$Companion$META$1 = new AdminPrivilegeMessage_AdminPrivilegeStruct__ProtoDecoder$Companion$META$1(c09vk);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AdminPrivilegeStruct");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C07J1.class, c21247617yh, arrayList, adminPrivilegeMessage_AdminPrivilegeStruct__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C07J1 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09VK.LIZ(flexDataNode);
    }
}
