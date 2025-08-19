package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2573009vx;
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
public final class VideoShareMessage__ProtoDecoder implements IProtoDecoder<VideoShareMessage> {
    public static final C2573009vx Companion;
    public static final InterfaceC21248117ym<VideoShareMessage> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_item_id;
    public static final InterfaceC21252217zR meta_item_id_str;
    public static final InterfaceC21252217zR meta_item_type;
    public static final InterfaceC21252217zR meta_item_type_str;
    public static final InterfaceC21252217zR meta_public_area_common;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2573009vx c2573009vx = new C2573009vx();
        Companion = c2573009vx;
        C21247917yk c21247917yk = new C21247917yk("user", 2, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(2293));
        meta_user = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("item_id", 3, c0a2z, null);
        meta_item_id = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("item_id_str", 4, c260390A2g, null);
        meta_item_id_str = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("item_type", 5, c0a2z, null);
        meta_item_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("item_type_str", 6, c260390A2g, null);
        meta_item_type_str = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk(MiPushMessage.KEY_TITLE, 7, c260390A2g, null);
        meta_title = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("public_area_common", 9, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(2292));
        meta_public_area_common = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2291));
        meta_common = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk6, c21247917yk, c21247917yk5, c21247917yk7};
        VideoShareMessage__ProtoDecoder$Companion$META$1 videoShareMessage__ProtoDecoder$Companion$META$1 = new VideoShareMessage__ProtoDecoder$Companion$META$1(c2573009vx);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.VideoShareMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(VideoShareMessage.class, c21247617yh, arrayList, arrayList2, videoShareMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public VideoShareMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2573009vx.LIZ(flexDataNode);
    }
}
