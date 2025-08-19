package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C263800AFj;
import X.C263810AFk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BurstInfo__ProtoDecoder implements IProtoDecoder<C263800AFj> {
    public static final C263810AFk Companion;
    public static final InterfaceC21248117ym<C263800AFj> META;
    public static final InterfaceC21252217zR meta_burst_time_remain_seconds;
    public static final InterfaceC21252217zR meta_multiple;
    public static final InterfaceC21252217zR meta_property_definition_id;
    public static final InterfaceC21252217zR meta_property_icon;
    public final long __Kcp__timeStamp = 1754560331119L;

    static {
        C263810AFk c263810AFk = new C263810AFk();
        Companion = c263810AFk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("burst_time_remain_seconds", 1, c0a2z, null);
        meta_burst_time_remain_seconds = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("property_definition_id", 3, c0a2z, null);
        meta_property_definition_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("multiple", 2, c0a2z, null);
        meta_multiple = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("property_icon", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2528));
        meta_property_icon = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk, c21247917yk4};
        BurstInfo__ProtoDecoder$Companion$META$1 burstInfo__ProtoDecoder$Companion$META$1 = new BurstInfo__ProtoDecoder$Companion$META$1(c263810AFk);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BurstInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(C263800AFj.class, c21247617yh, arrayList, burstInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C263800AFj decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C263810AFk.LIZ(flexDataNode);
    }
}
