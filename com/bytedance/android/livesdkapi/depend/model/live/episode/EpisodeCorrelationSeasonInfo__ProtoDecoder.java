package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C262530AAm;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EpisodeCorrelationSeasonInfo__ProtoDecoder implements IProtoDecoder<EpisodeCorrelationSeasonInfo> {
    public static final C262530AAm Companion;
    public static final InterfaceC21248117ym<EpisodeCorrelationSeasonInfo> META;
    public static final InterfaceC21252217zR meta_season_brief_info;
    public static final InterfaceC21252217zR meta_show_info;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262530AAm c262530AAm = new C262530AAm();
        Companion = c262530AAm;
        C21247917yk c21247917yk = new C21247917yk("show_info", 2, new C21247617yh("webcast.data.ShowCenterShowInfo"), AFLambdaS301S0000000_5.get$arr$(2840));
        meta_show_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("season_brief_info", 1, new C21247617yh("webcast.data.SeasonBriefInfo"), AFLambdaS301S0000000_5.get$arr$(2839));
        meta_season_brief_info = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        EpisodeCorrelationSeasonInfo__ProtoDecoder$Companion$META$1 episodeCorrelationSeasonInfo__ProtoDecoder$Companion$META$1 = new EpisodeCorrelationSeasonInfo__ProtoDecoder$Companion$META$1(c262530AAm);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EpisodeCorrelationSeasonInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(EpisodeCorrelationSeasonInfo.class, c21247617yh, arrayList, episodeCorrelationSeasonInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public EpisodeCorrelationSeasonInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262530AAm.LIZ(flexDataNode);
    }
}
