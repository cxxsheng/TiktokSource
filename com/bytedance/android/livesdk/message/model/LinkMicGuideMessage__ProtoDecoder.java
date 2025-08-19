package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2595309zY;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicGuideMessage__ProtoDecoder implements IProtoDecoder<LinkMicGuideMessage> {
    public static final C2595309zY Companion;
    public static final InterfaceC21248117ym<LinkMicGuideMessage> META;
    public static final InterfaceC21252217zR meta_anchor_info;
    public static final InterfaceC21252217zR meta_call_to_linkmic_content;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_create_group_chat_guide_content;
    public static final InterfaceC21252217zR meta_create_teamfight_guide_content;
    public static final InterfaceC21252217zR meta_cross_link_guide_audio_bubble_animation_content;
    public static final InterfaceC21252217zR meta_cross_link_guide_bubble_content;
    public static final InterfaceC21252217zR meta_cue_threshold;
    public static final InterfaceC21252217zR meta_guest_battle_bubble_guide_content;
    public static final InterfaceC21252217zR meta_guideline_type;
    public static final InterfaceC21252217zR meta_join_group_chat_guide_content;
    public static final InterfaceC21252217zR meta_ktv_add_song_guide_content;
    public static final InterfaceC21252217zR meta_linkmic_follow_effect_content;
    public static final InterfaceC21252217zR meta_normal_paid_linkmic_explain_card_content;
    public static final InterfaceC21252217zR meta_normal_paid_linkmic_migrate_to_play_content;
    public static final InterfaceC21252217zR meta_pk_link_bubble_content;
    public static final InterfaceC21252217zR meta_play_mode_guide_bubble_content;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C2595309zY c2595309zY = new C2595309zY();
        Companion = c2595309zY;
        C21247917yk c21247917yk = new C21247917yk("anchor_info", 2, new C21247617yh("webcast.im.LinkMicGuideMessage.AnchorInfo"), AFLambdaS301S0000000_5.get$arr$(1753));
        meta_anchor_info = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("cue_threshold", 3, c0a2z, null);
        meta_cue_threshold = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("guideline_type", 4, c0a2z, null);
        meta_guideline_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("call_to_linkmic_content", 20, new C21247617yh("webcast.im.CallToLinkmicContent"), AFLambdaS301S0000000_5.get$arr$(1754));
        meta_call_to_linkmic_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("ktv_add_song_guide_content", 21, new C21247617yh("webcast.im.KtvAddSongGuideContent"), AFLambdaS301S0000000_5.get$arr$(1762));
        meta_ktv_add_song_guide_content = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("create_group_chat_guide_content", 22, new C21247617yh("webcast.im.CreateGroupChatGuideContent"), AFLambdaS301S0000000_5.get$arr$(1756));
        meta_create_group_chat_guide_content = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("join_group_chat_guide_content", 23, new C21247617yh("webcast.im.JoinGroupChatGuideContent"), AFLambdaS301S0000000_5.get$arr$(1761));
        meta_join_group_chat_guide_content = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("guest_battle_bubble_guide_content", 24, new C21247617yh("webcast.im.GuestBattleBubbleGuideContent"), AFLambdaS301S0000000_5.get$arr$(1760));
        meta_guest_battle_bubble_guide_content = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("normal_paid_linkmic_explain_card_content", 26, new C21247617yh("webcast.im.NormalPaidLinkmicExplainCardContent"), AFLambdaS301S0000000_5.get$arr$(1764));
        meta_normal_paid_linkmic_explain_card_content = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("normal_paid_linkmic_migrate_to_play_content", 27, new C21247617yh("webcast.im.NormalPaidLinkmicMigrateToPlayContent"), AFLambdaS301S0000000_5.get$arr$(1765));
        meta_normal_paid_linkmic_migrate_to_play_content = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("create_teamfight_guide_content", 25, new C21247617yh("webcast.im.CreateTeamfightGuideContent"), AFLambdaS301S0000000_5.get$arr$(1757));
        meta_create_teamfight_guide_content = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("play_mode_guide_bubble_content", 30, new C21247617yh("webcast.im.PlayModeGuideBubbleContent"), AFLambdaS301S0000000_5.get$arr$(1767));
        meta_play_mode_guide_bubble_content = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("linkmic_follow_effect_content", 28, new C21247617yh("webcast.im.LinkmicFollowEffectContent"), AFLambdaS301S0000000_5.get$arr$(1763));
        meta_linkmic_follow_effect_content = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("pk_link_bubble_content", 29, new C21247617yh("webcast.im.PKLinkBubbleContent"), AFLambdaS301S0000000_5.get$arr$(1766));
        meta_pk_link_bubble_content = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("cross_link_guide_bubble_content", 31, new C21247617yh("webcast.im.CrossLinkGuideBubbleContent"), AFLambdaS301S0000000_5.get$arr$(1759));
        meta_cross_link_guide_bubble_content = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("cross_link_guide_audio_bubble_animation_content", 32, new C21247617yh("webcast.im.CrossLinkGuideAudioBubbleAnimationContent"), AFLambdaS301S0000000_5.get$arr$(1758));
        meta_cross_link_guide_audio_bubble_animation_content = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1755));
        meta_common = c21247917yk17;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk10, c21247917yk2, c21247917yk5, c21247917yk16, c21247917yk15, c21247917yk6, c21247917yk12, c21247917yk17, c21247917yk3, c21247917yk13, c21247917yk, c21247917yk14, c21247917yk8, c21247917yk9, c21247917yk7, c21247917yk4, c21247917yk11};
        LinkMicGuideMessage__ProtoDecoder$Companion$META$1 linkMicGuideMessage__ProtoDecoder$Companion$META$1 = new LinkMicGuideMessage__ProtoDecoder$Companion$META$1(c2595309zY);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMicGuideMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 17);
        META = new C21247817yj(LinkMicGuideMessage.class, c21247617yh, arrayList, arrayList2, linkMicGuideMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicGuideMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2595309zY.LIZ(flexDataNode);
    }
}
