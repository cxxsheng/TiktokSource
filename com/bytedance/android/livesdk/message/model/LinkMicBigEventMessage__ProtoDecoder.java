package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2593209zD;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicBigEventMessage__ProtoDecoder implements IProtoDecoder<LinkMicBigEventMessage> {
    public static final C2593209zD Companion;
    public static final InterfaceC21248117ym<LinkMicBigEventMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_init_linkmic_content;
    public static final InterfaceC21252217zR meta_ktv_effect_degrade_content;
    public static final InterfaceC21252217zR meta_msg_type;
    public static final InterfaceC21252217zR meta_prepare_download_song_materials_content;
    public static final InterfaceC21252217zR meta_send_signal_content;
    public static final InterfaceC21252217zR meta_switch_avatar_action_content;
    public static final InterfaceC21252217zR meta_switch_avatar_content;
    public static final InterfaceC21252217zR meta_switch_avatar_vad_mode_content;
    public static final InterfaceC21252217zR meta_switch_concert_volume_content;
    public static final InterfaceC21252217zR meta_switch_earphone_monitor_content;
    public static final InterfaceC21252217zR meta_switch_full_song_status_content;
    public static final InterfaceC21252217zR meta_switch_ktv_mode_content;
    public static final InterfaceC21252217zR meta_switch_lyric_status_content;
    public static final InterfaceC21252217zR meta_switch_scene_content;
    public static final InterfaceC21252217zR meta_switch_song_volume_content;
    public static final InterfaceC21252217zR meta_switch_tuning_effect_content;
    public static final InterfaceC21252217zR meta_switch_user_status_content;
    public static final InterfaceC21252217zR meta_turn_over_camera_content;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2593209zD c2593209zD = new C2593209zD();
        Companion = c2593209zD;
        C21247917yk c21247917yk = new C21247917yk("msg_type", 2, C260330A2a.LIZJ, null);
        meta_msg_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("init_linkmic_content", 3, new C21247617yh("webcast.im.InitLinkmicContent"), AFLambdaS301S0000000_5.get$arr$(1718));
        meta_init_linkmic_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("switch_scene_content", 4, new C21247617yh("webcast.im.SwitchSceneContent"), AFLambdaS301S0000000_5.get$arr$(1730));
        meta_switch_scene_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("switch_earphone_monitor_content", 5, new C21247617yh("webcast.im.SwitchEarphoneMonitorContent"), AFLambdaS301S0000000_5.get$arr$(1726));
        meta_switch_earphone_monitor_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("switch_ktv_mode_content", 6, new C21247617yh("webcast.im.SwitchKtvModeContent"), AFLambdaS301S0000000_5.get$arr$(1728));
        meta_switch_ktv_mode_content = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("switch_lyric_status_content", 7, new C21247617yh("webcast.im.SwitchLyricStatusContent"), AFLambdaS301S0000000_5.get$arr$(1729));
        meta_switch_lyric_status_content = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("switch_full_song_status_content", 8, new C21247617yh("webcast.im.SwitchFullSongStatusContent"), AFLambdaS301S0000000_5.get$arr$(1727));
        meta_switch_full_song_status_content = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("switch_tuning_effect_content", 9, new C21247617yh("webcast.im.SwitchTuningEffectContent"), AFLambdaS301S0000000_5.get$arr$(1732));
        meta_switch_tuning_effect_content = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("switch_song_volume_content", 10, new C21247617yh("webcast.im.SwitchSongVolumeContent"), AFLambdaS301S0000000_5.get$arr$(1731));
        meta_switch_song_volume_content = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("ktv_effect_degrade_content", 11, new C21247617yh("webcast.im.KtvEffectDegradeContent"), AFLambdaS301S0000000_5.get$arr$(1719));
        meta_ktv_effect_degrade_content = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("prepare_download_song_materials_content", 12, new C21247617yh("webcast.im.PrepareDownloadSongMaterialsContent"), AFLambdaS301S0000000_5.get$arr$(1720));
        meta_prepare_download_song_materials_content = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("switch_avatar_content", 13, new C21247617yh("webcast.im.SwitchAvatarContent"), AFLambdaS301S0000000_5.get$arr$(1723));
        meta_switch_avatar_content = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("switch_avatar_action_content", 14, new C21247617yh("webcast.im.SwitchAvatarActionContent"), AFLambdaS301S0000000_5.get$arr$(1722));
        meta_switch_avatar_action_content = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("switch_avatar_vad_mode_content", 15, new C21247617yh("webcast.im.SwitchAvatarVADModeContent"), AFLambdaS301S0000000_5.get$arr$(1724));
        meta_switch_avatar_vad_mode_content = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("switch_user_status_content", 16, new C21247617yh("webcast.im.SwitchUserStatusContent"), AFLambdaS301S0000000_5.get$arr$(1733));
        meta_switch_user_status_content = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("switch_concert_volume_content", 19, new C21247617yh("webcast.im.SwitchConcertVolumeContent"), AFLambdaS301S0000000_5.get$arr$(1725));
        meta_switch_concert_volume_content = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("turn_over_camera_content", 17, new C21247617yh("webcast.im.TurnOverCameraContent"), AFLambdaS301S0000000_5.get$arr$(1734));
        meta_turn_over_camera_content = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("send_signal_content", 18, new C21247617yh("webcast.im.SendSignalContent"), AFLambdaS301S0000000_5.get$arr$(1721));
        meta_send_signal_content = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1717));
        meta_common = c21247917yk19;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk17, c21247917yk16, c21247917yk8, c21247917yk14, c21247917yk4, c21247917yk7, c21247917yk18, c21247917yk5, c21247917yk6, c21247917yk13, c21247917yk19, c21247917yk3, c21247917yk, c21247917yk10, c21247917yk11, c21247917yk15, c21247917yk9, c21247917yk12};
        LinkMicBigEventMessage__ProtoDecoder$Companion$META$1 linkMicBigEventMessage__ProtoDecoder$Companion$META$1 = new LinkMicBigEventMessage__ProtoDecoder$Companion$META$1(c2593209zD);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicBigEventMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 19);
        META = new C21247817yj(LinkMicBigEventMessage.class, c21247617yh, arrayList, arrayList2, linkMicBigEventMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicBigEventMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2593209zD.LIZ(flexDataNode);
    }
}
