package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C0AB6;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EpisodePaidInfo__ProtoDecoder implements IProtoDecoder<EpisodePaidInfo> {
    public static final C0AB6 Companion;
    public static final InterfaceC21248117ym<EpisodePaidInfo> META;
    public static final InterfaceC21252217zR meta_IsDelivery;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_feed_duration;
    public static final InterfaceC21252217zR meta_free_view_ranges;
    public static final InterfaceC21252217zR meta_goods_infos_v2;
    public static final InterfaceC21252217zR meta_paid_type;
    public static final InterfaceC21252217zR meta_video_info;
    public static final InterfaceC21252217zR meta_view_right;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C0AB6 c0ab6 = new C0AB6();
        Companion = c0ab6;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("view_right", 2, c260330A2a, null);
        meta_view_right = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("IsDelivery", 8, C260360A2d.LIZJ, null);
        meta_IsDelivery = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("video_info", 4, new C21247617yh("webcast.data.VideoInfo"), AFLambdaS301S0000000_5.get$arr$(2883));
        meta_video_info = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("duration", 3, c0a2z, null);
        meta_duration = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("free_view_ranges", 10, new C1607280rop(new C21247617yh("webcast.data.FreeViewRange")), AFLambdaS301S0000000_5.get$arr$(2881));
        meta_free_view_ranges = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("feed_duration", 7, c0a2z, null);
        meta_feed_duration = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("paid_type", 1, c260330A2a, null);
        meta_paid_type = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("goods_infos_v2", 9, new C1607280rop(new C21247617yh("webcast.data.ItemDetail")), AFLambdaS301S0000000_5.get$arr$(2882));
        meta_goods_infos_v2 = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk6, c21247917yk7, c21247917yk8, c21247917yk, c21247917yk3};
        EpisodePaidInfo__ProtoDecoder$Companion$META$1 episodePaidInfo__ProtoDecoder$Companion$META$1 = new EpisodePaidInfo__ProtoDecoder$Companion$META$1(c0ab6);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.EpisodePaidInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247817yj(EpisodePaidInfo.class, c21247617yh, arrayList, arrayList2, episodePaidInfo__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public EpisodePaidInfo decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0AB6.LIZ(flexDataNode);
    }
}
