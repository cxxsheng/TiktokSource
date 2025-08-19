package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C264820AJh;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomInteractData__ProtoDecoder implements IProtoDecoder<RoomInteractData> {
    public static final C264820AJh Companion;
    public static final InterfaceC21248117ym<RoomInteractData> META;
    public static final InterfaceC21252217zR meta_featured_public_screen_data;
    public static final InterfaceC21252217zR meta_input_default_config;
    public static final InterfaceC21252217zR meta_landscape_comment_style;
    public static final InterfaceC21252217zR meta_low_pcu_guide_info;
    public static final InterfaceC21252217zR meta_public_room_intro_label;
    public static final InterfaceC21252217zR meta_public_screen_speed_conf;
    public static final InterfaceC21252217zR meta_vs_component_extra;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_vs_component_extra$_anonymous_$4() {
        return C21247217yd.LIZJ(IEpisodeExtraInfo.class);
    }

    public static final Type meta_featured_public_screen_data$_anonymous_$2() {
        PSSelectedMessageInfo__ProtoDecoder.Companion.getClass();
        return PSSelectedMessageInfo__ProtoDecoder.META;
    }

    public static final Type meta_low_pcu_guide_info$_anonymous_$3() {
        LowPcuGuideData__ProtoDecoder.Companion.getClass();
        return LowPcuGuideData__ProtoDecoder.META;
    }

    public static final Type meta_public_room_intro_label$_anonymous_$0() {
        RoomIntroLabel__ProtoDecoder.Companion.getClass();
        return RoomIntroLabel__ProtoDecoder.META;
    }

    public static final Type meta_public_screen_speed_conf$_anonymous_$1() {
        PublicScreenSpeedConfig__ProtoDecoder.Companion.getClass();
        return PublicScreenSpeedConfig__ProtoDecoder.META;
    }

    static {
        C264820AJh c264820AJh = new C264820AJh();
        Companion = c264820AJh;
        C21247917yk c21247917yk = new C21247917yk("input_default_config", 6, new C21247617yh("webcast.data.InputDefaultConfig"), new AObjectS15S0000000_5(373));
        meta_input_default_config = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("public_room_intro_label", 5, new C21247617yh("webcast.data.RoomIntroLabel"), new AObjectS15S0000000_5(375));
        meta_public_room_intro_label = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("public_screen_speed_conf", 4, new C21247617yh("webcast.data.PublicScreenSpeedConf"), new AObjectS15S0000000_5(377));
        meta_public_screen_speed_conf = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("featured_public_screen_data", 3, new C21247617yh("webcast.data.FeaturedPublicScreenConf"), new AObjectS15S0000000_5(380));
        meta_featured_public_screen_data = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("low_pcu_guide_info", 7, new C21247617yh("webcast.data.LowPcuGuideData"), new AObjectS15S0000000_5(405));
        meta_low_pcu_guide_info = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("landscape_comment_style", 1, C0A2Z.LIZJ, null);
        meta_landscape_comment_style = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("vs_component_extra", 2, new C21247617yh("webcast.data.EpisodeExtraInfo"), new AObjectS15S0000000_5(406));
        meta_vs_component_extra = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk2, c21247917yk7, c21247917yk, c21247917yk5, c21247917yk4, c21247917yk3};
        RoomInteractData__ProtoDecoder$Companion$META$1 roomInteractData__ProtoDecoder$Companion$META$1 = new RoomInteractData__ProtoDecoder$Companion$META$1(c264820AJh);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomInteractData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(RoomInteractData.class, c21247617yh, arrayList, roomInteractData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RoomInteractData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264820AJh.LIZ(flexDataNode);
    }
}
