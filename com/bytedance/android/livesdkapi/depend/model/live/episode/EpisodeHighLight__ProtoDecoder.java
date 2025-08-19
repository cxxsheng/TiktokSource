package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C0ACB;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EpisodeHighLight__ProtoDecoder implements IProtoDecoder<EpisodeHighLight> {
    public static final C0ACB Companion;
    public static final InterfaceC21248117ym<EpisodeHighLight> META;
    public static final InterfaceC21252217zR meta_collection_id;
    public static final InterfaceC21252217zR meta_description;
    public static final InterfaceC21252217zR meta_hot;
    public static final InterfaceC21252217zR meta_image;
    public static final InterfaceC21252217zR meta_location;
    public static final InterfaceC21252217zR meta_location_end;
    public static final InterfaceC21252217zR meta_pid;
    public static final InterfaceC21252217zR meta_small_image;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0ACB c0acb = new C0ACB();
        Companion = c0acb;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("pid", 8, c260390A2g, null);
        meta_pid = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("small_image", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2876));
        meta_small_image = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("hot", 6, C260360A2d.LIZJ, null);
        meta_hot = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("location_end", 5, c0a2z, null);
        meta_location_end = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("collection_id", 7, c0a2z, null);
        meta_collection_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("location", 1, c0a2z, null);
        meta_location = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk(MiPushMessage.KEY_DESC, 2, c260390A2g, null);
        meta_description = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("image", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2875));
        meta_image = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk8, c21247917yk2, c21247917yk7, c21247917yk, c21247917yk4, c21247917yk6, c21247917yk3};
        EpisodeHighLight__ProtoDecoder$Companion$META$1 episodeHighLight__ProtoDecoder$Companion$META$1 = new EpisodeHighLight__ProtoDecoder$Companion$META$1(c0acb);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EpisodeHighLight");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(EpisodeHighLight.class, c21247617yh, arrayList, arrayList2, episodeHighLight__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public EpisodeHighLight decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ACB.LIZ(flexDataNode);
    }
}
