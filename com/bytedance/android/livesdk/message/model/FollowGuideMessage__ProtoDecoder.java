package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2536109q0;
import X.C2536209q1;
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
public final class FollowGuideMessage__ProtoDecoder implements IProtoDecoder<C2536209q1> {
    public static final C2536109q0 Companion;
    public static final InterfaceC21248117ym<C2536209q1> META;
    public static final InterfaceC21252217zR meta_avatarUrl;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_giftId;
    public static final InterfaceC21252217zR meta_hourRankInfo;
    public static final InterfaceC21252217zR meta_popupReason;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2536109q0 c2536109q0 = new C2536109q0();
        Companion = c2536109q0;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("duration", 6, c0a2z, null);
        meta_duration = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, c260390A2g, null);
        meta_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("avatarUrl", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1471));
        meta_avatarUrl = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("giftId", 5, c0a2z, null);
        meta_giftId = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("hourRankInfo", 4, c260390A2g, null);
        meta_hourRankInfo = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("popupReason", 7, c260390A2g, null);
        meta_popupReason = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1472));
        meta_common = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk6, c21247917yk7, c21247917yk3, c21247917yk5, c21247917yk2};
        FollowGuideMessage__ProtoDecoder$Companion$META$1 followGuideMessage__ProtoDecoder$Companion$META$1 = new FollowGuideMessage__ProtoDecoder$Companion$META$1(c2536109q0);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.FollowGuideMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(C2536209q1.class, c21247617yh, arrayList, followGuideMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2536209q1 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2536109q0.LIZ(flexDataNode);
    }
}
