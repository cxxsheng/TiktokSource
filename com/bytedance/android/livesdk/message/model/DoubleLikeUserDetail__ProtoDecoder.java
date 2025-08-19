package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2595009zV;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class DoubleLikeUserDetail__ProtoDecoder implements IProtoDecoder<DoubleLikeUserDetail> {
    public static final C2595009zV Companion;
    public static final InterfaceC21248117ym<DoubleLikeUserDetail> META;
    public static final InterfaceC21252217zR meta_count;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2595009zV c2595009zV = new C2595009zV();
        Companion = c2595009zV;
        C21247917yk c21247917yk = new C21247917yk("user", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1443));
        meta_user = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("count", 2, C0A2Z.LIZJ, null);
        meta_count = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        DoubleLikeUserDetail__ProtoDecoder$Companion$META$1 doubleLikeUserDetail__ProtoDecoder$Companion$META$1 = new DoubleLikeUserDetail__ProtoDecoder$Companion$META$1(c2595009zV);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LikeUserDetail");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(DoubleLikeUserDetail.class, c21247617yh, arrayList, doubleLikeUserDetail__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public DoubleLikeUserDetail decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2595009zV.LIZ(flexDataNode);
    }
}
