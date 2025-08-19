package com.ss.android.ugc.aweme.shortvideo.infini.music;

import X.AbstractC722690SGi;
import X.C639020OvB;
import X.C721060SAb;
import X.C722640SGd;
import X.C722650SGe;
import X.C722660SGf;
import X.C722670SGg;
import X.C722750SGo;
import X.C722760SGp;
import X.C722840SGx;
import X.C723090SHw;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.creative.MusicClipData;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniAudioModel implements Serializable {
    public static final C722840SGx Companion = new Object() { // from class: X.0SGx
    };

    @SerializedName("has_op_origin_voice_user")
    public boolean hasOperatedOriginVoiceByUser;

    @SerializedName("is_muted")
    public boolean isMuted;

    @SerializedName("music")
    public AVMusic music;

    @SerializedName("music_beat_state")
    public InfiniMusicBeatModel musicBeatModel;

    @SerializedName("music_draft_model")
    public EditMusicModel musicModel = new EditMusicModel();

    @SerializedName("auto_load_music_id")
    public String autoLoadMusicId = "";

    @SerializedName("is_music_enable")
    public boolean isMusicEnable = true;

    public final boolean hasOriginalSound() {
        return false;
    }

    public final String getAutoLoadMusicId() {
        return this.autoLoadMusicId;
    }

    public final boolean getHasOperatedOriginVoiceByUser() {
        return this.hasOperatedOriginVoiceByUser;
    }

    public final AVMusic getMusic() {
        return this.music;
    }

    public final InfiniMusicBeatModel getMusicBeatModel() {
        return this.musicBeatModel;
    }

    public final boolean isMusicEnable() {
        return this.isMusicEnable;
    }

    public final boolean isMuted() {
        return this.isMuted;
    }

    public final String getMusicId() {
        String str;
        AVMusic aVMusic = this.music;
        if (aVMusic == null || (str = aVMusic.mid) == null) {
            return "";
        }
        return str;
    }

    public final String getMusicOrigin() {
        String selectedFrom;
        EditMusicModel editMusicModel = this.musicModel;
        if (editMusicModel == null || (selectedFrom = editMusicModel.getSelectedFrom()) == null) {
            return "original";
        }
        return selectedFrom;
    }

    public final int getMusicDuration() {
        MusicClipData bgmClipRange;
        EditMusicModel editMusicModel = this.musicModel;
        if (editMusicModel != null && (bgmClipRange = editMusicModel.getBgmClipRange()) != null) {
            return (int) bgmClipRange.getDuration();
        }
        return 0;
    }

    public final String getMusicFilePath() {
        String musicPath;
        String str;
        AVMusic aVMusic = this.music;
        if (aVMusic == null || (str = aVMusic.path) == null) {
            EditMusicModel editMusicModel = this.musicModel;
            if (editMusicModel == null || (musicPath = editMusicModel.getMusicPath()) == null) {
                return "";
            }
            return musicPath;
        }
        return str;
    }

    public final EditMusicModel getMusicModel() {
        if (this.musicModel == null) {
            this.musicModel = new EditMusicModel();
        }
        EditMusicModel editMusicModel = this.musicModel;
        Intrinsics.checkNotNull(editMusicModel);
        return editMusicModel;
    }

    public final int getMusicStartTime() {
        MusicClipData bgmClipRange;
        EditMusicModel editMusicModel = this.musicModel;
        if (editMusicModel != null && (bgmClipRange = editMusicModel.getBgmClipRange()) != null) {
            return (int) bgmClipRange.getStart();
        }
        return 0;
    }

    public final C723090SHw getMusicInfo() {
        List<Float> listEmptyList;
        long duration;
        boolean enableMusicLoop;
        boolean useWholeMusic;
        MusicClipData bgmClipRange;
        AVMusic aVMusic = this.music;
        if (aVMusic != null) {
            EditMusicModel editMusicModel = this.musicModel;
            if (editMusicModel == null || (listEmptyList = editMusicModel.getMusicWaveData()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            long musicStartTime = getMusicStartTime();
            EditMusicModel editMusicModel2 = this.musicModel;
            if (editMusicModel2 != null && (bgmClipRange = editMusicModel2.getBgmClipRange()) != null) {
                duration = (long) bgmClipRange.getDuration();
            } else {
                duration = 0;
            }
            EditMusicModel editMusicModel3 = this.musicModel;
            if (editMusicModel3 != null) {
                enableMusicLoop = editMusicModel3.getEnableMusicLoop();
            } else {
                enableMusicLoop = true;
            }
            EditMusicModel editMusicModel4 = this.musicModel;
            if (editMusicModel4 != null) {
                useWholeMusic = editMusicModel4.getUseWholeMusic();
            } else {
                useWholeMusic = false;
            }
            return new C723090SHw(aVMusic, listEmptyList, new InfiniMusicPlayInfo(musicStartTime, duration, enableMusicLoop, useWholeMusic, 0));
        }
        return null;
    }

    public final void setAutoLoadMusicId(String str) {
        this.autoLoadMusicId = str;
    }

    public final void setHasOperatedOriginVoiceByUser(boolean z) {
        this.hasOperatedOriginVoiceByUser = z;
    }

    public final void setMusicBeatModel(InfiniMusicBeatModel infiniMusicBeatModel) {
        this.musicBeatModel = infiniMusicBeatModel;
    }

    public final void setMusicEnable(boolean z) {
        this.isMusicEnable = z;
    }

    public final void setMuted(boolean z) {
        this.isMuted = z;
    }

    public final void restoreFromDraft(EditMusicModel editMusicModel) {
        Intrinsics.checkNotNullParameter(editMusicModel, "editMusicModel");
        this.musicModel = editMusicModel;
    }

    public final void updateMusicWaveInfo(float[] musicWavePointArray) {
        Intrinsics.checkNotNullParameter(musicWavePointArray, "musicWavePointArray");
        EditMusicModel editMusicModel = this.musicModel;
        if (editMusicModel != null) {
            editMusicModel.setMusicWaveData(ArraysKt___ArraysKt.toMutableList(musicWavePointArray));
        }
        AVMusic aVMusic = this.music;
        if (aVMusic != null) {
            aVMusic.setMusicWaveData(musicWavePointArray);
        }
    }

    public final double getChorusStartTime(long j) {
        String musicPath;
        EditMusicModel editMusicModel = this.musicModel;
        Music music = null;
        if (editMusicModel != null) {
            musicPath = editMusicModel.getMusicPath();
        } else {
            musicPath = null;
        }
        EditMusicModel editMusicModel2 = this.musicModel;
        if (editMusicModel2 != null) {
            music = editMusicModel2.getMusic();
        }
        C721060SAb.LIZIZ(musicPath, music);
        AVMusic aVMusic = this.music;
        if (aVMusic != null) {
            aVMusic.getChorus();
        }
        AVMusic aVMusic2 = this.music;
        if (aVMusic2 != null) {
            aVMusic2.getPreviewStartTime();
        }
        return ((Number) C639020OvB.LIZIZ().getFirst()).longValue();
    }

    public final void updateMusicPlayInfo(InfiniMusicPlayInfo playInfo) {
        EditMusicModel editMusicModel;
        MusicClipData bgmClipRange;
        Intrinsics.checkNotNullParameter(playInfo, "playInfo");
        EditMusicModel editMusicModel2 = this.musicModel;
        if ((editMusicModel2 == null || editMusicModel2.getBgmClipRange() == null) && (editMusicModel = this.musicModel) != null) {
            editMusicModel.setBgmClipRange(new MusicClipData(0.0d, 0.0d, 0.0d, 0.0d));
        }
        EditMusicModel editMusicModel3 = this.musicModel;
        if (editMusicModel3 != null && (bgmClipRange = editMusicModel3.getBgmClipRange()) != null) {
            bgmClipRange.setStart(playInfo.LIZ);
            bgmClipRange.setDuration(playInfo.LIZIZ);
        }
        EditMusicModel editMusicModel4 = this.musicModel;
        if (editMusicModel4 != null) {
            editMusicModel4.setUseWholeMusic(playInfo.LIZLLL);
        }
        EditMusicModel editMusicModel5 = this.musicModel;
        if (editMusicModel5 != null) {
            editMusicModel5.setEnableMusicLoop(playInfo.LIZJ);
        }
    }

    public final void restoreFirstTime(Audio audio) {
        if (audio != null) {
            setMusic$tools_creative_internal_runtime_release(audio.getPreparedMusic());
            this.autoLoadMusicId = audio.getAutoLoadMusicId();
            EditMusicModel editMusicModel = this.musicModel;
            if (editMusicModel != null) {
                String selectedFrom = audio.getSelectedFrom();
                if (selectedFrom == null) {
                    selectedFrom = "original";
                }
                editMusicModel.setSelectedFrom(selectedFrom);
                editMusicModel.setPresetMusicSource(audio.getPresetMusicSource());
                editMusicModel.setUseMusicBeforeEdit(false);
                editMusicModel.setEnableMusicLoop(audio.getEnableLoop());
                editMusicModel.setFirstStickerMusicIds(audio.getFirstStickerMusicIds());
                editMusicModel.setImportMusicId(audio.getImportMusicId());
                editMusicModel.setMMusicRecType(audio.getMusicRecType());
                editMusicModel.setVoiceVolume(audio.getVoiceVolume());
                editMusicModel.setVoiceVolumeDisable(audio.getVoiceVolumeDisable());
                editMusicModel.setMusicVolume(audio.getMusicVolume());
                if (audio.getMusicStart() > 0.0d && editMusicModel.getBgmClipRange() == null) {
                    MusicClipData musicClipData = new MusicClipData(0.0d, 0.0d, 0.0d, 0.0d);
                    musicClipData.setStart(audio.getMusicStart());
                    editMusicModel.setBgmClipRange(musicClipData);
                } else {
                    MusicClipData bgmClipRange = editMusicModel.getBgmClipRange();
                    if (bgmClipRange != null) {
                        bgmClipRange.setStart(audio.getMusicStart());
                    }
                }
            }
            Integer beatModeState = audio.getBeatModeState();
            if (beatModeState != null) {
                this.musicBeatModel = new InfiniMusicBeatModel(beatModeState.intValue(), null, false, false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setMusic$tools_creative_internal_runtime_release(com.ss.android.ugc.aweme.shortvideo.AVMusic r15) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel.setMusic$tools_creative_internal_runtime_release(com.ss.android.ugc.aweme.shortvideo.AVMusic):void");
    }

    public final boolean needUpdate(AVMusic aVMusic, AbstractC722690SGi musicScenario) {
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(musicScenario, "musicScenario");
        if (Intrinsics.areEqual(this.music, aVMusic)) {
            AVMusic aVMusic2 = this.music;
            String str4 = null;
            if (aVMusic2 != null) {
                str = aVMusic2.mid;
            } else {
                str = null;
            }
            if (aVMusic != null) {
                str2 = aVMusic.mid;
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str, str2)) {
                AVMusic aVMusic3 = this.music;
                if (aVMusic3 != null) {
                    str3 = aVMusic3.path;
                } else {
                    str3 = null;
                }
                if (aVMusic != null) {
                    str4 = aVMusic.path;
                }
                if (!Intrinsics.areEqual(str3, str4) && !Intrinsics.areEqual(musicScenario, C722760SGp.LIZ)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public final void setMusic(AVMusic aVMusic, AbstractC722690SGi musicScenario, String str) {
        EditMusicModel editMusicModel;
        String str2;
        Intrinsics.checkNotNullParameter(musicScenario, "musicScenario");
        if (needUpdate(aVMusic, musicScenario)) {
            if (aVMusic != null) {
                EditMusicModel editMusicModel2 = this.musicModel;
                if (editMusicModel2 != null) {
                    if (Intrinsics.areEqual(musicScenario, C722670SGg.LIZ)) {
                        str2 = "edit_page_recommend";
                    } else if (Intrinsics.areEqual(musicScenario, C722640SGd.LIZ)) {
                        str2 = "edit_page_recommend_favourite";
                    } else if (Intrinsics.areEqual(musicScenario, C722660SGf.LIZ)) {
                        str2 = "edit_page_recent";
                    } else if (Intrinsics.areEqual(musicScenario, C722750SGo.LIZ)) {
                        str2 = "edit_page_hot";
                    } else if (Intrinsics.areEqual(musicScenario, C722650SGe.LIZ)) {
                        str2 = "edit_page_import";
                    } else {
                        str2 = "edit_page_auto_load";
                    }
                    editMusicModel2.setSelectedFrom(str2);
                }
                if (str != null && StringExtKt.isNotNullOrEmpty(str) && (editMusicModel = this.musicModel) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("edit_page_");
                    sb.append(str);
                    editMusicModel.setSelectedFrom(StringBuilderCache.release(sb));
                }
            }
            setMusic$tools_creative_internal_runtime_release(aVMusic);
        }
    }
}
