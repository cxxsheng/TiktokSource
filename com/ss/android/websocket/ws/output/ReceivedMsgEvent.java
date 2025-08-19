package com.ss.android.websocket.ws.output;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.websocket.ws.output.ReceivedMsgEvent;
import java.util.List;

/* loaded from: classes44.dex */
public final class ReceivedMsgEvent {
    public final String LIZ;
    public final byte[] LIZIZ;
    public final Object LIZJ;
    public int LIZLLL;
    public int LJ;
    public List<MsgHeader> LJFF;

    public static class MsgHeader implements Parcelable {
        public static final Parcelable.Creator<MsgHeader> CREATOR = new Parcelable.Creator<MsgHeader>() { // from class: X.1DF4
            @Override // android.os.Parcelable.Creator
            public final ReceivedMsgEvent.MsgHeader[] newArray(int i) {
                return new ReceivedMsgEvent.MsgHeader[i];
            }

            @Override // android.os.Parcelable.Creator
            public final ReceivedMsgEvent.MsgHeader createFromParcel(Parcel parcel) {
                ReceivedMsgEvent.MsgHeader msgHeader = new ReceivedMsgEvent.MsgHeader();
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

    public ReceivedMsgEvent(String str, byte[] bArr, Object obj) {
        this.LIZ = str;
        this.LIZIZ = bArr;
        this.LIZJ = obj;
    }
}
