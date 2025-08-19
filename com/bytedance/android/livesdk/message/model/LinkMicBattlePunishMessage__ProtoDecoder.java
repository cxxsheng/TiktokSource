package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C0AR2;
import X.C0AR3;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicBattlePunishMessage__ProtoDecoder implements IProtoDecoder<C0AR3> {
    public static final C0AR2 Companion;
    public static final InterfaceC21248117ym<C0AR3> META;
    public static final InterfaceC21252217zR meta_battle_id;
    public static final InterfaceC21252217zR meta_channel_id;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_medicine_count;
    public static final InterfaceC21252217zR meta_message_type;
    public static final InterfaceC21252217zR meta_mvp;
    public static final InterfaceC21252217zR meta_prompts;
    public static final InterfaceC21252217zR meta_punish_effect_list;
    public static final InterfaceC21252217zR meta_speedy_gift_id;
    public static final InterfaceC21252217zR meta_start_time;
    public static final InterfaceC21252217zR meta_target_effect;
    public static final InterfaceC21252217zR meta_target_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C0AR2 c0ar2 = new C0AR2();
        Companion = c0ar2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(PushMessageHelper.MESSAGE_TYPE, 2, c0a2z, null);
        meta_message_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("punish_effect_list", 3, new C1607280rop(new C21247617yh("webcast.im.PunishEffect")), AFLambdaS301S0000000_5.get$arr$(1709));
        meta_punish_effect_list = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("prompts", 4, C260390A2g.LIZJ, null);
        meta_prompts = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("mvp", 5, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1708));
        meta_mvp = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("medicine_count", 6, c0a2z, null);
        meta_medicine_count = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("target_effect", 7, new C21247617yh("webcast.im.PunishEffect"), AFLambdaS301S0000000_5.get$arr$(1710));
        meta_target_effect = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("start_time", 8, c0a2z, null);
        meta_start_time = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("target_user", 9, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1711));
        meta_target_user = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("speedy_gift_id", 11, c0a2z, null);
        meta_speedy_gift_id = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("duration", 12, c0a2z, null);
        meta_duration = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("channel_id", 13, c0a2z, null);
        meta_channel_id = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("battle_id", 14, c0a2z, null);
        meta_battle_id = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1707));
        meta_common = c21247917yk13;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk4, c21247917yk2, c21247917yk12, c21247917yk, c21247917yk5, c21247917yk6, c21247917yk10, c21247917yk7, c21247917yk13, c21247917yk8, c21247917yk11, c21247917yk3};
        LinkMicBattlePunishMessage__ProtoDecoder$Companion$META$1 linkMicBattlePunishMessage__ProtoDecoder$Companion$META$1 = new LinkMicBattlePunishMessage__ProtoDecoder$Companion$META$1(c0ar2);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicBattlePunish");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        META = new C21247717yi(C0AR3.class, c21247617yh, arrayList, linkMicBattlePunishMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AR3 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AR2.LIZ(flexDataNode);
    }
}
