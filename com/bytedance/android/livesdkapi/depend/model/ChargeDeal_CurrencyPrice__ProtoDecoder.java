package com.bytedance.android.livesdkapi.depend.model;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C266070AOc;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdkapi.depend.model.ChargeDeal;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ChargeDeal_CurrencyPrice__ProtoDecoder implements IProtoDecoder<ChargeDeal.CurrencyPrice> {
    public static final C266070AOc Companion;
    public static final InterfaceC21248117ym<ChargeDeal.CurrencyPrice> META;
    public static final InterfaceC21252217zR meta_currency;
    public static final InterfaceC21252217zR meta_price;
    public static final InterfaceC21252217zR meta_price_show_form;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C266070AOc c266070AOc = new C266070AOc();
        Companion = c266070AOc;
        C21247917yk c21247917yk = new C21247917yk("price", 3, C260330A2a.LIZJ, null);
        meta_price = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("price_show_form", 2, c260390A2g, null);
        meta_price_show_form = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("currency", 1, c260390A2g, null);
        meta_currency = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        ChargeDeal_CurrencyPrice__ProtoDecoder$Companion$META$1 chargeDeal_CurrencyPrice__ProtoDecoder$Companion$META$1 = new ChargeDeal_CurrencyPrice__ProtoDecoder$Companion$META$1(c266070AOc);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CurrencyPriceItem");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(ChargeDeal.CurrencyPrice.class, c21247617yh, arrayList, arrayList2, chargeDeal_CurrencyPrice__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ChargeDeal.CurrencyPrice decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266070AOc.LIZ(flexDataNode);
    }
}
