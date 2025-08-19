package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C264830AJi;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PSSelectedMessageInfo__ProtoDecoder implements IProtoDecoder<PSSelectedMessageInfo> {
    public static final C264830AJi Companion;
    public static final InterfaceC21248117ym<PSSelectedMessageInfo> META;
    public static final InterfaceC21252217zR meta_mode;
    public static final InterfaceC21252217zR meta_status;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C264830AJi c264830AJi = new C264830AJi();
        Companion = c264830AJi;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("status", 1, c0a2z, null);
        meta_status = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("mode", 2, c0a2z, null);
        meta_mode = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        PSSelectedMessageInfo__ProtoDecoder$Companion$META$1 pSSelectedMessageInfo__ProtoDecoder$Companion$META$1 = new PSSelectedMessageInfo__ProtoDecoder$Companion$META$1(c264830AJi);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.FeaturedPublicScreenConf");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(PSSelectedMessageInfo.class, c21247617yh, arrayList, pSSelectedMessageInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public PSSelectedMessageInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264830AJi.LIZ(flexDataNode);
    }
}
