package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C0AC0;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EpisodeStatistics__ProtoDecoder implements IProtoDecoder<EpisodeStatistics> {
    public static final C0AC0 Companion;
    public static final InterfaceC21248117ym<EpisodeStatistics> META;
    public static final InterfaceC21252217zR meta_comment_count;
    public static final InterfaceC21252217zR meta_digg_count;
    public static final InterfaceC21252217zR meta_download_count;
    public static final InterfaceC21252217zR meta_forward_count;
    public static final InterfaceC21252217zR meta_id;
    public static final InterfaceC21252217zR meta_lose_comment_count;
    public static final InterfaceC21252217zR meta_lose_count;
    public static final InterfaceC21252217zR meta_play_count;
    public static final InterfaceC21252217zR meta_share_count;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0AC0 c0ac0 = new C0AC0();
        Companion = c0ac0;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("download_count", 4, c0a2z, null);
        meta_download_count = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("comment_count", 2, c0a2z, null);
        meta_comment_count = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("id", 1, C260390A2g.LIZJ, null);
        meta_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("play_count", 5, c0a2z, null);
        meta_play_count = c21247917yk4;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("lose_count", 8, c260330A2a, null);
        meta_lose_count = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("share_count", 6, c0a2z, null);
        meta_share_count = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("digg_count", 3, c0a2z, null);
        meta_digg_count = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("forward_count", 7, c0a2z, null);
        meta_forward_count = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("lose_comment_count", 9, c260330A2a, null);
        meta_lose_comment_count = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk6, c21247917yk9, c21247917yk7, c21247917yk8, c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk};
        EpisodeStatistics__ProtoDecoder$Companion$META$1 episodeStatistics__ProtoDecoder$Companion$META$1 = new EpisodeStatistics__ProtoDecoder$Companion$META$1(c0ac0);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Statistics");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247817yj(EpisodeStatistics.class, c21247617yh, arrayList, arrayList2, episodeStatistics__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public EpisodeStatistics decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AC0.LIZ(flexDataNode);
    }
}
