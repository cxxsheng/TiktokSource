package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C265950ANq;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CityEffect__ProtoDecoder implements IProtoDecoder<CityEffect> {
    public static final C265950ANq Companion;
    public static final InterfaceC21248117ym<CityEffect> META;
    public static final InterfaceC21252217zR meta_city;
    public static final InterfaceC21252217zR meta_effect_resource;
    public static final InterfaceC21252217zR meta_show_effect_open_id_list;
    public static final InterfaceC21252217zR meta_show_effect_user_id_list;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_effect_resource$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    static {
        C265950ANq c265950ANq = new C265950ANq();
        Companion = c265950ANq;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("show_effect_open_id_list", 5000, new C1607280rop(c260390A2g), null);
        meta_show_effect_open_id_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("show_effect_user_id_list", 3, new C1607280rop(C0A2Z.LIZJ), null);
        meta_show_effect_user_id_list = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("effect_resource", 1, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(389));
        meta_effect_resource = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("city", 2, c260390A2g, null);
        meta_city = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk, c21247917yk3};
        CityEffect__ProtoDecoder$Companion$META$1 cityEffect__ProtoDecoder$Companion$META$1 = new CityEffect__ProtoDecoder$Companion$META$1(c265950ANq);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CityEffect");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(CityEffect.class, c21247617yh, arrayList, arrayList2, cityEffect__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public CityEffect decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265950ANq.LIZ(flexDataNode);
    }
}
