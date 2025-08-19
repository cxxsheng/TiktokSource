package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A9A;
import X.C1607300ror;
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
public final class CommentMedal__ProtoDecoder implements IProtoDecoder<CommentMedal> {
    public static final C0A9A Companion;
    public static final InterfaceC21248117ym<CommentMedal> META;
    public static final InterfaceC21252217zR meta_image;
    public static final InterfaceC21252217zR meta_jump_schema;
    public static final InterfaceC21252217zR meta_keyboard_image;
    public static final InterfaceC21252217zR meta_name;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0A9A c0a9a = new C0A9A();
        Companion = c0a9a;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("jump_schema", 3, new C1607300ror(c260390A2g, c260390A2g), null);
        meta_jump_schema = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("image", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2832));
        meta_image = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("name", 1, c260390A2g, null);
        meta_name = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("keyboard_image", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2833));
        meta_keyboard_image = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3, c21247917yk4};
        CommentMedal__ProtoDecoder$Companion$META$1 commentMedal__ProtoDecoder$Companion$META$1 = new CommentMedal__ProtoDecoder$Companion$META$1(c0a9a);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CommentMedal");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(CommentMedal.class, c21247617yh, arrayList, commentMedal__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public CommentMedal decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A9A.LIZ(flexDataNode);
    }
}
