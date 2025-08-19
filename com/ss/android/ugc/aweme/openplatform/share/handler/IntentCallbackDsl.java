package com.ss.android.ugc.aweme.openplatform.share.handler;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.Expose;
import com.ss.android.ugc.aweme.openplatform.share.handler.IntentCallbackDsl;
import com.ss.android.ugc.aweme.services.composer.publish.IntentCallback;
import java.io.Serializable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class IntentCallbackDsl implements IntentCallback, Serializable, Parcelable {
    public static final Parcelable.Creator<IntentCallbackDsl> CREATOR = new Parcelable.Creator<IntentCallbackDsl>() { // from class: X.0K4N
        @Override // android.os.Parcelable.Creator
        public final IntentCallbackDsl[] newArray(int i) {
            return new IntentCallbackDsl[i];
        }

        @Override // android.os.Parcelable.Creator
        public final IntentCallbackDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new IntentCallbackDsl();
        }
    };

    @Expose(deserialize = false, serialize = false)
    public transient Function0<? extends Intent> a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.publish.IntentCallback
    public Intent defaultIntent() {
        Function0<? extends Intent> function0 = this.a;
        if (function0 != null) {
            return function0.invoke();
        }
        return null;
    }

    public final void defaultIntentTransient(Function0<? extends Intent> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.a = action;
    }
}
