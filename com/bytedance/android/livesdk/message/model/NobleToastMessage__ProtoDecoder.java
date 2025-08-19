package com.bytedance.android.livesdk.message.model;

import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2482109hI;
import X.C2482209hJ;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class NobleToastMessage__ProtoDecoder implements IProtoDecoder<C2482109hI> {
    public static final C2482209hJ Companion;
    public static final InterfaceC21248117ym<C2482109hI> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_toast_icon;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2482209hJ c2482209hJ = new C2482209hJ();
        Companion = c2482209hJ;
        C21247917yk c21247917yk = new C21247917yk("user", 2, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1975));
        meta_user = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("toast_icon", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1974));
        meta_toast_icon = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1973));
        meta_common = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        NobleToastMessage__ProtoDecoder$Companion$META$1 nobleToastMessage__ProtoDecoder$Companion$META$1 = new NobleToastMessage__ProtoDecoder$Companion$META$1(c2482209hJ);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.NobleToastMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C2482109hI.class, c21247617yh, arrayList, nobleToastMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2482109hI decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2482209hJ.LIZ(flexDataNode);
    }
}
