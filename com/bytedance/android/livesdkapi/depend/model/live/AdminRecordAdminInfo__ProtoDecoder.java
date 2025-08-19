package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2578909wu;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AdminRecordAdminInfo__ProtoDecoder implements IProtoDecoder<AdminRecordAdminInfo> {
    public static final C2578909wu Companion;
    public static final InterfaceC21248117ym<AdminRecordAdminInfo> META;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_uid;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C2578909wu c2578909wu = new C2578909wu();
        Companion = c2578909wu;
        C21247917yk c21247917yk = new C21247917yk("uid", 1, C0A2Z.LIZJ, null);
        meta_uid = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("open_id", 5000, c260390A2g, null);
        meta_open_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("name", 2, c260390A2g, null);
        meta_name = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        AdminRecordAdminInfo__ProtoDecoder$Companion$META$1 adminRecordAdminInfo__ProtoDecoder$Companion$META$1 = new AdminRecordAdminInfo__ProtoDecoder$Companion$META$1(c2578909wu);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AdminData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(AdminRecordAdminInfo.class, c21247617yh, arrayList, adminRecordAdminInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AdminRecordAdminInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2578909wu.LIZ(flexDataNode);
    }
}
