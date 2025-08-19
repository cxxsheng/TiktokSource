package com.ss.android.ugc.aweme.services.composer.publish;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SilentPublishCallbackDsl implements SilentPublishCallback, Serializable, Parcelable {
    public static final Parcelable.Creator<SilentPublishCallbackDsl> CREATOR = new Creator();
    public Function1<? super Intent, Unit> intentAction;
    public boolean isControlProcess;
    public Function1<? super String, Unit> publishAction;

    public static final class Creator implements Parcelable.Creator<SilentPublishCallbackDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SilentPublishCallbackDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new SilentPublishCallbackDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SilentPublishCallbackDsl[] newArray(int i) {
            return new SilentPublishCallbackDsl[i];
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

    public final boolean isControlProcess() {
        return this.isControlProcess;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.publish.SilentPublishCallback
    public boolean isControlProcessByUser() {
        return this.isControlProcess;
    }

    public final void setControlProcess(boolean z) {
        this.isControlProcess = z;
    }

    public final void onIntent(Function1<? super Intent, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.intentAction = action;
    }

    public final void onPublish(Function1<? super String, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.publishAction = action;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.publish.SilentPublishCallback
    public void onIntentAction(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Function1<? super Intent, Unit> function1 = this.intentAction;
        if (function1 != null) {
            function1.invoke(intent);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.publish.SilentPublishCallback
    public void onPublishAction(String publishId) {
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        Function1<? super String, Unit> function1 = this.publishAction;
        if (function1 != null) {
            function1.invoke(publishId);
        }
    }
}
