package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0AC9;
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
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class VSToolbarConfigData__ProtoDecoder implements IProtoDecoder<VSToolbarConfigData> {
    public static final C0AC9 Companion;
    public static final InterfaceC21248117ym<VSToolbarConfigData> META;
    public static final InterfaceC21252217zR meta_bottom_icon;
    public static final InterfaceC21252217zR meta_display_type;
    public static final InterfaceC21252217zR meta_dynamic_bottom_icon;
    public static final InterfaceC21252217zR meta_dynamic_icon;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_icon_vertical;
    public static final InterfaceC21252217zR meta_jump_schema;
    public static final InterfaceC21252217zR meta_toast_list;
    public static final InterfaceC21252217zR meta_toolbar_type;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0AC9 c0ac9 = new C0AC9();
        Companion = c0ac9;
        C21247917yk c21247917yk = new C21247917yk("dynamic_icon", 5, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3004));
        meta_dynamic_icon = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("display_type", 4, c260330A2a, null);
        meta_display_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("bottom_icon", 8, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3002));
        meta_bottom_icon = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3005));
        meta_icon = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("toolbar_type", 1, c260330A2a, null);
        meta_toolbar_type = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("dynamic_bottom_icon", 7, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3003));
        meta_dynamic_bottom_icon = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("jump_schema", 3, C260390A2g.LIZJ, null);
        meta_jump_schema = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("icon_vertical", 6, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3006));
        meta_icon_vertical = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("toast_list", 9, new C1607280rop(new C21247617yh("webcast.data.Toast")), AFLambdaS301S0000000_5.get$arr$(3007));
        meta_toast_list = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk6, c21247917yk3, c21247917yk5, c21247917yk8, c21247917yk9, c21247917yk4, c21247917yk7, c21247917yk};
        VSToolbarConfigData__ProtoDecoder$Companion$META$1 vSToolbarConfigData__ProtoDecoder$Companion$META$1 = new VSToolbarConfigData__ProtoDecoder$Companion$META$1(c0ac9);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ToolbarItemConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247817yj(VSToolbarConfigData.class, c21247617yh, arrayList, arrayList2, vSToolbarConfigData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public VSToolbarConfigData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AC9.LIZ(flexDataNode);
    }
}
