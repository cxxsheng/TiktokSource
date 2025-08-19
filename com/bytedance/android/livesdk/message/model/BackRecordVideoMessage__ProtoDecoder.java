package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2525109oE;
import X.C2525209oF;
import X.C260360A2d;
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
public final class BackRecordVideoMessage__ProtoDecoder implements IProtoDecoder<C2525209oF> {
    public static final C2525109oE Companion;
    public static final InterfaceC21248117ym<C2525209oF> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_end_time;
    public static final InterfaceC21252217zR meta_execution_id;
    public static final InterfaceC21252217zR meta_m3u8_url;
    public static final InterfaceC21252217zR meta_start_time;
    public static final InterfaceC21252217zR meta_succeed;
    public static final InterfaceC21252217zR meta_ts_urls;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2525109oE c2525109oE = new C2525109oE();
        Companion = c2525109oE;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("m3u8_url", 2, c260390A2g, null);
        meta_m3u8_url = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("ts_urls", 3, new C1607280rop(c260390A2g), null);
        meta_ts_urls = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("execution_id", 4, c260390A2g, null);
        meta_execution_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("succeed", 5, C260360A2d.LIZJ, null);
        meta_succeed = c21247917yk4;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("start_time", 6, c0a2z, null);
        meta_start_time = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("end_time", 7, c0a2z, null);
        meta_end_time = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1324));
        meta_common = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk7, c21247917yk2, c21247917yk4, c21247917yk6, c21247917yk};
        BackRecordVideoMessage__ProtoDecoder$Companion$META$1 backRecordVideoMessage__ProtoDecoder$Companion$META$1 = new BackRecordVideoMessage__ProtoDecoder$Companion$META$1(c2525109oE);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.BackRecordVideoMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(C2525209oF.class, c21247617yh, arrayList, backRecordVideoMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2525209oF decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2525109oE.LIZ(flexDataNode);
    }
}
