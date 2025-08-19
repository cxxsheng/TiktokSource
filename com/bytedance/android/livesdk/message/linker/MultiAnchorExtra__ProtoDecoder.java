package com.bytedance.android.livesdk.message.linker;

import X.C09VF;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MultiAnchorExtra__ProtoDecoder implements IProtoDecoder<MultiAnchorExtra> {
    public static final C09VF Companion;
    public static final InterfaceC21248117ym<MultiAnchorExtra> META;
    public static final InterfaceC21252217zR meta_invite_role;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09VF c09vf = new C09VF();
        Companion = c09vf;
        C21247917yk c21247917yk = new C21247917yk("invite_role", 1, C260330A2a.LIZJ, null);
        meta_invite_role = c21247917yk;
        MultiAnchorExtra__ProtoDecoder$Companion$META$1 multiAnchorExtra__ProtoDecoder$Companion$META$1 = new MultiAnchorExtra__ProtoDecoder$Companion$META$1(c09vf);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MultiAnchorExtra");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(MultiAnchorExtra.class, c21247617yh, arrayList, arrayList2, multiAnchorExtra__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public MultiAnchorExtra decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09VF.LIZ(flexDataNode);
    }
}
