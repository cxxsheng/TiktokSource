package com.bytedance.android.livesdk.message.model;

import X.C07MC;
import X.C09VO;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class NabobImNoticeMessage__ProtoDecoder implements IProtoDecoder<C07MC> {
    public static final C09VO Companion;
    public static final InterfaceC21248117ym<C07MC> META;
    public static final InterfaceC21252217zR meta_common;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09VO c09vo = new C09VO();
        Companion = c09vo;
        C21247917yk c21247917yk = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1971));
        meta_common = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        NabobImNoticeMessage__ProtoDecoder$Companion$META$1 nabobImNoticeMessage__ProtoDecoder$Companion$META$1 = new NabobImNoticeMessage__ProtoDecoder$Companion$META$1(c09vo);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.NabobImNoticeMessage");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C07MC.class, c21247617yh, arrayList, nabobImNoticeMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C07MC decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09VO.LIZ(flexDataNode);
    }
}
