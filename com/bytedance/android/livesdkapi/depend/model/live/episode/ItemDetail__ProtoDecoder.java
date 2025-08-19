package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C0AC2;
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
public final class ItemDetail__ProtoDecoder implements IProtoDecoder<ItemDetail> {
    public static final C0AC2 Companion;
    public static final InterfaceC21248117ym<ItemDetail> META;
    public static final InterfaceC21252217zR meta_Description;
    public static final InterfaceC21252217zR meta_ItemID;
    public static final InterfaceC21252217zR meta_ItemIcon;
    public static final InterfaceC21252217zR meta_ItemIconUri;
    public static final InterfaceC21252217zR meta_ItemSKU;
    public static final InterfaceC21252217zR meta_ItemSaleType;
    public static final InterfaceC21252217zR meta_ItemTitle;
    public static final InterfaceC21252217zR meta_ItemType;
    public static final InterfaceC21252217zR meta_MarkInfo;
    public static final InterfaceC21252217zR meta_OrderType;
    public static final InterfaceC21252217zR meta_platformPriceList;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0AC2 c0ac2 = new C0AC2();
        Companion = c0ac2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("platformPriceList", 18, new C1607300ror(c260330A2a, new C21247617yh("webcast.data.PriceInfo")), AFLambdaS301S0000000_5.get$arr$(2941));
        meta_platformPriceList = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("ItemTitle", 5, c260390A2g, null);
        meta_ItemTitle = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("MarkInfo", 19, new C21247617yh("webcast.data.MarkDetail"), AFLambdaS301S0000000_5.get$arr$(2940));
        meta_MarkInfo = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("ItemID", 3, c260390A2g, null);
        meta_ItemID = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("ItemIconUri", 6, c260390A2g, null);
        meta_ItemIconUri = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("OrderType", 1, c260330A2a, null);
        meta_OrderType = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("ItemType", 2, c260330A2a, null);
        meta_ItemType = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("ItemIcon", 20, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2939));
        meta_ItemIcon = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("ItemSaleType", 21, C0A2Z.LIZJ, null);
        meta_ItemSaleType = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("Description", 7, c260390A2g, null);
        meta_Description = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("ItemSKU", 4, c260390A2g, null);
        meta_ItemSKU = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk11, c21247917yk9, c21247917yk6, c21247917yk10, c21247917yk5, c21247917yk2, c21247917yk7, c21247917yk8, c21247917yk, c21247917yk3, c21247917yk4};
        ItemDetail__ProtoDecoder$Companion$META$1 itemDetail__ProtoDecoder$Companion$META$1 = new ItemDetail__ProtoDecoder$Companion$META$1(c0ac2);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ItemDetail");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247817yj(ItemDetail.class, c21247617yh, arrayList, arrayList2, itemDetail__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ItemDetail decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AC2.LIZ(flexDataNode);
    }
}
