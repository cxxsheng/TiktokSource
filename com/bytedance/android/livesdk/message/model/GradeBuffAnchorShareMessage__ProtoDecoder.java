package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2485609hr;
import X.C2485709hs;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GradeBuffAnchorShareMessage__ProtoDecoder implements IProtoDecoder<C2485609hr> {
    public static final C2485709hs Companion;
    public static final InterfaceC21248117ym<C2485609hr> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_scheme_url;
    public static final InterfaceC21252217zR meta_score;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2485709hs c2485709hs = new C2485709hs();
        Companion = c2485709hs;
        C21247917yk c21247917yk = new C21247917yk("scheme_url", 2, C260390A2g.LIZJ, null);
        meta_scheme_url = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1527));
        meta_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("score", 4, C0A2Z.LIZJ, null);
        meta_score = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1526));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk, c21247917yk2};
        GradeBuffAnchorShareMessage__ProtoDecoder$Companion$META$1 gradeBuffAnchorShareMessage__ProtoDecoder$Companion$META$1 = new GradeBuffAnchorShareMessage__ProtoDecoder$Companion$META$1(c2485709hs);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GradeBuffAnchorShareMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C2485609hr.class, c21247617yh, arrayList, gradeBuffAnchorShareMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2485609hr decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2485709hs.LIZ(flexDataNode);
    }
}
