package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2536009pz;
import X.C2536709q6;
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
public final class DiggMessage__ProtoDecoder implements IProtoDecoder<C2536709q6> {
    public static final C2536009pz Companion;
    public static final InterfaceC21248117ym<C2536709q6> META;
    public static final InterfaceC21252217zR meta_color;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2536009pz c2536009pz = new C2536009pz();
        Companion = c2536009pz;
        C21247917yk c21247917yk = new C21247917yk("color", 4, C0A2Z.LIZJ, null);
        meta_color = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("user", 5, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1432));
        meta_user = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("icon", 6, C260390A2g.LIZJ, null);
        meta_icon = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1431));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk3, c21247917yk2};
        DiggMessage__ProtoDecoder$Companion$META$1 diggMessage__ProtoDecoder$Companion$META$1 = new DiggMessage__ProtoDecoder$Companion$META$1(c2536009pz);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.DiggMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C2536709q6.class, c21247617yh, arrayList, diggMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2536709q6 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2536009pz.LIZ(flexDataNode);
    }
}
