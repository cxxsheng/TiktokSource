package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2471309fY;
import X.C2471409fZ;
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
public final class AnchorGameStateMessage__ProtoDecoder implements IProtoDecoder<C2471409fZ> {
    public static final C2471309fY Companion;
    public static final InterfaceC21248117ym<C2471409fZ> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_config_extra;
    public static final InterfaceC21252217zR meta_gameID;
    public static final InterfaceC21252217zR meta_status;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2471309fY c2471309fY = new C2471309fY();
        Companion = c2471309fY;
        C21247917yk c21247917yk = new C21247917yk("gameID", 2, C0A2Z.LIZJ, null);
        meta_gameID = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("status", 3, C260330A2a.LIZJ, null);
        meta_status = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("config_extra", 4, C260390A2g.LIZJ, null);
        meta_config_extra = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1284));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk4, c21247917yk2};
        AnchorGameStateMessage__ProtoDecoder$Companion$META$1 anchorGameStateMessage__ProtoDecoder$Companion$META$1 = new AnchorGameStateMessage__ProtoDecoder$Companion$META$1(c2471309fY);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GameStatusMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C2471409fZ.class, c21247617yh, arrayList, anchorGameStateMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2471409fZ decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2471309fY.LIZ(flexDataNode);
    }
}
