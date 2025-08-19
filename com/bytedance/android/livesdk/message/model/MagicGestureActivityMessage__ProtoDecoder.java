package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2472309fi;
import X.C2472409fj;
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
public final class MagicGestureActivityMessage__ProtoDecoder implements IProtoDecoder<C2472409fj> {
    public static final C2472309fi Companion;
    public static final InterfaceC21248117ym<C2472409fj> META;
    public static final InterfaceC21252217zR meta_action_schema;
    public static final InterfaceC21252217zR meta_action_type;
    public static final InterfaceC21252217zR meta_biz_id;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_effect_id;
    public static final InterfaceC21252217zR meta_status;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2472309fi c2472309fi = new C2472309fi();
        Companion = c2472309fi;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("status", 2, c260330A2a, null);
        meta_status = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("effect_id", 3, c260390A2g, null);
        meta_effect_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("action_type", 4, c260330A2a, null);
        meta_action_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("action_schema", 5, c260390A2g, null);
        meta_action_schema = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("biz_id", 6, c260390A2g, null);
        meta_biz_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1964));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk3, c21247917yk5, c21247917yk4, c21247917yk, c21247917yk2};
        MagicGestureActivityMessage__ProtoDecoder$Companion$META$1 magicGestureActivityMessage__ProtoDecoder$Companion$META$1 = new MagicGestureActivityMessage__ProtoDecoder$Companion$META$1(c2472309fi);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.MagicGestureActivityMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C2472409fj.class, c21247617yh, arrayList, magicGestureActivityMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2472409fj decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2472309fi.LIZ(flexDataNode);
    }
}
