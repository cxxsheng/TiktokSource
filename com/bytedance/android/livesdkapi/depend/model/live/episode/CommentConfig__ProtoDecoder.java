package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C262510AAk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CommentConfig__ProtoDecoder implements IProtoDecoder<CommentConfig> {
    public static final C262510AAk Companion;
    public static final InterfaceC21248117ym<CommentConfig> META;
    public static final InterfaceC21252217zR meta_comment_colors;
    public static final InterfaceC21252217zR meta_comment_medals;
    public static final InterfaceC21252217zR meta_comment_roles;
    public static final InterfaceC21252217zR meta_medal_title;
    public static final InterfaceC21252217zR meta_role_suffix;
    public static final InterfaceC21252217zR meta_role_title;
    public static final InterfaceC21252217zR meta_unlock_role_tip;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262510AAk c262510AAk = new C262510AAk();
        Companion = c262510AAk;
        C21247917yk c21247917yk = new C21247917yk("comment_roles", 2, new C1607280rop(new C21247617yh("webcast.data.CommentRole")), AFLambdaS301S0000000_5.get$arr$(2831));
        meta_comment_roles = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("role_title", 4, c260390A2g, null);
        meta_role_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("unlock_role_tip", 5, c260390A2g, null);
        meta_unlock_role_tip = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("role_suffix", 3, c260390A2g, null);
        meta_role_suffix = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("comment_colors", 1, new C1607280rop(new C21247617yh("webcast.data.CommentColor")), AFLambdaS301S0000000_5.get$arr$(2829));
        meta_comment_colors = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("medal_title", 7, c260390A2g, null);
        meta_medal_title = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("comment_medals", 6, new C1607280rop(new C21247617yh("webcast.data.CommentMedal")), AFLambdaS301S0000000_5.get$arr$(2830));
        meta_comment_medals = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk3, c21247917yk6, c21247917yk4, c21247917yk2, c21247917yk7, c21247917yk};
        CommentConfig__ProtoDecoder$Companion$META$1 commentConfig__ProtoDecoder$Companion$META$1 = new CommentConfig__ProtoDecoder$Companion$META$1(c262510AAk);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CommentConfig");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(CommentConfig.class, c21247617yh, arrayList, commentConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public CommentConfig decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262510AAk.LIZ(flexDataNode);
    }
}
