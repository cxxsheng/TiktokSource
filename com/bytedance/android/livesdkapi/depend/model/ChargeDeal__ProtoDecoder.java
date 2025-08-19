package com.bytedance.android.livesdkapi.depend.model;

import X.C0A2Z;
import X.C0API;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ChargeDeal__ProtoDecoder implements IProtoDecoder<ChargeDeal> {
    public static final C0API Companion;
    public static final InterfaceC21248117ym<ChargeDeal> META;
    public static final InterfaceC21252217zR meta_currency_price;
    public static final InterfaceC21252217zR meta_describe;
    public static final InterfaceC21252217zR meta_diamond_count;
    public static final InterfaceC21252217zR meta_diamond_for_create_order;
    public static final InterfaceC21252217zR meta_discount_price;
    public static final InterfaceC21252217zR meta_exchange_price;
    public static final InterfaceC21252217zR meta_giving_count;
    public static final InterfaceC21252217zR meta_hide_giving_count;
    public static final InterfaceC21252217zR meta_iap_id;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_is_customized_diamond;
    public static final InterfaceC21252217zR meta_price;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_currency_price$_anonymous_() {
        ChargeDeal_CurrencyPrice__ProtoDecoder.Companion.getClass();
        return ChargeDeal_CurrencyPrice__ProtoDecoder.META;
    }

    static {
        C0API c0api = new C0API();
        Companion = c0api;
        C21247917yk c21247917yk = new C21247917yk("currency_price", 8, new C1607280rop(new C21247617yh("webcast.data.CurrencyPriceItem")), new AObjectS15S0000000_5(351));
        meta_currency_price = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("giving_count", 6, c260330A2a, null);
        meta_giving_count = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("diamond_for_create_order", 14, c260390A2g, null);
        meta_diamond_for_create_order = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("iap_id", 2, c260390A2g, null);
        meta_iap_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("price", 3, c260330A2a, null);
        meta_price = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("id", 1, C0A2Z.LIZJ, null);
        meta_id = c21247917yk6;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("is_customized_diamond", 12, c260360A2d, null);
        meta_is_customized_diamond = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("describe", 7, c260390A2g, null);
        meta_describe = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("discount_price", 10, c260330A2a, null);
        meta_discount_price = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("diamond_count", 5, c260330A2a, null);
        meta_diamond_count = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("hide_giving_count", 11, c260360A2d, null);
        meta_hide_giving_count = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("exchange_price", 4, c260330A2a, null);
        meta_exchange_price = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk12, c21247917yk, c21247917yk3, c21247917yk5, c21247917yk9, c21247917yk2, c21247917yk7, c21247917yk4, c21247917yk6, c21247917yk8, c21247917yk10, c21247917yk11};
        ChargeDeal__ProtoDecoder$Companion$META$1 chargeDeal__ProtoDecoder$Companion$META$1 = new ChargeDeal__ProtoDecoder$Companion$META$1(c0api);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Diamond");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        META = new C21247817yj(ChargeDeal.class, c21247617yh, arrayList, arrayList2, chargeDeal__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ChargeDeal decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0API.LIZ(flexDataNode);
    }
}
