package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0ANA;
import X.C0ANB;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
public final class PkActivePushMatcher__ProtoDecoder implements IProtoDecoder<C0ANB> {
    public static final C0ANA Companion;
    public static final InterfaceC21248117ym<C0ANB> META;
    public static final InterfaceC21252217zR meta_open_user_id;
    public static final InterfaceC21252217zR meta_room;
    public static final InterfaceC21252217zR meta_user_id;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0ANA c0ana = new C0ANA();
        Companion = c0ana;
        C21247917yk c21247917yk = new C21247917yk("user_id", 1, C0A2Z.LIZJ, null);
        meta_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("open_user_id", 5000, C260390A2g.LIZJ, null);
        meta_open_user_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("room", 2, new C21247617yh("webcast.data.Room"), AFLambdaS301S0000000_5.get$arr$(2613));
        meta_room = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        PkActivePushMatcher__ProtoDecoder$Companion$META$1 pkActivePushMatcher__ProtoDecoder$Companion$META$1 = new PkActivePushMatcher__ProtoDecoder$Companion$META$1(c0ana);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PkActivePush.Matcher");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C0ANB.class, c21247617yh, arrayList, pkActivePushMatcher__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ANB decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ANA.LIZ(flexDataNode);
    }
}
