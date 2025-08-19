package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2472209fh;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.LinkerContributeMessage;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkerContributeMessage_UserContribute__ProtoDecoder implements IProtoDecoder<LinkerContributeMessage.UserContribute> {
    public static final C2472209fh Companion;
    public static final InterfaceC21248117ym<LinkerContributeMessage.UserContribute> META;
    public static final InterfaceC21252217zR meta_avatar_thumb;
    public static final InterfaceC21252217zR meta_nickname;
    public static final InterfaceC21252217zR meta_open_id;
    public static final InterfaceC21252217zR meta_rank;
    public static final InterfaceC21252217zR meta_score;
    public static final InterfaceC21252217zR meta_user_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2472209fh c2472209fh = new C2472209fh();
        Companion = c2472209fh;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("user_id", 1, c0a2z, null);
        meta_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rank", 2, c0a2z, null);
        meta_rank = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("score", 3, c0a2z, null);
        meta_score = c21247917yk3;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("nickname", 4, c260390A2g, null);
        meta_nickname = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("avatar_thumb", 5, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1818));
        meta_avatar_thumb = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("open_id", 5000, c260390A2g, null);
        meta_open_id = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk6, c21247917yk4, c21247917yk5, c21247917yk2};
        LinkerContributeMessage_UserContribute__ProtoDecoder$Companion$META$1 linkerContributeMessage_UserContribute__ProtoDecoder$Companion$META$1 = new LinkerContributeMessage_UserContribute__ProtoDecoder$Companion$META$1(c2472209fh);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.UserContribute");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(LinkerContributeMessage.UserContribute.class, c21247617yh, arrayList, arrayList2, linkerContributeMessage_UserContribute__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public LinkerContributeMessage.UserContribute decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2472209fh.LIZ(flexDataNode);
    }
}
