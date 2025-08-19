package com.bytedance.android.livesdk.message.model.ag;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2438909aK;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class RankItem__ProtoDecoder implements IProtoDecoder<RankItem> {
    public static final C2438909aK Companion;
    public static final InterfaceC21248117ym<RankItem> META;
    public static final InterfaceC21252217zR meta_copper_medal;
    public static final InterfaceC21252217zR meta_country;
    public static final InterfaceC21252217zR meta_country_img_url;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_gold_medal;
    public static final InterfaceC21252217zR meta_rank;
    public static final InterfaceC21252217zR meta_silver_medal;
    public static final InterfaceC21252217zR meta_total_medal;
    public static final InterfaceC21252217zR meta_unique_id;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2438909aK c2438909aK = new C2438909aK();
        Companion = c2438909aK;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("rank", 1, c0a2z, null);
        meta_rank = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("country", 2, c260390A2g, null);
        meta_country = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("country_img_url", 3, c260390A2g, null);
        meta_country_img_url = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("gold_medal", 4, c0a2z, null);
        meta_gold_medal = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("silver_medal", 5, c0a2z, null);
        meta_silver_medal = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("copper_medal", 6, c0a2z, null);
        meta_copper_medal = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("total_medal", 7, c0a2z, null);
        meta_total_medal = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("unique_id", 8, c260390A2g, null);
        meta_unique_id = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk(MiPushMessage.KEY_EXTRA, 255, c260390A2g, null);
        meta_extra = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk8, c21247917yk3, c21247917yk6, c21247917yk7, c21247917yk9, c21247917yk, c21247917yk4, c21247917yk5};
        RankItem__ProtoDecoder$Companion$META$1 rankItem__ProtoDecoder$Companion$META$1 = new RankItem__ProtoDecoder$Companion$META$1(c2438909aK);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.RankItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247717yi(RankItem.class, c21247617yh, arrayList, rankItem__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public RankItem decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2438909aK.LIZ(flexDataNode);
    }
}
