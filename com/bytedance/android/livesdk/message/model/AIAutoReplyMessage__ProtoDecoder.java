package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2475109gA;
import X.C2475209gB;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AIAutoReplyMessage__ProtoDecoder implements IProtoDecoder<C2475209gB> {
    public static final C2475109gA Companion;
    public static final InterfaceC21248117ym<C2475209gB> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_public_area_common;
    public static final InterfaceC21252217zR meta_reply_content;
    public static final InterfaceC21252217zR meta_reply_msg_id;
    public static final InterfaceC21252217zR meta_schema;
    public static final InterfaceC21252217zR meta_tag;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2475109gA c2475109gA = new C2475109gA();
        Companion = c2475109gA;
        C21247917yk c21247917yk = new C21247917yk("reply_msg_id", 2, C0A2Z.LIZJ, null);
        meta_reply_msg_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("reply_content", 3, c260390A2g, null);
        meta_reply_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("schema", 5, c260390A2g, null);
        meta_schema = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("public_area_common", 4, new C21247617yh("webcast.im.PublicAreaCommon"), AFLambdaS301S0000000_5.get$arr$(1268));
        meta_public_area_common = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("tag", CameraPositionSearchWaitTime.DEFAULT, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_tag = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1267));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk6, c21247917yk, c21247917yk5, c21247917yk2, c21247917yk4};
        AIAutoReplyMessage__ProtoDecoder$Companion$META$1 aIAutoReplyMessage__ProtoDecoder$Companion$META$1 = new AIAutoReplyMessage__ProtoDecoder$Companion$META$1(c2475109gA);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AIAutoReplyMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C2475209gB.class, c21247617yh, arrayList, aIAutoReplyMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2475209gB decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2475109gA.LIZ(flexDataNode);
    }
}
