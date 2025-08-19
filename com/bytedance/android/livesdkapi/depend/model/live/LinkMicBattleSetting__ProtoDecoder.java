package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C264300AHh;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicBattleSetting__ProtoDecoder implements IProtoDecoder<LinkMicBattleSetting> {
    public static final C264300AHh Companion;
    public static final InterfaceC21248117ym<LinkMicBattleSetting> META;
    public static final InterfaceC21252217zR meta_activity_mode;
    public static final InterfaceC21252217zR meta_battle_id;
    public static final InterfaceC21252217zR meta_channel_id;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_finished;
    public static final InterfaceC21252217zR meta_match_type;
    public static final InterfaceC21252217zR meta_play_mode;
    public static final InterfaceC21252217zR meta_start_time_ms;
    public static final InterfaceC21252217zR meta_team_mode;
    public static final InterfaceC21252217zR meta_theme;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C264300AHh c264300AHh = new C264300AHh();
        Companion = c264300AHh;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("battle_id", 7, c0a2z, null);
        meta_battle_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("theme", 5, C260390A2g.LIZJ, null);
        meta_theme = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("activity_mode", 11, c0a2z, null);
        meta_activity_mode = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("match_type", 8, c0a2z, null);
        meta_match_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("start_time_ms", 4, c0a2z, null);
        meta_start_time_ms = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("team_mode", 10, c0a2z, null);
        meta_team_mode = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("duration", 2, c0a2z, null);
        meta_duration = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("channel_id", 1, c0a2z, null);
        meta_channel_id = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("finished", 6, c0a2z, null);
        meta_finished = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("play_mode", 9, c0a2z, null);
        meta_play_mode = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk6, c21247917yk, c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk9, c21247917yk10, c21247917yk5, c21247917yk8};
        LinkMicBattleSetting__ProtoDecoder$Companion$META$1 linkMicBattleSetting__ProtoDecoder$Companion$META$1 = new LinkMicBattleSetting__ProtoDecoder$Companion$META$1(c264300AHh);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkMic.LinkMicBattleSetting");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247817yj(LinkMicBattleSetting.class, c21247617yh, arrayList, arrayList2, linkMicBattleSetting__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkMicBattleSetting decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264300AHh.LIZ(flexDataNode);
    }
}
