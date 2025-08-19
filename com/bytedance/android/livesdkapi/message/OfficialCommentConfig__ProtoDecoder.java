package com.bytedance.android.livesdkapi.message;

import X.C0A6Y;
import X.C0ALS;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class OfficialCommentConfig__ProtoDecoder implements IProtoDecoder<C0A6Y> {
    public static final C0ALS Companion;
    public static final InterfaceC21248117ym<C0A6Y> META;
    public static final InterfaceC21252217zR meta_background_color;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0ALS c0als = new C0ALS();
        Companion = c0als;
        C21247917yk c21247917yk = new C21247917yk("background_color", 1, C260390A2g.LIZJ, null);
        meta_background_color = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        OfficialCommentConfig__ProtoDecoder$Companion$META$1 officialCommentConfig__ProtoDecoder$Companion$META$1 = new OfficialCommentConfig__ProtoDecoder$Companion$META$1(c0als);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.OfficialCommentConfig");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C0A6Y.class, c21247617yh, arrayList, officialCommentConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0A6Y decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ALS.LIZ(flexDataNode);
    }
}
