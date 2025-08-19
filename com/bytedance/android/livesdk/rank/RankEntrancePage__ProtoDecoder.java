package com.bytedance.android.livesdk.rank;

import X.C09Y9;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RankEntrancePage__ProtoDecoder implements IProtoDecoder<RankEntrancePage> {
    public static final C09Y9 Companion;
    public static final InterfaceC21248117ym<RankEntrancePage> META;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_content_type;
    public static final InterfaceC21252217zR meta_jump_rank_type;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09Y9 c09y9 = new C09Y9();
        Companion = c09y9;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_CONTENT, 2, C260390A2g.LIZJ, null);
        meta_content = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("content_type", 3, c260330A2a, null);
        meta_content_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("jump_rank_type", 1, c260330A2a, null);
        meta_jump_rank_type = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        RankEntrancePage__ProtoDecoder$Companion$META$1 rankEntrancePage__ProtoDecoder$Companion$META$1 = new RankEntrancePage__ProtoDecoder$Companion$META$1(c09y9);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RankEnterInfo.Page");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(RankEntrancePage.class, c21247617yh, arrayList, rankEntrancePage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RankEntrancePage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09Y9.LIZ(flexDataNode);
    }
}
