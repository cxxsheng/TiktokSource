package com.bytedance.android.livesdkapi.depend.message;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C264200AGx;
import X.C264210AGy;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class WebcastCommentaryChangeMessage__ProtoDecoder implements IProtoDecoder<C264210AGy> {
    public static final C264200AGx Companion;
    public static final InterfaceC21248117ym<C264210AGy> META;
    public static final InterfaceC21252217zR meta_commentary_room_info;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_operation;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C264200AGx c264200AGx = new C264200AGx();
        Companion = c264200AGx;
        C21247917yk c21247917yk = new C21247917yk("operation", 3, C260330A2a.LIZJ, null);
        meta_operation = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("commentary_room_info", 2, new C21247617yh("webcast.data.CommentaryRoomInfo"), AFLambdaS301S0000000_5.get$arr$(2467));
        meta_commentary_room_info = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2468));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        WebcastCommentaryChangeMessage__ProtoDecoder$Companion$META$1 webcastCommentaryChangeMessage__ProtoDecoder$Companion$META$1 = new WebcastCommentaryChangeMessage__ProtoDecoder$Companion$META$1(c264200AGx);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CommentaryChangeMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C264210AGy.class, c21247617yh, arrayList, webcastCommentaryChangeMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C264210AGy decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C264200AGx.LIZ(flexDataNode);
    }
}
