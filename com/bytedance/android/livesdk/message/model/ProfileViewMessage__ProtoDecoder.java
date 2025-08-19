package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2572409vr;
import X.C2572509vs;
import X.C260330A2a;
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
public final class ProfileViewMessage__ProtoDecoder implements IProtoDecoder<C2572509vs> {
    public static final C2572409vr Companion;
    public static final InterfaceC21248117ym<C2572509vs> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_show_duration;
    public static final InterfaceC21252217zR meta_source;
    public static final InterfaceC21252217zR meta_sub_title;
    public static final InterfaceC21252217zR meta_title;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2572409vr c2572409vr = new C2572409vr();
        Companion = c2572409vr;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 2, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(2047));
        meta_title = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("sub_title", 3, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(2046));
        meta_sub_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("show_duration", 4, C0A2Z.LIZJ, null);
        meta_show_duration = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("source", 5, C260330A2a.LIZJ, null);
        meta_source = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2045));
        meta_common = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk5, c21247917yk3, c21247917yk4, c21247917yk};
        ProfileViewMessage__ProtoDecoder$Companion$META$1 profileViewMessage__ProtoDecoder$Companion$META$1 = new ProfileViewMessage__ProtoDecoder$Companion$META$1(c2572409vr);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ProfileViewMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(C2572509vs.class, c21247617yh, arrayList, profileViewMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2572509vs decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2572409vr.LIZ(flexDataNode);
    }
}
