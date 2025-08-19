package com.bytedance.android.livesdkapi.depend.model.live.audio;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2384521IFz;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS53S0000000_52;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class AudioSpeakingImageList__ProtoDecoder implements IProtoDecoder<AudioSpeakingImageList> {
    public static final C2384521IFz Companion;
    public static final InterfaceC21248117ym<AudioSpeakingImageList> META;
    public static final InterfaceC21252217zR meta_audio_stage_speaking_image;
    public static final InterfaceC21252217zR meta_female_speaking_image;
    public static final InterfaceC21252217zR meta_male_speaking_image;
    public static final InterfaceC21252217zR meta_unknown_speaking_image;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_audio_stage_speaking_image$_anonymous_() {
        SpeakingImage__ProtoDecoder.Companion.getClass();
        return SpeakingImage__ProtoDecoder.META;
    }

    public static final Type meta_female_speaking_image$_anonymous_$2() {
        SpeakingImage__ProtoDecoder.Companion.getClass();
        return SpeakingImage__ProtoDecoder.META;
    }

    public static final Type meta_male_speaking_image$_anonymous_$1() {
        SpeakingImage__ProtoDecoder.Companion.getClass();
        return SpeakingImage__ProtoDecoder.META;
    }

    public static final Type meta_unknown_speaking_image$_anonymous_$0() {
        SpeakingImage__ProtoDecoder.Companion.getClass();
        return SpeakingImage__ProtoDecoder.META;
    }

    static {
        C2384521IFz c2384521IFz = new C2384521IFz();
        Companion = c2384521IFz;
        C21247917yk c21247917yk = new C21247917yk("audio_stage_speaking_image", 4, new C21247617yh("webcast.data.AudioSpeakingImageList.SpeakingImage"), new AObjectS53S0000000_52(57));
        meta_audio_stage_speaking_image = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("unknown_speaking_image", 3, new C21247617yh("webcast.data.AudioSpeakingImageList.SpeakingImage"), new AObjectS53S0000000_52(58));
        meta_unknown_speaking_image = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("male_speaking_image", 1, new C21247617yh("webcast.data.AudioSpeakingImageList.SpeakingImage"), new AObjectS53S0000000_52(59));
        meta_male_speaking_image = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("female_speaking_image", 2, new C21247617yh("webcast.data.AudioSpeakingImageList.SpeakingImage"), new AObjectS53S0000000_52(60));
        meta_female_speaking_image = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3, c21247917yk4};
        AudioSpeakingImageList__ProtoDecoder$Companion$META$1 audioSpeakingImageList__ProtoDecoder$Companion$META$1 = new AudioSpeakingImageList__ProtoDecoder$Companion$META$1(c2384521IFz);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AudioSpeakingImageList");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(AudioSpeakingImageList.class, c21247617yh, arrayList, arrayList2, audioSpeakingImageList__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AudioSpeakingImageList decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2384521IFz.LIZ(flexDataNode);
    }
}
