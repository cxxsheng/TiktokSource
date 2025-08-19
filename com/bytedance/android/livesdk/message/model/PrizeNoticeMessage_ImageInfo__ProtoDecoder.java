package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2525509oI;
import X.C260330A2a;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.PrizeNoticeMessage;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PrizeNoticeMessage_ImageInfo__ProtoDecoder implements IProtoDecoder<PrizeNoticeMessage.ImageInfo> {
    public static final C2525509oI Companion;
    public static final InterfaceC21248117ym<PrizeNoticeMessage.ImageInfo> META;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_height;
    public static final InterfaceC21252217zR meta_img;
    public static final InterfaceC21252217zR meta_need_circle;
    public static final InterfaceC21252217zR meta_start;
    public static final InterfaceC21252217zR meta_width;
    public static final InterfaceC21252217zR meta_x;
    public static final InterfaceC21252217zR meta_y;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2525509oI c2525509oI = new C2525509oI();
        Companion = c2525509oI;
        C21247917yk c21247917yk = new C21247917yk("img", 1, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2041));
        meta_img = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("start", 2, c260330A2a, null);
        meta_start = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("duration", 3, c260330A2a, null);
        meta_duration = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("x", 4, c260330A2a, null);
        meta_x = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("y", 5, c260330A2a, null);
        meta_y = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("width", 6, c260330A2a, null);
        meta_width = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("height", 7, c260330A2a, null);
        meta_height = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("need_circle", 8, C260360A2d.LIZJ, null);
        meta_need_circle = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2, c21247917yk4, c21247917yk6, c21247917yk5, c21247917yk8, c21247917yk7};
        PrizeNoticeMessage_ImageInfo__ProtoDecoder$Companion$META$1 prizeNoticeMessage_ImageInfo__ProtoDecoder$Companion$META$1 = new PrizeNoticeMessage_ImageInfo__ProtoDecoder$Companion$META$1(c2525509oI);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ImageInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(PrizeNoticeMessage.ImageInfo.class, c21247617yh, arrayList, arrayList2, prizeNoticeMessage_ImageInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public PrizeNoticeMessage.ImageInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2525509oI.LIZ(flexDataNode);
    }
}
