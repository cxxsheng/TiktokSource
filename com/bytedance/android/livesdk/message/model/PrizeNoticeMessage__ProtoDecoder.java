package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2536409q3;
import X.C260330A2a;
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
public final class PrizeNoticeMessage__ProtoDecoder implements IProtoDecoder<PrizeNoticeMessage> {
    public static final C2536409q3 Companion;
    public static final InterfaceC21248117ym<PrizeNoticeMessage> META;
    public static final InterfaceC21252217zR meta_asset_id;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_image_info;
    public static final InterfaceC21252217zR meta_landscape_bg_img;
    public static final InterfaceC21252217zR meta_landscape_content;
    public static final InterfaceC21252217zR meta_play_priority;
    public static final InterfaceC21252217zR meta_scene_context_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2536409q3 c2536409q3 = new C2536409q3();
        Companion = c2536409q3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("asset_id", 2, c0a2z, null);
        meta_asset_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("image_info", 3, new C21247617yh("webcast.im.ImageInfo"), AFLambdaS301S0000000_5.get$arr$(2043));
        meta_image_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("landscape_bg_img", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2044));
        meta_landscape_bg_img = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("landscape_content", 5, c260390A2g, null);
        meta_landscape_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("play_priority", 8, C260330A2a.LIZJ, null);
        meta_play_priority = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk(MiPushMessage.KEY_EXTRA, 9, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_extra = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("scene_context_id", 6, c0a2z, null);
        meta_scene_context_id = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2042));
        meta_common = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk8, c21247917yk6, c21247917yk3, c21247917yk7, c21247917yk, c21247917yk2, c21247917yk5};
        PrizeNoticeMessage__ProtoDecoder$Companion$META$1 prizeNoticeMessage__ProtoDecoder$Companion$META$1 = new PrizeNoticeMessage__ProtoDecoder$Companion$META$1(c2536409q3);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PrizeNoticeMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(PrizeNoticeMessage.class, c21247617yh, arrayList, arrayList2, prizeNoticeMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public PrizeNoticeMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2536409q3.LIZ(flexDataNode);
    }
}
