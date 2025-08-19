package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0ALF;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PublicScreenSpeedConfig__ProtoDecoder implements IProtoDecoder<PublicScreenSpeedConfig> {
    public static final C0ALF Companion;
    public static final InterfaceC21248117ym<PublicScreenSpeedConfig> META;
    public static final InterfaceC21252217zR meta_fold_size;
    public static final InterfaceC21252217zR meta_scroll_size;
    public static final InterfaceC21252217zR meta_scroll_speed;
    public static final InterfaceC21252217zR meta_update_interval;
    public final long __Kcp__timeStamp = 1754540181425L;

    static {
        C0ALF c0alf = new C0ALF();
        Companion = c0alf;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("scroll_size", 2, c260330A2a, null);
        meta_scroll_size = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("update_interval", 1, C0A2Z.LIZJ, null);
        meta_update_interval = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("scroll_speed", 4, c260330A2a, null);
        meta_scroll_speed = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("fold_size", 3, c260330A2a, null);
        meta_fold_size = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk};
        PublicScreenSpeedConfig__ProtoDecoder$Companion$META$1 publicScreenSpeedConfig__ProtoDecoder$Companion$META$1 = new PublicScreenSpeedConfig__ProtoDecoder$Companion$META$1(c0alf);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PublicScreenSpeedConf");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(PublicScreenSpeedConfig.class, c21247617yh, arrayList, publicScreenSpeedConfig__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public PublicScreenSpeedConfig decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0ALF.LIZ(flexDataNode);
    }
}
