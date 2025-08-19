package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0ABE;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class VSBar__ProtoDecoder implements IProtoDecoder<VSBar> {
    public static final C0ABE Companion;
    public static final InterfaceC21248117ym<VSBar> META;
    public static final InterfaceC21252217zR meta_item_bar;
    public static final InterfaceC21252217zR meta_item_comment;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0ABE c0abe = new C0ABE();
        Companion = c0abe;
        C21247917yk c21247917yk = new C21247917yk("item_bar", 2, new C21247617yh("webcast.data.VSItemBar"), AFLambdaS301S0000000_5.get$arr$(2970));
        meta_item_bar = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("item_comment", 1, new C21247617yh("webcast.data.VSItemBar"), AFLambdaS301S0000000_5.get$arr$(2971));
        meta_item_comment = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        VSBar__ProtoDecoder$Companion$META$1 vSBar__ProtoDecoder$Companion$META$1 = new VSBar__ProtoDecoder$Companion$META$1(c0abe);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.VSBar");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(VSBar.class, c21247617yh, arrayList, vSBar__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public VSBar decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ABE.LIZ(flexDataNode);
    }
}
