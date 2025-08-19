package com.bytedance.android.livesdkapi.depend.message.wrds;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C263650AEu;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.PreviewPromotionSyncData.LuckyMoney")
/* loaded from: classes51.dex */
public final class RedPacket implements InterfaceC2508409lX {
    public static final C263650AEu Companion = new C263650AEu();
    public static final InterfaceC21248117ym<RedPacket> META;
    public static final InterfaceC21252217zR meta_box_id;
    public static final InterfaceC21252217zR meta_delay_seconds;
    public static final InterfaceC21252217zR meta_display_end_at;
    public static final InterfaceC21252217zR meta_start_at;
    public static final InterfaceC21252217zR meta_status;
    public static final InterfaceC21252217zR meta_text;
    public transient FlexDataNode dataNode;

    @SerializedName("delay_seconds")
    public long delayTime;

    @SerializedName("display_end_at")
    public long expireTime;

    @SerializedName("box_id")
    public Long id;

    @SerializedName("start_at")
    public long startTime;

    @SerializedName("status")
    public int status;

    @SerializedName("text")
    public String text;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final RedPacket copy(Long l, long j, long j2, long j3, int i, String str) {
        return new RedPacket(l, j, j2, j3, i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedPacket)) {
            return false;
        }
        RedPacket redPacket = (RedPacket) obj;
        return Intrinsics.areEqual(this.id, redPacket.id) && this.startTime == redPacket.startTime && this.delayTime == redPacket.delayTime && this.expireTime == redPacket.expireTime && this.status == redPacket.status && Intrinsics.areEqual(this.text, redPacket.text);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public int hashCode() {
        Long l = this.id;
        int iHashCode = l == null ? 0 : l.hashCode();
        long j = this.startTime;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.delayTime;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.expireTime;
        int i3 = (((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.status) * 31;
        String str = this.text;
        return i3 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacket(id=");
        sb.append(this.id);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", delayTime=");
        sb.append(this.delayTime);
        sb.append(", expireTime=");
        sb.append(this.expireTime);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getDelayTime() {
        return this.delayTime;
    }

    public final long getExpireTime() {
        return this.expireTime;
    }

    public final Long getId() {
        return this.id;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getText() {
        return this.text;
    }

    public RedPacket() {
        this(0L, 0L, 0L, 0L, 0, "");
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("box_id", 1, c0a2z, null);
        meta_box_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("start_at", 2, c0a2z, null);
        meta_start_at = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("delay_seconds", 3, c0a2z, null);
        meta_delay_seconds = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("display_end_at", 4, c0a2z, null);
        meta_display_end_at = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("status", 5, c0a2z, null);
        meta_status = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("text", 6, C260390A2g.LIZJ, null);
        meta_text = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk6, c21247917yk2, c21247917yk4, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RedPacket.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PreviewPromotionSyncData.LuckyMoney");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(RedPacket.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setDelayTime(long j) {
        this.delayTime = j;
    }

    public final void setExpireTime(long j) {
        this.expireTime = j;
    }

    public final void setId(Long l) {
        this.id = l;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setText(String str) {
        this.text = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RedPacket(ProtoReader reader) {
        this(0L, 0L, 0L, 0L, 0, "");
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public RedPacket(Long l, long j, long j2, long j3, int i, String str) {
        this.id = l;
        this.startTime = j;
        this.delayTime = j2;
        this.expireTime = j3;
        this.status = i;
        this.text = str;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }
}
