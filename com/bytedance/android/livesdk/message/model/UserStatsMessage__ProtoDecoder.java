package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2466509em;
import X.C2466609en;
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
public final class UserStatsMessage__ProtoDecoder implements IProtoDecoder<C2466609en> {
    public static final C2466509em Companion;
    public static final InterfaceC21248117ym<C2466609en> META;
    public static final InterfaceC21252217zR meta_action_type;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_user_id;
    public static final InterfaceC21252217zR meta_user_open_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2466509em c2466509em = new C2466509em();
        Companion = c2466509em;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_CONTENT, 2, c260390A2g, null);
        meta_content = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("user_id", 3, c0a2z, null);
        meta_user_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("user_open_id", 5000, c260390A2g, null);
        meta_user_open_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("action_type", 4, c0a2z, null);
        meta_action_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2272));
        meta_common = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk2, c21247917yk4, c21247917yk3, c21247917yk};
        UserStatsMessage__ProtoDecoder$Companion$META$1 userStatsMessage__ProtoDecoder$Companion$META$1 = new UserStatsMessage__ProtoDecoder$Companion$META$1(c2466509em);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.UserStatsMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C2466609en.class, c21247617yh, arrayList, userStatsMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2466609en decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2466509em.LIZ(flexDataNode);
    }
}
