package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C072G;
import X.C0ABH;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EnterVideoResult__ProtoDecoder implements IProtoDecoder<C072G> {
    public static final C0ABH Companion;
    public static final InterfaceC21248117ym<C072G> META;
    public static final InterfaceC21252217zR meta_episode;
    public static final InterfaceC21252217zR meta_more;
    public static final InterfaceC21252217zR meta_not_report_pv;
    public static final InterfaceC21252217zR meta_vid_is_valid;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0ABH c0abh = new C0ABH();
        Companion = c0abh;
        C21247917yk c21247917yk = new C21247917yk("episode", 1, new C21247617yh("webcast.data.Episode"), AFLambdaS301S0000000_5.get$arr$(2836));
        meta_episode = c21247917yk;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("vid_is_valid", 3, c260360A2d, null);
        meta_vid_is_valid = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("not_report_pv", 4, c260360A2d, null);
        meta_not_report_pv = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("more", 2, new C21247617yh("webcast.data.MoreHighlight"), AFLambdaS301S0000000_5.get$arr$(2837));
        meta_more = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk};
        EnterVideoResult__ProtoDecoder$Companion$META$1 enterVideoResult__ProtoDecoder$Companion$META$1 = new EnterVideoResult__ProtoDecoder$Companion$META$1(c0abh);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.show.EnterRecordVideoResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C072G.class, c21247617yh, arrayList, enterVideoResult__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C072G decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ABH.LIZ(flexDataNode);
    }
}
