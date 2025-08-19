package com.bytedance.android.livesdkapi.service.com.bytedance.android.livesdkapi.message;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C265090AKi;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class AppointmentInfo implements InterfaceC2508409lX {
    public static final C265090AKi Companion = new C265090AKi();
    public static final InterfaceC21248117ym<AppointmentInfo> META;
    public static final InterfaceC21252217zR meta_appointment_id;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_enabled;
    public static final InterfaceC21252217zR meta_next_live_start_time;
    public static final InterfaceC21252217zR meta_scheduled_date;
    public static final InterfaceC21252217zR meta_scheduled_time;
    public static final InterfaceC21252217zR meta_scheduled_time_text;
    public static final InterfaceC21252217zR meta_scheduled_weekdays;

    @SerializedName("appointment_id")
    public String _appointmentId;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String _content;

    @SerializedName("enabled")
    public boolean _enabled;

    @SerializedName("next_live_start_time")
    public long _nextLiveStartTime;

    @SerializedName("scheduled_date")
    public int _scheduledDate;

    @SerializedName("scheduled_time")
    public int _scheduledTime;

    @SerializedName("scheduled_time_text")
    public String _scheduledTimeText;

    @SerializedName("scheduled_weekdays")
    public List<Integer> _scheduledWeekdays;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final String getAppointmentId() {
        return this._appointmentId;
    }

    public final String getContent() {
        return this._content;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final boolean getEnabled() {
        return this._enabled;
    }

    public final long getNextLiveStartTime() {
        return this._nextLiveStartTime;
    }

    public final int getScheduledDate() {
        return this._scheduledDate;
    }

    public final int getScheduledTime() {
        return this._scheduledTime;
    }

    public final String getScheduledTimeText() {
        return this._scheduledTimeText;
    }

    public final List<Integer> getScheduledWeekdays() {
        return this._scheduledWeekdays;
    }

    public final String get_appointmentId() {
        return this._appointmentId;
    }

    public final String get_content() {
        return this._content;
    }

    public final boolean get_enabled() {
        return this._enabled;
    }

    public final long get_nextLiveStartTime() {
        return this._nextLiveStartTime;
    }

    public final int get_scheduledDate() {
        return this._scheduledDate;
    }

    public final int get_scheduledTime() {
        return this._scheduledTime;
    }

    public final String get_scheduledTimeText() {
        return this._scheduledTimeText;
    }

    public final List<Integer> get_scheduledWeekdays() {
        return this._scheduledWeekdays;
    }

    public final void setAppointmentId(String str) {
        this._appointmentId = str;
    }

    public final void setContent(String str) {
        this._content = str;
    }

    public final void setEnabled(boolean z) {
        this._enabled = z;
    }

    public final void setNextLiveStartTime(long j) {
        this._nextLiveStartTime = j;
    }

    public final void setScheduledDate(int i) {
        this._scheduledDate = i;
    }

    public final void setScheduledTime(int i) {
        this._scheduledTime = i;
    }

    public final void setScheduledTimeText(String str) {
        this._scheduledTimeText = str;
    }

    public final void setScheduledWeekdays(List<Integer> list) {
        this._scheduledWeekdays = list;
    }

    public final void set_appointmentId(String str) {
        this._appointmentId = str;
    }

    public final void set_content(String str) {
        this._content = str;
    }

    public final void set_enabled(boolean z) {
        this._enabled = z;
    }

    public final void set_nextLiveStartTime(long j) {
        this._nextLiveStartTime = j;
    }

    public final void set_scheduledDate(int i) {
        this._scheduledDate = i;
    }

    public final void set_scheduledTime(int i) {
        this._scheduledTime = i;
    }

    public final void set_scheduledTimeText(String str) {
        this._scheduledTimeText = str;
    }

    public final void set_scheduledWeekdays(List<Integer> list) {
        this._scheduledWeekdays = list;
    }

    public AppointmentInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._appointmentId = "";
        this._scheduledTimeText = "";
        this._scheduledWeekdays = new ArrayList();
        this._content = "";
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("enabled", 1, C260360A2d.LIZJ, null);
        meta_enabled = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("appointment_id", 2, c260390A2g, null);
        meta_appointment_id = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("scheduled_time_text", 3, c260390A2g, null);
        meta_scheduled_time_text = c21247917yk3;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("scheduled_time", 4, c260330A2a, null);
        meta_scheduled_time = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("scheduled_date", 5, c260330A2a, null);
        meta_scheduled_date = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("next_live_start_time", 6, C0A2Z.LIZJ, null);
        meta_next_live_start_time = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("scheduled_weekdays", 7, new C1607280rop(c260330A2a), null);
        meta_scheduled_weekdays = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk(MiPushMessage.KEY_CONTENT, 8, c260390A2g, null);
        meta_content = c21247917yk8;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk6, c21247917yk7, c21247917yk, c21247917yk8};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AppointmentInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomIntroAppointmentInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        META = new C21247717yi(AppointmentInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AppointmentInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._appointmentId = "";
        this._scheduledTimeText = "";
        this._scheduledWeekdays = new ArrayList();
        this._content = "";
        getDataNode().initWith(reader, META);
        if (this._scheduledWeekdays == null) {
            this._scheduledWeekdays = new ArrayList();
        }
    }
}
