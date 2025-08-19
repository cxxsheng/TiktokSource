package com.bytedance.ott.sourceui.api.common.interfaces;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public interface ILongConnectionDepend {

    public interface SyncListener {

        public static final class DefaultImpls {
            public static boolean onInterceptSend(SyncListener syncListener, byte[] bArr) {
                return false;
            }

            public static void onReceive(SyncListener syncListener, Data data) {
            }

            public static void onSend(SyncListener syncListener, byte[] bArr) {
            }
        }

        boolean onInterceptSend(byte[] bArr);

        void onReceive(Data data);

        void onSend(byte[] bArr);
    }

    void addSyncListener(SyncListener syncListener);

    boolean isConnected();

    SyncResult sendMsg(Context context, byte[] bArr, String str);

    public static final class Data {
        public long cursor;
        public final byte[] data;
        public final String did;
        public final long publishTimeStamp;
        public final long receiveTimeStamp;
        public final String uid;

        public final Data copy(byte[] bArr, String str, String str2, long j, long j2, long j3) {
            return new Data(bArr, str, str2, j, j2, j3);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Data(data=");
            sb.append(Arrays.toString(this.data));
            sb.append(", did=");
            sb.append(this.did);
            sb.append(", uid=");
            sb.append(this.uid);
            sb.append(", publishTimeStamp=");
            sb.append(this.publishTimeStamp);
            sb.append(", receiveTimeStamp=");
            sb.append(this.receiveTimeStamp);
            sb.append(", cursor=");
            sb.append(this.cursor);
            sb.append(")");
            return StringBuilderCache.release(sb);
        }

        public final long getCursor() {
            return this.cursor;
        }

        public final byte[] getData() {
            return this.data;
        }

        public final String getDid() {
            return this.did;
        }

        public final long getPublishTimeStamp() {
            return this.publishTimeStamp;
        }

        public final long getReceiveTimeStamp() {
            return this.receiveTimeStamp;
        }

        public final String getUid() {
            return this.uid;
        }

        public int hashCode() {
            int iHashCode;
            int iHashCode2 = Arrays.hashCode(this.data) * 31;
            String str = this.did;
            int iHashCode3 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i = (iHashCode2 + iHashCode) * 31;
            String str2 = this.uid;
            if (str2 != null) {
                iHashCode3 = str2.hashCode();
            }
            int i2 = (i + iHashCode3) * 31;
            long j = this.publishTimeStamp;
            int i3 = (i2 + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.receiveTimeStamp;
            int i4 = (i3 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.cursor;
            return i4 + ((int) (j3 ^ (j3 >>> 32)));
        }

        public final void setCursor(long j) {
            this.cursor = j;
        }

        public boolean equals(Object obj) {
            Class<?> cls;
            if (this == obj) {
                return true;
            }
            if (obj != null) {
                cls = obj.getClass();
            } else {
                cls = null;
            }
            if (!Intrinsics.areEqual(Data.class, cls)) {
                return false;
            }
            if (obj != null) {
                Data data = (Data) obj;
                if (Arrays.equals(this.data, data.data) && !(!Intrinsics.areEqual(this.did, data.did)) && !(!Intrinsics.areEqual(this.uid, data.uid)) && this.publishTimeStamp == data.publishTimeStamp && this.receiveTimeStamp == data.receiveTimeStamp && this.cursor == data.cursor) {
                    return true;
                }
                return false;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ott.sourceui.api.common.interfaces.ILongConnectionDepend.Data");
        }

        public Data(byte[] bArr, String str, String str2, long j, long j2, long j3) {
            this.data = bArr;
            this.did = str;
            this.uid = str2;
            this.publishTimeStamp = j;
            this.receiveTimeStamp = j2;
            this.cursor = j3;
        }
    }

    public static final class SyncResult {
        public final String errMsg;
        public final boolean success;

        public final String getErrMsg() {
            return this.errMsg;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public SyncResult(boolean z, String str) {
            this.success = z;
            this.errMsg = str;
        }
    }
}
