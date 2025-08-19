package com.bytedance.android.livesdk.livecommerce.model;

import X.C0A2Z;
import X.C0OTH;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("live.LiveCommonMessage")
/* loaded from: classes51.dex */
public final class LiveCommonMessage extends C0OTH implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("msg_type")
    public int b;

    @SerializedName("screenshot_timestamp")
    public long c;

    @SerializedName("room_tag_offline_info")
    public ECV2RoomTagOfflineInfo d;

    @SerializedName("filter_switch_change_data")
    public ECV2FilterSwitchChangeData e;

    @SerializedName("gmv_data")
    public ECV2GMVData f;
    public final transient ReflectiveFlexDataNode g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveCommonMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public LiveCommonMessage() {
        this.g = new ReflectiveFlexDataNode(this);
    }

    @Override // X.C0OTH
    public final String LIZ() {
        try {
            String json = new Gson().toJson(this);
            Intrinsics.checkNotNull(json);
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.mo.liv484", "tjstr", "java/lang/Exception", ProfileManager.VERSION);
            return toString();
        }
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("filter_switch_change_data", 4, new C21247617yh("live.FilterSwitchChangeData"), AFLambdaS301S0000000_5.get$arr$(1207)), new C21247917yk("msg_type", 1, C260330A2a.LIZJ, null), new C21247917yk("screenshot_timestamp", 2, C0A2Z.LIZJ, null), new C21247917yk("gmv_data", 5, new C21247617yh("live.GMVData"), AFLambdaS301S0000000_5.get$arr$(1208)), new C21247917yk("room_tag_offline_info", 3, new C21247617yh("live.RoomTagOfflineInfo"), AFLambdaS301S0000000_5.get$arr$(1209))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LiveCommonMessage.class));
        C21247617yh c21247617yh = new C21247617yh("live.LiveCommonMessage");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        h = new C21247717yi(LiveCommonMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
