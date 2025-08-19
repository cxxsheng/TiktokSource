package com.ss.android.ugc.aweme.im.sdk.utils;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.utils.IntentWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* loaded from: classes29.dex */
public class IntentWrapper implements Parcelable {
    public final String a;
    public final Object b;
    public static final LruCache<String, Object> c = new LruCache<>(20);
    public static final Parcelable.Creator<IntentWrapper> CREATOR = new Parcelable.Creator<IntentWrapper>() { // from class: X.0vEa
        @Override // android.os.Parcelable.Creator
        public final IntentWrapper[] newArray(int i) {
            return new IntentWrapper[i];
        }

        @Override // android.os.Parcelable.Creator
        public final IntentWrapper createFromParcel(Parcel parcel) {
            return new IntentWrapper(parcel);
        }
    };

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public IntentWrapper(Parcel parcel) {
        String string = parcel.readString();
        this.a = string;
        Object obj = c.get(string);
        this.b = obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createFromParcel： uid:");
        sb.append(string);
        sb.append(" in: ");
        sb.append(parcel);
        sb.append("content: ");
        sb.append(obj);
        IMLog.i("ChatRoomActivity", StringBuilderCache.release(sb));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("writeToParcel： uid:");
        sb.append(this.a);
        IMLog.i("ChatRoomActivity", StringBuilderCache.release(sb));
        parcel.writeString(this.a);
    }
}
