package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A2Z;
import X.C0AO6;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BanUser__ProtoDecoder implements IProtoDecoder<BanUser> {
    public static final C0AO6 Companion;
    public static final InterfaceC21248117ym<BanUser> META;
    public static final InterfaceC21252217zR meta_anchor_explain;
    public static final InterfaceC21252217zR meta_audience_explain;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_reason;
    public static final InterfaceC21252217zR meta_url;
    public static final InterfaceC21252217zR meta_user_id;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AO6 c0ao6 = new C0AO6();
        Companion = c0ao6;
        C21247917yk c21247917yk = new C21247917yk("user_id", 1, C0A2Z.LIZJ, null);
        meta_user_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("open_id", 5000, c260390A2g, null);
        meta_open_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushCommandMessage.KEY_REASON, 2, c260390A2g, null);
        meta_reason = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("url", 3, c260390A2g, null);
        meta_url = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("anchor_explain", 4, c260390A2g, null);
        meta_anchor_explain = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("audience_explain", 5, c260390A2g, null);
        meta_audience_explain = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2, c21247917yk5, c21247917yk6, c21247917yk4};
        BanUser__ProtoDecoder$Companion$META$1 banUser__ProtoDecoder$Companion$META$1 = new BanUser__ProtoDecoder$Companion$META$1(c0ao6);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BanUser");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(BanUser.class, c21247617yh, arrayList, arrayList2, banUser__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public BanUser decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AO6.LIZ(flexDataNode);
    }
}
