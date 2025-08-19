package com.bytedance.android.livesdk.message.model.ag;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2438609aH;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AGMatchInfo__ProtoDecoder implements IProtoDecoder<AGMatchInfo> {
    public static final C2438609aH Companion;
    public static final InterfaceC21248117ym<AGMatchInfo> META;
    public static final InterfaceC21252217zR meta_l_country;
    public static final InterfaceC21252217zR meta_l_country_img_url;
    public static final InterfaceC21252217zR meta_l_score;
    public static final InterfaceC21252217zR meta_r_country;
    public static final InterfaceC21252217zR meta_r_country_img_url;
    public static final InterfaceC21252217zR meta_r_score;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2438609aH c2438609aH = new C2438609aH();
        Companion = c2438609aH;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("l_country", 1, c260390A2g, null);
        meta_l_country = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("r_country", 2, c260390A2g, null);
        meta_r_country = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("l_score", 3, c0a2z, null);
        meta_l_score = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("r_score", 4, c0a2z, null);
        meta_r_score = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("l_country_img_url", 5, c260390A2g, null);
        meta_l_country_img_url = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("r_country_img_url", 6, c260390A2g, null);
        meta_r_country_img_url = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk2, c21247917yk6, c21247917yk5, c21247917yk3};
        AGMatchInfo__ProtoDecoder$Companion$META$1 aGMatchInfo__ProtoDecoder$Companion$META$1 = new AGMatchInfo__ProtoDecoder$Companion$META$1(c2438609aH);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AGMatchInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(AGMatchInfo.class, c21247617yh, arrayList, aGMatchInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AGMatchInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2438609aH.LIZ(flexDataNode);
    }
}
