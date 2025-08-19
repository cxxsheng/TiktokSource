package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AXB;
import X.C0AXC;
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
public final class BattleActivityPKConfig__ProtoDecoder implements IProtoDecoder<C0AXB> {
    public static final C0AXC Companion;
    public static final InterfaceC21248117ym<C0AXB> META;
    public static final InterfaceC21252217zR meta_activity_name;
    public static final InterfaceC21252217zR meta_back_ground_images;
    public static final InterfaceC21252217zR meta_display_tab_images;
    public static final InterfaceC21252217zR meta_display_tab_text;
    public static final InterfaceC21252217zR meta_end_time;
    public static final InterfaceC21252217zR meta_history_page_url;
    public static final InterfaceC21252217zR meta_invite_battle_button_image;
    public static final InterfaceC21252217zR meta_invite_battle_button_text;
    public static final InterfaceC21252217zR meta_random_battle_button_image;
    public static final InterfaceC21252217zR meta_random_battle_button_text;
    public static final InterfaceC21252217zR meta_rule_page_url;
    public static final InterfaceC21252217zR meta_search_tab_text;
    public static final InterfaceC21252217zR meta_start_time;
    public static final InterfaceC21252217zR meta_step;
    public static final InterfaceC21252217zR meta_top_right_image;
    public static final InterfaceC21252217zR meta_top_right_image_tab_url;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0AXC c0axc = new C0AXC();
        Companion = c0axc;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("activity_name", 1, c260390A2g, null);
        meta_activity_name = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("start_time", 2, c0a2z, null);
        meta_start_time = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("end_time", 3, c0a2z, null);
        meta_end_time = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("display_tab_text", 4, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(2505));
        meta_display_tab_text = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("display_tab_images", 5, new C1607280rop(new C21247617yh("webcast.data.Image")), AFLambdaS301S0000000_5.get$arr$(2504));
        meta_display_tab_images = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("search_tab_text", 6, c260390A2g, null);
        meta_search_tab_text = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("rule_page_url", 7, c260390A2g, null);
        meta_rule_page_url = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("random_battle_button_image", 8, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2507));
        meta_random_battle_button_image = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("random_battle_button_text", 9, c260390A2g, null);
        meta_random_battle_button_text = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("invite_battle_button_image", 10, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2506));
        meta_invite_battle_button_image = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("invite_battle_button_text", 11, c260390A2g, null);
        meta_invite_battle_button_text = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("back_ground_images", 12, new C1607280rop(new C21247617yh("webcast.data.Image")), AFLambdaS301S0000000_5.get$arr$(2503));
        meta_back_ground_images = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("top_right_image", 13, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2508));
        meta_top_right_image = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("top_right_image_tab_url", 14, c260390A2g, null);
        meta_top_right_image_tab_url = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("history_page_url", 15, c260390A2g, null);
        meta_history_page_url = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("step", 16, c260390A2g, null);
        meta_step = c21247917yk16;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk6, c21247917yk7, c21247917yk4, c21247917yk3, c21247917yk9, c21247917yk12, c21247917yk15, c21247917yk2, c21247917yk10, c21247917yk5, c21247917yk11, c21247917yk13, c21247917yk8, c21247917yk16, c21247917yk14};
        BattleActivityPKConfig__ProtoDecoder$Companion$META$1 battleActivityPKConfig__ProtoDecoder$Companion$META$1 = new BattleActivityPKConfig__ProtoDecoder$Companion$META$1(c0axc);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ActivityPKConf");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 16);
        META = new C21247717yi(C0AXB.class, c21247617yh, arrayList, battleActivityPKConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0AXB decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AXC.LIZ(flexDataNode);
    }
}
