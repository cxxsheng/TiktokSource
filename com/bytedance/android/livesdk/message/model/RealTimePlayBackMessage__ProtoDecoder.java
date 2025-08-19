package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2465809ef;
import X.C2465909eg;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RealTimePlayBackMessage__ProtoDecoder implements IProtoDecoder<C2465909eg> {
    public static final C2465809ef Companion;
    public static final InterfaceC21248117ym<C2465909eg> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_message_text;
    public static final InterfaceC21252217zR meta_realtime_playback_enabled;
    public static final InterfaceC21252217zR meta_reason;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2465809ef c2465809ef = new C2465809ef();
        Companion = c2465809ef;
        C21247917yk c21247917yk = new C21247917yk("realtime_playback_enabled", 2, C260360A2d.LIZJ, null);
        meta_realtime_playback_enabled = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushCommandMessage.KEY_REASON, 3, c260390A2g, null);
        meta_reason = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("message_text", 4, c260390A2g, null);
        meta_message_text = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2093));
        meta_common = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk4, c21247917yk};
        RealTimePlayBackMessage__ProtoDecoder$Companion$META$1 realTimePlayBackMessage__ProtoDecoder$Companion$META$1 = new RealTimePlayBackMessage__ProtoDecoder$Companion$META$1(c2465809ef);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RealTimePlayBackMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C2465909eg.class, c21247617yh, arrayList, realTimePlayBackMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2465909eg decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2465809ef.LIZ(flexDataNode);
    }
}
