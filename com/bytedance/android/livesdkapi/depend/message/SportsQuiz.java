package com.bytedance.android.livesdkapi.depend.message;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2452609cX;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.SportsQuiz")
/* loaded from: classes51.dex */
public final class SportsQuiz implements InterfaceC2508409lX {

    /* renamed from: m, reason: collision with root package name */
    public static final C21247717yi f6972m;

    @SerializedName("quiz_id")
    public long a;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String b;

    @SerializedName("type")
    public int c;

    @SerializedName("quiz_status")
    public int d;

    @SerializedName("total_reward")
    public long e;

    @SerializedName("options")
    public List<C2452609cX> f;

    @SerializedName("win_option")
    public long g;

    @SerializedName("end_time")
    public long h;

    @SerializedName("bet_gold_ball")
    public long i;

    @SerializedName("selected_option")
    public long j;

    @SerializedName("bonus")
    public long k;
    public final transient ReflectiveFlexDataNode l;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SportsQuiz(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.l = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f6972m);
        if (this.f == null) {
            this.f = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.l;
    }

    public SportsQuiz() {
        this.l = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("quiz_id", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, C260390A2g.LIZJ, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("type", 3, c260330A2a, null);
        C21247917yk c21247917yk4 = new C21247917yk("quiz_status", 4, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("total_reward", 5, c0a2z, null), c21247917yk, new C21247917yk("bonus", 11, c0a2z, null), new C21247917yk("options", 6, new C1607280rop(new C21247617yh("webcast.im.SportsQuizOption")), AFLambdaS301S0000000_5.get$arr$(2455)), new C21247917yk("win_option", 7, c0a2z, null), new C21247917yk("end_time", 8, c0a2z, null), new C21247917yk("bet_gold_ball", 9, c0a2z, null), c21247917yk2, c21247917yk3, c21247917yk4, new C21247917yk("selected_option", 10, c0a2z, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(SportsQuiz.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.SportsQuiz");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        f6972m = new C21247717yi(SportsQuiz.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
