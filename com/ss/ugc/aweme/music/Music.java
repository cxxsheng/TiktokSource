package com.ss.ugc.aweme.music;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.music.Music;
import com.ss.ugc.aweme.music.MusicApplyType;
import com.ss.ugc.aweme.music.MusicConfigStrategy;
import com.ss.ugc.aweme.music.MusicType;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class Music implements Parcelable, Serializable {
    public static final Parcelable.Creator<Music> CREATOR = new Parcelable.Creator<Music>() { // from class: X.0Gqe
        @Override // android.os.Parcelable.Creator
        public final Music[] newArray(int i) {
            return new Music[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Music createFromParcel(Parcel parcel) {
            MusicConfigStrategy musicConfigStrategyValueOf;
            Float fValueOf;
            boolean z;
            Boolean boolValueOf;
            boolean z2;
            Boolean boolValueOf2;
            boolean z3;
            Boolean boolValueOf3;
            MusicType musicTypeValueOf;
            boolean z4;
            Boolean boolValueOf4;
            boolean z5;
            Boolean boolValueOf5;
            boolean z6;
            Boolean boolValueOf6;
            boolean z7;
            Boolean boolValueOf7;
            boolean z8;
            Boolean boolValueOf8;
            Boolean boolValueOf9;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            MusicApplyType musicApplyTypeValueOf = null;
            if (parcel.readInt() == 0) {
                musicConfigStrategyValueOf = null;
            } else {
                musicConfigStrategyValueOf = MusicConfigStrategy.valueOf(parcel.readString());
            }
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                fValueOf = null;
            } else {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            boolean z9 = true;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            }
            if (parcel.readInt() == 0) {
                musicTypeValueOf = null;
            } else {
                musicTypeValueOf = MusicType.valueOf(parcel.readString());
            }
            if (parcel.readInt() == 0) {
                boolValueOf4 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolValueOf4 = Boolean.valueOf(z4);
            }
            if (parcel.readInt() == 0) {
                boolValueOf5 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolValueOf5 = Boolean.valueOf(z5);
            }
            if (parcel.readInt() == 0) {
                boolValueOf6 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolValueOf6 = Boolean.valueOf(z6);
            }
            if (parcel.readInt() == 0) {
                boolValueOf7 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolValueOf7 = Boolean.valueOf(z7);
            }
            if (parcel.readInt() == 0) {
                boolValueOf8 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolValueOf8 = Boolean.valueOf(z8);
            }
            if (parcel.readInt() == 0) {
                boolValueOf9 = null;
            } else {
                if (parcel.readInt() == 0) {
                    z9 = false;
                }
                boolValueOf9 = Boolean.valueOf(z9);
            }
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                musicApplyTypeValueOf = MusicApplyType.valueOf(parcel.readString());
            }
            return new Music(musicConfigStrategyValueOf, string, fValueOf, boolValueOf, boolValueOf2, boolValueOf3, musicTypeValueOf, boolValueOf4, boolValueOf5, boolValueOf6, boolValueOf7, boolValueOf8, boolValueOf9, string2, musicApplyTypeValueOf);
        }
    };

    @SerializedName("apply_type")
    public MusicApplyType applyType;

    @SerializedName("is_enable")
    public Boolean isEnable;

    @SerializedName("is_image_beat")
    public Boolean isImageBeat;

    @SerializedName("is_mute")
    public Boolean isMute;

    @SerializedName("loop")
    public Boolean loop;

    @SerializedName("music_id")
    public String musicId;

    @SerializedName("music_selected_from")
    public String musicSelectedFrom;

    @SerializedName("music_type")
    public MusicType musicType;

    @SerializedName("mute_voice_on_bgm_add")
    public Boolean muteVoiceOnBgmAdd;

    @SerializedName("need_ai_clip")
    public Boolean needAiClip;

    @SerializedName("need_load")
    public Boolean needLoad;

    @SerializedName("post_download")
    public Boolean postDownload;

    @SerializedName("show_music_capsule")
    public Boolean showMusicCapsule;

    @SerializedName("start")
    public Float start;

    @SerializedName("strategy")
    public MusicConfigStrategy strategy;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        MusicConfigStrategy musicConfigStrategy = this.strategy;
        if (musicConfigStrategy == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(musicConfigStrategy.name());
        }
        dest.writeString(this.musicId);
        Float f = this.start;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        Boolean bool = this.postDownload;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.isMute;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.needLoad;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        MusicType musicType = this.musicType;
        if (musicType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(musicType.name());
        }
        Boolean bool4 = this.isEnable;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Boolean bool5 = this.isImageBeat;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        Boolean bool6 = this.loop;
        if (bool6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool6.booleanValue() ? 1 : 0);
        }
        Boolean bool7 = this.showMusicCapsule;
        if (bool7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool7.booleanValue() ? 1 : 0);
        }
        Boolean bool8 = this.needAiClip;
        if (bool8 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool8.booleanValue() ? 1 : 0);
        }
        Boolean bool9 = this.muteVoiceOnBgmAdd;
        if (bool9 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool9.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.musicSelectedFrom);
        MusicApplyType musicApplyType = this.applyType;
        if (musicApplyType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(musicApplyType.name());
        }
    }

    public final MusicApplyType getApplyType() {
        return this.applyType;
    }

    public final Boolean getLoop() {
        return this.loop;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getMusicSelectedFrom() {
        return this.musicSelectedFrom;
    }

    public final MusicType getMusicType() {
        return this.musicType;
    }

    public final Boolean getMuteVoiceOnBgmAdd() {
        return this.muteVoiceOnBgmAdd;
    }

    public final Boolean getNeedAiClip() {
        return this.needAiClip;
    }

    public final Boolean getNeedLoad() {
        return this.needLoad;
    }

    public final Boolean getPostDownload() {
        return this.postDownload;
    }

    public final Boolean getShowMusicCapsule() {
        return this.showMusicCapsule;
    }

    public final Float getStart() {
        return this.start;
    }

    public final MusicConfigStrategy getStrategy() {
        return this.strategy;
    }

    public final Boolean isEnable() {
        return this.isEnable;
    }

    public final Boolean isImageBeat() {
        return this.isImageBeat;
    }

    public final Boolean isMute() {
        return this.isMute;
    }

    public Music() {
        this(MusicConfigStrategy.NoneMusic, null, null, null, null, null, MusicType.DEFAULT, null, null, null, null, null, null, null, MusicApplyType.MUSIC_APPLY_TYPE_DEFAULT);
    }

    public final void setApplyType(MusicApplyType musicApplyType) {
        this.applyType = musicApplyType;
    }

    public final void setEnable(Boolean bool) {
        this.isEnable = bool;
    }

    public final void setImageBeat(Boolean bool) {
        this.isImageBeat = bool;
    }

    public final void setLoop(Boolean bool) {
        this.loop = bool;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setMusicSelectedFrom(String str) {
        this.musicSelectedFrom = str;
    }

    public final void setMusicType(MusicType musicType) {
        this.musicType = musicType;
    }

    public final void setMute(Boolean bool) {
        this.isMute = bool;
    }

    public final void setMuteVoiceOnBgmAdd(Boolean bool) {
        this.muteVoiceOnBgmAdd = bool;
    }

    public final void setNeedAiClip(Boolean bool) {
        this.needAiClip = bool;
    }

    public final void setNeedLoad(Boolean bool) {
        this.needLoad = bool;
    }

    public final void setPostDownload(Boolean bool) {
        this.postDownload = bool;
    }

    public final void setShowMusicCapsule(Boolean bool) {
        this.showMusicCapsule = bool;
    }

    public final void setStart(Float f) {
        this.start = f;
    }

    public final void setStrategy(MusicConfigStrategy musicConfigStrategy) {
        this.strategy = musicConfigStrategy;
    }

    public Music(MusicConfigStrategy musicConfigStrategy, String str, Float f, Boolean bool, Boolean bool2, Boolean bool3, MusicType musicType, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, String str2, MusicApplyType musicApplyType) {
        this.strategy = musicConfigStrategy;
        this.musicId = str;
        this.start = f;
        this.postDownload = bool;
        this.isMute = bool2;
        this.needLoad = bool3;
        this.musicType = musicType;
        this.isEnable = bool4;
        this.isImageBeat = bool5;
        this.loop = bool6;
        this.showMusicCapsule = bool7;
        this.needAiClip = bool8;
        this.muteVoiceOnBgmAdd = bool9;
        this.musicSelectedFrom = str2;
        this.applyType = musicApplyType;
    }
}
