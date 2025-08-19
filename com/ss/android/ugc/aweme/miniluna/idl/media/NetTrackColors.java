package com.ss.android.ugc.aweme.miniluna.idl.media;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.NetColour;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrackColors;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NetTrackColors implements Parcelable, Serializable {
    public static final Parcelable.Creator<NetTrackColors> CREATOR = new Parcelable.Creator<NetTrackColors>() { // from class: X.1AiN
        @Override // android.os.Parcelable.Creator
        public final NetTrackColors[] newArray(int i) {
            return new NetTrackColors[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NetTrackColors createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            NetColour netColourCreateFromParcel;
            NetColour netColourCreateFromParcel2;
            NetColour netColourCreateFromParcel3;
            NetColour netColourCreateFromParcel4;
            NetColour netColourCreateFromParcel5;
            NetColour netColourCreateFromParcel6;
            NetColour netColourCreateFromParcel7;
            NetColour netColourCreateFromParcel8;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList arrayList2 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(NetColour.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                netColourCreateFromParcel = null;
            } else {
                netColourCreateFromParcel = NetColour.CREATOR.createFromParcel(parcel);
            }
            NetColour netColour = netColourCreateFromParcel;
            if (parcel.readInt() == 0) {
                netColourCreateFromParcel2 = null;
            } else {
                netColourCreateFromParcel2 = NetColour.CREATOR.createFromParcel(parcel);
            }
            NetColour netColour2 = netColourCreateFromParcel2;
            if (parcel.readInt() == 0) {
                netColourCreateFromParcel3 = null;
            } else {
                netColourCreateFromParcel3 = NetColour.CREATOR.createFromParcel(parcel);
            }
            NetColour netColour3 = netColourCreateFromParcel3;
            if (parcel.readInt() == 0) {
                netColourCreateFromParcel4 = null;
            } else {
                netColourCreateFromParcel4 = NetColour.CREATOR.createFromParcel(parcel);
            }
            NetColour netColour4 = netColourCreateFromParcel4;
            if (parcel.readInt() == 0) {
                netColourCreateFromParcel5 = null;
            } else {
                netColourCreateFromParcel5 = NetColour.CREATOR.createFromParcel(parcel);
            }
            NetColour netColour5 = netColourCreateFromParcel5;
            if (parcel.readInt() == 0) {
                netColourCreateFromParcel6 = null;
            } else {
                netColourCreateFromParcel6 = NetColour.CREATOR.createFromParcel(parcel);
            }
            NetColour netColour6 = netColourCreateFromParcel6;
            if (parcel.readInt() == 0) {
                netColourCreateFromParcel7 = null;
            } else {
                netColourCreateFromParcel7 = NetColour.CREATOR.createFromParcel(parcel);
            }
            NetColour netColour7 = netColourCreateFromParcel7;
            if (parcel.readInt() == 0) {
                netColourCreateFromParcel8 = null;
            } else {
                netColourCreateFromParcel8 = NetColour.CREATOR.createFromParcel(parcel);
            }
            NetColour netColour8 = netColourCreateFromParcel8;
            if (parcel.readInt() != 0) {
                int i3 = parcel.readInt();
                arrayList2 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList2.add(NetColour.CREATOR.createFromParcel(parcel));
                }
            }
            return new NetTrackColors(arrayList, netColour, netColour2, netColour3, netColour4, netColour5, netColour6, netColour7, netColour8, arrayList2);
        }
    };

    @SerializedName("background_color")
    public NetColour backgroundColor;

    @SerializedName("base_colors")
    public List<NetColour> baseColors;

    @SerializedName("comment_share_additional_color")
    public NetColour commentShareAdditionalColor;

    @SerializedName("cover_gradient_effect_color")
    public List<NetColour> coverGradientEffectColor;

    @SerializedName("featured_comment_tag_color")
    public NetColour featuredCommentTagColor;

    @SerializedName("normal_lyric_color")
    public NetColour normalLyricColor;

    @SerializedName("paused_wave_color")
    public NetColour pausedWaveColor;

    @SerializedName("playing_lyric_color")
    public NetColour playingLyricColor;

    @SerializedName("playing_wave_color")
    public NetColour playingWaveColor;

    @SerializedName("recommend_reason_background_color")
    public NetColour recommendReasonBackgroundColor;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<NetColour> list = this.coverGradientEffectColor;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<NetColour> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        NetColour netColour = this.normalLyricColor;
        if (netColour == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            netColour.writeToParcel(dest, i);
        }
        NetColour netColour2 = this.playingLyricColor;
        if (netColour2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            netColour2.writeToParcel(dest, i);
        }
        NetColour netColour3 = this.recommendReasonBackgroundColor;
        if (netColour3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            netColour3.writeToParcel(dest, i);
        }
        NetColour netColour4 = this.featuredCommentTagColor;
        if (netColour4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            netColour4.writeToParcel(dest, i);
        }
        NetColour netColour5 = this.backgroundColor;
        if (netColour5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            netColour5.writeToParcel(dest, i);
        }
        NetColour netColour6 = this.playingWaveColor;
        if (netColour6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            netColour6.writeToParcel(dest, i);
        }
        NetColour netColour7 = this.pausedWaveColor;
        if (netColour7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            netColour7.writeToParcel(dest, i);
        }
        NetColour netColour8 = this.commentShareAdditionalColor;
        if (netColour8 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            netColour8.writeToParcel(dest, i);
        }
        List<NetColour> list2 = this.baseColors;
        if (list2 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list2.size());
        Iterator<NetColour> it2 = list2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, i);
        }
    }

    public final NetColour getBackgroundColor() {
        return this.backgroundColor;
    }

    public final List<NetColour> getBaseColors() {
        return this.baseColors;
    }

    public final NetColour getCommentShareAdditionalColor() {
        return this.commentShareAdditionalColor;
    }

    public final List<NetColour> getCoverGradientEffectColor() {
        return this.coverGradientEffectColor;
    }

    public final NetColour getFeaturedCommentTagColor() {
        return this.featuredCommentTagColor;
    }

    public final NetColour getNormalLyricColor() {
        return this.normalLyricColor;
    }

    public final NetColour getPausedWaveColor() {
        return this.pausedWaveColor;
    }

    public final NetColour getPlayingLyricColor() {
        return this.playingLyricColor;
    }

    public final NetColour getPlayingWaveColor() {
        return this.playingWaveColor;
    }

    public final NetColour getRecommendReasonBackgroundColor() {
        return this.recommendReasonBackgroundColor;
    }

    public NetTrackColors() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public final void setBackgroundColor(NetColour netColour) {
        this.backgroundColor = netColour;
    }

    public final void setBaseColors(List<NetColour> list) {
        this.baseColors = list;
    }

    public final void setCommentShareAdditionalColor(NetColour netColour) {
        this.commentShareAdditionalColor = netColour;
    }

    public final void setCoverGradientEffectColor(List<NetColour> list) {
        this.coverGradientEffectColor = list;
    }

    public final void setFeaturedCommentTagColor(NetColour netColour) {
        this.featuredCommentTagColor = netColour;
    }

    public final void setNormalLyricColor(NetColour netColour) {
        this.normalLyricColor = netColour;
    }

    public final void setPausedWaveColor(NetColour netColour) {
        this.pausedWaveColor = netColour;
    }

    public final void setPlayingLyricColor(NetColour netColour) {
        this.playingLyricColor = netColour;
    }

    public final void setPlayingWaveColor(NetColour netColour) {
        this.playingWaveColor = netColour;
    }

    public final void setRecommendReasonBackgroundColor(NetColour netColour) {
        this.recommendReasonBackgroundColor = netColour;
    }

    public final void update(NetTrackColors colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.coverGradientEffectColor = colors.coverGradientEffectColor;
        this.normalLyricColor = colors.normalLyricColor;
        this.playingLyricColor = colors.playingLyricColor;
        this.recommendReasonBackgroundColor = colors.recommendReasonBackgroundColor;
        this.featuredCommentTagColor = colors.featuredCommentTagColor;
        this.backgroundColor = colors.backgroundColor;
        this.playingWaveColor = colors.playingWaveColor;
        this.pausedWaveColor = colors.pausedWaveColor;
        this.baseColors = colors.baseColors;
    }

    public NetTrackColors(List<NetColour> list, NetColour netColour, NetColour netColour2, NetColour netColour3, NetColour netColour4, NetColour netColour5, NetColour netColour6, NetColour netColour7, NetColour netColour8, List<NetColour> list2) {
        this.coverGradientEffectColor = list;
        this.normalLyricColor = netColour;
        this.playingLyricColor = netColour2;
        this.recommendReasonBackgroundColor = netColour3;
        this.featuredCommentTagColor = netColour4;
        this.backgroundColor = netColour5;
        this.playingWaveColor = netColour6;
        this.pausedWaveColor = netColour7;
        this.commentShareAdditionalColor = netColour8;
        this.baseColors = list2;
    }
}
