package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C262790ABm;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class VsTopicInfo__ProtoDecoder implements IProtoDecoder<VsTopicInfo> {
    public static final C262790ABm Companion;
    public static final InterfaceC21248117ym<VsTopicInfo> META;
    public static final InterfaceC21252217zR meta_challenge_id;
    public static final InterfaceC21252217zR meta_challenge_name;
    public static final InterfaceC21252217zR meta_cover;
    public static final InterfaceC21252217zR meta_is_commerce;
    public static final InterfaceC21252217zR meta_play_count;
    public static final InterfaceC21252217zR meta_see_time;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262790ABm c262790ABm = new C262790ABm();
        Companion = c262790ABm;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("challenge_id", 1, c0a2z, null);
        meta_challenge_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("see_time", 6, new C21247617yh("webcast.data.TimePoint"), AFLambdaS301S0000000_5.get$arr$(3011));
        meta_see_time = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("challenge_name", 2, C260390A2g.LIZJ, null);
        meta_challenge_name = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("is_commerce", 3, C260360A2d.LIZJ, null);
        meta_is_commerce = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("play_count", 4, c0a2z, null);
        meta_play_count = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("cover", 5, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3010));
        meta_cover = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk, c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk2};
        VsTopicInfo__ProtoDecoder$Companion$META$1 vsTopicInfo__ProtoDecoder$Companion$META$1 = new VsTopicInfo__ProtoDecoder$Companion$META$1(c262790ABm);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TopicInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(VsTopicInfo.class, c21247617yh, arrayList, vsTopicInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public VsTopicInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262790ABm.LIZ(flexDataNode);
    }
}
