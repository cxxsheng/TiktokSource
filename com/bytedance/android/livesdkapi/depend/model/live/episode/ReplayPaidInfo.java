package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C262630AAw;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ReplayPaidInfo implements InterfaceC2508409lX {
    public static final C262630AAw Companion = new C262630AAw();
    public static final InterfaceC21248117ym<ReplayPaidInfo> META;
    public static final InterfaceC21252217zR meta_delivery;
    public static final InterfaceC21252217zR meta_duration;
    public static final InterfaceC21252217zR meta_paid_type;
    public static final InterfaceC21252217zR meta_ticket_session;
    public static final InterfaceC21252217zR meta_view_right;

    @SerializedName("delivery")
    public int _delivery;

    @SerializedName("duration")
    public long _freeDuration;

    @SerializedName("paid_type")
    public int _paidType;

    @SerializedName("ticket_session")
    public TicketData _ticketData;

    @SerializedName("view_right")
    public int _viewRight;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReplayPaidInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final int getDelivery() {
        return this._delivery;
    }

    public final long getFreeDuration() {
        return this._freeDuration;
    }

    public final int getPaidType() {
        return this._paidType;
    }

    public final TicketData getTicketData() {
        return this._ticketData;
    }

    public final int getViewRight() {
        return this._viewRight;
    }

    public final int get_delivery() {
        return this._delivery;
    }

    public final long get_freeDuration() {
        return this._freeDuration;
    }

    public final int get_paidType() {
        return this._paidType;
    }

    public final TicketData get_ticketData() {
        return this._ticketData;
    }

    public final int get_viewRight() {
        return this._viewRight;
    }

    public final void setDelivery(int i) {
        this._delivery = i;
    }

    public final void setFreeDuration(long j) {
        this._freeDuration = j;
    }

    public final void setPaidType(int i) {
        this._paidType = i;
    }

    public final void setTicketData(TicketData ticketData) {
        this._ticketData = ticketData;
    }

    public final void setViewRight(int i) {
        this._viewRight = i;
    }

    public final void set_delivery(int i) {
        this._delivery = i;
    }

    public final void set_freeDuration(long j) {
        this._freeDuration = j;
    }

    public final void set_paidType(int i) {
        this._paidType = i;
    }

    public final void set_ticketData(TicketData ticketData) {
        this._ticketData = ticketData;
    }

    public final void set_viewRight(int i) {
        this._viewRight = i;
    }

    public ReplayPaidInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public final boolean hasViewRight() {
        if (getViewRight() != 0) {
            return true;
        }
        return false;
    }

    public final boolean isDelivery() {
        if (getDelivery() == 1) {
            return true;
        }
        return false;
    }

    public final boolean isPaidCamera() {
        if (getPaidType() == 3) {
            return true;
        }
        return false;
    }

    public final boolean isPaidEpisode() {
        if (getPaidType() == 1 || getPaidType() == 3) {
            return true;
        }
        return false;
    }

    public final boolean needDelivery() {
        if (getViewRight() == 1 && getDelivery() == 0) {
            return true;
        }
        return false;
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("paid_type", 1, c260330A2a, null);
        meta_paid_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("view_right", 2, c260330A2a, null);
        meta_view_right = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("duration", 3, C0A2Z.LIZJ, null);
        meta_duration = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("ticket_session", 4, new C21247617yh("webcast.data.TicketData"), AFLambdaS301S0000000_5.get$arr$(2954));
        meta_ticket_session = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("delivery", 5, c260330A2a, null);
        meta_delivery = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk4, c21247917yk5, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ReplayPaidInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PaidLiveInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(ReplayPaidInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
