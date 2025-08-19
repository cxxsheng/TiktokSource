package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C262490AAi;
import X.C262500AAj;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MatchInfo__ProtoDecoder implements IProtoDecoder<C262500AAj> {
    public static final C262490AAi Companion;
    public static final InterfaceC21248117ym<C262500AAj> META;
    public static final InterfaceC21252217zR meta_skin;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262490AAi c262490AAi = new C262490AAi();
        Companion = c262490AAi;
        C21247917yk c21247917yk = new C21247917yk("skin", 1, new C21247617yh("webcast.data.MatchSkinInfo"), AFLambdaS301S0000000_5.get$arr$(2586));
        meta_skin = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        MatchInfo__ProtoDecoder$Companion$META$1 matchInfo__ProtoDecoder$Companion$META$1 = new MatchInfo__ProtoDecoder$Companion$META$1(c262490AAi);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MatchInfo");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C262500AAj.class, c21247617yh, arrayList, matchInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C262500AAj decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262490AAi.LIZ(flexDataNode);
    }
}
