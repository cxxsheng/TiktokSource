package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2434509Zc;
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
public final class GuideMessage__ProtoDecoder implements IProtoDecoder<GuideMessage> {
    public static final C2434509Zc Companion;
    public static final InterfaceC21248117ym<GuideMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_description;
    public static final InterfaceC21252217zR meta_gift_id;
    public static final InterfaceC21252217zR meta_guide_type;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2434509Zc c2434509Zc = new C2434509Zc();
        Companion = c2434509Zc;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("guide_type", 2, c0a2z, null);
        meta_guide_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("gift_id", 3, c0a2z, null);
        meta_gift_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_DESC, 4, C260390A2g.LIZJ, null);
        meta_description = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1541));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk, c21247917yk2, c21247917yk3};
        GuideMessage__ProtoDecoder$Companion$META$1 guideMessage__ProtoDecoder$Companion$META$1 = new GuideMessage__ProtoDecoder$Companion$META$1(c2434509Zc);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GuideMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(GuideMessage.class, c21247617yh, arrayList, arrayList2, guideMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public GuideMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2434509Zc.LIZ(flexDataNode);
    }
}
