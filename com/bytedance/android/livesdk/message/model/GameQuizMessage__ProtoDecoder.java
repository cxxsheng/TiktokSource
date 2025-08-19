package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2475909gI;
import X.C2476009gJ;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GameQuizMessage__ProtoDecoder implements IProtoDecoder<C2476009gJ> {
    public static final C2475909gI Companion;
    public static final InterfaceC21248117ym<C2476009gJ> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_game_quiz_info;
    public static final InterfaceC21252217zR meta_prev_status;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2475909gI c2475909gI = new C2475909gI();
        Companion = c2475909gI;
        C21247917yk c21247917yk = new C21247917yk("prev_status", 2, C0A2Z.LIZJ, null);
        meta_prev_status = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("game_quiz_info", 3, new C21247617yh("webcast.im.GamblingStatusChangedMessage.GameQuizInfo"), AFLambdaS301S0000000_5.get$arr$(1499));
        meta_game_quiz_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1498));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        GameQuizMessage__ProtoDecoder$Companion$META$1 gameQuizMessage__ProtoDecoder$Companion$META$1 = new GameQuizMessage__ProtoDecoder$Companion$META$1(c2475909gI);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GamblingStatusChangedMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C2476009gJ.class, c21247617yh, arrayList, gameQuizMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2476009gJ decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2475909gI.LIZ(flexDataNode);
    }
}
