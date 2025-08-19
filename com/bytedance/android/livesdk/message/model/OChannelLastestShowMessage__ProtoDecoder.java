package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1871107Ek;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2427409Wj;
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
public final class OChannelLastestShowMessage__ProtoDecoder implements IProtoDecoder<C1871107Ek> {
    public static final C2427409Wj Companion;
    public static final InterfaceC21248117ym<C1871107Ek> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_showlist_schema;
    public static final InterfaceC21252217zR meta_start_ts;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2427409Wj c2427409Wj = new C2427409Wj();
        Companion = c2427409Wj;
        C21247917yk c21247917yk = new C21247917yk("start_ts", 2, C0A2Z.LIZJ, null);
        meta_start_ts = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("showlist_schema", 5, C260390A2g.LIZJ, null);
        meta_showlist_schema = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1994));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        OChannelLastestShowMessage__ProtoDecoder$Companion$META$1 oChannelLastestShowMessage__ProtoDecoder$Companion$META$1 = new OChannelLastestShowMessage__ProtoDecoder$Companion$META$1(c2427409Wj);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.OChannelLastestShowMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C1871107Ek.class, c21247617yh, arrayList, oChannelLastestShowMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1871107Ek decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2427409Wj.LIZ(flexDataNode);
    }
}
