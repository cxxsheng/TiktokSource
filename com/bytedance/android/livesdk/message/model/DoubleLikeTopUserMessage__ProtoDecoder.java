package com.bytedance.android.livesdk.message.model;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2594909zU;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class DoubleLikeTopUserMessage__ProtoDecoder implements IProtoDecoder<DoubleLikeTopUserMessage> {
    public static final C2594909zU Companion;
    public static final InterfaceC21248117ym<DoubleLikeTopUserMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_like_user_list;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2594909zU c2594909zU = new C2594909zU();
        Companion = c2594909zU;
        C21247917yk c21247917yk = new C21247917yk("like_user_list", 2, new C1607280rop(new C21247617yh("webcast.im.LikeUserDetail")), AFLambdaS301S0000000_5.get$arr$(1442));
        meta_like_user_list = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1441));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        DoubleLikeTopUserMessage__ProtoDecoder$Companion$META$1 doubleLikeTopUserMessage__ProtoDecoder$Companion$META$1 = new DoubleLikeTopUserMessage__ProtoDecoder$Companion$META$1(c2594909zU);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.DoubleLikeTopUserMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(DoubleLikeTopUserMessage.class, c21247617yh, arrayList, doubleLikeTopUserMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public DoubleLikeTopUserMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2594909zU.LIZ(flexDataNode);
    }
}
