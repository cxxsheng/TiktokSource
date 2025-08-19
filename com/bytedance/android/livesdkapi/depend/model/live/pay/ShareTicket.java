package com.bytedance.android.livesdkapi.depend.model.live.pay;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ShareTicket implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("has_share")
    public boolean a;

    @SerializedName("from_user")
    public IBaseUser b;

    @SerializedName("package_record_id")
    public String c;

    @SerializedName("has_grab_share")
    public boolean d;
    public final transient ReflectiveFlexDataNode e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShareTicket(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public ShareTicket() {
        this.e = new ReflectiveFlexDataNode(this);
    }

    static {
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("package_record_id", 3, C260390A2g.LIZJ, null), new C21247917yk("has_grab_share", 4, c260360A2d, null), new C21247917yk("has_share", 1, c260360A2d, null), new C21247917yk("from_user", 2, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(3147))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ShareTicket.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ShareTicket");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(ShareTicket.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
