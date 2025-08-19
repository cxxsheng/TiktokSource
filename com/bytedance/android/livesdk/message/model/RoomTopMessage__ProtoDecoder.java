package com.bytedance.android.livesdk.message.model;

import X.C0A1B;
import X.C0A1C;
import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RoomTopMessage__ProtoDecoder implements IProtoDecoder<C0A1C> {
    public static final C0A1B Companion;
    public static final InterfaceC21248117ym<C0A1C> META;
    public static final InterfaceC21252217zR meta_action_icon;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_display_duration;
    public static final InterfaceC21252217zR meta_first_title;
    public static final InterfaceC21252217zR meta_fold_duration;
    public static final InterfaceC21252217zR meta_second_title;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C0A1B c0a1b = new C0A1B();
        Companion = c0a1b;
        C21247917yk c21247917yk = new C21247917yk("action_icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2156));
        meta_action_icon = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("fold_duration", 4, c0a2z, null);
        meta_fold_duration = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("display_duration", 5, c0a2z, null);
        meta_display_duration = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("first_title", 6, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(2158));
        meta_first_title = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("second_title", 7, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(2159));
        meta_second_title = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2157));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk6, c21247917yk3, c21247917yk5, c21247917yk4};
        RoomTopMessage__ProtoDecoder$Companion$META$1 roomTopMessage__ProtoDecoder$Companion$META$1 = new RoomTopMessage__ProtoDecoder$Companion$META$1(c0a1b);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomTopMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C0A1C.class, c21247617yh, arrayList, roomTopMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0A1C decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A1B.LIZ(flexDataNode);
    }
}
