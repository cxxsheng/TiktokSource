package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C265500ALx;
import X.C265510ALy;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicAudienceEnterMessageExtra__ProtoDecoder implements IProtoDecoder<C265500ALx> {
    public static final C265510ALy Companion;
    public static final InterfaceC21248117ym<C265500ALx> META;
    public static final InterfaceC21252217zR meta_enter_user;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265510ALy c265510ALy = new C265510ALy();
        Companion = c265510ALy;
        C21247917yk c21247917yk = new C21247917yk("enter_user", 1, new C21247617yh("webcast.data.LinkmicAudienceEnterMessageExtra.UserInfo"), AFLambdaS301S0000000_5.get$arr$(3026));
        meta_enter_user = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        LinkMicAudienceEnterMessageExtra__ProtoDecoder$Companion$META$1 linkMicAudienceEnterMessageExtra__ProtoDecoder$Companion$META$1 = new LinkMicAudienceEnterMessageExtra__ProtoDecoder$Companion$META$1(c265510ALy);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicAudienceEnterMessageExtra");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C265500ALx.class, c21247617yh, arrayList, linkMicAudienceEnterMessageExtra__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C265500ALx decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265510ALy.LIZ(flexDataNode);
    }
}
