package com.bytedance.android.livesdk.message.model.ag;

import X.C09Y3;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
public final class VideoCardPushModule__ProtoDecoder implements IProtoDecoder<VideoCardPushModule> {
    public static final C09Y3 Companion;
    public static final InterfaceC21248117ym<VideoCardPushModule> META;
    public static final InterfaceC21252217zR meta_delete_list;
    public static final InterfaceC21252217zR meta_module_id;
    public static final InterfaceC21252217zR meta_module_version;
    public static final InterfaceC21252217zR meta_update_list;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C09Y3 c09y3 = new C09Y3();
        Companion = c09y3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("module_id", 1, c0a2z, null);
        meta_module_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("module_version", 2, c0a2z, null);
        meta_module_version = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("update_list", 3, new C1607280rop(new C21247617yh("webcast.im.VideoBigCard")), AFLambdaS301S0000000_5.get$arr$(2331));
        meta_update_list = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("delete_list", 4, new C1607280rop(C260390A2g.LIZJ), null);
        meta_delete_list = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2, c21247917yk4};
        VideoCardPushModule__ProtoDecoder$Companion$META$1 videoCardPushModule__ProtoDecoder$Companion$META$1 = new VideoCardPushModule__ProtoDecoder$Companion$META$1(c09y3);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.VideoCardPushModule");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247717yi(VideoCardPushModule.class, c21247617yh, arrayList, videoCardPushModule__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public VideoCardPushModule decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C09Y3.LIZ(flexDataNode);
    }
}
