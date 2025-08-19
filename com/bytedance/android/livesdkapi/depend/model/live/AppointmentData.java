package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2583809xh;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.AppointmentData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class AppointmentData extends FlexModelBase<IAppointmentData> implements IAppointmentData, InterfaceC2508409lX, C07WH {
    public static final C2583809xh Companion = new C2583809xh();
    public static final InterfaceC21248117ym<AppointmentData> META;
    public static final InterfaceC21252217zR meta_appointment_id;
    public static final InterfaceC21252217zR meta_is_subscribe;

    @SerializedName("appointment_id")
    public long appointmentId;

    @SerializedName("is_subscribe")
    public boolean isSubscribe;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AppointmentData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IAppointmentData
    public long getAppointmentId() {
        return ((Long) getDataNode().get(meta_appointment_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IAppointmentData
    public boolean isSubscribe() {
        return ((Boolean) getDataNode().get(meta_is_subscribe, Boolean.FALSE)).booleanValue();
    }

    public void setAppointmentId(long j) {
        getDataNode().set(meta_appointment_id, Long.valueOf(j));
    }

    public void setSubscribe(boolean z) {
        getDataNode().set(meta_is_subscribe, Boolean.valueOf(z));
    }

    public AppointmentData() {
        super(IAppointmentData.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("appointment_id", 1, C0A2Z.LIZJ, null);
        meta_appointment_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("is_subscribe", 2, C260360A2d.LIZJ, null);
        meta_is_subscribe = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AppointmentData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.AppointmentData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(AppointmentData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
