package com.ss.ugc.aweme.creation.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.camera.DuetMovie;
import com.ss.ugc.aweme.creation.camera.DuetSwitchMain;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class DuetMovie implements Parcelable, Serializable {
    public static final Parcelable.Creator<DuetMovie> CREATOR = new Parcelable.Creator<DuetMovie>() { // from class: X.0LBm
        @Override // android.os.Parcelable.Creator
        public final DuetMovie[] newArray(int i) {
            return new DuetMovie[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DuetMovie createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Integer numValueOf;
            Integer numValueOf2;
            Integer numValueOf3;
            Integer numValueOf4;
            Integer numValueOf5;
            boolean z2;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Integer numValueOf6;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            boolean z3 = true;
            Integer numValueOf7 = null;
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
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf4 = null;
            } else {
                numValueOf4 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf5 = null;
            } else {
                numValueOf5 = Integer.valueOf(parcel.readInt());
            }
            String string12 = parcel.readString();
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
                if (parcel.readInt() == 0) {
                    z3 = false;
                }
                boolValueOf3 = Boolean.valueOf(z3);
            }
            String string13 = parcel.readString();
            String string14 = parcel.readString();
            DuetSwitchMain duetSwitchMain = (DuetSwitchMain) parcel.readParcelable(DuetMovie.class.getClassLoader());
            if (parcel.readInt() == 0) {
                numValueOf6 = null;
            } else {
                numValueOf6 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf7 = Integer.valueOf(parcel.readInt());
            }
            return new DuetMovie(string, string2, boolValueOf, string3, string4, string5, string6, string7, numValueOf, string8, string9, string10, string11, numValueOf2, numValueOf3, numValueOf4, numValueOf5, string12, boolValueOf2, boolValueOf3, string13, string14, duetSwitchMain, numValueOf6, numValueOf7, parcel.readString());
        }
    };

    @SerializedName("aweme_author")
    public String awemeAuthor;

    @SerializedName("aweme_duration")
    public Integer awemeDuration;

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("aweme_type")
    public Integer awemeType;

    @SerializedName("chorus_method")
    public String chorusMethod;

    @SerializedName("duet_challenge")
    public String duetChallenge;

    @SerializedName("duet_game_score")
    public Integer duetGameScore;

    @SerializedName("duet_group_id")
    public String duetGroupId;

    @SerializedName("duet_origin")
    public String duetOrigin;

    @SerializedName("duet_original_group_id")
    public String duetOriginalGroupId;

    @SerializedName("duet_video_height")
    public Integer duetVideoHeight;

    @SerializedName("duet_video_width")
    public Integer duetVideoWidth;

    @SerializedName("enable_microphone_on_start")
    public Boolean enableMicrophoneOnStart;

    @SerializedName("game_sticker_id")
    public String gameStickerId;

    @SerializedName("is_duet_sing")
    public Boolean isDuetSing;

    @SerializedName("is_duet_sing_in_client")
    public Boolean isDuetSingInClient;

    @SerializedName("material_media_type")
    public Integer materialMediaType;

    @SerializedName("origin_duet_resource_uri")
    public String originDuetResourceUri;

    @SerializedName("origin_video_file")
    public String originVideoFile;

    @SerializedName("output_dir")
    public String outputDir;

    @SerializedName("region_country")
    public String regionCountry;

    @SerializedName("start_duet_time")
    public Integer startDuetTime;

    @SerializedName("switch_main")
    public DuetSwitchMain switchMain;

    @SerializedName("target_audio_file")
    public String targetAudioFile;

    @SerializedName("target_video_file")
    public String targetVideoFile;

    @SerializedName("type")
    public String type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.awemeId);
        dest.writeString(this.type);
        Boolean bool = this.isDuetSing;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.originVideoFile);
        dest.writeString(this.targetVideoFile);
        dest.writeString(this.targetAudioFile);
        dest.writeString(this.duetOrigin);
        dest.writeString(this.chorusMethod);
        Integer num = this.duetGameScore;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.gameStickerId);
        dest.writeString(this.regionCountry);
        dest.writeString(this.outputDir);
        dest.writeString(this.duetChallenge);
        Integer num2 = this.startDuetTime;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Integer num3 = this.duetVideoWidth;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        Integer num4 = this.duetVideoHeight;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
        Integer num5 = this.awemeDuration;
        if (num5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num5.intValue());
        }
        dest.writeString(this.awemeAuthor);
        Boolean bool2 = this.isDuetSingInClient;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.enableMicrophoneOnStart;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.duetOriginalGroupId);
        dest.writeString(this.duetGroupId);
        dest.writeParcelable(this.switchMain, i);
        Integer num6 = this.materialMediaType;
        if (num6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num6.intValue());
        }
        Integer num7 = this.awemeType;
        if (num7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num7.intValue());
        }
        dest.writeString(this.originDuetResourceUri);
    }

    public final String getAwemeAuthor() {
        return this.awemeAuthor;
    }

    public final Integer getAwemeDuration() {
        return this.awemeDuration;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final Integer getAwemeType() {
        return this.awemeType;
    }

    public final String getChorusMethod() {
        return this.chorusMethod;
    }

    public final String getDuetChallenge() {
        return this.duetChallenge;
    }

    public final Integer getDuetGameScore() {
        return this.duetGameScore;
    }

    public final String getDuetGroupId() {
        return this.duetGroupId;
    }

    public final String getDuetOrigin() {
        return this.duetOrigin;
    }

    public final String getDuetOriginalGroupId() {
        return this.duetOriginalGroupId;
    }

    public final Integer getDuetVideoHeight() {
        return this.duetVideoHeight;
    }

    public final Integer getDuetVideoWidth() {
        return this.duetVideoWidth;
    }

    public final Boolean getEnableMicrophoneOnStart() {
        return this.enableMicrophoneOnStart;
    }

    public final String getGameStickerId() {
        return this.gameStickerId;
    }

    public final Integer getMaterialMediaType() {
        return this.materialMediaType;
    }

    public final String getOriginDuetResourceUri() {
        return this.originDuetResourceUri;
    }

    public final String getOriginVideoFile() {
        return this.originVideoFile;
    }

    public final String getOutputDir() {
        return this.outputDir;
    }

    public final String getRegionCountry() {
        return this.regionCountry;
    }

    public final Integer getStartDuetTime() {
        return this.startDuetTime;
    }

    public final DuetSwitchMain getSwitchMain() {
        return this.switchMain;
    }

    public final String getTargetAudioFile() {
        return this.targetAudioFile;
    }

    public final String getTargetVideoFile() {
        return this.targetVideoFile;
    }

    public final String getType() {
        return this.type;
    }

    public final Boolean isDuetSing() {
        return this.isDuetSing;
    }

    public final Boolean isDuetSingInClient() {
        return this.isDuetSingInClient;
    }

    public DuetMovie() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAwemeAuthor(String str) {
        this.awemeAuthor = str;
    }

    public final void setAwemeDuration(Integer num) {
        this.awemeDuration = num;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setAwemeType(Integer num) {
        this.awemeType = num;
    }

    public final void setChorusMethod(String str) {
        this.chorusMethod = str;
    }

    public final void setDuetChallenge(String str) {
        this.duetChallenge = str;
    }

    public final void setDuetGameScore(Integer num) {
        this.duetGameScore = num;
    }

    public final void setDuetGroupId(String str) {
        this.duetGroupId = str;
    }

    public final void setDuetOrigin(String str) {
        this.duetOrigin = str;
    }

    public final void setDuetOriginalGroupId(String str) {
        this.duetOriginalGroupId = str;
    }

    public final void setDuetSing(Boolean bool) {
        this.isDuetSing = bool;
    }

    public final void setDuetSingInClient(Boolean bool) {
        this.isDuetSingInClient = bool;
    }

    public final void setDuetVideoHeight(Integer num) {
        this.duetVideoHeight = num;
    }

    public final void setDuetVideoWidth(Integer num) {
        this.duetVideoWidth = num;
    }

    public final void setEnableMicrophoneOnStart(Boolean bool) {
        this.enableMicrophoneOnStart = bool;
    }

    public final void setGameStickerId(String str) {
        this.gameStickerId = str;
    }

    public final void setMaterialMediaType(Integer num) {
        this.materialMediaType = num;
    }

    public final void setOriginDuetResourceUri(String str) {
        this.originDuetResourceUri = str;
    }

    public final void setOriginVideoFile(String str) {
        this.originVideoFile = str;
    }

    public final void setOutputDir(String str) {
        this.outputDir = str;
    }

    public final void setRegionCountry(String str) {
        this.regionCountry = str;
    }

    public final void setStartDuetTime(Integer num) {
        this.startDuetTime = num;
    }

    public final void setSwitchMain(DuetSwitchMain duetSwitchMain) {
        this.switchMain = duetSwitchMain;
    }

    public final void setTargetAudioFile(String str) {
        this.targetAudioFile = str;
    }

    public final void setTargetVideoFile(String str) {
        this.targetVideoFile = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public DuetMovie(String str, String str2, Boolean bool, String str3, String str4, String str5, String str6, String str7, Integer num, String str8, String str9, String str10, String str11, Integer num2, Integer num3, Integer num4, Integer num5, String str12, Boolean bool2, Boolean bool3, String str13, String str14, DuetSwitchMain duetSwitchMain, Integer num6, Integer num7, String str15) {
        this.awemeId = str;
        this.type = str2;
        this.isDuetSing = bool;
        this.originVideoFile = str3;
        this.targetVideoFile = str4;
        this.targetAudioFile = str5;
        this.duetOrigin = str6;
        this.chorusMethod = str7;
        this.duetGameScore = num;
        this.gameStickerId = str8;
        this.regionCountry = str9;
        this.outputDir = str10;
        this.duetChallenge = str11;
        this.startDuetTime = num2;
        this.duetVideoWidth = num3;
        this.duetVideoHeight = num4;
        this.awemeDuration = num5;
        this.awemeAuthor = str12;
        this.isDuetSingInClient = bool2;
        this.enableMicrophoneOnStart = bool3;
        this.duetOriginalGroupId = str13;
        this.duetGroupId = str14;
        this.switchMain = duetSwitchMain;
        this.materialMediaType = num6;
        this.awemeType = num7;
        this.originDuetResourceUri = str15;
    }
}
