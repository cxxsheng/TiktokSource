package com.bytedance.android.livesdk.livecommerce.model;

import X.C0OTH;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.LiveSellerMessage")
/* loaded from: classes51.dex */
public final class LiveSellerMessage extends C0OTH implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("msg_type")
    public int b;

    @SerializedName("author_order_limit_info")
    public ECV2AuthorOrderLimitInfo c;

    @SerializedName("list_room_stats_data")
    public List<ECV2AuthorListRoomStatsData> d;

    @SerializedName("flash_popup_info")
    public ECV2PopupInfo e;
    public final transient ReflectiveFlexDataNode f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveSellerMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
        if (this.d == null) {
            this.d = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public LiveSellerMessage() {
        this.f = new ReflectiveFlexDataNode(this);
    }

    @Override // X.C0OTH
    public final String LIZ() {
        try {
            String json = new Gson().toJson(this);
            Intrinsics.checkNotNull(json);
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.mo.liv460", "tjstr", "java/lang/Exception", ProfileManager.VERSION);
            return toString();
        }
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("msg_type", 1, C260330A2a.LIZJ, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("author_order_limit_info", 2, new C21247617yh("live.AuthorOrderLimitInfo"), AFLambdaS301S0000000_5.get$arr$(1222)), new C21247917yk("flash_popup_info", 4, new C21247617yh("live.PopupInfo"), AFLambdaS301S0000000_5.get$arr$(1223)), new C21247917yk("list_room_stats_data", 3, new C1607280rop(new C21247617yh("live.StatsData")), AFLambdaS301S0000000_5.get$arr$(1224)), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LiveSellerMessage.class));
        C21247617yh c21247617yh = new C21247617yh("live.LiveSellerMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        g = new C21247717yi(LiveSellerMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
