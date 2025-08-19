package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2490709ig;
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
public final class LuckyBoxRewardMessage__ProtoDecoder implements IProtoDecoder<LuckyBoxRewardMessage> {
    public static final C2490709ig Companion;
    public static final InterfaceC21248117ym<LuckyBoxRewardMessage> META;
    public static final InterfaceC21252217zR meta_box_id;
    public static final InterfaceC21252217zR meta_box_id_str;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_related_item_id;
    public static final InterfaceC21252217zR meta_reward_message_type;
    public static final InterfaceC21252217zR meta_rewarded_detail;
    public static final InterfaceC21252217zR meta_rewarded_user_id;
    public static final InterfaceC21252217zR meta_rewarded_user_openid;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2490709ig c2490709ig = new C2490709ig();
        Companion = c2490709ig;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("box_id", 2, c0a2z, null);
        meta_box_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("box_id_str", 3, c260390A2g, null);
        meta_box_id_str = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("rewarded_user_id", 4, new C1607280rop(c260390A2g), null);
        meta_rewarded_user_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("rewarded_user_openid", 5000, new C1607280rop(c260390A2g), null);
        meta_rewarded_user_openid = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("rewarded_detail", 5, new C1607280rop(c260390A2g), null);
        meta_rewarded_detail = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("reward_message_type", 6, c0a2z, null);
        meta_reward_message_type = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("related_item_id", 7, c260390A2g, null);
        meta_related_item_id = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1961));
        meta_common = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk4, c21247917yk8, c21247917yk5, c21247917yk7, c21247917yk3, c21247917yk6};
        LuckyBoxRewardMessage__ProtoDecoder$Companion$META$1 luckyBoxRewardMessage__ProtoDecoder$Companion$META$1 = new LuckyBoxRewardMessage__ProtoDecoder$Companion$META$1(c2490709ig);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LuckyBoxRewardMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(LuckyBoxRewardMessage.class, c21247617yh, arrayList, arrayList2, luckyBoxRewardMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LuckyBoxRewardMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2490709ig.LIZ(flexDataNode);
    }
}
