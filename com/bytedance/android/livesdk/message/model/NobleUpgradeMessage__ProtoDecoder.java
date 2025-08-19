package com.bytedance.android.livesdk.message.model;

import X.C0A02;
import X.C0A03;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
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
public final class NobleUpgradeMessage__ProtoDecoder implements IProtoDecoder<C0A02> {
    public static final C0A03 Companion;
    public static final InterfaceC21248117ym<C0A02> META;
    public static final InterfaceC21252217zR meta_background_normal;
    public static final InterfaceC21252217zR meta_background_pop;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_display_style;
    public static final InterfaceC21252217zR meta_open_url;
    public static final InterfaceC21252217zR meta_priority;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C0A03 c0a03 = new C0A03();
        Companion = c0a03;
        C21247917yk c21247917yk = new C21247917yk("open_url", 3, C260390A2g.LIZJ, null);
        meta_open_url = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("background_pop", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1977));
        meta_background_pop = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("background_normal", 5, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1976));
        meta_background_normal = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("display_style", 6, C260330A2a.LIZJ, null);
        meta_display_style = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("priority", 7, new C21247617yh("webcast.data.GiftIMPriority"), AFLambdaS301S0000000_5.get$arr$(1979));
        meta_priority = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("user", 2, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1980));
        meta_user = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1978));
        meta_common = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk7, c21247917yk4, c21247917yk, c21247917yk2, c21247917yk5, c21247917yk6};
        NobleUpgradeMessage__ProtoDecoder$Companion$META$1 nobleUpgradeMessage__ProtoDecoder$Companion$META$1 = new NobleUpgradeMessage__ProtoDecoder$Companion$META$1(c0a03);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.NobleUpgradeMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(C0A02.class, c21247617yh, arrayList, nobleUpgradeMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C0A02 decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A03.LIZ(flexDataNode);
    }
}
