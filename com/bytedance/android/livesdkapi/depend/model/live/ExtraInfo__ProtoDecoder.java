package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C265480ALv;
import X.C265490ALw;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ExtraInfo__ProtoDecoder implements IProtoDecoder<C265490ALw> {
    public static final C265480ALv Companion;
    public static final InterfaceC21248117ym<C265490ALw> META;
    public static final InterfaceC21252217zR meta_is_sandbox;
    public static final InterfaceC21252217zR meta_xigua_uid;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265480ALv c265480ALv = new C265480ALv();
        Companion = c265480ALv;
        C21247917yk c21247917yk = new C21247917yk("is_sandbox", 1, C260360A2d.LIZJ, null);
        meta_is_sandbox = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("xigua_uid", 5, C0A2Z.LIZJ, null);
        meta_xigua_uid = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        ExtraInfo__ProtoDecoder$Companion$META$1 extraInfo__ProtoDecoder$Companion$META$1 = new ExtraInfo__ProtoDecoder$Companion$META$1(c265480ALv);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomExtra");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C265490ALw.class, c21247617yh, arrayList, extraInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C265490ALw decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265480ALv.LIZ(flexDataNode);
    }
}
