package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0AC7;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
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
public final class ShowCenterShowInfo__ProtoDecoder implements IProtoDecoder<ShowCenterShowInfo> {
    public static final C0AC7 Companion;
    public static final InterfaceC21248117ym<ShowCenterShowInfo> META;
    public static final InterfaceC21252217zR meta_card_color;
    public static final InterfaceC21252217zR meta_horizontal_cover;
    public static final InterfaceC21252217zR meta_last_seen;
    public static final InterfaceC21252217zR meta_main_title;
    public static final InterfaceC21252217zR meta_sub_title;
    public static final InterfaceC21252217zR meta_tag;
    public static final InterfaceC21252217zR meta_update_status_desc;
    public static final InterfaceC21252217zR meta_vertical_cover;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0AC7 c0ac7 = new C0AC7();
        Companion = c0ac7;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("main_title", 3, c260390A2g, null);
        meta_main_title = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("tag", 5, c260390A2g, null);
        meta_tag = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("card_color", 8, c260390A2g, null);
        meta_card_color = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("update_status_desc", 7, c260390A2g, null);
        meta_update_status_desc = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("vertical_cover", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2962));
        meta_vertical_cover = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("sub_title", 4, c260390A2g, null);
        meta_sub_title = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("horizontal_cover", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2961));
        meta_horizontal_cover = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("last_seen", 6, C260360A2d.LIZJ, null);
        meta_last_seen = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk8, c21247917yk5, c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk7, c21247917yk};
        ShowCenterShowInfo__ProtoDecoder$Companion$META$1 showCenterShowInfo__ProtoDecoder$Companion$META$1 = new ShowCenterShowInfo__ProtoDecoder$Companion$META$1(c0ac7);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ShowCenterShowInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(ShowCenterShowInfo.class, c21247617yh, arrayList, showCenterShowInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public ShowCenterShowInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AC7.LIZ(flexDataNode);
    }
}
