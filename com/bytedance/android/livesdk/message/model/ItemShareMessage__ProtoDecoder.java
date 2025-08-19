package com.bytedance.android.livesdk.message.model;

import X.C1607300ror;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2582109xQ;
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
public final class ItemShareMessage__ProtoDecoder implements IProtoDecoder<ItemShareMessage> {
    public static final C2582109xQ Companion;
    public static final InterfaceC21248117ym<ItemShareMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_item_style;
    public static final InterfaceC21252217zR meta_public_area_common;
    public static final InterfaceC21252217zR meta_share_text;
    public static final InterfaceC21252217zR meta_tracking_params;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2582109xQ c2582109xQ = new C2582109xQ();
        Companion = c2582109xQ;
        C21247917yk c21247917yk = new C21247917yk("item_style", 2, new C21247617yh("webcast.data.ShareItemStyle"), AFLambdaS301S0000000_5.get$arr$(1591));
        meta_item_style = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("share_text", 3, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1593));
        meta_share_text = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("tracking_params", 30, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_tracking_params = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("public_area_common", 4, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(1592));
        meta_public_area_common = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1590));
        meta_common = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3, c21247917yk5, c21247917yk4};
        ItemShareMessage__ProtoDecoder$Companion$META$1 itemShareMessage__ProtoDecoder$Companion$META$1 = new ItemShareMessage__ProtoDecoder$Companion$META$1(c2582109xQ);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ItemShareMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(ItemShareMessage.class, c21247617yh, arrayList, arrayList2, itemShareMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ItemShareMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2582109xQ.LIZ(flexDataNode);
    }
}
