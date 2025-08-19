package com.bytedance.android.livesdkapi.depend.message.wrds;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C263600AEp;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.PreviewCjRpMessage.CjRp")
/* loaded from: classes51.dex */
public final class FansRedPacket implements InterfaceC2508409lX {
    public static final C263600AEp Companion = new C263600AEp();
    public static final InterfaceC21248117ym<FansRedPacket> META;
    public static final InterfaceC21252217zR meta_currency;
    public static final InterfaceC21252217zR meta_display_delay_seconds;
    public static final InterfaceC21252217zR meta_expire_time;
    public static final InterfaceC21252217zR meta_icon;
    public static final InterfaceC21252217zR meta_left_amount;
    public static final InterfaceC21252217zR meta_left_num;
    public static final InterfaceC21252217zR meta_rp_order_no;
    public static final InterfaceC21252217zR meta_send_time;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_text;
    public static final InterfaceC21252217zR meta_total_amount;
    public static final InterfaceC21252217zR meta_total_num;
    public transient FlexDataNode dataNode;

    @SerializedName("display_delay_seconds")
    public long delayTime;

    @SerializedName("expire_time")
    public long expireTime;

    @SerializedName("icon")
    public String iconUrl;

    @SerializedName("rp_order_no")
    public String id;

    @SerializedName("left_amount")
    public long leftAmount;

    @SerializedName("left_num")
    public long leftNum;

    @SerializedName("send_time")
    public long startTime;

    @SerializedName("status")
    public long status;

    @SerializedName("text")
    public String text;

    @SerializedName("total_amount")
    public long totalAmount;

    @SerializedName("total_num")
    public long totalNum;

    @SerializedName("currency")
    public String type;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    private Object[] getObjects() {
        return new Object[]{this.id, Long.valueOf(this.startTime), Long.valueOf(this.expireTime), Long.valueOf(this.delayTime), Long.valueOf(this.status), this.type, this.iconUrl, this.text, Long.valueOf(this.totalAmount), Long.valueOf(this.leftAmount), Long.valueOf(this.totalNum), Long.valueOf(this.leftNum)};
    }

    public final FansRedPacket copy(String id, long j, long j2, long j3, long j4, String type, String iconUrl, String text, long j5, long j6, long j7, long j8) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(text, "text");
        return new FansRedPacket(id, j, j2, j3, j4, type, iconUrl, text, j5, j6, j7, j8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FansRedPacket) {
            return CheckNpe.checkEqual(((FansRedPacket) obj).getObjects(), getObjects());
        }
        return false;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FansRedPacket:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final long getDelayTime() {
        return this.delayTime;
    }

    public final long getExpireTime() {
        return this.expireTime;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getId() {
        return this.id;
    }

    public final long getLeftAmount() {
        return this.leftAmount;
    }

    public final long getLeftNum() {
        return this.leftNum;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final long getStatus() {
        return this.status;
    }

    public final String getText() {
        return this.text;
    }

    public final long getTotalAmount() {
        return this.totalAmount;
    }

    public final long getTotalNum() {
        return this.totalNum;
    }

    public final String getType() {
        return this.type;
    }

    public FansRedPacket() {
        this("", 0L, 0L, 0L, 0L, "", "", "", 0L, 0L, 0L, 0L);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("rp_order_no", 1, c260390A2g, null);
        meta_rp_order_no = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("send_time", 2, c0a2z, null);
        meta_send_time = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("expire_time", 3, c0a2z, null);
        meta_expire_time = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("display_delay_seconds", 4, c0a2z, null);
        meta_display_delay_seconds = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("status", 5, c0a2z, null);
        meta_status = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("currency", 6, c260390A2g, null);
        meta_currency = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("icon", 7, c260390A2g, null);
        meta_icon = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("text", 8, c260390A2g, null);
        meta_text = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("total_amount", 9, c0a2z, null);
        meta_total_amount = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("left_amount", 10, c0a2z, null);
        meta_left_amount = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("total_num", 11, c0a2z, null);
        meta_total_num = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("left_num", 12, c0a2z, null);
        meta_left_num = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk9, c21247917yk11, c21247917yk7, c21247917yk3, c21247917yk6, c21247917yk8, c21247917yk10, c21247917yk12, c21247917yk4, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(FansRedPacket.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PreviewCjRpMessage.CjRp");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        META = new C21247717yi(FansRedPacket.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setDelayTime(long j) {
        this.delayTime = j;
    }

    public final void setExpireTime(long j) {
        this.expireTime = j;
    }

    public final void setLeftAmount(long j) {
        this.leftAmount = j;
    }

    public final void setLeftNum(long j) {
        this.leftNum = j;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setStatus(long j) {
        this.status = j;
    }

    public final void setTotalAmount(long j) {
        this.totalAmount = j;
    }

    public final void setTotalNum(long j) {
        this.totalNum = j;
    }

    public final void setIconUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.iconUrl = str;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FansRedPacket(ProtoReader reader) {
        this("", 0L, 0L, 0L, 0L, "", "", "", 0L, 0L, 0L, 0L);
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public FansRedPacket(String id, long j, long j2, long j3, long j4, String type, String iconUrl, String text, long j5, long j6, long j7, long j8) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(text, "text");
        this.id = id;
        this.startTime = j;
        this.expireTime = j2;
        this.delayTime = j3;
        this.status = j4;
        this.type = type;
        this.iconUrl = iconUrl;
        this.text = text;
        this.totalAmount = j5;
        this.leftAmount = j6;
        this.totalNum = j7;
        this.leftNum = j8;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }
}
