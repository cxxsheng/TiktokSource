package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C262820ABp;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class VSPremiereToast__ProtoDecoder implements IProtoDecoder<VSPremiereToast> {
    public static final C262820ABp Companion;
    public static final InterfaceC21248117ym<VSPremiereToast> META;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_left_top_toast;
    public static final InterfaceC21252217zR meta_player_toast;
    public static final InterfaceC21252217zR meta_player_top_toast;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262820ABp c262820ABp = new C262820ABp();
        Companion = c262820ABp;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("player_toast", 2, c260390A2g, null);
        meta_player_toast = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("player_top_toast", 3, c260390A2g, null);
        meta_player_top_toast = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("icon", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2998));
        meta_icon = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("left_top_toast", 1, c260390A2g, null);
        meta_left_top_toast = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk, c21247917yk4};
        VSPremiereToast__ProtoDecoder$Companion$META$1 vSPremiereToast__ProtoDecoder$Companion$META$1 = new VSPremiereToast__ProtoDecoder$Companion$META$1(c262820ABp);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.VSPremiereToast");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(VSPremiereToast.class, c21247617yh, arrayList, vSPremiereToast__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public VSPremiereToast decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262820ABp.LIZ(flexDataNode);
    }
}
