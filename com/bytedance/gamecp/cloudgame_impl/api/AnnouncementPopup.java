package com.bytedance.gamecp.cloudgame_impl.api;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2481309hA;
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

@ProtoMessage("webcast.gameplay.cloudgaming.AnnouncementPopup")
/* loaded from: classes51.dex */
public final class AnnouncementPopup implements InterfaceC2508409lX {
    public static final C21247717yi o;

    @SerializedName("id")
    public String a;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String b;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String c;

    @SerializedName("highlights")
    public List<C2481309hA> d;

    @SerializedName("main_button_text")
    public String e;

    @SerializedName("main_button_url")
    public String f;

    @SerializedName("main_button_action")
    public Integer g;

    @SerializedName("deputy_button_text")
    public String h;

    @SerializedName("deputy_button_action")
    public Integer i;

    @SerializedName("deputy_button_url")
    public String j;

    @SerializedName("total_limit")
    public int k;

    @SerializedName("daily_limit")
    public int l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("priority")
    public int f7527m;
    public final transient ReflectiveFlexDataNode n;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnnouncementPopup(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.n = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, o);
        if (this.d == null) {
            this.d = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.n;
    }

    public AnnouncementPopup() {
        this.n = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("highlights", 4, new C1607280rop(new C21247617yh("webcast.gameplay.cloudgaming.Highlight")), AFLambdaS301S0000000_5.get$arr$(3197));
        C21247917yk c21247917yk5 = new C21247917yk("main_button_text", 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("main_button_url", 7, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("main_button_action", 6, c260330A2a, null);
        C21247917yk c21247917yk8 = new C21247917yk("deputy_button_text", 8, c260390A2g, null);
        C21247917yk c21247917yk9 = new C21247917yk("deputy_button_action", 9, c260330A2a, null);
        C21247917yk c21247917yk10 = new C21247917yk("deputy_button_url", 10, c260390A2g, null);
        C21247917yk c21247917yk11 = new C21247917yk("total_limit", 11, c260330A2a, null);
        C21247917yk c21247917yk12 = new C21247917yk("daily_limit", 12, c260330A2a, null);
        C21247917yk c21247917yk13 = new C21247917yk("priority", 13, c260330A2a, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk6, c21247917yk5, c21247917yk2, c21247917yk13, c21247917yk10, c21247917yk3, c21247917yk11, c21247917yk7, c21247917yk8, c21247917yk4, c21247917yk, c21247917yk12};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnnouncementPopup.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gameplay.cloudgaming.AnnouncementPopup");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 13);
        o = new C21247717yi(AnnouncementPopup.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
