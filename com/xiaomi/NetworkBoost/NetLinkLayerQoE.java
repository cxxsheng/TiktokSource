package com.xiaomi.NetworkBoost;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes19.dex */
public final class NetLinkLayerQoE implements Parcelable {
    public static final Parcelable.Creator<NetLinkLayerQoE> CREATOR = new a();
    public static NetLinkLayerQoE singleClass;
    public long A;
    public String a;
    public String b;
    public int c;
    public int d;
    public double e;
    public double f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f14204m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public long f14205t;
    public long u;
    public long v;
    public long w;
    public long x;
    public long y;
    public long z;

    public class a implements Parcelable.Creator<NetLinkLayerQoE> {
        @Override // android.os.Parcelable.Creator
        public final NetLinkLayerQoE createFromParcel(Parcel parcel) {
            return NetLinkLayerQoE.access$000(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final NetLinkLayerQoE[] newArray(int i) {
            return new NetLinkLayerQoE[i];
        }
    }

    public NetLinkLayerQoE() {
    }

    public NetLinkLayerQoE(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.e = parcel.readDouble();
        this.f = parcel.readDouble();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.g = parcel.readInt();
        this.h = parcel.readInt();
        this.i = parcel.readInt();
        this.j = parcel.readInt();
        this.k = parcel.readInt();
        this.l = parcel.readLong();
        this.f14204m = parcel.readLong();
        this.n = parcel.readLong();
        this.o = parcel.readLong();
        this.p = parcel.readLong();
        this.q = parcel.readLong();
        this.r = parcel.readLong();
        this.s = parcel.readLong();
        this.f14205t = parcel.readLong();
        this.u = parcel.readLong();
        this.v = parcel.readLong();
        this.w = parcel.readLong();
        this.x = parcel.readLong();
        this.y = parcel.readLong();
        this.z = parcel.readLong();
        this.A = parcel.readLong();
    }

    public static synchronized NetLinkLayerQoE a(Parcel parcel) {
        singleClass.setVersion(parcel.readString());
        singleClass.setSsid(parcel.readString());
        singleClass.setMpduLostRatio(parcel.readDouble());
        singleClass.setRetriesRatio(parcel.readDouble());
        singleClass.setRssi_mgmt(parcel.readInt());
        singleClass.setFrequency(parcel.readInt());
        singleClass.setRadioOnTimeMs(parcel.readInt());
        singleClass.setCcaBusyTimeMs(parcel.readInt());
        singleClass.setBw(parcel.readInt());
        singleClass.setRateMcsIdx(parcel.readInt());
        singleClass.setBitRateInKbps(parcel.readInt());
        singleClass.setRxmpdu_be(parcel.readLong());
        singleClass.setTxmpdu_be(parcel.readLong());
        singleClass.setLostmpdu_be(parcel.readLong());
        singleClass.setRetries_be(parcel.readLong());
        singleClass.setRxmpdu_bk(parcel.readLong());
        singleClass.setTxmpdu_bk(parcel.readLong());
        singleClass.setLostmpdu_bk(parcel.readLong());
        singleClass.setRetries_bk(parcel.readLong());
        singleClass.setRxmpdu_vi(parcel.readLong());
        singleClass.setTxmpdu_vi(parcel.readLong());
        singleClass.setLostmpdu_vi(parcel.readLong());
        singleClass.setRetries_vi(parcel.readLong());
        singleClass.setRxmpdu_vo(parcel.readLong());
        singleClass.setTxmpdu_vo(parcel.readLong());
        singleClass.setLostmpdu_vo(parcel.readLong());
        singleClass.setRetries_vo(parcel.readLong());
        return singleClass;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getBitRateInKbps() {
        return this.k;
    }

    public int getBw() {
        return this.i;
    }

    public int getCcaBusyTimeMs() {
        return this.h;
    }

    public int getFrequency() {
        return this.d;
    }

    public long getLostmpdu_be() {
        return this.n;
    }

    public long getLostmpdu_bk() {
        return this.r;
    }

    public long getLostmpdu_vi() {
        return this.v;
    }

    public long getLostmpdu_vo() {
        return this.z;
    }

    public double getMpduLostRatio() {
        return this.e;
    }

    public int getRadioOnTimeMs() {
        return this.g;
    }

    public int getRateMcsIdx() {
        return this.j;
    }

    public double getRetriesRatio() {
        return this.f;
    }

    public long getRetries_be() {
        return this.o;
    }

    public long getRetries_bk() {
        return this.s;
    }

    public long getRetries_vi() {
        return this.w;
    }

    public long getRetries_vo() {
        return this.A;
    }

    public int getRssi_mgmt() {
        return this.c;
    }

    public long getRxmpdu_be() {
        return this.l;
    }

    public long getRxmpdu_bk() {
        return this.p;
    }

    public long getRxmpdu_vi() {
        return this.f14205t;
    }

    public long getRxmpdu_vo() {
        return this.x;
    }

    public String getSsid() {
        return this.b;
    }

    public long getTxmpdu_be() {
        return this.f14204m;
    }

    public long getTxmpdu_bk() {
        return this.q;
    }

    public long getTxmpdu_vi() {
        return this.u;
    }

    public long getTxmpdu_vo() {
        return this.y;
    }

    public String getVersion() {
        return this.a;
    }

    public void setBitRateInKbps(int i) {
        this.k = i;
    }

    public void setBw(int i) {
        this.i = i;
    }

    public void setCcaBusyTimeMs(int i) {
        this.h = i;
    }

    public void setFrequency(int i) {
        this.d = i;
    }

    public void setLostmpdu_be(long j) {
        this.n = j;
    }

    public void setLostmpdu_bk(long j) {
        this.r = j;
    }

    public void setLostmpdu_vi(long j) {
        this.v = j;
    }

    public void setLostmpdu_vo(long j) {
        this.z = j;
    }

    public void setMpduLostRatio(double d) {
        this.e = d;
    }

    public void setRadioOnTimeMs(int i) {
        this.g = i;
    }

    public void setRateMcsIdx(int i) {
        this.j = i;
    }

    public void setRetriesRatio(double d) {
        this.f = d;
    }

    public void setRetries_be(long j) {
        this.o = j;
    }

    public void setRetries_bk(long j) {
        this.s = j;
    }

    public void setRetries_vi(long j) {
        this.w = j;
    }

    public void setRetries_vo(long j) {
        this.A = j;
    }

    public void setRssi_mgmt(int i) {
        this.c = i;
    }

    public void setRxmpdu_be(long j) {
        this.l = j;
    }

    public void setRxmpdu_bk(long j) {
        this.p = j;
    }

    public void setRxmpdu_vi(long j) {
        this.f14205t = j;
    }

    public void setRxmpdu_vo(long j) {
        this.x = j;
    }

    public void setSsid(String str) {
        this.b = str;
    }

    public void setTxmpdu_be(long j) {
        this.f14204m = j;
    }

    public void setTxmpdu_bk(long j) {
        this.q = j;
    }

    public void setTxmpdu_vi(long j) {
        this.u = j;
    }

    public void setTxmpdu_vo(long j) {
        this.y = j;
    }

    public void setVersion(String str) {
        this.a = str;
    }

    public String toString() {
        return "NetLinkLayerQoE{version='" + this.a + "', ssid='" + this.b + "', rssi_mgmt=" + this.c + ", frequency=" + this.d + ", mpduLostRatio=" + this.e + ", retriesRatio=" + this.f + ", radioOnTimeMs=" + this.g + ", ccaBusyTimeMs=" + this.h + ", bw=" + this.i + ", rateMcsIdx=" + this.j + ", bitRateInKbps=" + this.k + ", rxmpdu_be=" + this.l + ", txmpdu_be=" + this.f14204m + ", lostmpdu_be=" + this.n + ", retries_be=" + this.o + ", rxmpdu_bk=" + this.p + ", txmpdu_bk=" + this.q + ", lostmpdu_bk=" + this.r + ", retries_bk=" + this.s + ", rxmpdu_vi=" + this.f14205t + ", txmpdu_vi=" + this.u + ", lostmpdu_vi=" + this.v + ", retries_vi=" + this.w + ", rxmpdu_vo=" + this.x + ", txmpdu_vo=" + this.y + ", lostmpdu_vo=" + this.z + ", retries_vo=" + this.A + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeDouble(this.e);
        parcel.writeDouble(this.f);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
        parcel.writeInt(this.i);
        parcel.writeInt(this.j);
        parcel.writeInt(this.k);
        parcel.writeLong(this.l);
        parcel.writeLong(this.f14204m);
        parcel.writeLong(this.n);
        parcel.writeLong(this.o);
        parcel.writeLong(this.p);
        parcel.writeLong(this.q);
        parcel.writeLong(this.r);
        parcel.writeLong(this.s);
        parcel.writeLong(this.f14205t);
        parcel.writeLong(this.u);
        parcel.writeLong(this.v);
        parcel.writeLong(this.w);
        parcel.writeLong(this.x);
        parcel.writeLong(this.y);
        parcel.writeLong(this.z);
        parcel.writeLong(this.A);
    }

    public static NetLinkLayerQoE access$000(Parcel parcel) {
        NetLinkLayerQoE netLinkLayerQoEA;
        synchronized (NetLinkLayerQoE.class) {
            if (singleClass == null) {
                netLinkLayerQoEA = new NetLinkLayerQoE(parcel);
                singleClass = netLinkLayerQoEA;
            } else {
                netLinkLayerQoEA = a(parcel);
            }
        }
        return netLinkLayerQoEA;
    }
}
