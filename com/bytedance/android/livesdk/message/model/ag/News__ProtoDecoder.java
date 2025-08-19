package com.bytedance.android.livesdk.message.model.ag;

import X.C09XI;
import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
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
public final class News__ProtoDecoder implements IProtoDecoder<News> {
    public static final C09XI Companion;
    public static final InterfaceC21248117ym<News> META;
    public static final InterfaceC21252217zR meta_link_info;
    public static final InterfaceC21252217zR meta_title;
    public static final InterfaceC21252217zR meta_unique_id;
    public static final InterfaceC21252217zR meta_update_time_ms;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09XI c09xi = new C09XI();
        Companion = c09xi;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
        meta_title = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("update_time_ms", 2, C0A2Z.LIZJ, null);
        meta_update_time_ms = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("link_info", 3, new C21247617yh("webcast.im.LinkInfo"), AFLambdaS301S0000000_5.get$arr$(2325));
        meta_link_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("unique_id", 4, c260390A2g, null);
        meta_unique_id = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk3, c21247917yk};
        News__ProtoDecoder$Companion$META$1 news__ProtoDecoder$Companion$META$1 = new News__ProtoDecoder$Companion$META$1(c09xi);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.News");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(News.class, c21247617yh, arrayList, news__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public News decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09XI.LIZ(flexDataNode);
    }
}
