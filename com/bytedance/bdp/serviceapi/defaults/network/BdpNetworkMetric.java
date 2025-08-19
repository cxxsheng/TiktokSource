package com.bytedance.bdp.serviceapi.defaults.network;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class BdpNetworkMetric implements Parcelable {
    public static final Parcelable.Creator<BdpNetworkMetric> CREATOR = new Parcelable.Creator<BdpNetworkMetric>() { // from class: com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BdpNetworkMetric[] newArray(int i) {
            return new BdpNetworkMetric[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BdpNetworkMetric createFromParcel(Parcel parcel) {
            return new BdpNetworkMetric(parcel);
        }
    };
    public static int DEFAULT_HTTP_CLIENT = -1;
    public int connectDuration;
    public long connectEnd;
    public long connectRelease;
    public long connectStart;
    public String connection;
    public int dnsDuration;
    public long domainLookupEnd;
    public long domainLookupStart;
    public int estimateNetLevel;
    public String estimateNetType;
    public int exeDuration;
    public int httpClientType;
    public int metricDuration;
    public String peerIP;
    public int port;
    public String protocol;
    public int quicRaceResult;
    public int receiveDuration;
    public long receivedBytesCount;
    public String redirectUrl;
    public long requestEnd;
    public long requestStart;
    public long responseEnd;
    public long responseStart;
    public int rtt;
    public int sendDuration;
    public long sentBytesCount;
    public boolean socketReused;
    public long sslConnectionEnd;
    public long sslConnectionStart;
    public int sslDuration;
    public int throughputKbps;
    public String tlsVersion;
    public int waitDuration;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BdpNetworkMetric() {
        this.httpClientType = DEFAULT_HTTP_CLIENT;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpNetworkMetric{dnsDuration=");
        sb.append(this.dnsDuration);
        sb.append(", connectDuration=");
        sb.append(this.connectDuration);
        sb.append(", sslDuration=");
        sb.append(this.sslDuration);
        sb.append(", sendDuration=");
        sb.append(this.sendDuration);
        sb.append(", waitDuration=");
        sb.append(this.waitDuration);
        sb.append(", receiveDuration=");
        sb.append(this.receiveDuration);
        sb.append(", exeDuration=");
        sb.append(this.exeDuration);
        sb.append(", socketReused=");
        sb.append(this.socketReused);
        sb.append(", requestStart=");
        sb.append(this.requestStart);
        sb.append(", requestEnd=");
        sb.append(this.requestEnd);
        sb.append(", domainLookupStart=");
        sb.append(this.domainLookupStart);
        sb.append(", domainLookupEnd=");
        sb.append(this.domainLookupEnd);
        sb.append(", connectStart=");
        sb.append(this.connectStart);
        sb.append(", connectEnd=");
        sb.append(this.connectEnd);
        sb.append(", sslConnectionStart=");
        sb.append(this.sslConnectionStart);
        sb.append(", sslConnectionEnd=");
        sb.append(this.sslConnectionEnd);
        sb.append(", responseStart=");
        sb.append(this.responseStart);
        sb.append(", responseEnd=");
        sb.append(this.responseEnd);
        sb.append(", sentBytesCount=");
        sb.append(this.sentBytesCount);
        sb.append(", receivedBytesCount=");
        sb.append(this.receivedBytesCount);
        sb.append(", estimateNetType='");
        sb.append(this.estimateNetType);
        sb.append('\'');
        sb.append(", protocol='");
        sb.append(this.protocol);
        sb.append('\'');
        sb.append(", peerIP='");
        sb.append(this.peerIP);
        sb.append('\'');
        sb.append(", port=");
        sb.append(this.port);
        sb.append(", rtt=");
        sb.append(this.rtt);
        sb.append(", throughputKbps=");
        sb.append(this.throughputKbps);
        sb.append(", httpClientType=");
        sb.append(this.httpClientType);
        sb.append(", metricDuration=");
        sb.append(this.metricDuration);
        sb.append(", estimateNetLevel=");
        sb.append(this.estimateNetLevel);
        sb.append(", quicRaceResult=");
        sb.append(this.quicRaceResult);
        sb.append(", redirectUrl=");
        sb.append(this.redirectUrl);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public BdpNetworkMetric connectDuration(int i) {
        this.connectDuration = i;
        return this;
    }

    public BdpNetworkMetric connectEnd(long j) {
        this.connectEnd = j;
        return this;
    }

    public BdpNetworkMetric connectStart(long j) {
        this.connectStart = j;
        return this;
    }

    public BdpNetworkMetric dnsDuration(int i) {
        this.dnsDuration = i;
        return this;
    }

    public BdpNetworkMetric domainLookupEnd(long j) {
        this.domainLookupEnd = j;
        return this;
    }

    public BdpNetworkMetric domainLookupStart(long j) {
        this.domainLookupStart = j;
        return this;
    }

    public BdpNetworkMetric estimateNetLevel(int i) {
        this.estimateNetLevel = i;
        return this;
    }

    public BdpNetworkMetric estimateNetType(String str) {
        this.estimateNetType = str;
        return this;
    }

    public BdpNetworkMetric exeDuration(int i) {
        this.exeDuration = i;
        return this;
    }

    public BdpNetworkMetric httpClientType(int i) {
        this.httpClientType = i;
        return this;
    }

    public BdpNetworkMetric isSocketReused(boolean z) {
        this.socketReused = z;
        return this;
    }

    public BdpNetworkMetric metricDuration(int i) {
        this.metricDuration = i;
        return this;
    }

    public BdpNetworkMetric peerIP(String str) {
        this.peerIP = str;
        return this;
    }

    public BdpNetworkMetric port(int i) {
        this.port = i;
        return this;
    }

    public BdpNetworkMetric protocol(String str) {
        this.protocol = str;
        return this;
    }

    public BdpNetworkMetric quicRaceResult(int i) {
        this.quicRaceResult = i;
        return this;
    }

    public BdpNetworkMetric receiveDuration(int i) {
        this.receiveDuration = i;
        return this;
    }

    public BdpNetworkMetric receivedBytesCount(long j) {
        this.receivedBytesCount = j;
        return this;
    }

    public BdpNetworkMetric redirectUrl(String str) {
        this.redirectUrl = str;
        return this;
    }

    public BdpNetworkMetric requestEnd(long j) {
        this.requestEnd = j;
        return this;
    }

    public BdpNetworkMetric requestStart(long j) {
        this.requestStart = j;
        return this;
    }

    public BdpNetworkMetric responseEnd(long j) {
        this.responseEnd = j;
        return this;
    }

    public BdpNetworkMetric responseStart(long j) {
        this.responseStart = j;
        return this;
    }

    public BdpNetworkMetric rtt(int i) {
        this.rtt = i;
        return this;
    }

    public BdpNetworkMetric sendDuration(int i) {
        this.sendDuration = i;
        return this;
    }

    public BdpNetworkMetric sentBytesCount(long j) {
        this.sentBytesCount = j;
        return this;
    }

    public BdpNetworkMetric sslConnectionEnd(long j) {
        this.sslConnectionEnd = j;
        return this;
    }

    public BdpNetworkMetric sslConnectionStart(long j) {
        this.sslConnectionStart = j;
        return this;
    }

    public BdpNetworkMetric sslDuration(int i) {
        this.sslDuration = i;
        return this;
    }

    public BdpNetworkMetric throughputKbps(int i) {
        this.throughputKbps = i;
        return this;
    }

    public BdpNetworkMetric tlsVersion(String str) {
        this.tlsVersion = str;
        return this;
    }

    public BdpNetworkMetric waitDuration(int i) {
        this.waitDuration = i;
        return this;
    }

    public BdpNetworkMetric(Parcel parcel) {
        boolean z;
        this.httpClientType = DEFAULT_HTTP_CLIENT;
        this.dnsDuration = parcel.readInt();
        this.connectDuration = parcel.readInt();
        this.sslDuration = parcel.readInt();
        this.sendDuration = parcel.readInt();
        this.waitDuration = parcel.readInt();
        this.receiveDuration = parcel.readInt();
        this.exeDuration = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.socketReused = z;
        this.requestStart = parcel.readLong();
        this.requestEnd = parcel.readLong();
        this.domainLookupStart = parcel.readLong();
        this.domainLookupEnd = parcel.readLong();
        this.connectStart = parcel.readLong();
        this.connectEnd = parcel.readLong();
        this.connectRelease = parcel.readLong();
        this.sslConnectionStart = parcel.readLong();
        this.sslConnectionEnd = parcel.readLong();
        this.responseStart = parcel.readLong();
        this.responseEnd = parcel.readLong();
        this.sentBytesCount = parcel.readLong();
        this.receivedBytesCount = parcel.readLong();
        this.estimateNetType = parcel.readString();
        this.protocol = parcel.readString();
        this.peerIP = parcel.readString();
        this.tlsVersion = parcel.readString();
        this.port = parcel.readInt();
        this.rtt = parcel.readInt();
        this.throughputKbps = parcel.readInt();
        this.httpClientType = parcel.readInt();
        this.metricDuration = parcel.readInt();
        this.quicRaceResult = parcel.readInt();
        this.estimateNetLevel = parcel.readInt();
        this.connection = parcel.readString();
        this.redirectUrl = parcel.readString();
    }

    public void update(BdpNetworkMetric bdpNetworkMetric) {
        this.dnsDuration = bdpNetworkMetric.dnsDuration;
        this.connectDuration = bdpNetworkMetric.connectDuration;
        this.sslDuration = bdpNetworkMetric.sslDuration;
        this.sendDuration = bdpNetworkMetric.sendDuration;
        this.waitDuration = bdpNetworkMetric.waitDuration;
        this.receiveDuration = bdpNetworkMetric.receiveDuration;
        this.exeDuration = bdpNetworkMetric.exeDuration;
        this.socketReused = bdpNetworkMetric.socketReused;
        this.requestStart = bdpNetworkMetric.requestStart;
        this.requestEnd = bdpNetworkMetric.requestEnd;
        this.domainLookupStart = bdpNetworkMetric.domainLookupStart;
        this.domainLookupEnd = bdpNetworkMetric.domainLookupEnd;
        this.connectStart = bdpNetworkMetric.connectStart;
        this.connectEnd = bdpNetworkMetric.connectEnd;
        this.connectRelease = bdpNetworkMetric.connectRelease;
        this.sslConnectionStart = bdpNetworkMetric.sslConnectionStart;
        this.sslConnectionEnd = bdpNetworkMetric.sslConnectionEnd;
        this.responseStart = bdpNetworkMetric.responseStart;
        this.responseEnd = bdpNetworkMetric.responseEnd;
        this.sentBytesCount = bdpNetworkMetric.sentBytesCount;
        this.receivedBytesCount = bdpNetworkMetric.receivedBytesCount;
        this.estimateNetType = bdpNetworkMetric.estimateNetType;
        this.protocol = bdpNetworkMetric.protocol;
        this.peerIP = bdpNetworkMetric.peerIP;
        this.port = bdpNetworkMetric.port;
        this.rtt = bdpNetworkMetric.rtt;
        this.throughputKbps = bdpNetworkMetric.throughputKbps;
        this.httpClientType = bdpNetworkMetric.httpClientType;
        this.metricDuration = bdpNetworkMetric.metricDuration;
        this.connection = bdpNetworkMetric.connection;
        this.tlsVersion = bdpNetworkMetric.tlsVersion;
        this.estimateNetLevel = bdpNetworkMetric.estimateNetLevel;
        this.quicRaceResult = bdpNetworkMetric.quicRaceResult;
        this.redirectUrl = bdpNetworkMetric.redirectUrl;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.dnsDuration);
        parcel.writeInt(this.connectDuration);
        parcel.writeInt(this.sslDuration);
        parcel.writeInt(this.sendDuration);
        parcel.writeInt(this.waitDuration);
        parcel.writeInt(this.receiveDuration);
        parcel.writeInt(this.exeDuration);
        parcel.writeByte(this.socketReused ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.requestStart);
        parcel.writeLong(this.requestEnd);
        parcel.writeLong(this.domainLookupStart);
        parcel.writeLong(this.domainLookupEnd);
        parcel.writeLong(this.connectStart);
        parcel.writeLong(this.connectEnd);
        parcel.writeLong(this.connectRelease);
        parcel.writeLong(this.sslConnectionStart);
        parcel.writeLong(this.sslConnectionEnd);
        parcel.writeLong(this.responseStart);
        parcel.writeLong(this.responseEnd);
        parcel.writeLong(this.sentBytesCount);
        parcel.writeLong(this.receivedBytesCount);
        parcel.writeString(this.estimateNetType);
        parcel.writeString(this.protocol);
        parcel.writeString(this.peerIP);
        parcel.writeString(this.tlsVersion);
        parcel.writeInt(this.port);
        parcel.writeInt(this.rtt);
        parcel.writeInt(this.throughputKbps);
        parcel.writeInt(this.httpClientType);
        parcel.writeInt(this.metricDuration);
        parcel.writeInt(this.quicRaceResult);
        parcel.writeInt(this.estimateNetLevel);
        parcel.writeString(this.connection);
        parcel.writeString(this.redirectUrl);
    }
}
