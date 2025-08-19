package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AGZ;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C263970AGa;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LivePlayTagInfo__ProtoDecoder implements IProtoDecoder<C263970AGa> {
    public static final C0AGZ Companion;
    public static final InterfaceC21248117ym<C263970AGa> META;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_url;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AGZ c0agz = new C0AGZ();
        Companion = c0agz;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("name", 2, c260390A2g, null);
        meta_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("url", 3, c260390A2g, null);
        meta_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_EXTRA, 4, c260390A2g, null);
        meta_extra = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        LivePlayTagInfo__ProtoDecoder$Companion$META$1 livePlayTagInfo__ProtoDecoder$Companion$META$1 = new LivePlayTagInfo__ProtoDecoder$Companion$META$1(c0agz);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomActivityTag");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C263970AGa.class, c21247617yh, arrayList, livePlayTagInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C263970AGa decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AGZ.LIZ(flexDataNode);
    }
}
