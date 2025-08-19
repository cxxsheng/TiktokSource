package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2462709eA;
import X.C2462809eB;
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
public final class CarSeriesInfoMessage__ProtoDecoder implements IProtoDecoder<C2462809eB> {
    public static final C2462709eA Companion;
    public static final InterfaceC21248117ym<C2462809eB> META;
    public static final InterfaceC21252217zR meta_action_type;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_image_url;
    public static final InterfaceC21252217zR meta_official_price;
    public static final InterfaceC21252217zR meta_series_id;
    public static final InterfaceC21252217zR meta_series_name;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2462709eA c2462709eA = new C2462709eA();
        Companion = c2462709eA;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("action_type", 2, c0a2z, null);
        meta_action_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("series_id", 3, c0a2z, null);
        meta_series_id = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("series_name", 4, c260390A2g, null);
        meta_series_name = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("official_price", 5, c260390A2g, null);
        meta_official_price = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("image_url", 6, c260390A2g, null);
        meta_image_url = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1359));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk, c21247917yk5, c21247917yk3, c21247917yk4, c21247917yk2};
        CarSeriesInfoMessage__ProtoDecoder$Companion$META$1 carSeriesInfoMessage__ProtoDecoder$Companion$META$1 = new CarSeriesInfoMessage__ProtoDecoder$Companion$META$1(c2462709eA);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CarSeriesInfoMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C2462809eB.class, c21247617yh, arrayList, carSeriesInfoMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2462809eB decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2462709eA.LIZ(flexDataNode);
    }
}
