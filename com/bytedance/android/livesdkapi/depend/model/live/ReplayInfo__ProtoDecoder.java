package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.C262910ABy;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ReplayInfo__ProtoDecoder implements IProtoDecoder<ReplayInfo> {
    public static final C262910ABy Companion;
    public static final InterfaceC21248117ym<ReplayInfo> META;
    public static final InterfaceC21252217zR meta_content_uniq_id;
    public static final InterfaceC21252217zR meta_replay_duration;
    public static final InterfaceC21252217zR meta_replay_url;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262910ABy c262910ABy = new C262910ABy();
        Companion = c262910ABy;
        C21247917yk c21247917yk = new C21247917yk("replay_duration", 1, C0A2Z.LIZJ, null);
        meta_replay_duration = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("replay_url", 2, c260390A2g, null);
        meta_replay_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("content_uniq_id", 3, c260390A2g, null);
        meta_content_uniq_id = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        ReplayInfo__ProtoDecoder$Companion$META$1 replayInfo__ProtoDecoder$Companion$META$1 = new ReplayInfo__ProtoDecoder$Companion$META$1(c262910ABy);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomReplayInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(ReplayInfo.class, c21247617yh, arrayList, arrayList2, replayInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ReplayInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262910ABy.LIZ(flexDataNode);
    }
}
