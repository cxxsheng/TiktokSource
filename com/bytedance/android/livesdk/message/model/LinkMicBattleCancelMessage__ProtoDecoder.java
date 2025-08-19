package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2433509Ys;
import X.C2433609Yt;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicBattleCancelMessage__ProtoDecoder implements IProtoDecoder<C2433609Yt> {
    public static final C2433509Ys Companion;
    public static final InterfaceC21248117ym<C2433609Yt> META;
    public static final InterfaceC21252217zR meta_channel_id;
    public static final InterfaceC21252217zR meta_common;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2433509Ys c2433509Ys = new C2433509Ys();
        Companion = c2433509Ys;
        C21247917yk c21247917yk = new C21247917yk("channel_id", 2, C0A2Z.LIZJ, null);
        meta_channel_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1699));
        meta_common = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        LinkMicBattleCancelMessage__ProtoDecoder$Companion$META$1 linkMicBattleCancelMessage__ProtoDecoder$Companion$META$1 = new LinkMicBattleCancelMessage__ProtoDecoder$Companion$META$1(c2433509Ys);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattleCancelMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(C2433609Yt.class, c21247617yh, arrayList, linkMicBattleCancelMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2433609Yt decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2433509Ys.LIZ(flexDataNode);
    }
}
