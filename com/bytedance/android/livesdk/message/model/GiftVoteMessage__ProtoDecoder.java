package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2565409uj;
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
public final class GiftVoteMessage__ProtoDecoder implements IProtoDecoder<GiftVoteMessage> {
    public static final C2565409uj Companion;
    public static final InterfaceC21248117ym<GiftVoteMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_current_time;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_finish_time;
    public static final InterfaceC21252217zR meta_msg_type;
    public static final InterfaceC21252217zR meta_results;
    public static final InterfaceC21252217zR meta_vote_id;
    public static final InterfaceC21252217zR meta_vote_type;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2565409uj c2565409uj = new C2565409uj();
        Companion = c2565409uj;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("msg_type", 2, c0a2z, null);
        meta_msg_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("vote_id", 3, c0a2z, null);
        meta_vote_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("results", 4, new C1607280rop(new C21247617yh("webcast.data.GiftVoteResult")), AFLambdaS301S0000000_5.get$arr$(1525));
        meta_results = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("finish_time", 5, c0a2z, null);
        meta_finish_time = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("current_time", 6, c0a2z, null);
        meta_current_time = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("vote_type", 7, c0a2z, null);
        meta_vote_type = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk(MiPushMessage.KEY_EXTRA, 8, C260390A2g.LIZJ, null);
        meta_extra = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1524));
        meta_common = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk8, c21247917yk7, c21247917yk, c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk5};
        GiftVoteMessage__ProtoDecoder$Companion$META$1 giftVoteMessage__ProtoDecoder$Companion$META$1 = new GiftVoteMessage__ProtoDecoder$Companion$META$1(c2565409uj);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GiftVoteMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(GiftVoteMessage.class, c21247617yh, arrayList, arrayList2, giftVoteMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public GiftVoteMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2565409uj.LIZ(flexDataNode);
    }
}
