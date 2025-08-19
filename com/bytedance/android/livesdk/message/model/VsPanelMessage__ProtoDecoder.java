package com.bytedance.android.livesdk.message.model;

import X.C1870507Ee;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2436109Zs;
import X.C260350A2c;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class VsPanelMessage__ProtoDecoder implements IProtoDecoder<C1870507Ee> {
    public static final C2436109Zs Companion;
    public static final InterfaceC21248117ym<C1870507Ee> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_extra;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2436109Zs c2436109Zs = new C2436109Zs();
        Companion = c2436109Zs;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_EXTRA, 2, C260350A2c.LIZIZ("JsonObject(string)"), null);
        meta_extra = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2298));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        VsPanelMessage__ProtoDecoder$Companion$META$1 vsPanelMessage__ProtoDecoder$Companion$META$1 = new VsPanelMessage__ProtoDecoder$Companion$META$1(c2436109Zs);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.VsPanelMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1870507Ee.class, c21247617yh, arrayList, vsPanelMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1870507Ee decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2436109Zs.LIZ(flexDataNode);
    }
}
