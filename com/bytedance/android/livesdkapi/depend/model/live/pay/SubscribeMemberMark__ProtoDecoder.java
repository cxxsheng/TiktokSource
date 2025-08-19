package com.bytedance.android.livesdkapi.depend.model.live.pay;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C262460AAf;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class SubscribeMemberMark__ProtoDecoder implements IProtoDecoder<SubscribeMemberMark> {
    public static final C262460AAf Companion;
    public static final InterfaceC21248117ym<SubscribeMemberMark> META;
    public static final InterfaceC21252217zR meta_subscribe_member_watch_free;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262460AAf c262460AAf = new C262460AAf();
        Companion = c262460AAf;
        C21247917yk c21247917yk = new C21247917yk("subscribe_member_watch_free", 1, C260360A2d.LIZJ, null);
        meta_subscribe_member_watch_free = c21247917yk;
        SubscribeMemberMark__ProtoDecoder$Companion$META$1 subscribeMemberMark__ProtoDecoder$Companion$META$1 = new SubscribeMemberMark__ProtoDecoder$Companion$META$1(c262460AAf);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.SubscribeMemberMark");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(SubscribeMemberMark.class, c21247617yh, arrayList, arrayList2, subscribeMemberMark__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public SubscribeMemberMark decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262460AAf.LIZ(flexDataNode);
    }
}
