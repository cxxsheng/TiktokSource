package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2537009q9;
import X.C2537109qA;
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
public final class RoomUploadCoverMessage__ProtoDecoder implements IProtoDecoder<C2537109qA> {
    public static final C2537009q9 Companion;
    public static final InterfaceC21248117ym<C2537109qA> META;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_msg_type;
    public static final InterfaceC21252217zR meta_tips_title;
    public static final InterfaceC21252217zR meta_tips_url;
    public static final InterfaceC21252217zR meta_title;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2537009q9 c2537009q9 = new C2537009q9();
        Companion = c2537009q9;
        C21247917yk c21247917yk = new C21247917yk("msg_type", 2, C0A2Z.LIZJ, null);
        meta_msg_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 3, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(2163));
        meta_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_CONTENT, 4, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(2161));
        meta_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("tips_title", 5, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(2162));
        meta_tips_title = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("tips_url", 6, C260390A2g.LIZJ, null);
        meta_tips_url = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2160));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk4, c21247917yk, c21247917yk2, c21247917yk3, c21247917yk5};
        RoomUploadCoverMessage__ProtoDecoder$Companion$META$1 roomUploadCoverMessage__ProtoDecoder$Companion$META$1 = new RoomUploadCoverMessage__ProtoDecoder$Companion$META$1(c2537009q9);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.UploadCoverMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(C2537109qA.class, c21247617yh, arrayList, roomUploadCoverMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C2537109qA decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2537009q9.LIZ(flexDataNode);
    }
}
