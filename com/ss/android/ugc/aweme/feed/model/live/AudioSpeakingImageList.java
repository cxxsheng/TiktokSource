package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public class AudioSpeakingImageList implements Serializable, Parcelable {
    public static final Parcelable.Creator<AudioSpeakingImageList> CREATOR = new C445510HSg(AudioSpeakingImageList.class);

    @SerializedName("female_speaking_image")
    public SpeakingImage femaleImage;

    @SerializedName("male_speaking_image")
    public SpeakingImage maleImage;

    @SerializedName("unknown_speaking_image")
    public SpeakingImage unknownImage;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.maleImage, i);
        parcel.writeParcelable(this.femaleImage, i);
        parcel.writeParcelable(this.unknownImage, i);
    }

    public AudioSpeakingImageList() {
    }

    public boolean isInvalide() {
        SpeakingImage speakingImage;
        SpeakingImage speakingImage2;
        SpeakingImage speakingImage3 = this.maleImage;
        if (speakingImage3 != null && speakingImage3.isInvalide() && (speakingImage = this.femaleImage) != null && speakingImage.isInvalide() && (speakingImage2 = this.unknownImage) != null && speakingImage2.isInvalide()) {
            return true;
        }
        return false;
    }

    public LiveImageModel getGenderImage(int i) {
        SpeakingImage speakingImage;
        if (i == 1) {
            SpeakingImage speakingImage2 = this.maleImage;
            if (speakingImage2 != null) {
                return speakingImage2.medium;
            }
        } else if (i == 2 && (speakingImage = this.femaleImage) != null) {
            return speakingImage.medium;
        }
        SpeakingImage speakingImage3 = this.unknownImage;
        if (speakingImage3 != null) {
            return speakingImage3.medium;
        }
        return null;
    }

    public LiveImageModel getSizeImage(int i) {
        SpeakingImage speakingImage = this.unknownImage;
        if (speakingImage == null) {
            return null;
        }
        if (i == 1) {
            return speakingImage.low;
        }
        if (i == 2) {
            return speakingImage.medium;
        }
        if (i != 3) {
            return null;
        }
        return speakingImage.high;
    }

    public AudioSpeakingImageList(Parcel parcel) {
        this.maleImage = (SpeakingImage) parcel.readParcelable(SpeakingImage.class.getClassLoader());
        this.femaleImage = (SpeakingImage) parcel.readParcelable(SpeakingImage.class.getClassLoader());
        this.unknownImage = (SpeakingImage) parcel.readParcelable(SpeakingImage.class.getClassLoader());
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0011, code lost:
    
        if (r1 != null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
    
        if (r6 != 1) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0017, code lost:
    
        return r1.low;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0018, code lost:
    
        if (r6 != 2) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x001c, code lost:
    
        return r1.medium;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x001e, code lost:
    
        if (r6 != 3) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0022, code lost:
    
        return r1.high;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0023, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0007, code lost:
    
        if (r1 == null) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0009, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.android.ugc.aweme.feed.model.live.LiveImageModel getGenderSizeImage(int r5, int r6) {
        /*
            r4 = this;
            r3 = 2
            r2 = 0
            r0 = 1
            if (r5 != r0) goto La
            com.ss.android.ugc.aweme.feed.model.live.SpeakingImage r1 = r4.maleImage
        L7:
            if (r1 != 0) goto L13
        L9:
            return r2
        La:
            if (r5 != r3) goto Lf
            com.ss.android.ugc.aweme.feed.model.live.SpeakingImage r1 = r4.femaleImage
            goto L7
        Lf:
            com.ss.android.ugc.aweme.feed.model.live.SpeakingImage r1 = r4.unknownImage
            if (r1 == 0) goto L9
        L13:
            if (r6 != r0) goto L18
            com.ss.android.ugc.aweme.feed.model.live.LiveImageModel r0 = r1.low
            return r0
        L18:
            if (r6 != r3) goto L1d
            com.ss.android.ugc.aweme.feed.model.live.LiveImageModel r0 = r1.medium
            return r0
        L1d:
            r0 = 3
            if (r6 != r0) goto L23
            com.ss.android.ugc.aweme.feed.model.live.LiveImageModel r0 = r1.high
            return r0
        L23:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.model.live.AudioSpeakingImageList.getGenderSizeImage(int, int):com.ss.android.ugc.aweme.feed.model.live.LiveImageModel");
    }
}
