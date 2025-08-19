package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260370A2e;
import X.C260390A2g;
import X.C263840AFn;
import X.C263850AFo;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class UserHealthScoreInfo__ProtoDecoder implements IProtoDecoder<C263850AFo> {
    public static final C263840AFn Companion;
    public static final InterfaceC21248117ym<C263850AFo> META;
    public static final InterfaceC21252217zR meta_bubble_message;
    public static final InterfaceC21252217zR meta_jump_url;
    public static final InterfaceC21252217zR meta_score;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C263840AFn c263840AFn = new C263840AFn();
        Companion = c263840AFn;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("jump_url", 3, c260390A2g, null);
        meta_jump_url = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("score", 1, C260370A2e.LIZJ, null);
        meta_score = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("bubble_message", 2, c260390A2g, null);
        meta_bubble_message = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        UserHealthScoreInfo__ProtoDecoder$Companion$META$1 userHealthScoreInfo__ProtoDecoder$Companion$META$1 = new UserHealthScoreInfo__ProtoDecoder$Companion$META$1(c263840AFn);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomHealthScoreInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C263850AFo.class, c21247617yh, arrayList, userHealthScoreInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C263850AFo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C263840AFn.LIZ(flexDataNode);
    }
}
