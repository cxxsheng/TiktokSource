package com.bytedance.android.livesdk.message.model;

import X.C0A28;
import X.C0A2Z;
import X.C1607280rop;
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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ToolBarControlMessage__ProtoDecoder implements IProtoDecoder<ToolBarControlMessage> {
    public static final C0A28 Companion;
    public static final InterfaceC21248117ym<ToolBarControlMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_component_type;
    public static final InterfaceC21252217zR meta_event_type;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_group_id;
    public static final InterfaceC21252217zR meta_high_priority_exclusion_list;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_low_priority_exclusion_list;
    public static final InterfaceC21252217zR meta_op_type;
    public static final InterfaceC21252217zR meta_schema_url;
    public static final InterfaceC21252217zR meta_show_type;
    public static final InterfaceC21252217zR meta_text;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C0A28 c0a28 = new C0A28();
        Companion = c0a28;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("component_type", 4, c260330A2a, null);
        meta_component_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("event_type", 2, c260330A2a, null);
        meta_event_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("op_type", 5, c260330A2a, null);
        meta_op_type = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("text", 6, c260390A2g, null);
        meta_text = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("icon", 8, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2238));
        meta_icon = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("schema_url", 7, c260390A2g, null);
        meta_schema_url = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk(MiPushMessage.KEY_EXTRA, 99, c260390A2g, null);
        meta_extra = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("group_id", 3, c260330A2a, null);
        meta_group_id = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("show_type", 9, C0A2Z.LIZJ, null);
        meta_show_type = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("low_priority_exclusion_list", 11, new C1607280rop(new C21247617yh("webcast.im.ToolBarExclusionComponent")), AFLambdaS301S0000000_5.get$arr$(2239));
        meta_low_priority_exclusion_list = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("high_priority_exclusion_list", 10, new C1607280rop(new C21247617yh("webcast.im.ToolBarExclusionComponent")), AFLambdaS301S0000000_5.get$arr$(2237));
        meta_high_priority_exclusion_list = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2236));
        meta_common = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk11, c21247917yk, c21247917yk9, c21247917yk2, c21247917yk12, c21247917yk8, c21247917yk7, c21247917yk5, c21247917yk6, c21247917yk10, c21247917yk3, c21247917yk4};
        ToolBarControlMessage__ProtoDecoder$Companion$META$1 toolBarControlMessage__ProtoDecoder$Companion$META$1 = new ToolBarControlMessage__ProtoDecoder$Companion$META$1(c0a28);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ToolBarControlMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        META = new C21247817yj(ToolBarControlMessage.class, c21247617yh, arrayList, arrayList2, toolBarControlMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ToolBarControlMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A28.LIZ(flexDataNode);
    }
}
