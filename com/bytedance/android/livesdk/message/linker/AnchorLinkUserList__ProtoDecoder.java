package com.bytedance.android.livesdk.message.linker;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2572209vp;
import X.C2572309vq;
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
public final class AnchorLinkUserList__ProtoDecoder implements IProtoDecoder<C2572309vq> {
    public static final C2572209vp Companion;
    public static final InterfaceC21248117ym<C2572309vq> META;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_linker_content_map;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2572209vp c2572209vp = new C2572209vp();
        Companion = c2572209vp;
        C21247917yk c21247917yk = new C21247917yk("user", 1, new C1607280rop(new C21247617yh("webcast.data.ListUser")), AFLambdaS301S0000000_5.get$arr$(1247));
        meta_user = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("linker_content_map", 3, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.data.RoomLinkerContent")), AFLambdaS301S0000000_5.get$arr$(1246));
        meta_linker_content_map = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_EXTRA, 7, new C21247617yh("webcast.api.linkmic.ListBizExtra"), AFLambdaS301S0000000_5.get$arr$(1245));
        meta_extra = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        AnchorLinkUserList__ProtoDecoder$Companion$META$1 anchorLinkUserList__ProtoDecoder$Companion$META$1 = new AnchorLinkUserList__ProtoDecoder$Companion$META$1(c2572209vp);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic.ListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(C2572309vq.class, c21247617yh, arrayList, anchorLinkUserList__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2572309vq decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2572209vp.LIZ(flexDataNode);
    }
}
