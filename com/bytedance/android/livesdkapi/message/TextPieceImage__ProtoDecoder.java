package com.bytedance.android.livesdkapi.message;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260380A2f;
import X.C266010ANw;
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
public final class TextPieceImage__ProtoDecoder implements IProtoDecoder<TextPieceImage> {
    public static final C266010ANw Companion;
    public static final InterfaceC21248117ym<TextPieceImage> META;
    public static final InterfaceC21252217zR meta_image;
    public static final InterfaceC21252217zR meta_scaling_rate;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_image$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    static {
        C266010ANw c266010ANw = new C266010ANw();
        Companion = c266010ANw;
        C21247917yk c21247917yk = new C21247917yk("image", 1, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(439));
        meta_image = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("scaling_rate", 2, C260380A2f.LIZJ, null);
        meta_scaling_rate = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        TextPieceImage__ProtoDecoder$Companion$META$1 textPieceImage__ProtoDecoder$Companion$META$1 = new TextPieceImage__ProtoDecoder$Companion$META$1(c266010ANw);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TextPieceImage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(TextPieceImage.class, c21247617yh, arrayList, arrayList2, textPieceImage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TextPieceImage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266010ANw.LIZ(flexDataNode);
    }
}
