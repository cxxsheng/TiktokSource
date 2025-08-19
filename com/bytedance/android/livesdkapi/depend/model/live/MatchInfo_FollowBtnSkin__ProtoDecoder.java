package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C262860ABt;
import X.C262870ABu;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MatchInfo_FollowBtnSkin__ProtoDecoder implements IProtoDecoder<C262870ABu> {
    public static final C262860ABt Companion;
    public static final InterfaceC21248117ym<C262870ABu> META;
    public static final InterfaceC21252217zR meta_font_color;
    public static final InterfaceC21252217zR meta_left_color;
    public static final InterfaceC21252217zR meta_right_color;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262860ABt c262860ABt = new C262860ABt();
        Companion = c262860ABt;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("right_color", 2, c260390A2g, null);
        meta_right_color = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("font_color", 3, c260390A2g, null);
        meta_font_color = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("left_color", 1, c260390A2g, null);
        meta_left_color = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        MatchInfo_FollowBtnSkin__ProtoDecoder$Companion$META$1 matchInfo_FollowBtnSkin__ProtoDecoder$Companion$META$1 = new MatchInfo_FollowBtnSkin__ProtoDecoder$Companion$META$1(c262860ABt);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MatchSkinInfo.FollowBtnSkin");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C262870ABu.class, c21247617yh, arrayList, matchInfo_FollowBtnSkin__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C262870ABu decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262860ABt.LIZ(flexDataNode);
    }
}
