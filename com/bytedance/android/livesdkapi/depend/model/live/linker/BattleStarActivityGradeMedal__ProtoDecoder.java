package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0ALG;
import X.C0ALH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
public final class BattleStarActivityGradeMedal__ProtoDecoder implements IProtoDecoder<C0ALH> {
    public static final C0ALG Companion;
    public static final InterfaceC21248117ym<C0ALH> META;
    public static final InterfaceC21252217zR meta_grade_medal;
    public static final InterfaceC21252217zR meta_level_image;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_grade_medal$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_level_image$_anonymous_$0() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    static {
        C0ALG c0alg = new C0ALG();
        Companion = c0alg;
        C21247917yk c21247917yk = new C21247917yk("grade_medal", 1, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(384));
        meta_grade_medal = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("level_image", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(386));
        meta_level_image = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        BattleStarActivityGradeMedal__ProtoDecoder$Companion$META$1 battleStarActivityGradeMedal__ProtoDecoder$Companion$META$1 = new BattleStarActivityGradeMedal__ProtoDecoder$Companion$META$1(c0alg);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleStarActivityGradeMedal");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C0ALH.class, c21247617yh, arrayList, battleStarActivityGradeMedal__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0ALH decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ALG.LIZ(flexDataNode);
    }
}
