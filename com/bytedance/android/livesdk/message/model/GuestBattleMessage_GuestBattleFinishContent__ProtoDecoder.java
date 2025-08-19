package com.bytedance.android.livesdk.message.model;

import X.C09ZO;
import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.GuestBattleMessage;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GuestBattleMessage_GuestBattleFinishContent__ProtoDecoder implements IProtoDecoder<GuestBattleMessage.GuestBattleFinishContent> {
    public static final C09ZO Companion;
    public static final InterfaceC21248117ym<GuestBattleMessage.GuestBattleFinishContent> META;
    public static final InterfaceC21252217zR meta_finish_open_id;
    public static final InterfaceC21252217zR meta_finish_user_id;
    public static final InterfaceC21252217zR meta_reason;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09ZO c09zo = new C09ZO();
        Companion = c09zo;
        C21247917yk c21247917yk = new C21247917yk(MiPushCommandMessage.KEY_REASON, 1, C260330A2a.LIZJ, null);
        meta_reason = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("finish_user_id", 2, C0A2Z.LIZJ, null);
        meta_finish_user_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("finish_open_id", 5000, C260390A2g.LIZJ, null);
        meta_finish_open_id = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        GuestBattleMessage_GuestBattleFinishContent__ProtoDecoder$Companion$META$1 guestBattleMessage_GuestBattleFinishContent__ProtoDecoder$Companion$META$1 = new GuestBattleMessage_GuestBattleFinishContent__ProtoDecoder$Companion$META$1(c09zo);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GuestBattleFinishContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(GuestBattleMessage.GuestBattleFinishContent.class, c21247617yh, arrayList, arrayList2, guestBattleMessage_GuestBattleFinishContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public GuestBattleMessage.GuestBattleFinishContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09ZO.LIZ(flexDataNode);
    }
}
