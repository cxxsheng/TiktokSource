package com.ss.android.ugc.aweme.services.composer.camera;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.Expose;
import java.io.Serializable;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CameraCallbackDsl implements CameraCallback, Serializable, Parcelable {
    public static final Parcelable.Creator<CameraCallbackDsl> CREATOR = new Creator();
    public List<Pair<Integer, Integer>> editCodeForClose;
    public Function1<? super Intent, Unit> intentAction;

    @Expose(deserialize = false, serialize = false)
    public transient Function1<? super Intent, Unit> intentActionTransient;
    public boolean isCloseAfterEdit;

    @Expose(deserialize = false, serialize = false)
    public transient Function0<Unit> onNaveCamera;

    public static final class Creator implements Parcelable.Creator<CameraCallbackDsl> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CameraCallbackDsl createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new CameraCallbackDsl();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CameraCallbackDsl[] newArray(int i) {
            return new CameraCallbackDsl[i];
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

    @Override // com.ss.android.ugc.aweme.services.composer.camera.CameraCallback
    public List<Pair<Integer, Integer>> editRequestResultCodeForCloseRecord() {
        return this.editCodeForClose;
    }

    public final List<Pair<Integer, Integer>> getEditCodeForClose() {
        return this.editCodeForClose;
    }

    public final Function1<Intent, Unit> getIntentActionTransient() {
        return this.intentActionTransient;
    }

    public final Function0<Unit> getOnNaveCamera() {
        return this.onNaveCamera;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.camera.CameraCallback
    public boolean isCloseActivityAfterEdit() {
        return this.isCloseAfterEdit;
    }

    public final boolean isCloseAfterEdit() {
        return this.isCloseAfterEdit;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.camera.CameraCallback
    public Function0<Unit> onNavCameraAction() {
        return this.onNaveCamera;
    }

    public final void setCloseAfterEdit(boolean z) {
        this.isCloseAfterEdit = z;
    }

    public final void setEditCodeForClose(List<Pair<Integer, Integer>> list) {
        this.editCodeForClose = list;
    }

    public final void setIntentActionTransient(Function1<? super Intent, Unit> function1) {
        this.intentActionTransient = function1;
    }

    public final void setOnNaveCamera(Function0<Unit> function0) {
        this.onNaveCamera = function0;
    }

    public final void onIntent(Function1<? super Intent, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.intentAction = action;
    }

    public final void onIntentTransient(Function1<? super Intent, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.intentActionTransient = action;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.camera.CameraCallback
    public void onIntentAction(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Function1<? super Intent, Unit> function1 = this.intentAction;
        if (function1 != null) {
            function1.invoke(intent);
        }
        Function1<? super Intent, Unit> function12 = this.intentActionTransient;
        if (function12 != null) {
            function12.invoke(intent);
        }
    }
}
