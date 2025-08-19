package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C0ABK;
import X.C21247617yh;
import X.C21247717yi;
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
public final class CommentRole__ProtoDecoder implements IProtoDecoder<CommentRole> {
    public static final C0ABK Companion;
    public static final InterfaceC21248117ym<CommentRole> META;
    public static final InterfaceC21252217zR meta_avatar;
    public static final InterfaceC21252217zR meta_name;
    public static final InterfaceC21252217zR meta_role_id;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0ABK c0abk = new C0ABK();
        Companion = c0abk;
        C21247917yk c21247917yk = new C21247917yk("name", 2, C260390A2g.LIZJ, null);
        meta_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("avatar", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2834));
        meta_avatar = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("role_id", 1, C0A2Z.LIZJ, null);
        meta_role_id = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        CommentRole__ProtoDecoder$Companion$META$1 commentRole__ProtoDecoder$Companion$META$1 = new CommentRole__ProtoDecoder$Companion$META$1(c0abk);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CommentRole");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(CommentRole.class, c21247617yh, arrayList, commentRole__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public CommentRole decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ABK.LIZ(flexDataNode);
    }
}
