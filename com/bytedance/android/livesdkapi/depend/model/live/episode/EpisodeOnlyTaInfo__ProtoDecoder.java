package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0ABV;
import X.C1607280rop;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EpisodeOnlyTaInfo__ProtoDecoder implements IProtoDecoder<EpisodeOnlyTaInfo> {
    public static final C0ABV Companion;
    public static final InterfaceC21248117ym<EpisodeOnlyTaInfo> META;
    public static final InterfaceC21252217zR meta_Tas;
    public static final InterfaceC21252217zR meta_full_avatar;
    public static final InterfaceC21252217zR meta_full_text;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0ABV c0abv = new C0ABV();
        Companion = c0abv;
        C21247917yk c21247917yk = new C21247917yk("full_avatar", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2878));
        meta_full_avatar = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("Tas", 3, new C1607280rop(new C21247617yh("webcast.data.OnlyTaSegments")), AFLambdaS301S0000000_5.get$arr$(2877));
        meta_Tas = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("full_text", 1, C260390A2g.LIZJ, null);
        meta_full_text = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        EpisodeOnlyTaInfo__ProtoDecoder$Companion$META$1 episodeOnlyTaInfo__ProtoDecoder$Companion$META$1 = new EpisodeOnlyTaInfo__ProtoDecoder$Companion$META$1(c0abv);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.OnlyTaInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(EpisodeOnlyTaInfo.class, c21247617yh, arrayList, episodeOnlyTaInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public EpisodeOnlyTaInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ABV.LIZ(flexDataNode);
    }
}
