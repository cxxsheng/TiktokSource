package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C265740AMv;
import X.C265750AMw;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BattlePrecisionMatch__ProtoDecoder implements IProtoDecoder<C265750AMw> {
    public static final C265740AMv Companion;
    public static final InterfaceC21248117ym<C265750AMw> META;
    public static final InterfaceC21252217zR meta_match_reason;
    public static final InterfaceC21252217zR meta_matchers;
    public static final InterfaceC21252217zR meta_precision_match_id;
    public static final InterfaceC21252217zR meta_sponsor_open_id;
    public static final InterfaceC21252217zR meta_wait_seconds;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265740AMv c265740AMv = new C265740AMv();
        Companion = c265740AMv;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("sponsor_open_id", 5000, c260390A2g, null);
        meta_sponsor_open_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("matchers", 2, new C1607280rop(new C21247617yh("webcast.im.PrecisionMatch.Matcher")), AFLambdaS301S0000000_5.get$arr$(2512));
        meta_matchers = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("match_reason", 3, c260390A2g, null);
        meta_match_reason = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("wait_seconds", 4, c0a2z, null);
        meta_wait_seconds = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("precision_match_id", 5, c0a2z, null);
        meta_precision_match_id = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk5, c21247917yk, c21247917yk4};
        BattlePrecisionMatch__ProtoDecoder$Companion$META$1 battlePrecisionMatch__ProtoDecoder$Companion$META$1 = new BattlePrecisionMatch__ProtoDecoder$Companion$META$1(c265740AMv);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PrecisionMatch");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C265750AMw.class, c21247617yh, arrayList, battlePrecisionMatch__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C265750AMw decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265740AMv.LIZ(flexDataNode);
    }
}
