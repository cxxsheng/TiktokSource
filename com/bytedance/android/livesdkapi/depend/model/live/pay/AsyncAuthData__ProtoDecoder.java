package com.bytedance.android.livesdkapi.depend.model.live.pay;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C262420AAb;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AsyncAuthData__ProtoDecoder implements IProtoDecoder<AsyncAuthData> {
    public static final C262420AAb Companion;
    public static final InterfaceC21248117ym<AsyncAuthData> META;
    public static final InterfaceC21252217zR meta_async_authentication_ab_type;
    public static final InterfaceC21252217zR meta_async_authentication_operate;
    public static final InterfaceC21252217zR meta_buffer;
    public static final InterfaceC21252217zR meta_keep_alive_time_stamp;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262420AAb c262420AAb = new C262420AAb();
        Companion = c262420AAb;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("async_authentication_operate", 2, c0a2z, null);
        meta_async_authentication_operate = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("async_authentication_ab_type", 3, c0a2z, null);
        meta_async_authentication_ab_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("keep_alive_time_stamp", 4, c0a2z, null);
        meta_keep_alive_time_stamp = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("buffer", 5, c0a2z, null);
        meta_buffer = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk, c21247917yk4};
        AsyncAuthData__ProtoDecoder$Companion$META$1 asyncAuthData__ProtoDecoder$Companion$META$1 = new AsyncAuthData__ProtoDecoder$Companion$META$1(c262420AAb);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AsyncAuthData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(AsyncAuthData.class, c21247617yh, arrayList, asyncAuthData__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AsyncAuthData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262420AAb.LIZ(flexDataNode);
    }
}
