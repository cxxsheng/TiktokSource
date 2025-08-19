package com.ss.android.ugc.aweme.services.composer.edit;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.Expose;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallback;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EditCallbackDsl implements EditCallback, Serializable, Parcelable {
    public static final Parcelable.Creator<EditCallbackDsl> CREATOR = new Creator();
    public Function1<? super Intent, Unit> intentAction;
    public Function1<? super Boolean, Unit> navAction;

    @Expose(deserialize = false, serialize = false)
    public transient Function1<? super Intent, Unit> onIntentAction;

    @Expose(deserialize = false, serialize = false)
    public transient Function1<? super Boolean, Unit> onNavEditAction;

    public static final class Creator implements Parcelable.Creator<EditCallbackDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditCallbackDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new EditCallbackDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditCallbackDsl[] newArray(int i) {
            return new EditCallbackDsl[i];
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

    @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
    public boolean isRemainInIntent() {
        return EditCallback.DefaultImpls.isRemainInIntent(this);
    }

    public final void onIntent(Function1<? super Intent, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.intentAction = action;
    }

    public final void onIntentTransient(Function1<? super Intent, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.onIntentAction = action;
    }

    public final void onNav(Function1<? super Boolean, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.navAction = action;
    }

    public final void onNavTransient(Function1<? super Boolean, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.onNavEditAction = action;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
    public void onIntentAction(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Function1<? super Intent, Unit> function1 = this.onIntentAction;
        if (function1 != null) {
            function1.invoke(intent);
        }
        Function1<? super Intent, Unit> function12 = this.intentAction;
        if (function12 != null) {
            function12.invoke(intent);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.edit.EditCallback
    public void onNavEditAction(boolean z) {
        Function1<? super Boolean, Unit> function1 = this.onNavEditAction;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        Function1<? super Boolean, Unit> function12 = this.navAction;
        if (function12 != null) {
            function12.invoke(Boolean.valueOf(z));
        }
    }
}
