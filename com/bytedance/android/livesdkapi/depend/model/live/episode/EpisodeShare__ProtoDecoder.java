package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0AC1;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EpisodeShare__ProtoDecoder implements IProtoDecoder<EpisodeShare> {
    public static final C0AC1 Companion;
    public static final InterfaceC21248117ym<EpisodeShare> META;
    public static final InterfaceC21252217zR meta_anchor_share_text;
    public static final InterfaceC21252217zR meta_share_url;
    public static final InterfaceC21252217zR meta_user_share_text;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0AC1 c0ac1 = new C0AC1();
        Companion = c0ac1;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("anchor_share_text", 2, c260390A2g, null);
        meta_anchor_share_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("share_url", 1, c260390A2g, null);
        meta_share_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("user_share_text", 3, c260390A2g, null);
        meta_user_share_text = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        EpisodeShare__ProtoDecoder$Companion$META$1 episodeShare__ProtoDecoder$Companion$META$1 = new EpisodeShare__ProtoDecoder$Companion$META$1(c0ac1);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Share");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(EpisodeShare.class, c21247617yh, arrayList, episodeShare__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public EpisodeShare decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AC1.LIZ(flexDataNode);
    }
}
