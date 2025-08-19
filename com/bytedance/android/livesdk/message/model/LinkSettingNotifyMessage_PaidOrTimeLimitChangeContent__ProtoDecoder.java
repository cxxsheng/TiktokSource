package com.bytedance.android.livesdk.message.model;

import X.C09X7;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.LinkSettingNotifyMessage;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkSettingNotifyMessage_PaidOrTimeLimitChangeContent__ProtoDecoder implements IProtoDecoder<LinkSettingNotifyMessage.PaidOrTimeLimitChangeContent> {
    public static final C09X7 Companion;
    public static final InterfaceC21248117ym<LinkSettingNotifyMessage.PaidOrTimeLimitChangeContent> META;
    public static final InterfaceC21252217zR meta_need_leave;
    public static final InterfaceC21252217zR meta_toast;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09X7 c09x7 = new C09X7();
        Companion = c09x7;
        C21247917yk c21247917yk = new C21247917yk("need_leave", 1, C260360A2d.LIZJ, null);
        meta_need_leave = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("toast", 2, C260390A2g.LIZJ, null);
        meta_toast = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        LinkSettingNotifyMessage_PaidOrTimeLimitChangeContent__ProtoDecoder$Companion$META$1 linkSettingNotifyMessage_PaidOrTimeLimitChangeContent__ProtoDecoder$Companion$META$1 = new LinkSettingNotifyMessage_PaidOrTimeLimitChangeContent__ProtoDecoder$Companion$META$1(c09x7);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PaiedOrTimeLimitChangeContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LinkSettingNotifyMessage.PaidOrTimeLimitChangeContent.class, c21247617yh, arrayList, arrayList2, linkSettingNotifyMessage_PaidOrTimeLimitChangeContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkSettingNotifyMessage.PaidOrTimeLimitChangeContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09X7.LIZ(flexDataNode);
    }
}
