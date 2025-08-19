package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2477009gT;
import X.C2477109gU;
import X.C260360A2d;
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
public final class RoomNoticeMessage__ProtoDecoder implements IProtoDecoder<C2477109gU> {
    public static final C2477009gT Companion;
    public static final InterfaceC21248117ym<C2477109gU> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_intro;
    public static final InterfaceC21252217zR meta_notice_title;
    public static final InterfaceC21252217zR meta_public_area_common;
    public static final InterfaceC21252217zR meta_review_fail_text;
    public static final InterfaceC21252217zR meta_review_pass;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2477009gT c2477009gT = new C2477009gT();
        Companion = c2477009gT;
        C21247917yk c21247917yk = new C21247917yk("duration", 3, C0A2Z.LIZJ, null);
        meta_duration = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("review_pass", 4, C260360A2d.LIZJ, null);
        meta_review_pass = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("intro", 2, c260390A2g, null);
        meta_intro = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("notice_title", 6, c260390A2g, null);
        meta_notice_title = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("review_fail_text", 5, c260390A2g, null);
        meta_review_fail_text = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("public_area_common", 7, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(2138));
        meta_public_area_common = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2137));
        meta_common = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk4, c21247917yk5, c21247917yk2, c21247917yk7, c21247917yk3, c21247917yk6};
        RoomNoticeMessage__ProtoDecoder$Companion$META$1 roomNoticeMessage__ProtoDecoder$Companion$META$1 = new RoomNoticeMessage__ProtoDecoder$Companion$META$1(c2477009gT);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.MediaRoomNoticeMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(C2477109gU.class, c21247617yh, arrayList, roomNoticeMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2477109gU decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2477009gT.LIZ(flexDataNode);
    }
}
