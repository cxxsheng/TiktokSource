package com.bytedance.android.livesdk.message.model;

import X.C1870607Ef;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2426309Vy;
import X.C260390A2g;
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
public final class FraternityMessage__ProtoDecoder implements IProtoDecoder<C1870607Ef> {
    public static final C2426309Vy Companion;
    public static final InterfaceC21248117ym<C1870607Ef> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2426309Vy c2426309Vy = new C2426309Vy();
        Companion = c2426309Vy;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_CONTENT, 2, C260390A2g.LIZJ, null);
        meta_content = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1473));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        FraternityMessage__ProtoDecoder$Companion$META$1 fraternityMessage__ProtoDecoder$Companion$META$1 = new FraternityMessage__ProtoDecoder$Companion$META$1(c2426309Vy);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BrotherhoodMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C1870607Ef.class, c21247617yh, arrayList, fraternityMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1870607Ef decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2426309Vy.LIZ(flexDataNode);
    }
}
