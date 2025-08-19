package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2482409hL;
import X.C2482509hM;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ExhibitionChatMessage__ProtoDecoder implements IProtoDecoder<C2482409hL> {
    public static final C2482509hM Companion;
    public static final InterfaceC21248117ym<C2482409hL> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_display_text;
    public static final InterfaceC21252217zR meta_public_area_common;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2482509hM c2482509hM = new C2482509hM();
        Companion = c2482509hM;
        C21247917yk c21247917yk = new C21247917yk("display_text", 2, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1453));
        meta_display_text = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("public_area_common", 7, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(1454));
        meta_public_area_common = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1452));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        ExhibitionChatMessage__ProtoDecoder$Companion$META$1 exhibitionChatMessage__ProtoDecoder$Companion$META$1 = new ExhibitionChatMessage__ProtoDecoder$Companion$META$1(c2482509hM);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ExhibitionChatMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C2482409hL.class, c21247617yh, arrayList, exhibitionChatMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2482409hL decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2482509hM.LIZ(flexDataNode);
    }
}
