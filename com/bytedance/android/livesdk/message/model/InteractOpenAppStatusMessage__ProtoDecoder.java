package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2471709fc;
import X.C2471809fd;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class InteractOpenAppStatusMessage__ProtoDecoder implements IProtoDecoder<C2471809fd> {
    public static final C2471709fc Companion;
    public static final InterfaceC21248117ym<C2471809fd> META;
    public static final InterfaceC21252217zR meta_anchor_text;
    public static final InterfaceC21252217zR meta_app_id;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_display_text;
    public static final InterfaceC21252217zR meta_status;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2471709fc c2471709fc = new C2471709fc();
        Companion = c2471709fc;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(Constants.APP_ID, 2, c260390A2g, null);
        meta_app_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("status", 3, C260330A2a.LIZJ, null);
        meta_status = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("display_text", 4, c260390A2g, null);
        meta_display_text = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("anchor_text", 5, c260390A2g, null);
        meta_anchor_text = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1583));
        meta_common = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk, c21247917yk3, c21247917yk2};
        InteractOpenAppStatusMessage__ProtoDecoder$Companion$META$1 interactOpenAppStatusMessage__ProtoDecoder$Companion$META$1 = new InteractOpenAppStatusMessage__ProtoDecoder$Companion$META$1(c2471709fc);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.InteractOpenAppStatusMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C2471809fd.class, c21247617yh, arrayList, interactOpenAppStatusMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2471809fd decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2471709fc.LIZ(flexDataNode);
    }
}
