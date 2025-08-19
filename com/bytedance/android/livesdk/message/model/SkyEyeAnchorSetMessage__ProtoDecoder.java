package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2451109cI;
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
public final class SkyEyeAnchorSetMessage__ProtoDecoder implements IProtoDecoder<SkyEyeAnchorSetMessage> {
    public static final C2451109cI Companion;
    public static final InterfaceC21248117ym<SkyEyeAnchorSetMessage> META;
    public static final InterfaceC21252217zR meta_bottom_tip;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_title_image;
    public static final InterfaceC21252217zR meta_top_tip;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2451109cI c2451109cI = new C2451109cI();
        Companion = c2451109cI;
        C21247917yk c21247917yk = new C21247917yk("title_image", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2194));
        meta_title_image = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 3, c260390A2g, null);
        meta_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("top_tip", 4, c260390A2g, null);
        meta_top_tip = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("bottom_tip", 5, c260390A2g, null);
        meta_bottom_tip = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2193));
        meta_common = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk, c21247917yk2, c21247917yk4};
        SkyEyeAnchorSetMessage__ProtoDecoder$Companion$META$1 skyEyeAnchorSetMessage__ProtoDecoder$Companion$META$1 = new SkyEyeAnchorSetMessage__ProtoDecoder$Companion$META$1(c2451109cI);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.SkyEyeAnchorSetMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(SkyEyeAnchorSetMessage.class, c21247617yh, arrayList, arrayList2, skyEyeAnchorSetMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public SkyEyeAnchorSetMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2451109cI.LIZ(flexDataNode);
    }
}
