package com.bytedance.android.livesdkapi.ws;

import android.content.ComponentName;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.livesdkapi.ws.LiveWsMessage;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes44.dex */
public class LiveWsMessage implements Parcelable {
    public static final Parcelable.Creator<LiveWsMessage> CREATOR = new Parcelable.Creator<LiveWsMessage>() { // from class: X.1DFB
        @Override // android.os.Parcelable.Creator
        public final LiveWsMessage[] newArray(int i) {
            return new LiveWsMessage[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LiveWsMessage createFromParcel(Parcel parcel) {
            return new LiveWsMessage(parcel);
        }
    };
    public final long a;
    public final long b;
    public final int c;
    public final int d;
    public final List<MsgHeader> e;
    public final String f;
    public final String g;
    public byte[] h;
    public final ComponentName i;
    public final int j;
    public final int k;
    public long l;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public LiveWsMessage() {
    }

    static {
        new LiveWsMessage();
    }

    public final byte[] LIZ() {
        if (this.h == null) {
            this.h = new byte[1];
        }
        return this.h;
    }

    public static class MsgHeader implements Parcelable {
        public static final Parcelable.Creator<MsgHeader> CREATOR = new Parcelable.Creator<MsgHeader>() { // from class: X.1DF7
            @Override // android.os.Parcelable.Creator
            public final LiveWsMessage.MsgHeader[] newArray(int i) {
                return new LiveWsMessage.MsgHeader[i];
            }

            @Override // android.os.Parcelable.Creator
            public final LiveWsMessage.MsgHeader createFromParcel(Parcel parcel) {
                LiveWsMessage.MsgHeader msgHeader = new LiveWsMessage.MsgHeader();
                msgHeader.a = parcel.readString();
                msgHeader.b = parcel.readString();
                return msgHeader;
            }
        };
        public String a;
        public String b;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MsgHeader{key='");
            sb.append(this.a);
            sb.append('\'');
            sb.append(", value='");
            sb.append(this.b);
            sb.append('\'');
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.a);
            parcel.writeString(this.b);
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveWsMessage{, channelId = ");
        sb.append(this.j);
        sb.append(", logId=");
        sb.append(this.b);
        sb.append(", service=");
        sb.append(this.c);
        sb.append(", method=");
        sb.append(this.d);
        sb.append(", msgHeaders=");
        sb.append(this.e);
        sb.append(", payloadEncoding='");
        sb.append(this.f);
        sb.append('\'');
        sb.append(", payloadType='");
        sb.append(this.g);
        sb.append('\'');
        sb.append(", payload=");
        sb.append(Arrays.toString(this.h));
        sb.append(", from= ");
        sb.append(this.k);
        sb.append(", replayToComponentName=");
        sb.append(this.i);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public LiveWsMessage(Parcel parcel) {
        this.a = parcel.readLong();
        this.b = parcel.readLong();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.createTypedArrayList(MsgHeader.CREATOR);
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.createByteArray();
        this.i = (ComponentName) parcel.readParcelable(ComponentName.class.getClassLoader());
        this.j = parcel.readInt();
        this.k = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeLong(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeTypedList(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeByteArray(this.h);
        parcel.writeParcelable(this.i, i);
        parcel.writeInt(this.j);
        parcel.writeInt(this.k);
    }

    public LiveWsMessage(int i, long j, long j2, int i2, int i3, List<MsgHeader> list, String str, String str2, byte[] bArr, int i4, ComponentName componentName) {
        this.j = i;
        this.a = j;
        this.b = j2;
        this.c = i2;
        this.d = i3;
        this.e = list;
        this.f = str;
        this.g = str2;
        this.h = bArr;
        this.k = i4;
        this.i = componentName;
    }
}
