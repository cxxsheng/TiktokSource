package com.ss.android.ugc.aweme.services.composer.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.creation.camera.DuetMovie;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class DuetMovieCompat extends DuetMovie {
    public static final Parcelable.Creator<DuetMovieCompat> CREATOR = new Creator();
    public String commerceDataJson;

    @SerializedName("duet_from_aweme")
    public transient Aweme duetFromAweme;

    @SerializedName("duet_video_duration")
    public Integer duetVideoDuration;

    @SerializedName("origin_duet_photos_cur_pos")
    public Integer originDuetPhotosCurPos;

    @SerializedName("sticker_id")
    public String stickerId;

    public static final class Creator implements Parcelable.Creator<DuetMovieCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DuetMovieCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new DuetMovieCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DuetMovieCompat[] newArray(int i) {
            return new DuetMovieCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.creation.camera.DuetMovie, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final String getCommerceDataJson() {
        return this.commerceDataJson;
    }

    public final Aweme getDuetFromAweme() {
        return this.duetFromAweme;
    }

    public final Integer getDuetVideoDuration() {
        return this.duetVideoDuration;
    }

    public final Integer getOriginDuetPhotosCurPos() {
        return this.originDuetPhotosCurPos;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public DuetMovieCompat() {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setCommerceDataJson(String str) {
        this.commerceDataJson = str;
    }

    public final void setDuetFromAweme(Aweme aweme) {
        this.duetFromAweme = aweme;
    }

    public final void setDuetVideoDuration(Integer num) {
        this.duetVideoDuration = num;
    }

    public final void setOriginDuetPhotosCurPos(Integer num) {
        this.originDuetPhotosCurPos = num;
    }

    public final void setStickerId(String str) {
        this.stickerId = str;
    }
}
