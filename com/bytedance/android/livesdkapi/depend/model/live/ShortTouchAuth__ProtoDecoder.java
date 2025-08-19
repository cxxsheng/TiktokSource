package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AG9;
import X.C21247617yh;
import X.C21247717yi;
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
public final class ShortTouchAuth__ProtoDecoder implements IProtoDecoder<ShortTouchAuth> {
    public static final C0AG9 Companion;
    public static final InterfaceC21248117ym<ShortTouchAuth> META;
    public static final InterfaceC21252217zR meta_commerce_lottery;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C0AG9 c0ag9 = new C0AG9();
        Companion = c0ag9;
        C21247917yk c21247917yk = new C21247917yk("commerce_lottery", 1, C260330A2a.LIZJ, null);
        meta_commerce_lottery = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        ShortTouchAuth__ProtoDecoder$Companion$META$1 shortTouchAuth__ProtoDecoder$Companion$META$1 = new ShortTouchAuth__ProtoDecoder$Companion$META$1(c0ag9);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ShortTouchAuth");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(ShortTouchAuth.class, c21247617yh, arrayList, shortTouchAuth__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ShortTouchAuth decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AG9.LIZ(flexDataNode);
    }
}
