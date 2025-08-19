package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2536809q7;
import X.C2536909q8;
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
public final class RoomNotifyMessage__ProtoDecoder implements IProtoDecoder<C2536909q8> {
    public static final C2536809q7 Companion;
    public static final InterfaceC21248117ym<C2536909q8> META;
    public static final InterfaceC21252217zR meta_biz_scene;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_notify_class;
    public static final InterfaceC21252217zR meta_notify_type;
    public static final InterfaceC21252217zR meta_schema;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2536809q7 c2536809q7 = new C2536809q7();
        Companion = c2536809q7;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_CONTENT, 4, c260390A2g, null);
        meta_content = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("notify_type", 3, c0a2z, null);
        meta_notify_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("notify_class", 7, c0a2z, null);
        meta_notify_class = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("schema", 2, c260390A2g, null);
        meta_schema = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_EXTRA, 6, new C21247617yh("webcast.im.NotifyMessage.Extra"), AFLambdaS301S0000000_5.get$arr$(2142));
        meta_extra = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("user", 5, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(2143));
        meta_user = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("biz_scene", 100, c260390A2g, null);
        meta_biz_scene = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2141));
        meta_common = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk8, c21247917yk7, c21247917yk5, c21247917yk6, c21247917yk};
        RoomNotifyMessage__ProtoDecoder$Companion$META$1 roomNotifyMessage__ProtoDecoder$Companion$META$1 = new RoomNotifyMessage__ProtoDecoder$Companion$META$1(c2536809q7);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.NotifyMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(C2536909q8.class, c21247617yh, arrayList, roomNotifyMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2536909q8 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2536809q7.LIZ(flexDataNode);
    }
}
