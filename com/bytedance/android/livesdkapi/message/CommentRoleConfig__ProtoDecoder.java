package com.bytedance.android.livesdkapi.message;

import X.C0A2Z;
import X.C0A99;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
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
public final class CommentRoleConfig__ProtoDecoder implements IProtoDecoder<CommentRoleConfig> {
    public static final C0A99 Companion;
    public static final InterfaceC21248117ym<CommentRoleConfig> META;
    public static final InterfaceC21252217zR meta_avatar;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_role_id;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0A99 c0a99 = new C0A99();
        Companion = c0a99;
        C21247917yk c21247917yk = new C21247917yk("name", 1, C260390A2g.LIZJ, null);
        meta_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("avatar", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(3178));
        meta_avatar = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("role_id", 3, C0A2Z.LIZJ, null);
        meta_role_id = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        CommentRoleConfig__ProtoDecoder$Companion$META$1 commentRoleConfig__ProtoDecoder$Companion$META$1 = new CommentRoleConfig__ProtoDecoder$Companion$META$1(c0a99);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.show.ShowChatResponse.CommentRoleConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(CommentRoleConfig.class, c21247617yh, arrayList, arrayList2, commentRoleConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public CommentRoleConfig decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A99.LIZ(flexDataNode);
    }
}
