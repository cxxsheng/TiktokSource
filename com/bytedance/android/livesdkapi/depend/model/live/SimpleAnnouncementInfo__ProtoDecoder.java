package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C264040AGh;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class SimpleAnnouncementInfo__ProtoDecoder implements IProtoDecoder<SimpleAnnouncementInfo> {
    public static final C264040AGh Companion;
    public static final InterfaceC21248117ym<SimpleAnnouncementInfo> META;
    public static final InterfaceC21252217zR meta_appointment_id;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_scheduled_date;
    public static final InterfaceC21252217zR meta_scheduled_time;
    public static final InterfaceC21252217zR meta_scheduled_time_text;
    public static final InterfaceC21252217zR meta_scheduled_weekdays;
    public static final InterfaceC21252217zR meta_subscribed;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C264040AGh c264040AGh = new C264040AGh();
        Companion = c264040AGh;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("scheduled_time_text", 1, c260390A2g, null);
        meta_scheduled_time_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("appointment_id", 4, C0A2Z.LIZJ, null);
        meta_appointment_id = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("scheduled_date", 6, c260330A2a, null);
        meta_scheduled_date = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(MiPushMessage.KEY_CONTENT, 2, c260390A2g, null);
        meta_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("subscribed", 3, C260360A2d.LIZJ, null);
        meta_subscribed = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("scheduled_weekdays", 7, new C1607280rop(c260330A2a), null);
        meta_scheduled_weekdays = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("scheduled_time", 5, c260330A2a, null);
        meta_scheduled_time = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk, c21247917yk2, c21247917yk3, c21247917yk7, c21247917yk6, c21247917yk4};
        SimpleAnnouncementInfo__ProtoDecoder$Companion$META$1 simpleAnnouncementInfo__ProtoDecoder$Companion$META$1 = new SimpleAnnouncementInfo__ProtoDecoder$Companion$META$1(c264040AGh);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AnnouncementInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(SimpleAnnouncementInfo.class, c21247617yh, arrayList, simpleAnnouncementInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public SimpleAnnouncementInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264040AGh.LIZ(flexDataNode);
    }
}
