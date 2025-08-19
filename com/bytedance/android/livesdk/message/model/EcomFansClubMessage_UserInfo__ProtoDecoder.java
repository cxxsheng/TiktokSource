package com.bytedance.android.livesdk.message.model;

import X.C09WP;
import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.EcomFansClubMessage;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EcomFansClubMessage_UserInfo__ProtoDecoder implements IProtoDecoder<EcomFansClubMessage.UserInfo> {
    public static final C09WP Companion;
    public static final InterfaceC21248117ym<EcomFansClubMessage.UserInfo> META;
    public static final InterfaceC21252217zR meta_level;
    public static final InterfaceC21252217zR meta_user_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09WP c09wp = new C09WP();
        Companion = c09wp;
        C21247917yk c21247917yk = new C21247917yk("user_id", 1, C0A2Z.LIZJ, null);
        meta_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("level", 2, C260330A2a.LIZJ, null);
        meta_level = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        EcomFansClubMessage_UserInfo__ProtoDecoder$Companion$META$1 ecomFansClubMessage_UserInfo__ProtoDecoder$Companion$META$1 = new EcomFansClubMessage_UserInfo__ProtoDecoder$Companion$META$1(c09wp);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.UserInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(EcomFansClubMessage.UserInfo.class, c21247617yh, arrayList, arrayList2, ecomFansClubMessage_UserInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public EcomFansClubMessage.UserInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09WP.LIZ(flexDataNode);
    }
}
