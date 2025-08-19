package com.bytedance.android.livesdkapi.message;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C266040ANz;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TextPieceUser__ProtoDecoder implements IProtoDecoder<TextPieceUser> {
    public static final C266040ANz Companion;
    public static final InterfaceC21248117ym<TextPieceUser> META;
    public static final InterfaceC21252217zR meta_left_additional_content;
    public static final InterfaceC21252217zR meta_right_additional_content;
    public static final InterfaceC21252217zR meta_self_show_real_name;
    public static final InterfaceC21252217zR meta_user;
    public static final InterfaceC21252217zR meta_with_colon;
    public final long __Kcp__timeStamp = 1754540181425L;

    public static final Type meta_user$_anonymous_() {
        return C21247217yd.LIZJ(IBaseUser.class);
    }

    static {
        C266040ANz c266040ANz = new C266040ANz();
        Companion = c266040ANz;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("left_additional_content", 5, c260390A2g, null);
        meta_left_additional_content = c21247917yk;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("with_colon", 2, c260360A2d, null);
        meta_with_colon = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("self_show_real_name", 3, c260360A2d, null);
        meta_self_show_real_name = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("user", 1, new C21247617yh("webcast.data.User"), new AObjectS15S0000000_5(440));
        meta_user = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("right_additional_content", 6, c260390A2g, null);
        meta_right_additional_content = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk, c21247917yk3, c21247917yk4, c21247917yk2};
        TextPieceUser__ProtoDecoder$Companion$META$1 textPieceUser__ProtoDecoder$Companion$META$1 = new TextPieceUser__ProtoDecoder$Companion$META$1(c266040ANz);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.TextPieceUser");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(TextPieceUser.class, c21247617yh, arrayList, arrayList2, textPieceUser__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TextPieceUser decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C266040ANz.LIZ(flexDataNode);
    }
}
