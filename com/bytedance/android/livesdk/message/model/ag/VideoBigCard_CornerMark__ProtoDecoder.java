package com.bytedance.android.livesdk.message.model.ag;

import X.C09WM;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.livesdk.message.model.ag.VideoBigCard;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class VideoBigCard_CornerMark__ProtoDecoder implements IProtoDecoder<VideoBigCard.CornerMark> {
    public static final C09WM Companion;
    public static final InterfaceC21248117ym<VideoBigCard.CornerMark> META;
    public static final InterfaceC21252217zR meta_show;
    public static final InterfaceC21252217zR meta_type;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09WM c09wm = new C09WM();
        Companion = c09wm;
        C21247917yk c21247917yk = new C21247917yk("type", 1, C260330A2a.LIZJ, null);
        meta_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("show", 2, C260360A2d.LIZJ, null);
        meta_show = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        VideoBigCard_CornerMark__ProtoDecoder$Companion$META$1 videoBigCard_CornerMark__ProtoDecoder$Companion$META$1 = new VideoBigCard_CornerMark__ProtoDecoder$Companion$META$1(c09wm);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.VideoBigCard.CornerMark");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(VideoBigCard.CornerMark.class, c21247617yh, arrayList, videoBigCard_CornerMark__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public VideoBigCard.CornerMark decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09WM.LIZ(flexDataNode);
    }
}
