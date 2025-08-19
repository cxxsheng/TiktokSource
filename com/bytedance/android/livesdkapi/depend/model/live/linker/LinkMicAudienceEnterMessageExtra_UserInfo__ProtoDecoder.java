package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A2Z;
import X.C0AM0;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C265520ALz;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicAudienceEnterMessageExtra_UserInfo__ProtoDecoder implements IProtoDecoder<C265520ALz> {
    public static final C0AM0 Companion;
    public static final InterfaceC21248117ym<C265520ALz> META;
    public static final InterfaceC21252217zR meta_fan_ticket;
    public static final InterfaceC21252217zR meta_user_id;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AM0 c0am0 = new C0AM0();
        Companion = c0am0;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("user_id", 1, c0a2z, null);
        meta_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("fan_ticket", 2, c0a2z, null);
        meta_fan_ticket = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        LinkMicAudienceEnterMessageExtra_UserInfo__ProtoDecoder$Companion$META$1 linkMicAudienceEnterMessageExtra_UserInfo__ProtoDecoder$Companion$META$1 = new LinkMicAudienceEnterMessageExtra_UserInfo__ProtoDecoder$Companion$META$1(c0am0);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicAudienceEnterMessageExtra.UserInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C265520ALz.class, c21247617yh, arrayList, linkMicAudienceEnterMessageExtra_UserInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C265520ALz decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AM0.LIZ(flexDataNode);
    }
}
