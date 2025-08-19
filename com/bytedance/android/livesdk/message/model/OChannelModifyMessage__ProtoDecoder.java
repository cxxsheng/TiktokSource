package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2472509fk;
import X.C2472609fl;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class OChannelModifyMessage__ProtoDecoder implements IProtoDecoder<C2472609fl> {
    public static final C2472509fk Companion;
    public static final InterfaceC21248117ym<C2472609fl> META;
    public static final InterfaceC21252217zR meta_channel_open_id;
    public static final InterfaceC21252217zR meta_channel_uid;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_end_timestamp;
    public static final InterfaceC21252217zR meta_start_timestamp;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2472509fk c2472509fk = new C2472509fk();
        Companion = c2472509fk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("start_timestamp", 2, c0a2z, null);
        meta_start_timestamp = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("end_timestamp", 3, c0a2z, null);
        meta_end_timestamp = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("channel_uid", 4, c0a2z, null);
        meta_channel_uid = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("channel_open_id", 5000, C260390A2g.LIZJ, null);
        meta_channel_open_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1995));
        meta_common = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk, c21247917yk3};
        OChannelModifyMessage__ProtoDecoder$Companion$META$1 oChannelModifyMessage__ProtoDecoder$Companion$META$1 = new OChannelModifyMessage__ProtoDecoder$Companion$META$1(c2472509fk);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.OChannelModifyMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C2472609fl.class, c21247617yh, arrayList, oChannelModifyMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2472609fl decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2472509fk.LIZ(flexDataNode);
    }
}
