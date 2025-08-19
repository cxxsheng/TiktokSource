package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2464209eP;
import X.C2464309eQ;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class KtvContestSupportMessage__ProtoDecoder implements IProtoDecoder<C2464309eQ> {
    public static final C2464209eP Companion;
    public static final InterfaceC21248117ym<C2464309eQ> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_song_id;
    public static final InterfaceC21252217zR meta_song_unique_id;
    public static final InterfaceC21252217zR meta_support_count;
    public static final InterfaceC21252217zR meta_supportee_id;
    public static final InterfaceC21252217zR meta_supportor_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2464209eP c2464209eP = new C2464209eP();
        Companion = c2464209eP;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("support_count", 2, c0a2z, null);
        meta_support_count = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("supportee_id", 3, c0a2z, null);
        meta_supportee_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("supportor_id", 4, c0a2z, null);
        meta_supportor_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("song_id", 5, c0a2z, null);
        meta_song_id = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("song_unique_id", 6, c0a2z, null);
        meta_song_unique_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1622));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk6, c21247917yk2, c21247917yk3, c21247917yk5, c21247917yk};
        KtvContestSupportMessage__ProtoDecoder$Companion$META$1 ktvContestSupportMessage__ProtoDecoder$Companion$META$1 = new KtvContestSupportMessage__ProtoDecoder$Companion$META$1(c2464209eP);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.KTVContestSupportMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C2464309eQ.class, c21247617yh, arrayList, ktvContestSupportMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2464309eQ decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2464209eP.LIZ(flexDataNode);
    }
}
