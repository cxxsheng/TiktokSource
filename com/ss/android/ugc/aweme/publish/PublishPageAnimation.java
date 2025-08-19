package com.ss.android.ugc.aweme.publish;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.publish.PublishPageAnimation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PublishPageAnimation implements Parcelable {
    public static final Parcelable.Creator<PublishPageAnimation> CREATOR = new Parcelable.Creator<PublishPageAnimation>() { // from class: X.0S9F
        @Override // android.os.Parcelable.Creator
        public final PublishPageAnimation[] newArray(int i) {
            return new PublishPageAnimation[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublishPageAnimation createFromParcel(Parcel parcel) {
            PublishPageAnimation.AnimPair animPairCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            PublishPageAnimation.AnimPair animPairCreateFromParcel2 = null;
            if (parcel.readInt() == 0) {
                animPairCreateFromParcel = null;
            } else {
                animPairCreateFromParcel = PublishPageAnimation.AnimPair.CREATOR.createFromParcel(parcel);
            }
            PublishPageAnimation.AnimPair animPair = animPairCreateFromParcel;
            if (parcel.readInt() != 0) {
                animPairCreateFromParcel2 = PublishPageAnimation.AnimPair.CREATOR.createFromParcel(parcel);
            }
            return new PublishPageAnimation(animPair, animPairCreateFromParcel2);
        }
    };
    public static final AnimPair c = new AnimPair(-1, -1);
    public final AnimPair a;
    public final AnimPair b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        AnimPair animPair = this.a;
        if (animPair == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            animPair.writeToParcel(dest, i);
        }
        AnimPair animPair2 = this.b;
        if (animPair2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            animPair2.writeToParcel(dest, i);
        }
    }

    public final void LIZ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtra("key_publish_publish_page_anim", this);
    }

    public final void LIZJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LIZIZ(activity, this.b);
    }

    public final void LIZLLL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LIZIZ(activity, this.a);
    }

    public static final class AnimPair implements Parcelable {
        public static final Parcelable.Creator<AnimPair> CREATOR = new Parcelable.Creator<AnimPair>() { // from class: X.0S9G
            @Override // android.os.Parcelable.Creator
            public final PublishPageAnimation.AnimPair[] newArray(int i) {
                return new PublishPageAnimation.AnimPair[i];
            }

            @Override // android.os.Parcelable.Creator
            public final PublishPageAnimation.AnimPair createFromParcel(Parcel parcel) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                Integer numValueOf2 = null;
                if (parcel.readInt() == 0) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(parcel.readInt());
                }
                if (parcel.readInt() != 0) {
                    numValueOf2 = Integer.valueOf(parcel.readInt());
                }
                return new PublishPageAnimation.AnimPair(numValueOf, numValueOf2);
            }
        };
        public final Integer a;
        public final Integer b;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            Integer num = this.a;
            if (num == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(num.intValue());
            }
            Integer num2 = this.b;
            if (num2 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(num2.intValue());
            }
        }

        public AnimPair(Integer num, Integer num2) {
            this.a = num;
            this.b = num2;
        }
    }

    public PublishPageAnimation(AnimPair animPair, AnimPair animPair2) {
        this.a = animPair;
        this.b = animPair2;
    }

    public static void LIZIZ(Activity activity, AnimPair animPair) {
        int iIntValue;
        Integer num;
        if (Intrinsics.areEqual(animPair, c)) {
            return;
        }
        int iIntValue2 = 0;
        if (animPair != null && (num = animPair.a) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
            if (animPair != null) {
            }
            activity.overridePendingTransition(iIntValue, iIntValue2);
        }
        Integer num2 = animPair.b;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        activity.overridePendingTransition(iIntValue, iIntValue2);
    }
}
