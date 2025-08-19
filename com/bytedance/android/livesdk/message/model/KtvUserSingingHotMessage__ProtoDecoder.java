package com.bytedance.android.livesdk.message.model;

import X.C0A0W;
import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class KtvUserSingingHotMessage__ProtoDecoder implements IProtoDecoder<KtvUserSingingHotMessage> {
    public static final C0A0W Companion;
    public static final InterfaceC21248117ym<KtvUserSingingHotMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_hot;
    public static final InterfaceC21252217zR meta_hot_level;
    public static final InterfaceC21252217zR meta_hot_status;
    public static final InterfaceC21252217zR meta_level2_threshold;
    public static final InterfaceC21252217zR meta_level3_threshold;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_song_id;
    public static final InterfaceC21252217zR meta_user_id;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C0A0W c0a0w = new C0A0W();
        Companion = c0a0w;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("song_id", 5, c0a2z, null);
        meta_song_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("hot", 2, c0a2z, null);
        meta_hot = c21247917yk2;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("hot_level", 4, c260330A2a, null);
        meta_hot_level = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("user_id", 6, c0a2z, null);
        meta_user_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("open_id", 5000, C260390A2g.LIZJ, null);
        meta_open_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("hot_status", 3, c260330A2a, null);
        meta_hot_status = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("level2_threshold", 7, c0a2z, null);
        meta_level2_threshold = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("level3_threshold", 8, c0a2z, null);
        meta_level3_threshold = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1642));
        meta_common = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk, c21247917yk3, c21247917yk9, c21247917yk4, c21247917yk5, c21247917yk2, c21247917yk6, c21247917yk7};
        KtvUserSingingHotMessage__ProtoDecoder$Companion$META$1 ktvUserSingingHotMessage__ProtoDecoder$Companion$META$1 = new KtvUserSingingHotMessage__ProtoDecoder$Companion$META$1(c0a0w);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.KTVUserSingingHotMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247817yj(KtvUserSingingHotMessage.class, c21247617yh, arrayList, arrayList2, ktvUserSingingHotMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public KtvUserSingingHotMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A0W.LIZ(flexDataNode);
    }
}
