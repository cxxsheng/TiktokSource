package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2481709hE;
import X.C2481809hF;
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
public final class FansclubGuideMessage__ProtoDecoder implements IProtoDecoder<C2481709hE> {
    public static final C2481809hF Companion;
    public static final InterfaceC21248117ym<C2481709hE> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_sub_title;
    public static final InterfaceC21252217zR meta_title;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2481809hF c2481809hF = new C2481809hF();
        Companion = c2481809hF;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 2, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1462));
        meta_title = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("sub_title", 3, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1461));
        meta_sub_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1460));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        FansclubGuideMessage__ProtoDecoder$Companion$META$1 fansclubGuideMessage__ProtoDecoder$Companion$META$1 = new FansclubGuideMessage__ProtoDecoder$Companion$META$1(c2481809hF);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.FansclubGuideMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C2481709hE.class, c21247617yh, arrayList, fansclubGuideMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2481709hE decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2481809hF.LIZ(flexDataNode);
    }
}
