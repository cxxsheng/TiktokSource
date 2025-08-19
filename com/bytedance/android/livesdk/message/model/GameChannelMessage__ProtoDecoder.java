package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2475709gG;
import X.C2475809gH;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GameChannelMessage__ProtoDecoder implements IProtoDecoder<C2475809gH> {
    public static final C2475709gG Companion;
    public static final InterfaceC21248117ym<C2475809gH> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_game_id;
    public static final InterfaceC21252217zR meta_message_type;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2475709gG c2475709gG = new C2475709gG();
        Companion = c2475709gG;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("game_id", 2, c0a2z, null);
        meta_game_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(PushMessageHelper.MESSAGE_TYPE, 3, c0a2z, null);
        meta_message_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_EXTRA, 4, C260390A2g.LIZJ, null);
        meta_extra = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("user", 5, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1483));
        meta_user = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1482));
        meta_common = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk3, c21247917yk2, c21247917yk4, c21247917yk};
        GameChannelMessage__ProtoDecoder$Companion$META$1 gameChannelMessage__ProtoDecoder$Companion$META$1 = new GameChannelMessage__ProtoDecoder$Companion$META$1(c2475709gG);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GameChannelMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C2475809gH.class, c21247617yh, arrayList, gameChannelMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2475809gH decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2475709gG.LIZ(flexDataNode);
    }
}
