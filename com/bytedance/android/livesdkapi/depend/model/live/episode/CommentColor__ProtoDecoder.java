package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C262520AAl;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class CommentColor__ProtoDecoder implements IProtoDecoder<CommentColor> {
    public static final C262520AAl Companion;
    public static final InterfaceC21248117ym<CommentColor> META;
    public static final InterfaceC21252217zR meta_color;
    public static final InterfaceC21252217zR meta_name;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262520AAl c262520AAl = new C262520AAl();
        Companion = c262520AAl;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("color", 2, c260390A2g, null);
        meta_color = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("name", 1, c260390A2g, null);
        meta_name = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        CommentColor__ProtoDecoder$Companion$META$1 commentColor__ProtoDecoder$Companion$META$1 = new CommentColor__ProtoDecoder$Companion$META$1(c262520AAl);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.CommentColor");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(CommentColor.class, c21247617yh, arrayList, commentColor__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public CommentColor decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262520AAl.LIZ(flexDataNode);
    }
}
