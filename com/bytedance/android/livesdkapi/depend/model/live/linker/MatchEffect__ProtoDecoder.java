package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C265920ANn;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MatchEffect__ProtoDecoder implements IProtoDecoder<MatchEffect> {
    public static final C265920ANn Companion;
    public static final InterfaceC21248117ym<MatchEffect> META;
    public static final InterfaceC21252217zR meta_effect_resource;
    public static final InterfaceC21252217zR meta_show_effect;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_effect_resource$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    static {
        C265920ANn c265920ANn = new C265920ANn();
        Companion = c265920ANn;
        C21247917yk c21247917yk = new C21247917yk("show_effect", 1, C260360A2d.LIZJ, null);
        meta_show_effect = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("effect_resource", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(392));
        meta_effect_resource = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        MatchEffect__ProtoDecoder$Companion$META$1 matchEffect__ProtoDecoder$Companion$META$1 = new MatchEffect__ProtoDecoder$Companion$META$1(c265920ANn);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.MatchEffect");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(MatchEffect.class, c21247617yh, arrayList, arrayList2, matchEffect__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public MatchEffect decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265920ANn.LIZ(flexDataNode);
    }
}
