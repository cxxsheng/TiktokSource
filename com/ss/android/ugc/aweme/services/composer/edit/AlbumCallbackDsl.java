package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.Expose;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class AlbumCallbackDsl implements AlbumCallback, Serializable, Parcelable {
    public static final Parcelable.Creator<AlbumCallbackDsl> CREATOR = new Creator();

    @Expose(deserialize = false, serialize = false)
    public transient Function1<? super Bundle, Unit> onBundleAction;

    public static final class Creator implements Parcelable.Creator<AlbumCallbackDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AlbumCallbackDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new AlbumCallbackDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AlbumCallbackDsl[] newArray(int i) {
            return new AlbumCallbackDsl[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final void onBundleTransient(Function1<? super Bundle, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.onBundleAction = action;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.AlbumCallback
    public void onBundleAction(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Function1<? super Bundle, Unit> function1 = this.onBundleAction;
        if (function1 != null) {
            function1.invoke(bundle);
        }
    }
}
