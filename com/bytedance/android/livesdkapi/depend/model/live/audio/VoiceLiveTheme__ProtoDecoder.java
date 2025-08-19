package com.bytedance.android.livesdkapi.depend.model.live.audio;

import X.C0A2Z;
import X.C1607280rop;
import X.C1IG0;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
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
public final class VoiceLiveTheme__ProtoDecoder implements IProtoDecoder<VoiceLiveTheme> {
    public static final C1IG0 Companion;
    public static final InterfaceC21248117ym<VoiceLiveTheme> META;
    public static final InterfaceC21252217zR meta_animateInfo;
    public static final InterfaceC21252217zR meta_bgStatus;
    public static final InterfaceC21252217zR meta_bg_type;
    public static final InterfaceC21252217zR meta_colorMicBG;
    public static final InterfaceC21252217zR meta_colorMicLine;
    public static final InterfaceC21252217zR meta_colorMicText;
    public static final InterfaceC21252217zR meta_empty_end_color;
    public static final InterfaceC21252217zR meta_empty_start_color;
    public static final InterfaceC21252217zR meta_end_time;
    public static final InterfaceC21252217zR meta_format_type;
    public static final InterfaceC21252217zR meta_iconMicLock;
    public static final InterfaceC21252217zR meta_iconMicNormals;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_image;
    public static final InterfaceC21252217zR meta_imageAnimatedBG;
    public static final InterfaceC21252217zR meta_imageChatJoinIcon;
    public static final InterfaceC21252217zR meta_imageColdBG;
    public static final InterfaceC21252217zR meta_imageNormalAvatar;
    public static final InterfaceC21252217zR meta_imageStartupAvatar;
    public static final InterfaceC21252217zR meta_imageStaticBG;
    public static final InterfaceC21252217zR meta_imageThumbnail;
    public static final InterfaceC21252217zR meta_image_uri;
    public static final InterfaceC21252217zR meta_img_type;
    public static final InterfaceC21252217zR meta_micBGColorValue;
    public static final InterfaceC21252217zR meta_play_mode;
    public static final InterfaceC21252217zR meta_public_screen_color_value;
    public static final InterfaceC21252217zR meta_speakingImageList;
    public static final InterfaceC21252217zR meta_speaking_image_v2;
    public static final InterfaceC21252217zR meta_start_time;
    public static final InterfaceC21252217zR meta_status_color_value;
    public static final InterfaceC21252217zR meta_themeLabel;
    public static final InterfaceC21252217zR meta_theme_tag;
    public static final InterfaceC21252217zR meta_time_limit;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_iconMicLock$_anonymous_$11() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_iconMicNormals$_anonymous_$2() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_image$_anonymous_$1() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_imageAnimatedBG$_anonymous_$7() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_imageChatJoinIcon$_anonymous_$4() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_imageColdBG$_anonymous_$10() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_imageNormalAvatar$_anonymous_() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_imageStartupAvatar$_anonymous_$8() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_imageStaticBG$_anonymous_$6() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_imageThumbnail$_anonymous_$3() {
        return C21247217yd.LIZJ(IImageModel.class);
    }

    public static final Type meta_animateInfo$_anonymous_$9() {
        AnimatedBgInfo.Companion.getClass();
        return AnimatedBgInfo.META;
    }

    public static final Type meta_speakingImageList$_anonymous_$0() {
        AudioSpeakingImageList__ProtoDecoder.Companion.getClass();
        return AudioSpeakingImageList__ProtoDecoder.META;
    }

    public static final Type meta_speaking_image_v2$_anonymous_$5() {
        AudioSpeakingImageList__ProtoDecoder.Companion.getClass();
        return AudioSpeakingImageList__ProtoDecoder.META;
    }

    static {
        C1IG0 c1ig0 = new C1IG0();
        Companion = c1ig0;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("img_type", 3, c260330A2a, null);
        meta_img_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("imageNormalAvatar", 7, new C21247617yh("webcast.data.Image"), new AObjectS53S0000000_52(64));
        meta_imageNormalAvatar = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("theme_tag", 30, c260390A2g, null);
        meta_theme_tag = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("speakingImageList", 11, new C21247617yh("webcast.data.AudioSpeakingImageList"), new AObjectS53S0000000_52(71));
        meta_speakingImageList = c21247917yk4;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("start_time", 31, c0a2z, null);
        meta_start_time = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("image", 4, new C21247617yh("webcast.data.Image"), new AObjectS53S0000000_52(72));
        meta_image = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("format_type", 33, c260330A2a, null);
        meta_format_type = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("status_color_value", 12, c260390A2g, null);
        meta_status_color_value = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("iconMicNormals", 20, new C1607280rop(new C21247617yh("webcast.data.Image")), new AObjectS53S0000000_52(73));
        meta_iconMicNormals = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("id", 1, c0a2z, null);
        meta_id = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("imageThumbnail", 5, new C21247617yh("webcast.data.Image"), new AObjectS53S0000000_52(74));
        meta_imageThumbnail = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("imageChatJoinIcon", 9, new C21247617yh("webcast.data.Image"), new AObjectS53S0000000_52(55));
        meta_imageChatJoinIcon = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("speaking_image_v2", 34, new C21247617yh("webcast.data.AudioSpeakingImageList"), new AObjectS53S0000000_52(56));
        meta_speaking_image_v2 = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("colorMicBG", 24, c260390A2g, null);
        meta_colorMicBG = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("imageStaticBG", 10, new C21247617yh("webcast.data.Image"), new AObjectS53S0000000_52(65));
        meta_imageStaticBG = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("time_limit", 14, c260330A2a, null);
        meta_time_limit = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("imageAnimatedBG", 6, new C21247617yh("webcast.data.Image"), new AObjectS53S0000000_52(66));
        meta_imageAnimatedBG = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("micBGColorValue", 19, c260390A2g, null);
        meta_micBGColorValue = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("bg_type", 15, c260330A2a, null);
        meta_bg_type = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("end_time", 32, c0a2z, null);
        meta_end_time = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("colorMicText", 22, c260390A2g, null);
        meta_colorMicText = c21247917yk21;
        C21247917yk c21247917yk22 = new C21247917yk("imageStartupAvatar", 8, new C21247617yh("webcast.data.Image"), new AObjectS53S0000000_52(67));
        meta_imageStartupAvatar = c21247917yk22;
        C21247917yk c21247917yk23 = new C21247917yk("empty_start_color", 16, c260390A2g, null);
        meta_empty_start_color = c21247917yk23;
        C21247917yk c21247917yk24 = new C21247917yk("animateInfo", 27, new C21247617yh("webcast.data.AnimatedBgInfo"), new AObjectS53S0000000_52(68));
        meta_animateInfo = c21247917yk24;
        C21247917yk c21247917yk25 = new C21247917yk("image_uri", 2, c260390A2g, null);
        meta_image_uri = c21247917yk25;
        C21247917yk c21247917yk26 = new C21247917yk("bgStatus", 26, c260330A2a, null);
        meta_bgStatus = c21247917yk26;
        C21247917yk c21247917yk27 = new C21247917yk("imageColdBG", 18, new C21247617yh("webcast.data.Image"), new AObjectS53S0000000_52(69));
        meta_imageColdBG = c21247917yk27;
        C21247917yk c21247917yk28 = new C21247917yk("empty_end_color", 17, c260390A2g, null);
        meta_empty_end_color = c21247917yk28;
        C21247917yk c21247917yk29 = new C21247917yk("iconMicLock", 21, new C21247617yh("webcast.data.Image"), new AObjectS53S0000000_52(70));
        meta_iconMicLock = c21247917yk29;
        C21247917yk c21247917yk30 = new C21247917yk("public_screen_color_value", 13, c260390A2g, null);
        meta_public_screen_color_value = c21247917yk30;
        C21247917yk c21247917yk31 = new C21247917yk("themeLabel", 25, c260390A2g, null);
        meta_themeLabel = c21247917yk31;
        C21247917yk c21247917yk32 = new C21247917yk("colorMicLine", 23, c260390A2g, null);
        meta_colorMicLine = c21247917yk32;
        C21247917yk c21247917yk33 = new C21247917yk("play_mode", 29, c260330A2a, null);
        meta_play_mode = c21247917yk33;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk31, c21247917yk16, c21247917yk30, c21247917yk18, c21247917yk9, c21247917yk26, c21247917yk22, c21247917yk23, c21247917yk28, c21247917yk33, c21247917yk10, c21247917yk11, c21247917yk2, c21247917yk21, c21247917yk, c21247917yk6, c21247917yk19, c21247917yk25, c21247917yk24, c21247917yk20, c21247917yk3, c21247917yk4, c21247917yk12, c21247917yk17, c21247917yk15, c21247917yk5, c21247917yk7, c21247917yk14, c21247917yk27, c21247917yk32, c21247917yk8, c21247917yk13, c21247917yk29};
        VoiceLiveTheme__ProtoDecoder$Companion$META$1 voiceLiveTheme__ProtoDecoder$Companion$META$1 = new VoiceLiveTheme__ProtoDecoder$Companion$META$1(c1ig0);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AudioBGData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 33);
        META = new C21247817yj(VoiceLiveTheme.class, c21247617yh, arrayList, arrayList2, voiceLiveTheme__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public VoiceLiveTheme decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1IG0.LIZ(flexDataNode);
    }
}
