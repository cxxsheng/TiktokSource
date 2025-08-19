package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2462909eC;
import X.C2463009eD;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ChijiNoticeMessage__ProtoDecoder implements IProtoDecoder<C2463009eD> {
    public static final C2462909eC Companion;
    public static final InterfaceC21248117ym<C2463009eD> META;
    public static final InterfaceC21252217zR meta_banner_url;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_message_type;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2462909eC c2462909eC = new C2462909eC();
        Companion = c2462909eC;
        C21247917yk c21247917yk = new C21247917yk(PushMessageHelper.MESSAGE_TYPE, 2, C260330A2a.LIZJ, null);
        meta_message_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("banner_url", 3, C260390A2g.LIZJ, null);
        meta_banner_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1375));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        ChijiNoticeMessage__ProtoDecoder$Companion$META$1 chijiNoticeMessage__ProtoDecoder$Companion$META$1 = new ChijiNoticeMessage__ProtoDecoder$Companion$META$1(c2462909eC);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ChijiNoticeMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C2463009eD.class, c21247617yh, arrayList, chijiNoticeMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2463009eD decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2462909eC.LIZ(flexDataNode);
    }
}
