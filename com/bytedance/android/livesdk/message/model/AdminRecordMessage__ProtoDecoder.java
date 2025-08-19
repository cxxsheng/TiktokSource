package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2471209fX;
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
public final class AdminRecordMessage__ProtoDecoder implements IProtoDecoder<AdminRecordMessage> {
    public static final C2471209fX Companion;
    public static final InterfaceC21248117ym<AdminRecordMessage> META;
    public static final InterfaceC21252217zR meta_admin;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_draft_id;
    public static final InterfaceC21252217zR meta_item_id;
    public static final InterfaceC21252217zR meta_video_text;
    public static final InterfaceC21252217zR meta_video_text_extra;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2471209fX c2471209fX = new C2471209fX();
        Companion = c2471209fX;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("item_id", 3, c0a2z, null);
        meta_item_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("draft_id", 4, c0a2z, null);
        meta_draft_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("video_text", 5, C260390A2g.LIZJ, null);
        meta_video_text = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("video_text_extra", 6, new C1607280rop(new C21247617yh("webcast.im.TextExtraItem")), AFLambdaS301S0000000_5.get$arr$(1275));
        meta_video_text_extra = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("admin", 2, new C21247617yh("webcast.im.AdminData"), AFLambdaS301S0000000_5.get$arr$(1273));
        meta_admin = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1274));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk6, c21247917yk, c21247917yk5, c21247917yk2, c21247917yk4};
        AdminRecordMessage__ProtoDecoder$Companion$META$1 adminRecordMessage__ProtoDecoder$Companion$META$1 = new AdminRecordMessage__ProtoDecoder$Companion$META$1(c2471209fX);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AdminRecordMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(AdminRecordMessage.class, c21247617yh, arrayList, adminRecordMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AdminRecordMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2471209fX.LIZ(flexDataNode);
    }
}
