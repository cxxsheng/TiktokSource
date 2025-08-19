package com.ss.android.ugc.aweme.infosticker;

import X.C0S01;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.infosticker.StickerChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StickerChallenge implements Parcelable, Serializable {
    public static final C0S01 CREATOR = new Parcelable.Creator<StickerChallenge>() { // from class: X.0S01
        @Override // android.os.Parcelable.Creator
        public final StickerChallenge[] newArray(int i) {
            return new StickerChallenge[i];
        }

        @Override // android.os.Parcelable.Creator
        public final StickerChallenge createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StickerChallenge(parcel);
        }
    };
    public List<AVChallenge> recordStickerChallengeList;
    public List<String> stickerList;
    public HashMap<String, AVChallenge> stickerToChallenge;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final List<AVChallenge> getRecordStickerChallengeList() {
        return this.recordStickerChallengeList;
    }

    public final List<String> getStickerList() {
        return this.stickerList;
    }

    public final HashMap<String, AVChallenge> getStickerToChallenge() {
        return this.stickerToChallenge;
    }

    public final Collection<AVChallenge> infoStickerChallenges() {
        Collection<AVChallenge> collectionValues = this.stickerToChallenge.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return collectionValues;
    }

    public StickerChallenge() {
        this.stickerList = new ArrayList();
        this.stickerToChallenge = new HashMap<>();
        this.recordStickerChallengeList = new ArrayList();
    }

    public final void setRecordStickerChallengeList(List<AVChallenge> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.recordStickerChallengeList = list;
    }

    public final void setStickerList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.stickerList = list;
    }

    public final void setStickerToChallenge(HashMap<String, AVChallenge> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.stickerToChallenge = map;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StickerChallenge(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.readStringList(this.stickerList);
        Serializable serializable = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, com.ss.android.ugc.aweme.shortvideo.AVChallenge>");
        this.stickerToChallenge = (HashMap) serializable;
        parcel.readTypedList(this.recordStickerChallengeList, AVChallenge.CREATOR);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.stickerList);
        dest.writeSerializable(this.stickerToChallenge);
        dest.writeTypedList(this.recordStickerChallengeList);
    }
}
