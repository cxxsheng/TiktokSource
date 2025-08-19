package com.bytedance.android.livesdkapi.depend.model.live.room;

import X.C0A2Y;
import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C265860ANh;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BizResp__ProtoDecoder implements IProtoDecoder<BizResp> {
    public static final C265860ANh Companion;
    public static final InterfaceC21248117ym<BizResp> META;
    public static final InterfaceC21252217zR meta_actual_room_id;
    public static final InterfaceC21252217zR meta_data;
    public static final InterfaceC21252217zR meta_data_str;
    public static final InterfaceC21252217zR meta_data_type;
    public static final InterfaceC21252217zR meta_err_detail;
    public static final InterfaceC21252217zR meta_is_success;
    public static final InterfaceC21252217zR meta_resp_type;
    public static final InterfaceC21252217zR meta_wait_time_ms;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C265860ANh c265860ANh = new C265860ANh();
        Companion = c265860ANh;
        C21247917yk c21247917yk = new C21247917yk("data", 1, C0A2Y.LIZJ, null);
        meta_data = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("data_str", 6, c260390A2g, null);
        meta_data_str = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("data_type", 2, c260390A2g, null);
        meta_data_type = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("actual_room_id", 8, c0a2z, null);
        meta_actual_room_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("is_success", 3, C260360A2d.LIZJ, null);
        meta_is_success = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("err_detail", 4, new C21247617yh("webcast.api.room.BizErrInfo"), AFLambdaS301S0000000_5.get$arr$(3161));
        meta_err_detail = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("resp_type", 5, c0a2z, null);
        meta_resp_type = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("wait_time_ms", 7, c0a2z, null);
        meta_wait_time_ms = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk, c21247917yk4, c21247917yk7, c21247917yk3, c21247917yk6, c21247917yk2, c21247917yk5};
        BizResp__ProtoDecoder$Companion$META$1 bizResp__ProtoDecoder$Companion$META$1 = new BizResp__ProtoDecoder$Companion$META$1(c265860ANh);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.BizResp");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(BizResp.class, c21247617yh, arrayList, bizResp__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public BizResp decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C265860ANh.LIZ(flexDataNode);
    }
}
