package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0AC5;
import X.C0AC6;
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
public final class MatchInfo_MatchSkinInfo__ProtoDecoder implements IProtoDecoder<C0AC6> {
    public static final C0AC5 Companion;
    public static final InterfaceC21248117ym<C0AC6> META;
    public static final InterfaceC21252217zR meta_anchor_info_color;
    public static final InterfaceC21252217zR meta_anchor_name_color;
    public static final InterfaceC21252217zR meta_comment_place_holder_bg_color;
    public static final InterfaceC21252217zR meta_comment_place_holder_color;
    public static final InterfaceC21252217zR meta_followed_skin;
    public static final InterfaceC21252217zR meta_share_icon;
    public static final InterfaceC21252217zR meta_tab_selected_color;
    public static final InterfaceC21252217zR meta_tab_unselected_color;
    public static final InterfaceC21252217zR meta_tool_bar_image;
    public static final InterfaceC21252217zR meta_unfollow_skin;
    public static final InterfaceC21252217zR meta_user_banner_image;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0AC5 c0ac5 = new C0AC5();
        Companion = c0ac5;
        C21247917yk c21247917yk = new C21247917yk("user_banner_image", 8, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2585));
        meta_user_banner_image = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("tool_bar_image", 9, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2583));
        meta_tool_bar_image = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("tab_unselected_color", 4, c260390A2g, null);
        meta_tab_unselected_color = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("unfollow_skin", 1, new C21247617yh("webcast.data.MatchSkinInfo.FollowBtnSkin"), AFLambdaS301S0000000_5.get$arr$(2584));
        meta_unfollow_skin = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("anchor_name_color", 6, c260390A2g, null);
        meta_anchor_name_color = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("anchor_info_color", 7, c260390A2g, null);
        meta_anchor_info_color = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("comment_place_holder_bg_color", 10, c260390A2g, null);
        meta_comment_place_holder_bg_color = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("comment_place_holder_color", 5, c260390A2g, null);
        meta_comment_place_holder_color = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("tab_selected_color", 3, c260390A2g, null);
        meta_tab_selected_color = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("share_icon", 11, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2582));
        meta_share_icon = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("followed_skin", 2, new C21247617yh("webcast.data.MatchSkinInfo.FollowBtnSkin"), AFLambdaS301S0000000_5.get$arr$(2581));
        meta_followed_skin = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk10, c21247917yk6, c21247917yk4, c21247917yk5, c21247917yk9, c21247917yk3, c21247917yk11, c21247917yk7, c21247917yk, c21247917yk2};
        MatchInfo_MatchSkinInfo__ProtoDecoder$Companion$META$1 matchInfo_MatchSkinInfo__ProtoDecoder$Companion$META$1 = new MatchInfo_MatchSkinInfo__ProtoDecoder$Companion$META$1(c0ac5);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MatchSkinInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        META = new C21247717yi(C0AC6.class, c21247617yh, arrayList, matchInfo_MatchSkinInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AC6 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AC5.LIZ(flexDataNode);
    }
}
