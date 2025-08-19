package com.bytedance.android.livesdk.message.model;

import X.C09YH;
import X.C09YI;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class FansclubMessage_UpgradePrivilege__ProtoDecoder implements IProtoDecoder<C09YI> {
    public static final C09YH Companion;
    public static final InterfaceC21248117ym<C09YI> META;
    public static final InterfaceC21252217zR meta_button_type;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_description;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09YH c09yh = new C09YH();
        Companion = c09yh;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_CONTENT, 1, c260390A2g, null);
        meta_content = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_DESC, 2, c260390A2g, null);
        meta_description = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("button_type", 3, C260330A2a.LIZJ, null);
        meta_button_type = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        FansclubMessage_UpgradePrivilege__ProtoDecoder$Companion$META$1 fansclubMessage_UpgradePrivilege__ProtoDecoder$Companion$META$1 = new FansclubMessage_UpgradePrivilege__ProtoDecoder$Companion$META$1(c09yh);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.FansclubMessage.UpgradePrivilege");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C09YI.class, c21247617yh, arrayList, fansclubMessage_UpgradePrivilege__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C09YI decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09YH.LIZ(flexDataNode);
    }
}
