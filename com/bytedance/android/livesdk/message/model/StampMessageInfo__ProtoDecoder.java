package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2466209ej;
import X.C260330A2a;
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
public final class StampMessageInfo__ProtoDecoder implements IProtoDecoder<StampMessageInfo> {
    public static final C2466209ej Companion;
    public static final InterfaceC21248117ym<StampMessageInfo> META;
    public static final InterfaceC21252217zR meta_description;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_log_extra;
    public static final InterfaceC21252217zR meta_open_url;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_thumbnail;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_type;
    public static final InterfaceC21252217zR meta_web_url;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2466209ej c2466209ej = new C2466209ej();
        Companion = c2466209ej;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("type", 1, c260330A2a, null);
        meta_type = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("id", 2, c260390A2g, null);
        meta_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_TITLE, 3, c260390A2g, null);
        meta_title = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("open_url", 4, c260390A2g, null);
        meta_open_url = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("web_url", 5, c260390A2g, null);
        meta_web_url = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk(MiPushMessage.KEY_DESC, 8, c260390A2g, null);
        meta_description = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("thumbnail", 9, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2199));
        meta_thumbnail = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("status", 7, c260330A2a, null);
        meta_status = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("icon", 6, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2198));
        meta_icon = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk(MiPushMessage.KEY_EXTRA, 98, c260390A2g, null);
        meta_extra = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("log_extra", 99, c260390A2g, null);
        meta_log_extra = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk11, c21247917yk5, c21247917yk10, c21247917yk9, c21247917yk6, c21247917yk4, c21247917yk2, c21247917yk, c21247917yk3, c21247917yk8};
        StampMessageInfo__ProtoDecoder$Companion$META$1 stampMessageInfo__ProtoDecoder$Companion$META$1 = new StampMessageInfo__ProtoDecoder$Companion$META$1(c2466209ej);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.StampInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247717yi(StampMessageInfo.class, c21247617yh, arrayList, stampMessageInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public StampMessageInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2466209ej.LIZ(flexDataNode);
    }
}
