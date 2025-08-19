package com.bytedance.android.livesdk.message.model;

import X.C0A05;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AssetMessage__ProtoDecoder implements IProtoDecoder<AssetMessage> {
    public static final C0A05 Companion;
    public static final InterfaceC21248117ym<AssetMessage> META;
    public static final InterfaceC21252217zR meta_asset_id;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_diy_item_info;
    public static final InterfaceC21252217zR meta_log_id;
    public static final InterfaceC21252217zR meta_panel_display_text;
    public static final InterfaceC21252217zR meta_play_priority;
    public static final InterfaceC21252217zR meta_priority;
    public static final InterfaceC21252217zR meta_required_assets;
    public static final InterfaceC21252217zR meta_scene;
    public static final InterfaceC21252217zR meta_show_message;
    public static final InterfaceC21252217zR meta_show_panel;
    public static final InterfaceC21252217zR meta_to_user;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C0A05 c0a05 = new C0A05();
        Companion = c0a05;
        C21247917yk c21247917yk = new C21247917yk("asset_id", 2, C0A2Z.LIZJ, null);
        meta_asset_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("panel_display_text", 3, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1309));
        meta_panel_display_text = c21247917yk2;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("show_message", 4, c260360A2d, null);
        meta_show_message = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("show_panel", 5, c260360A2d, null);
        meta_show_panel = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("priority", 8, new C21247617yh("webcast.data.GiftIMPriority"), AFLambdaS301S0000000_5.get$arr$(1310));
        meta_priority = c21247917yk5;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("play_priority", 10, c260330A2a, null);
        meta_play_priority = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("required_assets", 11, new C1607280rop(c260330A2a), null);
        meta_required_assets = c21247917yk7;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk8 = new C21247917yk("diy_item_info", 12, c260390A2g, null);
        meta_diy_item_info = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk(Scene.SCENE_SERVICE, 13, c260390A2g, null);
        meta_scene = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("log_id", 9, c260390A2g, null);
        meta_log_id = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("user", 6, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1312));
        meta_user = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("to_user", 7, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1311));
        meta_to_user = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1308));
        meta_common = c21247917yk13;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk10, c21247917yk12, c21247917yk4, c21247917yk, c21247917yk5, c21247917yk8, c21247917yk9, c21247917yk7, c21247917yk13, c21247917yk3, c21247917yk11, c21247917yk6};
        AssetMessage__ProtoDecoder$Companion$META$1 assetMessage__ProtoDecoder$Companion$META$1 = new AssetMessage__ProtoDecoder$Companion$META$1(c0a05);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AssetMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        META = new C21247817yj(AssetMessage.class, c21247617yh, arrayList, arrayList2, assetMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AssetMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A05.LIZ(flexDataNode);
    }
}
