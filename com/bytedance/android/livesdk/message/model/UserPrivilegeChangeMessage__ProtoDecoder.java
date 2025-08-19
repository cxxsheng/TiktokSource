package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2500309kE;
import X.C260330A2a;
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
public final class UserPrivilegeChangeMessage__ProtoDecoder implements IProtoDecoder<UserPrivilegeChangeMessage> {
    public static final C2500309kE Companion;
    public static final InterfaceC21248117ym<UserPrivilegeChangeMessage> META;
    public static final InterfaceC21252217zR meta_avatar_border;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_thumb_avatar_border;
    public static final InterfaceC21252217zR meta_user_id;
    public static final InterfaceC21252217zR meta_user_open_id;
    public static final InterfaceC21252217zR meta_user_privilege_type;
    public final long __Kcp__timeStamp = 1754540366239L;

    static {
        C2500309kE c2500309kE = new C2500309kE();
        Companion = c2500309kE;
        C21247917yk c21247917yk = new C21247917yk("user_privilege_type", 2, C260330A2a.LIZJ, null);
        meta_user_privilege_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("user_id", 3, C0A2Z.LIZJ, null);
        meta_user_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("user_open_id", 5000, C260390A2g.LIZJ, null);
        meta_user_open_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("avatar_border", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2269));
        meta_avatar_border = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("thumb_avatar_border", 5, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2271));
        meta_thumb_avatar_border = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(2270));
        meta_common = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk6, c21247917yk2, c21247917yk4, c21247917yk3, c21247917yk};
        UserPrivilegeChangeMessage__ProtoDecoder$Companion$META$1 userPrivilegeChangeMessage__ProtoDecoder$Companion$META$1 = new UserPrivilegeChangeMessage__ProtoDecoder$Companion$META$1(c2500309kE);
        C21247617yh c21247617yh = new C21247617yh("webcast.im.UserPrivilegeChangeMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(UserPrivilegeChangeMessage.class, c21247617yh, arrayList, userPrivilegeChangeMessage__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public UserPrivilegeChangeMessage decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C2500309kE.LIZ(flexDataNode);
    }
}
