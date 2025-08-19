package com.bytedance.android.livesdk.message.model;

import X.C0A0M;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
public final class AudienceOrderSongChatContent__ProtoDecoder implements IProtoDecoder<AudienceOrderSongChatContent> {
    public static final C0A0M Companion;
    public static final InterfaceC21248117ym<AudienceOrderSongChatContent> META;
    public static final InterfaceC21252217zR meta_display_text;
    public static final InterfaceC21252217zR meta_display_user_role;
    public static final InterfaceC21252217zR meta_user;
    public final long __Kcp__timeStamp = 1754540313996L;

    static {
        C0A0M c0a0m = new C0A0M();
        Companion = c0a0m;
        C21247917yk c21247917yk = new C21247917yk("user", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(1317));
        meta_user = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("display_text", 2, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(1316));
        meta_display_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("display_user_role", 3, C260360A2d.LIZJ, null);
        meta_display_user_role = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        AudienceOrderSongChatContent__ProtoDecoder$Companion$META$1 audienceOrderSongChatContent__ProtoDecoder$Companion$META$1 = new AudienceOrderSongChatContent__ProtoDecoder$Companion$META$1(c0a0m);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AudienceOrderSongChatContent");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(AudienceOrderSongChatContent.class, c21247617yh, arrayList, audienceOrderSongChatContent__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AudienceOrderSongChatContent decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C0A0M.LIZ(flexDataNode);
    }
}
