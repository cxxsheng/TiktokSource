package com.bytedance.android.livesdk.message.model;

import X.C0A04;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class GiftIMPriority__ProtoDecoder implements IProtoDecoder<GiftIMPriority> {
    public static final C0A04 Companion;
    public static final InterfaceC21248117ym<GiftIMPriority> META;
    public static final InterfaceC21252217zR meta_priority;
    public static final InterfaceC21252217zR meta_queue_sizes;
    public static final InterfaceC21252217zR meta_self_queue_priority;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C0A04 c0a04 = new C0A04();
        Companion = c0a04;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("queue_sizes", 1, new C1607280rop(c0a2z), null);
        meta_queue_sizes = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("self_queue_priority", 2, c0a2z, null);
        meta_self_queue_priority = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("priority", 3, c0a2z, null);
        meta_priority = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        GiftIMPriority__ProtoDecoder$Companion$META$1 giftIMPriority__ProtoDecoder$Companion$META$1 = new GiftIMPriority__ProtoDecoder$Companion$META$1(c0a04);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GiftIMPriority");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(GiftIMPriority.class, c21247617yh, arrayList, arrayList2, giftIMPriority__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public GiftIMPriority decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A04.LIZ(flexDataNode);
    }
}
