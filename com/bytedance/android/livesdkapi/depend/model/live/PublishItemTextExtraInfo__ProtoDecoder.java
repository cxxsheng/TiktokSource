package com.bytedance.android.livesdkapi.depend.model.live;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2579009wv;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PublishItemTextExtraInfo__ProtoDecoder implements IProtoDecoder<PublishItemTextExtraInfo> {
    public static final C2579009wv Companion;
    public static final InterfaceC21248117ym<PublishItemTextExtraInfo> META;
    public static final InterfaceC21252217zR meta_start;
    public static final InterfaceC21252217zR meta_stop;
    public static final InterfaceC21252217zR meta_type;
    public static final InterfaceC21252217zR meta_user_id;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C2579009wv c2579009wv = new C2579009wv();
        Companion = c2579009wv;
        C21247917yk c21247917yk = new C21247917yk("user_id", 4, C260390A2g.LIZJ, null);
        meta_user_id = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("start", 1, c260330A2a, null);
        meta_start = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("stop", 2, c260330A2a, null);
        meta_stop = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("type", 3, c260330A2a, null);
        meta_type = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2, c21247917yk4};
        PublishItemTextExtraInfo__ProtoDecoder$Companion$META$1 publishItemTextExtraInfo__ProtoDecoder$Companion$META$1 = new PublishItemTextExtraInfo__ProtoDecoder$Companion$META$1(c2579009wv);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.TextExtraItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(PublishItemTextExtraInfo.class, c21247617yh, arrayList, publishItemTextExtraInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public PublishItemTextExtraInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2579009wv.LIZ(flexDataNode);
    }
}
