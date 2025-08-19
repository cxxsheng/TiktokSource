package com.ss.android.ugc.dynamic.ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.dynamic.ui.PublishState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class PublishState implements Parcelable {

    public static final class Failure extends PublishState {
        public static final Failure a = new Failure();
        public static final Parcelable.Creator<Failure> CREATOR = new Parcelable.Creator<Failure>() { // from class: X.0m9M
            @Override // android.os.Parcelable.Creator
            public final PublishState.Failure[] newArray(int i) {
                return new PublishState.Failure[i];
            }

            @Override // android.os.Parcelable.Creator
            public final PublishState.Failure createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PublishState.Failure.a;
            }
        };

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    public static final class Start extends PublishState {
        public static final Start a = new Start();
        public static final Parcelable.Creator<Start> CREATOR = new Parcelable.Creator<Start>() { // from class: X.0m8a
            @Override // android.os.Parcelable.Creator
            public final PublishState.Start[] newArray(int i) {
                return new PublishState.Start[i];
            }

            @Override // android.os.Parcelable.Creator
            public final PublishState.Start createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PublishState.Start.a;
            }
        };

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }

    public static final class Success extends PublishState {
        public static final Success a = new Success();
        public static final Parcelable.Creator<Success> CREATOR = new Parcelable.Creator<Success>() { // from class: X.0m9L
            @Override // android.os.Parcelable.Creator
            public final PublishState.Success[] newArray(int i) {
                return new PublishState.Success[i];
            }

            @Override // android.os.Parcelable.Creator
            public final PublishState.Success createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return PublishState.Success.a;
            }
        };

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(1);
        }
    }
}
