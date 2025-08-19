package com.bytedance.android.livesdk.message.model;

import X.C09ZM;
import X.C09ZN;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class VSShowEffectMessage__ProtoDecoder implements IProtoDecoder<C09ZN> {
    public static final C09ZM Companion;
    public static final InterfaceC21248117ym<C09ZN> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_flash_operating_place;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09ZM c09zm = new C09ZM();
        Companion = c09zm;
        C21247917yk c21247917yk = new C21247917yk("flash_operating_place", 2, C260360A2d.LIZJ, null);
        meta_flash_operating_place = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2288));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        VSShowEffectMessage__ProtoDecoder$Companion$META$1 vSShowEffectMessage__ProtoDecoder$Companion$META$1 = new VSShowEffectMessage__ProtoDecoder$Companion$META$1(c09zm);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ShowEffectMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C09ZN.class, c21247617yh, arrayList, vSShowEffectMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C09ZN decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09ZM.LIZ(flexDataNode);
    }
}
