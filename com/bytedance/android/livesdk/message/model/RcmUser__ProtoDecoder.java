package com.bytedance.android.livesdk.message.model;

import X.C07PZ;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2427209Wh;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RcmUser__ProtoDecoder implements IProtoDecoder<C07PZ> {
    public static final C2427209Wh Companion;
    public static final InterfaceC21248117ym<C07PZ> META;
    public static final InterfaceC21252217zR meta_authentication_info;
    public static final InterfaceC21252217zR meta_edit_script;
    public static final InterfaceC21252217zR meta_text_after_action;
    public static final InterfaceC21252217zR meta_text_before_action;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2427209Wh c2427209Wh = new C2427209Wh();
        Companion = c2427209Wh;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("user", 1, c260390A2g, null);
        meta_user = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("text_before_action", 2, c260390A2g, null);
        meta_text_before_action = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("text_after_action", 3, c260390A2g, null);
        meta_text_after_action = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("authentication_info", 4, c260390A2g, null);
        meta_authentication_info = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("edit_script", 5, c260390A2g, null);
        meta_edit_script = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk5, c21247917yk};
        RcmUser__ProtoDecoder$Companion$META$1 rcmUser__ProtoDecoder$Companion$META$1 = new RcmUser__ProtoDecoder$Companion$META$1(c2427209Wh);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RcmdUser");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C07PZ.class, c21247617yh, arrayList, rcmUser__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C07PZ decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2427209Wh.LIZ(flexDataNode);
    }
}
