package com.bytedance.android.livesdk.message.model;

import X.C09YW;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomNotifyMessageExtra_Background__ProtoDecoder implements IProtoDecoder<RoomNotifyMessageExtra.Background> {
    public static final C09YW Companion;
    public static final InterfaceC21248117ym<RoomNotifyMessageExtra.Background> META;
    public static final InterfaceC21252217zR meta_height;
    public static final InterfaceC21252217zR meta_uri;
    public static final InterfaceC21252217zR meta_url_list;
    public static final InterfaceC21252217zR meta_width;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09YW c09yw = new C09YW();
        Companion = c09yw;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("uri", 4, c260390A2g, null);
        meta_uri = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("url_list", 3, new C1607280rop(c260390A2g), null);
        meta_url_list = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("width", 1, c260330A2a, null);
        meta_width = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("height", 2, c260330A2a, null);
        meta_height = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk, c21247917yk4};
        RoomNotifyMessageExtra_Background__ProtoDecoder$Companion$META$1 roomNotifyMessageExtra_Background__ProtoDecoder$Companion$META$1 = new RoomNotifyMessageExtra_Background__ProtoDecoder$Companion$META$1(c09yw);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.NotifyMessage.Background");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(RoomNotifyMessageExtra.Background.class, c21247617yh, arrayList, roomNotifyMessageExtra_Background__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomNotifyMessageExtra.Background decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09YW.LIZ(flexDataNode);
    }
}
