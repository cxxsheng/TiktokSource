package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A2Z;
import X.C0A6O;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkerInvitePrepareContent__ProtoDecoder implements IProtoDecoder<LinkerInvitePrepareContent> {
    public static final C0A6O Companion;
    public static final InterfaceC21248117ym<LinkerInvitePrepareContent> META;
    public static final InterfaceC21252217zR meta_count;
    public static final InterfaceC21252217zR meta_from_open_id;
    public static final InterfaceC21252217zR meta_from_room_id;
    public static final InterfaceC21252217zR meta_from_user_id;
    public static final InterfaceC21252217zR meta_sec_from_user_id;
    public static final InterfaceC21252217zR meta_vendor;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0A6O c0a6o = new C0A6O();
        Companion = c0a6o;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("from_room_id", 2, c0a2z, null);
        meta_from_room_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("vendor", 3, c0a2z, null);
        meta_vendor = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("sec_from_user_id", 4, c260390A2g, null);
        meta_sec_from_user_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("from_user_id", 1, c0a2z, null);
        meta_from_user_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("from_open_id", 5000, c260390A2g, null);
        meta_from_open_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("count", 5, c0a2z, null);
        meta_count = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk5, c21247917yk2, c21247917yk6, c21247917yk3, c21247917yk4};
        LinkerInvitePrepareContent__ProtoDecoder$Companion$META$1 linkerInvitePrepareContent__ProtoDecoder$Companion$META$1 = new LinkerInvitePrepareContent__ProtoDecoder$Companion$META$1(c0a6o);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkPrepareApplyContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(LinkerInvitePrepareContent.class, c21247617yh, arrayList, arrayList2, linkerInvitePrepareContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkerInvitePrepareContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A6O.LIZ(flexDataNode);
    }
}
