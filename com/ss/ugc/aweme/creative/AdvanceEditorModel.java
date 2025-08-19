package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AdvanceEditorModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AdvanceEditorModel> CREATOR = new Parcelable.Creator<AdvanceEditorModel>() { // from class: X.0Fky
        @Override // android.os.Parcelable.Creator
        public final AdvanceEditorModel[] newArray(int i) {
            return new AdvanceEditorModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AdvanceEditorModel createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            Boolean boolValueOf;
            boolean z8;
            Boolean boolValueOf2;
            boolean z9;
            Boolean boolValueOf3;
            boolean z10;
            Boolean boolValueOf4;
            boolean z11;
            Boolean boolValueOf5;
            boolean z12;
            Boolean boolValueOf6;
            boolean z13;
            Boolean boolValueOf7;
            boolean z14;
            Boolean boolValueOf8;
            boolean z15;
            Boolean boolValueOf9;
            boolean z16;
            Boolean boolValueOf10;
            boolean z17;
            Boolean boolValueOf11;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z18 = true;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(AdvanceEditorModel.class.getClassLoader()));
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList2.add(parcel.readParcelable(AdvanceEditorModel.class.getClassLoader()));
            }
            int i5 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                arrayList3.add(parcel.readSerializable());
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            int i7 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (parcel.readInt() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            Boolean boolValueOf12 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolValueOf = Boolean.valueOf(z7);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolValueOf2 = Boolean.valueOf(z8);
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolValueOf3 = Boolean.valueOf(z9);
            }
            if (parcel.readInt() == 0) {
                boolValueOf4 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolValueOf4 = Boolean.valueOf(z10);
            }
            if (parcel.readInt() == 0) {
                boolValueOf5 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolValueOf5 = Boolean.valueOf(z11);
            }
            if (parcel.readInt() == 0) {
                boolValueOf6 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolValueOf6 = Boolean.valueOf(z12);
            }
            if (parcel.readInt() == 0) {
                boolValueOf7 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolValueOf7 = Boolean.valueOf(z13);
            }
            if (parcel.readInt() == 0) {
                boolValueOf8 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                boolValueOf8 = Boolean.valueOf(z14);
            }
            if (parcel.readInt() == 0) {
                boolValueOf9 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                boolValueOf9 = Boolean.valueOf(z15);
            }
            if (parcel.readInt() == 0) {
                boolValueOf10 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolValueOf10 = Boolean.valueOf(z16);
            }
            if (parcel.readInt() == 0) {
                boolValueOf11 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolValueOf11 = Boolean.valueOf(z17);
            }
            Music music = (Music) parcel.readSerializable();
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                if (parcel.readInt() == 0) {
                    z18 = false;
                }
                boolValueOf12 = Boolean.valueOf(z18);
            }
            return new AdvanceEditorModel(z, string, z2, arrayList, z3, arrayList2, arrayList3, z4, i7, z5, z6, boolValueOf, boolValueOf2, boolValueOf3, boolValueOf4, boolValueOf5, boolValueOf6, boolValueOf7, boolValueOf8, boolValueOf9, boolValueOf10, boolValueOf11, music, string2, boolValueOf12);
        }
    };

    @SerializedName("advance_bgm")
    public Music advanceBgm;

    @SerializedName("advance_music_track_json")
    public String advanceMusicTrackJson;

    @SerializedName("album_upload_video_segments")
    public List<EditVideoSegment> albumUploadVideoSegments;

    @SerializedName("audio_edit_tip_title")
    public String audioEditTipTitle;

    @SerializedName("check_point_is_from_advanced_edit")
    public Boolean checkPointIsFromAdvancedEdit;

    @SerializedName("edit_mode")
    public int editMode;

    @SerializedName("enable_origin_audio")
    public boolean enableOriginAudio;

    @SerializedName("is_advanced_edit")
    public boolean isAdvancedEdit;

    @SerializedName("is_advanced_edit_adjustment")
    public Boolean isAdvancedEditAdjustment;

    @SerializedName("is_advanced_edit_audio")
    public Boolean isAdvancedEditAudio;

    @SerializedName("is_advanced_edit_check_point_draft")
    public Boolean isAdvancedEditCheckPointDraft;

    @SerializedName("is_advanced_edit_draft")
    public boolean isAdvancedEditDraft;

    @SerializedName("is_advanced_edit_effect")
    public Boolean isAdvancedEditEffect;

    @SerializedName("is_advanced_edit_filter")
    public Boolean isAdvancedEditFilter;

    @SerializedName("is_advanced_edit_new")
    public Boolean isAdvancedEditNew;

    @SerializedName("is_advanced_edit_sound_effect")
    public Boolean isAdvancedEditSoundEffect;

    @SerializedName("is_advanced_edit_sticker")
    public Boolean isAdvancedEditSticker;

    @SerializedName("is_advanced_edit_subtitle")
    public Boolean isAdvancedEditSubtitle;

    @SerializedName("is_advanced_edit_text")
    public Boolean isAdvancedEditText;

    @SerializedName("is_advanced_edit_video")
    public Boolean isAdvancedEditVideo;

    @SerializedName("music_list")
    public List<Music> musicList;

    @SerializedName("need_extract_audio_frames")
    public boolean needExtractAudioFrames;

    @SerializedName("reshoot_is_from_advanced_edit")
    public boolean reshootIsFromAdvancedEdit;

    @SerializedName("show_audio_edit_tip")
    public boolean showAudioEditTip;

    @SerializedName("transition_effect_list")
    public List<Effect> transitionEffectList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.showAudioEditTip ? 1 : 0);
        dest.writeString(this.audioEditTipTitle);
        dest.writeInt(this.needExtractAudioFrames ? 1 : 0);
        List<EditVideoSegment> list = this.albumUploadVideoSegments;
        dest.writeInt(list.size());
        Iterator<EditVideoSegment> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeInt(this.isAdvancedEditDraft ? 1 : 0);
        List<Effect> list2 = this.transitionEffectList;
        dest.writeInt(list2.size());
        Iterator<Effect> it2 = list2.iterator();
        while (it2.hasNext()) {
            dest.writeParcelable(it2.next(), i);
        }
        List<Music> list3 = this.musicList;
        dest.writeInt(list3.size());
        Iterator<Music> it3 = list3.iterator();
        while (it3.hasNext()) {
            dest.writeSerializable(it3.next());
        }
        dest.writeInt(this.isAdvancedEdit ? 1 : 0);
        dest.writeInt(this.editMode);
        dest.writeInt(this.enableOriginAudio ? 1 : 0);
        dest.writeInt(this.reshootIsFromAdvancedEdit ? 1 : 0);
        Boolean bool = this.isAdvancedEditNew;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.isAdvancedEditVideo;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.isAdvancedEditAudio;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.isAdvancedEditText;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Boolean bool5 = this.isAdvancedEditSticker;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        Boolean bool6 = this.isAdvancedEditSubtitle;
        if (bool6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool6.booleanValue() ? 1 : 0);
        }
        Boolean bool7 = this.checkPointIsFromAdvancedEdit;
        if (bool7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool7.booleanValue() ? 1 : 0);
        }
        Boolean bool8 = this.isAdvancedEditCheckPointDraft;
        if (bool8 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool8.booleanValue() ? 1 : 0);
        }
        Boolean bool9 = this.isAdvancedEditFilter;
        if (bool9 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool9.booleanValue() ? 1 : 0);
        }
        Boolean bool10 = this.isAdvancedEditAdjustment;
        if (bool10 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool10.booleanValue() ? 1 : 0);
        }
        Boolean bool11 = this.isAdvancedEditEffect;
        if (bool11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool11.booleanValue() ? 1 : 0);
        }
        dest.writeSerializable(this.advanceBgm);
        dest.writeString(this.advanceMusicTrackJson);
        Boolean bool12 = this.isAdvancedEditSoundEffect;
        if (bool12 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool12.booleanValue() ? 1 : 0);
        }
    }

    public final Music getAdvanceBgm() {
        return this.advanceBgm;
    }

    public final String getAdvanceMusicTrackJson() {
        return this.advanceMusicTrackJson;
    }

    public final List<EditVideoSegment> getAlbumUploadVideoSegments() {
        return this.albumUploadVideoSegments;
    }

    public final String getAudioEditTipTitle() {
        return this.audioEditTipTitle;
    }

    public final Boolean getCheckPointIsFromAdvancedEdit() {
        return this.checkPointIsFromAdvancedEdit;
    }

    public final int getEditMode() {
        return this.editMode;
    }

    public final boolean getEnableOriginAudio() {
        return this.enableOriginAudio;
    }

    public final List<Music> getMusicList() {
        return this.musicList;
    }

    public final boolean getNeedExtractAudioFrames() {
        return this.needExtractAudioFrames;
    }

    public final boolean getReshootIsFromAdvancedEdit() {
        return this.reshootIsFromAdvancedEdit;
    }

    public final boolean getShowAudioEditTip() {
        return this.showAudioEditTip;
    }

    public final List<Effect> getTransitionEffectList() {
        return this.transitionEffectList;
    }

    public final boolean isAdvancedEdit() {
        return this.isAdvancedEdit;
    }

    public final Boolean isAdvancedEditAdjustment() {
        return this.isAdvancedEditAdjustment;
    }

    public final Boolean isAdvancedEditAudio() {
        return this.isAdvancedEditAudio;
    }

    public final Boolean isAdvancedEditCheckPointDraft() {
        return this.isAdvancedEditCheckPointDraft;
    }

    public final boolean isAdvancedEditDraft() {
        return this.isAdvancedEditDraft;
    }

    public final Boolean isAdvancedEditEffect() {
        return this.isAdvancedEditEffect;
    }

    public final Boolean isAdvancedEditFilter() {
        return this.isAdvancedEditFilter;
    }

    public final Boolean isAdvancedEditNew() {
        return this.isAdvancedEditNew;
    }

    public final Boolean isAdvancedEditSoundEffect() {
        return this.isAdvancedEditSoundEffect;
    }

    public final Boolean isAdvancedEditSticker() {
        return this.isAdvancedEditSticker;
    }

    public final Boolean isAdvancedEditSubtitle() {
        return this.isAdvancedEditSubtitle;
    }

    public final Boolean isAdvancedEditText() {
        return this.isAdvancedEditText;
    }

    public final Boolean isAdvancedEditVideo() {
        return this.isAdvancedEditVideo;
    }

    public AdvanceEditorModel() {
        this(false, null, false, new ArrayList(), false, new ArrayList(), new ArrayList(), false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setAdvanceBgm(Music music) {
        this.advanceBgm = music;
    }

    public final void setAdvanceMusicTrackJson(String str) {
        this.advanceMusicTrackJson = str;
    }

    public final void setAdvancedEdit(boolean z) {
        this.isAdvancedEdit = z;
    }

    public final void setAdvancedEditAdjustment(Boolean bool) {
        this.isAdvancedEditAdjustment = bool;
    }

    public final void setAdvancedEditAudio(Boolean bool) {
        this.isAdvancedEditAudio = bool;
    }

    public final void setAdvancedEditCheckPointDraft(Boolean bool) {
        this.isAdvancedEditCheckPointDraft = bool;
    }

    public final void setAdvancedEditDraft(boolean z) {
        this.isAdvancedEditDraft = z;
    }

    public final void setAdvancedEditEffect(Boolean bool) {
        this.isAdvancedEditEffect = bool;
    }

    public final void setAdvancedEditFilter(Boolean bool) {
        this.isAdvancedEditFilter = bool;
    }

    public final void setAdvancedEditNew(Boolean bool) {
        this.isAdvancedEditNew = bool;
    }

    public final void setAdvancedEditSoundEffect(Boolean bool) {
        this.isAdvancedEditSoundEffect = bool;
    }

    public final void setAdvancedEditSticker(Boolean bool) {
        this.isAdvancedEditSticker = bool;
    }

    public final void setAdvancedEditSubtitle(Boolean bool) {
        this.isAdvancedEditSubtitle = bool;
    }

    public final void setAdvancedEditText(Boolean bool) {
        this.isAdvancedEditText = bool;
    }

    public final void setAdvancedEditVideo(Boolean bool) {
        this.isAdvancedEditVideo = bool;
    }

    public final void setAudioEditTipTitle(String str) {
        this.audioEditTipTitle = str;
    }

    public final void setCheckPointIsFromAdvancedEdit(Boolean bool) {
        this.checkPointIsFromAdvancedEdit = bool;
    }

    public final void setEditMode(int i) {
        this.editMode = i;
    }

    public final void setEnableOriginAudio(boolean z) {
        this.enableOriginAudio = z;
    }

    public final void setNeedExtractAudioFrames(boolean z) {
        this.needExtractAudioFrames = z;
    }

    public final void setReshootIsFromAdvancedEdit(boolean z) {
        this.reshootIsFromAdvancedEdit = z;
    }

    public final void setShowAudioEditTip(boolean z) {
        this.showAudioEditTip = z;
    }

    public final void setAlbumUploadVideoSegments(List<EditVideoSegment> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.albumUploadVideoSegments = list;
    }

    public final void setMusicList(List<Music> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.musicList = list;
    }

    public final void setTransitionEffectList(List<Effect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.transitionEffectList = list;
    }

    public AdvanceEditorModel(boolean z, String str, boolean z2, List<EditVideoSegment> albumUploadVideoSegments, boolean z3, List<Effect> transitionEffectList, List<Music> musicList, boolean z4, int i, boolean z5, boolean z6, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Boolean bool11, Music music, String str2, Boolean bool12) {
        Intrinsics.checkNotNullParameter(albumUploadVideoSegments, "albumUploadVideoSegments");
        Intrinsics.checkNotNullParameter(transitionEffectList, "transitionEffectList");
        Intrinsics.checkNotNullParameter(musicList, "musicList");
        this.showAudioEditTip = z;
        this.audioEditTipTitle = str;
        this.needExtractAudioFrames = z2;
        this.albumUploadVideoSegments = albumUploadVideoSegments;
        this.isAdvancedEditDraft = z3;
        this.transitionEffectList = transitionEffectList;
        this.musicList = musicList;
        this.isAdvancedEdit = z4;
        this.editMode = i;
        this.enableOriginAudio = z5;
        this.reshootIsFromAdvancedEdit = z6;
        this.isAdvancedEditNew = bool;
        this.isAdvancedEditVideo = bool2;
        this.isAdvancedEditAudio = bool3;
        this.isAdvancedEditText = bool4;
        this.isAdvancedEditSticker = bool5;
        this.isAdvancedEditSubtitle = bool6;
        this.checkPointIsFromAdvancedEdit = bool7;
        this.isAdvancedEditCheckPointDraft = bool8;
        this.isAdvancedEditFilter = bool9;
        this.isAdvancedEditAdjustment = bool10;
        this.isAdvancedEditEffect = bool11;
        this.advanceBgm = music;
        this.advanceMusicTrackJson = str2;
        this.isAdvancedEditSoundEffect = bool12;
    }
}
