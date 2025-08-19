package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2424209Vd;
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
public final class VSShowChatMessageCommentRoleConfig__ProtoDecoder implements IProtoDecoder<VSShowChatMessageCommentRoleConfig> {
    public static final C2424209Vd Companion;
    public static final InterfaceC21248117ym<VSShowChatMessageCommentRoleConfig> META;
    public static final InterfaceC21252217zR meta_avatar;
    public static final InterfaceC21252217zR meta_name;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2424209Vd c2424209Vd = new C2424209Vd();
        Companion = c2424209Vd;
        C21247917yk c21247917yk = new C21247917yk("name", 1, C260390A2g.LIZJ, null);
        meta_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("avatar", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2278));
        meta_avatar = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        VSShowChatMessageCommentRoleConfig__ProtoDecoder$Companion$META$1 vSShowChatMessageCommentRoleConfig__ProtoDecoder$Companion$META$1 = new VSShowChatMessageCommentRoleConfig__ProtoDecoder$Companion$META$1(c2424209Vd);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CommentRoleConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(VSShowChatMessageCommentRoleConfig.class, c21247617yh, arrayList, vSShowChatMessageCommentRoleConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public VSShowChatMessageCommentRoleConfig decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2424209Vd.LIZ(flexDataNode);
    }
}
