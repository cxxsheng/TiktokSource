package com.bytedance.android.livesdk.message.model;

import X.C0A10;
import X.C0A11;
import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ToolbarItemMessage_BubbleConfig__ProtoDecoder implements IProtoDecoder<C0A11> {
    public static final C0A10 Companion;
    public static final InterfaceC21248117ym<C0A11> META;
    public static final InterfaceC21252217zR meta_arrow_image;
    public static final InterfaceC21252217zR meta_background_image;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_landing_icon;
    public static final InterfaceC21252217zR meta_rich_text;
    public static final InterfaceC21252217zR meta_scheme_url;
    public static final InterfaceC21252217zR meta_title;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C0A10 c0a10 = new C0A10();
        Companion = c0a10;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_CONTENT, 1, c260390A2g, null);
        meta_content = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rich_text", 3, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(2244));
        meta_rich_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("scheme_url", 4, c260390A2g, null);
        meta_scheme_url = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("duration", 2, C0A2Z.LIZJ, null);
        meta_duration = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("background_image", 5, new C21247617yh("webcast.im.FlexImageStruct"), AFLambdaS301S0000000_5.get$arr$(2241));
        meta_background_image = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("arrow_image", 6, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2240));
        meta_arrow_image = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk(MiPushMessage.KEY_TITLE, 7, c260390A2g, null);
        meta_title = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("icon", 8, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2242));
        meta_icon = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("landing_icon", 9, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2243));
        meta_landing_icon = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk6, c21247917yk3, c21247917yk2, c21247917yk8, c21247917yk9, c21247917yk7, c21247917yk};
        ToolbarItemMessage_BubbleConfig__ProtoDecoder$Companion$META$1 toolbarItemMessage_BubbleConfig__ProtoDecoder$Companion$META$1 = new ToolbarItemMessage_BubbleConfig__ProtoDecoder$Companion$META$1(c0a10);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BubbleConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(C0A11.class, c21247617yh, arrayList, toolbarItemMessage_BubbleConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0A11 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A10.LIZ(flexDataNode);
    }
}
