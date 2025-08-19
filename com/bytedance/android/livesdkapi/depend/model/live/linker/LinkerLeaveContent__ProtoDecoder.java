package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A2Z;
import X.C0AO9;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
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
public final class LinkerLeaveContent__ProtoDecoder implements IProtoDecoder<LinkerLeaveContent> {
    public static final C0AO9 Companion;
    public static final InterfaceC21248117ym<LinkerLeaveContent> META;
    public static final InterfaceC21252217zR meta_client_ui_info;
    public static final InterfaceC21252217zR meta_leave_source;
    public static final InterfaceC21252217zR meta_linked_users;
    public static final InterfaceC21252217zR meta_linker_content_map;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_pre_link_users;
    public static final InterfaceC21252217zR meta_user_id;
    public static final InterfaceC21252217zR meta_version;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AO9 c0ao9 = new C0AO9();
        Companion = c0ao9;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("version", 5, c0a2z, null);
        meta_version = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("user_id", 1, c0a2z, null);
        meta_user_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("open_id", 5000, C260390A2g.LIZJ, null);
        meta_open_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("linked_users", 2, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(3053));
        meta_linked_users = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("pre_link_users", 4, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(3055));
        meta_pre_link_users = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("linker_content_map", 6, new C1607300ror(c0a2z, new C21247617yh("webcast.data.RoomLinkerContent")), AFLambdaS301S0000000_5.get$arr$(3054));
        meta_linker_content_map = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("leave_source", 7, C260330A2a.LIZJ, null);
        meta_leave_source = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("client_ui_info", 12, new C21247617yh("webcast.data.ClientUIInfo"), AFLambdaS301S0000000_5.get$arr$(3052));
        meta_client_ui_info = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk7, c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk, c21247917yk6, c21247917yk5};
        LinkerLeaveContent__ProtoDecoder$Companion$META$1 linkerLeaveContent__ProtoDecoder$Companion$META$1 = new LinkerLeaveContent__ProtoDecoder$Companion$META$1(c0ao9);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerLeaveContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(LinkerLeaveContent.class, c21247617yh, arrayList, arrayList2, linkerLeaveContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkerLeaveContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AO9.LIZ(flexDataNode);
    }
}
