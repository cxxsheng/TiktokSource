package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2571409vh;
import X.C2571509vi;
import X.C260330A2a;
import X.C260380A2f;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomStreamAdaptationMessage__ProtoDecoder implements IProtoDecoder<C2571509vi> {
    public static final C2571409vh Companion;
    public static final InterfaceC21248117ym<C2571509vi> META;
    public static final InterfaceC21252217zR meta_adaptation_body_center_ratio;
    public static final InterfaceC21252217zR meta_adaptation_content_bottom_ratio;
    public static final InterfaceC21252217zR meta_adaptation_content_top_ratio;
    public static final InterfaceC21252217zR meta_adaptation_height_ratio;
    public static final InterfaceC21252217zR meta_adaptation_type;
    public static final InterfaceC21252217zR meta_common;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2571409vh c2571409vh = new C2571409vh();
        Companion = c2571409vh;
        C21247917yk c21247917yk = new C21247917yk("adaptation_type", 2, C260330A2a.LIZJ, null);
        meta_adaptation_type = c21247917yk;
        C260380A2f c260380A2f = C260380A2f.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("adaptation_height_ratio", 3, c260380A2f, null);
        meta_adaptation_height_ratio = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("adaptation_body_center_ratio", 4, c260380A2f, null);
        meta_adaptation_body_center_ratio = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("adaptation_content_top_ratio", 5, c260380A2f, null);
        meta_adaptation_content_top_ratio = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("adaptation_content_bottom_ratio", 6, c260380A2f, null);
        meta_adaptation_content_bottom_ratio = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2151));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk6, c21247917yk, c21247917yk3, c21247917yk5, c21247917yk4};
        RoomStreamAdaptationMessage__ProtoDecoder$Companion$META$1 roomStreamAdaptationMessage__ProtoDecoder$Companion$META$1 = new RoomStreamAdaptationMessage__ProtoDecoder$Companion$META$1(c2571409vh);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomStreamAdaptationMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C2571509vi.class, c21247617yh, arrayList, roomStreamAdaptationMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2571509vi decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2571409vh.LIZ(flexDataNode);
    }
}
