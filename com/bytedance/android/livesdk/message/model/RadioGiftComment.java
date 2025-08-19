package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class RadioGiftComment implements InterfaceC2508409lX {
    public static final C21247717yi v;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("comment_id")
    public long b;

    @SerializedName("play_id")
    public long c;

    @SerializedName("room_id")
    public long d;

    @SerializedName("user_id")
    public long e;

    @SerializedName("anchor_id")
    public long f;

    @SerializedName("gift_id")
    public long g;

    @SerializedName("gift_order_id")
    public String h;

    @SerializedName("review_id")
    public String i;

    @SerializedName("anonymous_type")
    public int j;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String k;

    @SerializedName("status")
    public int l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("submit_time")
    public String f6882m;

    @SerializedName("review_submit_time")
    public String n;

    @SerializedName("review_finish_time")
    public String o;

    @SerializedName("create_time")
    public String p;

    @SerializedName("update_time")
    public String q;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String r;

    @SerializedName("user_info")
    public User s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("user_open_id")
    public String f6883t;

    @SerializedName("anchor_open_id")
    public String u;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RadioGiftComment(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, v);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public RadioGiftComment() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("comment_id", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("play_id", 2, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("room_id", 3, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("user_id", 4, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("anchor_id", 5, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("gift_id", 6, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("gift_order_id", 7, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("review_id", 8, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk9 = new C21247917yk("anonymous_type", 9, c260330A2a, null);
        C21247917yk c21247917yk10 = new C21247917yk(MiPushMessage.KEY_CONTENT, 10, c260390A2g, null);
        C21247917yk c21247917yk11 = new C21247917yk("status", 11, c260330A2a, null);
        C21247917yk c21247917yk12 = new C21247917yk("submit_time", 12, c260390A2g, null);
        C21247917yk c21247917yk13 = new C21247917yk("review_submit_time", 13, c260390A2g, null);
        C21247917yk c21247917yk14 = new C21247917yk("review_finish_time", 14, c260390A2g, null);
        C21247917yk c21247917yk15 = new C21247917yk("create_time", 15, c260390A2g, null);
        C21247917yk c21247917yk16 = new C21247917yk("update_time", 16, c260390A2g, null);
        C21247917yk c21247917yk17 = new C21247917yk(MiPushMessage.KEY_EXTRA, 17, c260390A2g, null);
        C21247917yk c21247917yk18 = new C21247917yk("user_info", 100, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(2080));
        C21247917yk c21247917yk19 = new C21247917yk("user_open_id", 5000, c260390A2g, null);
        C21247917yk c21247917yk20 = new C21247917yk("anchor_open_id", 5001, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk8, c21247917yk5, c21247917yk15, c21247917yk12, c21247917yk6, c21247917yk7, c21247917yk9, c21247917yk, c21247917yk10, c21247917yk20, c21247917yk14, c21247917yk13, c21247917yk2, c21247917yk16, c21247917yk4, c21247917yk18, c21247917yk17, c21247917yk19, c21247917yk11};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RadioGiftComment.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GiftComment");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 20);
        v = new C21247717yi(RadioGiftComment.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
