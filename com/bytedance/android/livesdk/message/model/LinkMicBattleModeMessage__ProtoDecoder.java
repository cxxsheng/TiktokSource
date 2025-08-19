package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2465209eZ;
import X.C2465309ea;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkMicBattleModeMessage__ProtoDecoder implements IProtoDecoder<C2465309ea> {
    public static final C2465209eZ Companion;
    public static final InterfaceC21248117ym<C2465309ea> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_mode;
    public static final InterfaceC21252217zR meta_now;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2465209eZ c2465209eZ = new C2465209eZ();
        Companion = c2465209eZ;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("mode", 2, c0a2z, null);
        meta_mode = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("now", 4, c0a2z, null);
        meta_now = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1705));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
        LinkMicBattleModeMessage__ProtoDecoder$Companion$META$1 linkMicBattleModeMessage__ProtoDecoder$Companion$META$1 = new LinkMicBattleModeMessage__ProtoDecoder$Companion$META$1(c2465209eZ);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BattleModeMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C2465309ea.class, c21247617yh, arrayList, linkMicBattleModeMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2465309ea decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2465209eZ.LIZ(flexDataNode);
    }
}
