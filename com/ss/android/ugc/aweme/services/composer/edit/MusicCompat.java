package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.ss.ugc.aweme.music.Music;
import com.ss.ugc.aweme.music.MusicApplyType;
import com.ss.ugc.aweme.music.MusicConfigStrategy;
import com.ss.ugc.aweme.music.MusicType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class MusicCompat extends Music {
    public static final Parcelable.Creator<MusicCompat> CREATOR = new Creator();
    public boolean isAuto;

    public static final class Creator implements Parcelable.Creator<MusicCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MusicCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new MusicCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MusicCompat[] newArray(int i) {
            return new MusicCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.music.Music, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public boolean isAuto() {
        return this.isAuto;
    }

    public MusicCompat() {
        super(MusicConfigStrategy.NoneMusic, null, null, Boolean.TRUE, null, null, MusicType.DEFAULT, null, null, null, null, null, null, null, MusicApplyType.MUSIC_APPLY_TYPE_DEFAULT);
    }

    public final void setStrategy() {
        MusicConfigStrategy musicConfigStrategy;
        if (!isAuto() && getStrategy() != MusicConfigStrategy.Hot) {
            if (!TextUtils.isEmpty(getMusicId())) {
                musicConfigStrategy = MusicConfigStrategy.Specify;
            } else {
                musicConfigStrategy = MusicConfigStrategy.NoneMusic;
            }
        } else {
            musicConfigStrategy = MusicConfigStrategy.Hot;
        }
        setStrategy(musicConfigStrategy);
    }

    public void setAuto(boolean z) {
        this.isAuto = z;
        if (z) {
            setMusicId(null);
            setStrategy(MusicConfigStrategy.Hot);
        }
    }
}
