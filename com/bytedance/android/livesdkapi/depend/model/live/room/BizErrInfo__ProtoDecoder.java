package com.bytedance.android.livesdkapi.depend.model.live.room;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C265870ANi;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BizErrInfo__ProtoDecoder implements IProtoDecoder<BizErrInfo> {
    public static final C265870ANi Companion;
    public static final InterfaceC21248117ym<BizErrInfo> META;
    public static final InterfaceC21252217zR meta_err_code;
    public static final InterfaceC21252217zR meta_err_msg;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265870ANi c265870ANi = new C265870ANi();
        Companion = c265870ANi;
        C21247917yk c21247917yk = new C21247917yk("err_code", 1, C0A2Z.LIZJ, null);
        meta_err_code = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("err_msg", 2, C260390A2g.LIZJ, null);
        meta_err_msg = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        BizErrInfo__ProtoDecoder$Companion$META$1 bizErrInfo__ProtoDecoder$Companion$META$1 = new BizErrInfo__ProtoDecoder$Companion$META$1(c265870ANi);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.BizErrInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(BizErrInfo.class, c21247617yh, arrayList, bizErrInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public BizErrInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265870ANi.LIZ(flexDataNode);
    }
}
