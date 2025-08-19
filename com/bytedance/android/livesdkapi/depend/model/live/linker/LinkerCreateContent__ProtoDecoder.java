package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0A2Z;
import X.C0AMF;
import X.C0AMG;
import X.C21247617yh;
import X.C21247717yi;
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
public final class LinkerCreateContent__ProtoDecoder implements IProtoDecoder<C0AMG> {
    public static final C0AMF Companion;
    public static final InterfaceC21248117ym<C0AMG> META;
    public static final InterfaceC21252217zR meta_link_type;
    public static final InterfaceC21252217zR meta_owner_id;
    public static final InterfaceC21252217zR meta_owner_open_id;
    public static final InterfaceC21252217zR meta_owner_room_id;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AMF c0amf = new C0AMF();
        Companion = c0amf;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("owner_id", 1, c0a2z, null);
        meta_owner_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("owner_open_id", 5000, C260390A2g.LIZJ, null);
        meta_owner_open_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("owner_room_id", 2, c0a2z, null);
        meta_owner_room_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("link_type", 3, c0a2z, null);
        meta_link_type = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk, c21247917yk3};
        LinkerCreateContent__ProtoDecoder$Companion$META$1 linkerCreateContent__ProtoDecoder$Companion$META$1 = new LinkerCreateContent__ProtoDecoder$Companion$META$1(c0amf);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerCreateContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C0AMG.class, c21247617yh, arrayList, linkerCreateContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AMG decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AMF.LIZ(flexDataNode);
    }
}
