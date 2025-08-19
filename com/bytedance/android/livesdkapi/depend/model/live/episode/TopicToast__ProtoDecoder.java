package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C262920ABz;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TopicToast__ProtoDecoder implements IProtoDecoder<TopicToast> {
    public static final C262920ABz Companion;
    public static final InterfaceC21248117ym<TopicToast> META;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_end_time;
    public static final InterfaceC21252217zR meta_schema;
    public static final InterfaceC21252217zR meta_start_time;
    public static final InterfaceC21252217zR meta_toast_id;
    public final long __Kcp__timeStamp = 1754540244137L;

    static {
        C262920ABz c262920ABz = new C262920ABz();
        Companion = c262920ABz;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("end_time", 2, c0a2z, null);
        meta_end_time = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("toast_id", 5, c260390A2g, null);
        meta_toast_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, c260390A2g, null);
        meta_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("start_time", 1, c0a2z, null);
        meta_start_time = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("schema", 4, c260390A2g, null);
        meta_schema = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk4, c21247917yk, c21247917yk3, c21247917yk2};
        TopicToast__ProtoDecoder$Companion$META$1 topicToast__ProtoDecoder$Companion$META$1 = new TopicToast__ProtoDecoder$Companion$META$1(c262920ABz);
        C21247617yh c21247617yh = new C21247617yh("webcast.data.Toast");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(TopicToast.class, c21247617yh, arrayList, topicToast__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public TopicToast decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C262920ABz.LIZ(flexDataNode);
    }
}
