package com.bytedance.android.livesdk.message.model;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2423709Uy;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.InteractOpenChatMessage.ChatItem")
/* loaded from: classes51.dex */
public final class OpenCommentInfo implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("app_user_info")
    public List<C2423709Uy> a;

    @SerializedName("sec_nick_name")
    public String b;

    @SerializedName("sec_avatar_url")
    public String c;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String d;

    @SerializedName("timestamp")
    public int e;
    public final transient ReflectiveFlexDataNode f;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public OpenCommentInfo() {
        this.a = CollectionsKt__CollectionsKt.emptyList();
        this.b = "";
        this.c = "";
        this.d = "";
        this.f = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("app_user_info", 1, new C1607280rop(new C21247617yh("webcast.data.AppUserInfo")), AFLambdaS301S0000000_5.get$arr$(2002));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk("sec_avatar_url", 3, c260390A2g, null), new C21247917yk("sec_nick_name", 2, c260390A2g, null), new C21247917yk(MiPushMessage.KEY_CONTENT, 4, c260390A2g, null), new C21247917yk("timestamp", 5, C260330A2a.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(OpenCommentInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.InteractOpenChatMessage.ChatItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(OpenCommentInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OpenCommentInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = CollectionsKt__CollectionsKt.emptyList();
        this.b = "";
        this.c = "";
        this.d = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }
}
