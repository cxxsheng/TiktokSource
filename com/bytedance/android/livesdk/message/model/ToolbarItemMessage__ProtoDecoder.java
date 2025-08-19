package com.bytedance.android.livesdk.message.model;

import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2428009Wp;
import X.C2428109Wq;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ToolbarItemMessage__ProtoDecoder implements IProtoDecoder<C2428109Wq> {
    public static final C2428009Wp Companion;
    public static final InterfaceC21248117ym<C2428109Wq> META;
    public static final InterfaceC21252217zR meta_action_type;
    public static final InterfaceC21252217zR meta_behaviour_params;
    public static final InterfaceC21252217zR meta_bubble_config;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_message_type;
    public static final InterfaceC21252217zR meta_toolbar_item_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2428009Wp c2428009Wp = new C2428009Wp();
        Companion = c2428009Wp;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("toolbar_item_id", 2, c260330A2a, null);
        meta_toolbar_item_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("action_type", 3, c260330A2a, null);
        meta_action_type = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_EXTRA, 5, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_extra = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk(PushMessageHelper.MESSAGE_TYPE, 6, c260330A2a, null);
        meta_message_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("bubble_config", 4, new C21247617yh("webcast.im.BubbleConfig"), AFLambdaS301S0000000_5.get$arr$(2247));
        meta_bubble_config = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("behaviour_params", 7, new C21247617yh("webcast.im.ToolbarItemBehaviourParams"), AFLambdaS301S0000000_5.get$arr$(2246));
        meta_behaviour_params = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2248));
        meta_common = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk7, c21247917yk2, c21247917yk, c21247917yk3, c21247917yk4, c21247917yk6};
        ToolbarItemMessage__ProtoDecoder$Companion$META$1 toolbarItemMessage__ProtoDecoder$Companion$META$1 = new ToolbarItemMessage__ProtoDecoder$Companion$META$1(c2428009Wp);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ToolbarItemMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(C2428109Wq.class, c21247617yh, arrayList, toolbarItemMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2428109Wq decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2428009Wp.LIZ(flexDataNode);
    }
}
