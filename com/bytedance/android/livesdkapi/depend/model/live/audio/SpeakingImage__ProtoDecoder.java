package com.bytedance.android.livesdkapi.depend.model.live.audio;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2384511IFy;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS53S0000000_52;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class SpeakingImage__ProtoDecoder implements IProtoDecoder<SpeakingImage> {
    public static final C2384511IFy Companion;
    public static final InterfaceC21248117ym<SpeakingImage> META;
    public static final InterfaceC21252217zR meta_speaking_default_image;
    public static final InterfaceC21252217zR meta_speaking_high_image;
    public static final InterfaceC21252217zR meta_speaking_low_image;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_speaking_default_image$_anonymous_$0() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_speaking_high_image$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_speaking_low_image$_anonymous_$1() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    static {
        C2384511IFy c2384511IFy = new C2384511IFy();
        Companion = c2384511IFy;
        C21247917yk c21247917yk = new C21247917yk("speaking_high_image", 3, new C21247617yh("webcast.data.Image"), new AObjectS53S0000000_52(61));
        meta_speaking_high_image = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("speaking_default_image", 2, new C21247617yh("webcast.data.Image"), new AObjectS53S0000000_52(62));
        meta_speaking_default_image = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("speaking_low_image", 1, new C21247617yh("webcast.data.Image"), new AObjectS53S0000000_52(63));
        meta_speaking_low_image = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        SpeakingImage__ProtoDecoder$Companion$META$1 speakingImage__ProtoDecoder$Companion$META$1 = new SpeakingImage__ProtoDecoder$Companion$META$1(c2384511IFy);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AudioSpeakingImageList.SpeakingImage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(SpeakingImage.class, c21247617yh, arrayList, arrayList2, speakingImage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public SpeakingImage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2384511IFy.LIZ(flexDataNode);
    }
}
