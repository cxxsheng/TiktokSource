package com.bytedance.android.livesdkapi.depend.model.live.roomchannel;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C266740AQr;
import X.C266750AQs;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class FansChannelCreateInfo__ProtoDecoder implements IProtoDecoder<C266750AQs> {
    public static final C266740AQr Companion;
    public static final InterfaceC21248117ym<C266750AQs> META;
    public static final InterfaceC21252217zR meta_fans_channel_type;
    public static final InterfaceC21252217zR meta_group_id;
    public static final InterfaceC21252217zR meta_group_id_str;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C266740AQr c266740AQr = new C266740AQr();
        Companion = c266740AQr;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("fans_channel_type", 1, c0a2z, null);
        meta_fans_channel_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("group_id", 2, c0a2z, null);
        meta_group_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("group_id_str", 3, C260390A2g.LIZJ, null);
        meta_group_id_str = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        FansChannelCreateInfo__ProtoDecoder$Companion$META$1 fansChannelCreateInfo__ProtoDecoder$Companion$META$1 = new FansChannelCreateInfo__ProtoDecoder$Companion$META$1(c266740AQr);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.FansChannelCreateInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C266750AQs.class, c21247617yh, arrayList, fansChannelCreateInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C266750AQs decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266740AQr.LIZ(flexDataNode);
    }
}
